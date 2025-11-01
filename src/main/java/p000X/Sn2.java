package p000X;

import android.text.Spanned;

/* loaded from: classes11.dex */
public abstract class Sn2 {
    public static final boolean A00(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
