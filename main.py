import sqlite3

conn = sqlite3.connect('meron.db')
cur =  conn.cursor()

cur.execute("INSERT INTO categories(name) VALUES ('dinner')")

conn.commit()
conn.close()