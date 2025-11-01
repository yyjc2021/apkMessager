package p000X;

import android.icu.text.BreakIterator;

/* renamed from: X.3DT, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DT {
    public static final int A00(CharSequence charSequence, int i) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence);
        return characterInstance.preceding(i);
    }
}
