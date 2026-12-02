# Swing Virtual Pet

A simple AP CSA Swing sample: a Tamagotchi-style dog with health, energy, and happiness.

**AI Generated (Cursor), reviewed by Mrs. Morris’ TA**

## Files

| File | Role |
|------|------|
| `Dog.java` | Stores stats and changes them in `eat`, `play`, and `sleep` |
| `PetApp.java` | Text-only GUI: window, labels, and buttons |
| `PetAppImages.java` | Same pet, plus **5 mood pictures** that change with the stats |
| `images/` | `dog_happy.png`, `dog_okay.png`, `dog_tired.png`, `dog_sick.png`, `dog_dead.png` |

## How it works

1. `main` creates a `PetApp` (or `PetAppImages`), which builds a `JFrame` window.
2. Labels show the pet’s current stats.
3. Clicking Eat / Play / Sleep calls a method on `Dog`, then refreshes the labels.
4. Play requires energy. If energy is 0, a warning popup appears and stats do not change — Sleep or Eat first.
5. If health reaches 0, the buttons turn off and the status says the pet died.

Playing costs health and energy, so repeated Play clicks can kill the pet.

### Mood images (`PetAppImages` only)

Checked in this order after every click:

| Picture | When it shows |
|---------|----------------|
| dead | health is 0 |
| sick | health below 35 |
| tired | energy below 35 |
| happy | happiness 70 or higher |
| okay | anything else |

## How to run

**Desktop:** open this folder, run `PetApp` (text) or `PetAppImages` (with pictures). Keep the `images` folder next to the `.java` files.

**CodeHS:** Sandbox → new **Java Swing (Graphics)** program → add `Dog.java` and either `PetApp.java` or `PetAppImages.java` (plus the `images` files if using pictures) → Run.
