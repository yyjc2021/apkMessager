package p000X;

/* renamed from: X.80K, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C80K {
    public static final int A00(CharSequence charSequence, int i, int i2, boolean z, boolean z2) {
        int i3;
        if (i <= 0) {
            i = 0;
            if (!z2) {
                i3 = 0;
            }
            return i;
        }
        i3 = -1;
        if (z && i < i2) {
            int i4 = i - 1;
            if (Character.isHighSurrogate(charSequence.charAt(i4)) && Character.isLowSurrogate(charSequence.charAt(i))) {
                i = i4;
            }
        }
        int length = charSequence.length();
        if (i2 > length) {
            C18960nH.A0N("EmojiAndEmoticonTextWatcherBase", AbstractC76793hO.A00(306), Integer.valueOf(i), Integer.valueOf(i2), charSequence);
        }
        int iMin = (int) Math.min(length, i2);
        while (i < iMin) {
            int iCodePointAt = Character.codePointAt(charSequence, i);
            if (Character.isWhitespace(iCodePointAt)) {
                if (z2) {
                    return i;
                }
                i3 = i;
            }
            i += Character.charCount(iCodePointAt);
        }
        return i3;
    }
}
