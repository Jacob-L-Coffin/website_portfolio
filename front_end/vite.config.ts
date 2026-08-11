// import { defineConfig } from 'vite'
// import react, { reactCompilerPreset } from '@vitejs/plugin-react'
// import babel from '@rolldown/plugin-babel'
import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()], // Ensure react() is called as a function
})

// const ReactCompilerConfig = {
//   runtimeModule: 'react-compiler-runtime', // Tell it to use the separate package
// };

// export default defineConfig({
//   plugins: [
//     react({
//       babel: {
//         plugins: [['babel-plugin-react-compiler', ReactCompilerConfig]],
//       },
//     }),
//   ],
// });

// function react(arg0: { babel: { plugins: (string | { runtimeModule: string; })[][]; }; }): import("vite").PluginOption {
//   throw new Error('Function not implemented.');
// }
