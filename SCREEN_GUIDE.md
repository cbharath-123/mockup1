# 📱 Screen-by-Screen Feature Guide

## 🏠 Screen 1: Home Screen

### Layout (Top to Bottom):

#### 1. Premium Plan Card
```
┌─────────────────────────────────────────┐
│  Premium Plan          [Robot Icon]     │
│  Harness the full power                 │
│  of AI with a Premium Plan              │
│                                          │
│  [⚡️ Upgrade now]                       │
└─────────────────────────────────────────┘
```
- **Background**: Blue gradient (left to right)
- **Size**: Full width, 160dp height
- **Corners**: 16dp rounded
- **Elements**:
  - Title: "Premium Plan" (22sp, bold, white)
  - Description: Two lines (13sp, white)
  - Button: Black with yellow star icon
  - Robot: SmartToy icon (120dp size)

#### 2. Action Cards Row
```
┌──────────────────┐  ┌──────────────────┐
│   [Edit Icon]    │  │  [Person Icon]   │
│                  │  │                  │
│  Generate ideas  │  │   Generate       │
│  and write       │  │  pictures & art  │
│  articles        │  │                  │
└──────────────────┘  └──────────────────┘
```
- **Count**: 2 cards, equal width
- **Background**: Dark grey (#2D2D2D)
- **Size**: 140dp height each
- **Gap**: 12dp between cards
- **Elements**:
  - Icon in circular container (48dp)
  - Text below (13sp, white, centered)
  - Click → Navigate to Speaking screen

#### 3. History Section
```
History

┌─────────────────────────────────────────┐
│ [💬] Give me ideas for writing... [→]  │
└─────────────────────────────────────────┘

┌─────────────────────────────────────────┐
│ [💬] Help me write a detailed... [→]   │
└─────────────────────────────────────────┘

┌─────────────────────────────────────────┐
│ [💬] Describe and show me the... [→]   │
└─────────────────────────────────────────┘

┌─────────────────────────────────────────┐
│ [💬] Suggest several ways to... [→]    │
└─────────────────────────────────────────┘
```
- **Title**: "History" (20sp, bold)
- **Items**: Scrollable list
- **Background**: Dark grey cards
- **Elements per item**:
  - Message icon (20dp, grey)
  - Truncated text (14sp, white)
  - Arrow icon (20dp, grey)
  - Click → Navigate to Chat screen

#### 4. Bottom Navigation
```
┌─────────────────────────────────────────┐
│  [🏠]    [💬]    [📁]    [👤]          │
│  Home   Chats  Folders  Account        │
└─────────────────────────────────────────┘
```
- **Items**: 4 tabs
- **Selected**: Home (blue color)
- **Unselected**: Grey icons

---

## 🎤 Screen 2: Speaking to AI Bot

### Layout:
```
┌─────────────────────────────────────────┐
│ [←] Speaking to AI Bot          [⋮]    │ ← Top Bar
├─────────────────────────────────────────┤
│                                          │
│                                          │
│           ┌──────────┐                  │
│           │          │                  │
│           │  🤖      │                  │ ← Robot (200dp)
│           │          │                  │
│           └──────────┘                  │
│                                          │
│    Describe and show me the             │
│    perfect vacation spot                │ ← Prompt Text
│    on an island in the ocean            │   (24sp, bold/grey)
│                                          │
│                                          │
│                                          │
├─────────────────────────────────────────┤
│                                          │
│   [⌨]        (🎤)        [⋯]           │ ← Controls
│  Keyboard   Microphone   More           │
│             (80dp blue)                  │
│                                          │
└─────────────────────────────────────────┘
```

### Features:
- **Top Bar**: 
  - Back button (left)
  - Title: "Speaking to AI Bot"
  - More options (right)
  
- **Robot Illustration**:
  - Size: 200dp × 200dp
  - Background: Dark card
  - Icon: SmartToy (blue)
  - Centered vertically

- **Prompt Display**:
  - Main text: White, 24sp
  - Secondary text: Grey, 24sp
  - Center aligned

- **Control Buttons**:
  - Keyboard: 56dp circle, dark grey
  - Microphone: 80dp circle, blue (primary action)
  - More: 56dp circle, dark grey
  - Click microphone → Navigate to Chat

---

## 💬 Screen 3: Chat with AI Bot

### Layout:
```
┌─────────────────────────────────────────┐
│ [←] Chat with AI Bot            [⋮]    │ ← Top Bar
├─────────────────────────────────────────┤
│                                          │
│                    ┌──────────────────┐ │
│                    │ Describe and     │ │ ← User Message
│                    │ show me the...   │ │   (Blue, right)
│                    └──────────────────┘ │
│                                          │
│  ┌──────────────────────┐              │
│  │ [Island Image]        │              │ ← AI Response
│  │                       │              │   (Grey, left)
│  └──────────────────────┘              │
│  ┌──────────────────────┐              │
│  │ Imagine yourself on   │              │
│  │ an idyllic island...  │              │
│  │                       │              │
│  │ [👍] [👎] [📋]       │              │ ← Actions
│  └──────────────────────┘              │
│                                          │
├─────────────────────────────────────────┤
│ [📎] [Type your message...]     [🎤]   │ ← Input Bar
└─────────────────────────────────────────┘
```

### Message Types:

#### User Message Bubble:
- **Position**: Right-aligned
- **Background**: Light blue (#4FC3F7)
- **Max Width**: 280dp
- **Corners**: 16dp rounded
- **Text**: White, 14sp
- **Padding**: 12dp all sides

#### AI Response Container:
- **Position**: Left-aligned
- **Components**:
  1. **Image** (if present):
     - Max width: 280dp
     - Height: 200dp
     - Rounded corners: 16dp
     - Placeholder: Image icon
  
  2. **Text Card**:
     - Background: Dark grey
     - Max width: 280dp
     - Text: White, 14sp
     - Padding: 12dp
  
  3. **Action Buttons**:
     - Like (thumbs up)
     - Dislike (thumbs down)
     - Copy (content copy)
     - Size: 32dp each
     - Color: Grey icons

### Input Bar:
```
[📎]  ┌─────────────────────────┐  [🎤]
      │ Type your message...    │
      └─────────────────────────┘
```
- **Attachment Icon**: Left, 40dp, grey
- **Text Field**: 
  - Background: Dark grey
  - Corners: 24dp rounded
  - Placeholder: "Type your message..." (grey)
  - Text: White
- **Microphone Icon**: Right, 40dp, blue

---

## 🔄 Navigation Flow

```
Home Screen
├─ Click "Generate ideas" → Speaking to AI Bot
├─ Click "Generate pictures" → Speaking to AI Bot
└─ Click History Item → Chat with AI Bot

Speaking to AI Bot
└─ Click Microphone → Chat with AI Bot

Chat with AI Bot
└─ (Can send messages, stays on screen)

Bottom Navigation
├─ Home → Home Screen
├─ Chats → Chats (Placeholder)
├─ Folders → Folders (Placeholder)
└─ Account → Account (Placeholder)
```

---

## 🎨 Visual Design Elements

### Color Palette:
- **Primary Blue**: `#4FC3F7` (buttons, accents, user messages)
- **Background**: `#1A1A1A` (main background)
- **Surface**: `#2A2A2A` (slightly lighter areas)
- **Cards**: `#2D2D2D` (cards, containers)
- **Text White**: `#FFFFFF` (primary text)
- **Text Grey**: `#B0B0B0` (secondary text)
- **Icon Grey**: `#808080` (icons)

### Border Radius:
- **Large**: 16dp (premium card, messages)
- **Medium**: 12dp (action cards, history items)
- **Small**: 8dp (spacing elements)
- **Circle**: Full circle (buttons)

### Spacing:
- **Screen Padding**: 16dp
- **Card Spacing**: 12-16dp
- **Internal Padding**: 12-16dp
- **Icon Size**: 20-24dp (small), 40-80dp (large)

### Typography:
- **Titles**: 20-24sp, Bold
- **Body**: 14sp, Regular
- **Labels**: 12-13sp, Medium
- **Line Height**: 1.4x font size

---

## ✨ Interactive Elements

### Clickable Items:
1. **Premium "Upgrade now" button** → (Future: Premium subscription)
2. **Action Cards** → Navigate to Speaking screen
3. **History Items** → Navigate to Chat screen
4. **Microphone Button** → Navigate to Chat screen
5. **Bottom Nav Items** → Switch tabs
6. **Like/Dislike/Copy** → (Future: Save feedback, copy text)
7. **Attachment Icon** → (Future: Upload files)
8. **Voice Icon** → (Future: Voice recording)

### Visual Feedback:
- All buttons show ripple effect on click
- Selected bottom nav item highlighted in blue
- Cards slightly elevate on press (Material Design)

---

This guide matches the screenshots provided and implements all requested features! 🎉
