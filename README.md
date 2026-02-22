# Blockchain

## Questo progetto:
- Collegamento dei blocchi
- Utilizzo dello SHA-256
- Verifica dell'integrità

## Struttura del Blocco

Ogni blocco contiene:
- Hash corrente
- Hash precedente
- Timestamp
- Dati

## Funzionamento
Ogni blocco viene minato trovando un hash che inizi con un certo numero di zeri (4 nel mio caso).  
Se un blocco viene modificato, la verifica della catena restituisce `false`.
