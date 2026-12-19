// Regression: native select input bubbles before change. The selected icon
// must reach the model before the card refresh synchronizes the dropdown.
const fs=require('node:fs'),vm=require('node:vm'),assert=require('node:assert/strict');
const path=require('node:path');
const template=fs.readFileSync(path.join(__dirname,'icon-configurator.html'),'utf8');
const generated=fs.readFileSync(path.join(__dirname,'../konfigurator-ikon.html'),'utf8');
assert(!generated.includes('%CUSTOM_JSON%'));
const start=template.indexOf(' const applyPicker=');
const end=template.indexOf(' pickerLabel.appendChild',start);
assert(start>0&&end>start);
const handlers={};
const input={value:''};
const custom=JSON.parse(fs.readFileSync(path.join(__dirname,'../resources/custom-icons.json'),'utf8'));
const picker={value:'',addEventListener(event,handler){handlers[event]=handler;}};
let rendered='';
function update(){
 const value=input.value.trim().replace(/^mdi:/,'');
 picker.value=custom[value]?value:'';
 rendered=custom[value]?custom[value].open:'';
}
vm.runInNewContext(template.slice(start,end),{picker,el:{querySelector(){return input;}},update});
for(const key of Object.keys(custom)){
 picker.value=key;
 handlers.input(); // select target listener
 update(); // bubbled input refresh on the parent card
 handlers.change();
 assert.equal(input.value,key);
 assert.equal(picker.value,key);
 assert.equal(rendered,custom[key].open);
}
picker.value='';handlers.input();update();handlers.change();
assert.equal(input.value,'');
assert.equal(rendered,'');
assert(generated.includes(template.slice(start,end)));
console.log('PASS: all custom icons survive input/change order, preview selection and clearing; generated helper current');
const marker="document.getElementById('load').onclick=()=>{";
const parser=template.slice(template.indexOf(marker)+marker.length,template.indexOf(' const config=inputValue.split'))+'\nresult=inputValue;';
for(const prefix of ['', 'theme=christmas;', 'theme=christmas-snow;', 'theme=branch-snow;']) {
 const context={document:{getElementById(){return {value:prefix+'icons=active;layout=left;Brama|100|100'};}},theme:{},showIcons:{},activeOnly:{},position:{}};
 vm.runInNewContext(parser,context);
 assert.equal(context.theme.value,prefix?prefix.slice(6,-1):'off');
 assert.equal(context.position.value,'left');assert.equal(context.activeOnly.checked,true);
 assert.equal(context.result,'Brama|100|100');
}
console.log('PASS: theme import retains icon visibility, layout and existing rows');
