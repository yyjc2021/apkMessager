package com.facebook.fbui.fonts.prefetch;

import android.graphics.Typeface;
import p000X.AbstractC10760Rg;
import p000X.C100104ls;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C99994lh;
import p000X.EnumC99894lW;

/* loaded from: classes4.dex */
public final class FontPrefetcher {
    public final C273418w A00 = C273518x.A00(115072);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 com.facebook.fbui.fonts.prefetch.FontPrefetcher) */
    public static final synchronized void A00(EnumC99894lW enumC99894lW, FontPrefetcher fontPrefetcher, String str) {
        synchronized (fontPrefetcher) {
            int i = 0;
            int[] iArr = {400, 500, 600, 700};
            do {
                int i2 = iArr[i];
                C100104ls c100104ls = C100104ls.A02;
                String strA0P = AbstractC10760Rg.A0P(str, ' ', i2);
                Typeface typefaceA02 = ((C99994lh) fontPrefetcher.A00.A00.get()).A02(enumC99894lW, i2);
                C24750yX.A0G(strA0P, 0);
                if (typefaceA02 != null) {
                    c100104ls.A00.put(strA0P, typefaceA02);
                }
                i++;
            } while (i < 4);
        }
    }
}
