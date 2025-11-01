package com.facebook.p116ui.emoji.model;

import android.os.Parcelable;
import p000X.AnonymousClass065;
import p000X.C24750yX;
import p000X.C56642gE;

/* loaded from: classes4.dex */
public abstract class Emoji implements Parcelable {
    public static final C56642gE A02 = new C56642gE();
    public static final AnonymousClass065 A00 = new AnonymousClass065(2);
    public static final AnonymousClass065 A01 = new AnonymousClass065(2);

    public abstract String A00();

    public String toString() {
        String strA00 = A00();
        C24750yX.A0G(strA00, 0);
        StringBuilder sb = new StringBuilder(11);
        boolean z = true;
        int iCharCount = 0;
        while (iCharCount < strA00.length()) {
            if (z) {
                z = false;
            } else {
                sb.append('_');
            }
            int iCodePointAt = Character.codePointAt(strA00, iCharCount);
            sb.append(Integer.toHexString(iCodePointAt));
            iCharCount += Character.charCount(iCodePointAt);
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
