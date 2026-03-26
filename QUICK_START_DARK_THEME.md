# 🚀 QUICK START GUIDE - Dark CRM Dashboard

## Prerequisites
- Java 21 or higher
- Node.js 16+ and npm
- MySQL Server running
- Python 3.8+ (for scraper)

---

## 🔧 Setup Instructions

### 1. Database Setup

Start MySQL and create database:
```sql
CREATE DATABASE scholarship_db;
```

The application will auto-create tables on first run.

---

### 2. Backend Setup

```bash
cd Scholarship_Portal_for_Students-main

# Build and run
./mvnw clean install
./mvnw spring-boot:run
```

Backend runs on: **http://localhost:8080**

#### Test Backend:
```
GET http://localhost:8080/api/auth/health
```

---

### 3. Frontend Setup

```bash
cd scholarship-portal-frontend

# Install dependencies
npm install

# Start development server
npm start
```

Frontend runs on: **http://localhost:3000**

#### Or build for production:
```bash
npm run build
```

---

### 4. Scraper Setup (Optional)

```bash
cd scholarship-scraper

# Install dependencies
pip install -r requirements.txt

# Update .env file with your database password
DB_PASSWORD=Hari@2006

# Run scraper manually
python scraper.py

# Or run scheduler (auto-scrapes daily)
python scheduler.py
```

---

## 👤 Default Users

### Admin Account:
- **Username:** admin
- **Password:** admin123

### Student Account:
- **Username:** student
- **Password:** student123

*Note: If these don't exist, register new accounts. First registered user gets ADMIN role.*

---

## 🎨 New UI Features to Explore

### 1. **Modern Dark Theme**
- Datadog/Volt Pro inspired design
- Cyan (#22D3EE) and Purple (#635BFF) accents
- Smooth animations and neon glows
- Professional card-based layouts

### 2. **Scholarship Details Page** (NEW!)
- Click any scholarship card to view full details
- See eligibility requirements
- View application deadline countdown
- Click "Visit Official Site" to go to external portal
- Apply directly with "Apply Now" button

### 3. **Enhanced Profile Page**
- Profile avatar with user initials
- Profile strength indicator
- Visual academic performance ratings
- Color-coded CGPA badges
- Modern toggle switches for special categories
- Progress bars for 10th/12th marks
- Real-time validation feedback

### 4. **Improved Scholarships Page**
- Card grid layout (responsive)
- Source badges (Buddy4Study, NSP, Vidya Lakshmi)
- Category badges with colors
- Gradient amount displays
- Clickable cards navigate to details
- Truncated descriptions with "View Details"

### 5. **Updated Dashboard**
- Stat cards with gradient icons
- Neon glow effects on hover
- Recommendations with match percentages
- Bookmarked scholarships
- Profile strength meter
- Scraped scholarships feed

### 6. **Sidebar Navigation**
- Gradient logo
- Active state highlighting (cyan)
- Smooth hover animations
- Role-based menus (admin vs student)

### 7. **Navbar Enhancements**
- Search bar (ready for functionality)
- Notification bell with pulse animation
- Unread count badge
- User avatar with initials
- Theme toggle

---

## 🔍 Testing the New Features

### Test Scholarship Navigation:
1. Login as student
2. Go to "Scholarships" page
3. **Click on any scholarship card** → Opens details page ✅
4. Click "Visit Official Site" → Opens external URL ✅
5. Click "Apply Now" → Submits application ✅
6. Click "Back" button → Returns to scholarships list ✅

### Test Profile Page:
1. Go to "My Profile"
2. Fill in your details
3. Watch CGPA performance badge update
4. Toggle special category switches
5. See profile strength indicator
6. Save profile
7. See visual feedback for all fields

### Test Dark Theme:
1. Observe smooth hover effects on all cards
2. See gradient text on headers
3. Notice neon glows on stat cards
4. Check active navigation highlight in sidebar
5. See notification badge pulse animation
6. Hover over buttons to see gradient effects

---

## 📊 Application Links Feature

All scholarships now include external application links:

**Buddy4Study Scholarships:**
- Post Matric Scholarship: https://www.buddy4study.com/page/post-matric-scholarship
- Pre Matric Scholarship: https://www.buddy4study.com/page/pre-matric-scholarship
- Merit-cum-Means Scholarship: https://www.scholarships.gov.in/fresh/loginPage
- National Means Scholarship: https://www.buddy4study.com/page/national-means-cum-merit-scholarship

**NSP Scholarships:**
- NSP SC: https://www.scholarships.gov.in/fresh/scloginPage
- NSP OBC: https://www.scholarships.gov.in/fresh/obcLoginPage
- NSP Minority: https://www.scholarships.gov.in/fresh/MinorityRegistration

**Vidyalakshmi Scholarships:**
- Education Loan Portal: https://www.vidyalakshmi.co.in/Students
- Interest Subsidy Scheme: https://www.vidyalakshmi.co.in/Students/

---

## 🎯 User Workflows

### For Students:

1. **Register/Login** → Dashboard
2. **Complete Profile** → Fill all details, improve profile strength
3. **Browse Scholarships** → View all available scholarships in card grid
4. **View Details** → Click card to see full information
5. **Check Eligibility** → See if you meet min CGPA and income requirements
6. **Apply** → Click "Apply Now" or visit official site
7. **Track Applications** → Go to "My Applications" to see status
8. **Get Recommendations** → Dashboard shows AI-matched scholarships
9. **Bookmark** → Save scholarships for later
10. **Notifications** → Check for application status updates

### For Admins:

1. **Login** → Admin Dashboard
2. **View Analytics** → See application statistics
3. **Manage Scholarships** → Create, view, or delete scholarships
4. **Review Applications** → Approve or reject student applications
5. **Monitor System** → Check scraper data and user activity

---

## 🛠️ Troubleshooting

### Frontend Won't Start:
```bash
cd scholarship-portal-frontend
rm -rf node_modules package-lock.json
npm install
npm start
```

### Backend Connection Error:
- Check MySQL is running on port 3306
- Verify database credentials in `application.properties`
- Ensure port 8080 is not in use

### Scraper Issues:
- Update `.env` with correct database password
- Check MySQL connection from Python
- Verify `scholarship_db` database exists

### Dark Theme Not Showing:
- Clear browser cache (Ctrl+Shift+Delete)
- Hard reload (Ctrl+F5)
- Check browser console for CSS loading errors

### Build Errors:
```bash
# Backend
cd Scholarship_Portal_for_Students-main
./mvnw clean install -DskipTests

# Frontend
cd scholarship-portal-frontend
npm run build
```

---

## 📁 Important Files

### Frontend:
- `src/styles/darkTheme.css` - Complete dark theme stylesheet
- `src/pages/ScholarshipDetails.jsx` - New details page
- `src/pages/Scholarships.jsx` - Card grid layout
- `src/pages/Profile.jsx` - Enhanced profile page
- `src/components/Sidebar.jsx` - Dark sidebar
- `src/components/Navbar.jsx` - Dark navbar with search

### Backend:
- `src/main/java/.../entity/Scholarship.java` - Entity with applicationLink field
- `src/main/resources/application.properties` - Database configuration

### Scraper:
- `scraper.py` - Main scraping logic with application links
- `.env` - Database credentials

---

## 🌈 Color Reference

Use these colors throughout the app:

**Backgrounds:**
- Primary: `#0F1118`
- Secondary: `#1F2130`
- Card: `#1A1D2E`

**Accents:**
- Cyan: `#22D3EE` (primary accent)
- Purple: `#635BFF` (secondary accent)
- Green: `#10B981` (success)
- Orange: `#F59E0B` (warning)
- Red: `#EF4444` (error)

**Text:**
- Primary: `#FFFFFF`
- Secondary: `#A0AEC0`
- Muted: `#718096`

---

## 🎉 What's New in This Version

✅ **Fixed 404 routing** - Scholarship cards now navigate correctly  
✅ **Application links** - External scholarship portals integrated  
✅ **Dark CRM theme** - Professional Datadog/Volt Pro inspired design  
✅ **Card layouts** - Modern grid-based scholarship display  
✅ **Enhanced profile** - Visual indicators, badges, and progress bars  
✅ **Better navigation** - All buttons clickable and functional  
✅ **Smooth animations** - Hover effects, transitions, neon glows  
✅ **Responsive design** - Mobile, tablet, and desktop optimized  

---

## 📞 Support

If you encounter any issues:
1. Check error messages in browser console (F12)
2. Check backend logs in terminal
3. Verify all services are running
4. Review the `UI_TRANSFORMATION_COMPLETE.md` for detailed documentation

---

**Enjoy your wonderful new UI! 🎨✨**
