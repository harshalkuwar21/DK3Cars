// sidebar.js - Sidebar management

function initializeSidebar() {
  const sidebarItems = document.querySelectorAll('.sidebar li[data-section]');
  
  sidebarItems.forEach(item => {
    item.addEventListener('click', function() {
      // Remove active class from all items
      sidebarItems.forEach(i => i.classList.remove('active'));
      // Add active class to clicked item
      this.classList.add('active');
      
      const section = this.getAttribute('data-section');
      
      // Switch sections
      const sections = document.querySelectorAll('.page-section');
      sections.forEach(s => s.classList.remove('active-section'));
      
      const targetSection = document.querySelector(`[data-section-name="${section}"]`);
      if (targetSection) {
        targetSection.classList.add('active-section');
      }
    });
  });
}

function initializeSidebarFilter() {
  const filterItems = document.querySelectorAll('.sidebar li[data-filter]');
  
  filterItems.forEach(item => {
    item.addEventListener('click', function() {
      // Remove active class from all items
      filterItems.forEach(i => i.classList.remove('active'));
      // Add active class to clicked item
      this.classList.add('active');
      
      const filter = this.getAttribute('data-filter');
      
      // Filter table rows
      const rows = document.querySelectorAll('tbody tr');
      rows.forEach(row => {
        if (filter === 'all' || row.dataset.status === filter.toLowerCase()) {
          row.style.display = '';
        } else {
          row.style.display = 'none';
        }
      });
    });
  });
}

document.addEventListener('DOMContentLoaded', function() {
  // Check if sidebar has data-section or data-filter
  if (document.querySelector('.sidebar li[data-section]')) {
    initializeSidebar();
  }
  
  if (document.querySelector('.sidebar li[data-filter]')) {
    initializeSidebarFilter();
  }
});
