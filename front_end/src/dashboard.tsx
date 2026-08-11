import React from 'react';
import { TableauViz, useTableauVizRef } from '@tableau/embedding-api-react';

const MyDashboard = () => {
  return (
    <div style={{ height: '800px', width: '100%' }}>
      <TableauViz 
        src="https://public.tableau.com/views/JacobCoffin-StorytellingwithData_17758425457690/story_presentation?:language=en-US&publish=yes&:sid=&:redirect=auth&:display_count=n&:origin=viz_share_link"
        toolbar="hidden"
        hideTabs
      />
    </div>
  );
};

export default MyDashboard;

const InteractiveViz = () => {
  const vizRef = useTableauVizRef();

  const handleButtonClick = () => {
    const viz = vizRef.current;
    if (viz) {
      // Example: Accessing workbook details
      const activeSheet = viz.workbook.activeSheet;
      console.log("Viewing:", activeSheet.name);
    }
  };

  return (
    <>
      <button onClick={handleButtonClick}>Log Sheet Name</button>
      <TableauViz 
        ref={vizRef}
        src="https://public.tableau.com/views/JacobCoffin-StorytellingwithData_17758425457690/story_presentation?:language=en-US&publish=yes&:sid=&:redirect=auth&:display_count=n&:origin=viz_share_link" 
      />
    </>
  );
};

export { InteractiveViz };