import { useState } from 'react'


export default function Editor({ value, onChange }){
const [lines, setLines] = useState(0)
return (
<div className="rounded-xl border bg-white shadow-sm">
<div className="flex items-center justify-between px-3 py-2 border-b">
<div className="text-sm text-gray-600">Java</div>
<div className="text-xs text-gray-500">{lines} lines</div>
</div>
<textarea
className="h-[360px] w-full resize-none bg-[#0b1020] p-3 font-mono text-sm text-gray-100 outline-none"
value={value}
onChange={e=>{ onChange(e.target.value); setLines(e.target.value.split(/\r?\n/).length) }}
spellCheck={false}
/>
</div>
)
}