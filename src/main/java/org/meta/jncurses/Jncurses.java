/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package org.meta.jncurses;

import com.sun.jna.Library;
import com.sun.jna.Pointer;

/**
 *
 * @author mark
 */
public interface Jncurses extends Library {

	static final char KEY_LF=10;
	static final char KEY_ENTER=13;
	static final char KEY_ESCAPE=27;
	static final char KEY_BACKSPACE=127;
	static final char KEY_TAB=9;

/** Simple example of JNA interface mapping and usage. */
    // This is the standard, stable way of mapping, which supports extensive
    // customization and mapping of Java to native types.

        Pointer initscr();

	int cbreak();
	int nocbreak();

	int noecho();
	int echo();

	int endwin();
	int erase();
	int clear();
	int refresh();
	int getch();
	int addch(char c);
	int delch();

	int nonl();
	int nl();
	int gety(Pointer win);
	int getx(Pointer win);
	int mvdelch(int y,int x);

	void beep();
	void flash();

	// JNA binds each method to the C function of the same name, so this one
	// keeps ncurses' name for it.
	@SuppressWarnings("checkstyle:MethodName")
	int curs_set(int visibility);
}
