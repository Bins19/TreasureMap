# TreasureMap Java Project

This Java project implements a treasure map simulation. It parses a map description file, simulates adventurers moving on the map, and outputs the final state of the map.

## Features

- **Parsing**: Reads a map configuration file describing the map size, mountains, treasures, and adventurers.
- **Simulation**: Moves adventurers according to their movement sequences, collecting treasures if available.
- **MapWriter**: Outputs the final map state after simulation is complete.

## Usage

1. Prepare a map description file (e.g., `map.txt`) with the following format:

```
C - 3 - 4
M - 1 - 0
M - 2 - 1
T - 0 - 3 - 2
T - 1 - 3 - 3
A - Lara - 1 - 1 - S - AADADAGGA
```

- `C` defines the map size (width x height).
- `M` defines mountain positions.
- `T` defines treasure positions and counts.
- `A` defines adventurers with their name, starting position, orientation, and movement sequence.

2. Run the simulation program, passing the input file path.

3. The program will parse the input, run the simulation, and output the final map state.

## Example

Input file:

```
C - 3 - 4
M - 1 - 0
M - 2 - 1
T - 0 - 3 - 2
T - 1 - 3 - 3
A - Lara - 1 - 1 - S - AADADAGGA
```

Output file:

```
C - 3 - 4
M - 1 - 0
M - 2 - 1
T - 0 - 3 - 2
A - Lara - 0 - 3 - S - 3
```

Lara collected 3 treasures and ended up at position (0,3) facing South.
