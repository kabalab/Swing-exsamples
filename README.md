# Swing Virtual Pet

A simple AP CSA Swing sample: a Tamagotchi-style dog with health, energy, and happiness.

**AI Generated (Cursor), reviewed by Mrs. Morris’ TA**

## Files

| File | Role |
|------|------|
| `Dog.java` | Stores stats and changes them in `eat`, `play`, and `sleep` |
| `PetApp.java` | Builds the window, labels, and buttons; listens for clicks |

## How it works

1. `main` creates a `PetApp`, which builds a `JFrame` window.
2. Labels show the pet’s current stats.
3. Clicking Eat / Play / Sleep calls a method on `Dog`, then refreshes the labels.
4. Play requires energy. If energy is 0, a warning popup appears and stats do not change — Sleep or Eat first.
5. If health reaches 0, the buttons turn off and the status says the pet died.

Playing costs health and energy, so repeated Play clicks can kill the pet.

## How to run

**Desktop:** open this folder, run `PetApp`.

**CodeHS:** Sandbox → new **Java Swing (Graphics)** program → add `Dog.java` and `PetApp.java` → Run.
