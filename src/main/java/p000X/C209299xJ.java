package p000X;

import android.view.View;

/* renamed from: X.9xJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209299xJ {
    public final View.OnClickListener A00;
    public final String A01;

    public C209299xJ(View.OnClickListener onClickListener, String str) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = onClickListener;
    }

    public boolean equals(Object obj) {
        C209299xJ c209299xJ;
        String str = this.A01;
        String str2 = null;
        if ((obj instanceof C209299xJ) && (c209299xJ = (C209299xJ) obj) != null) {
            str2 = c209299xJ.A01;
        }
        return C24750yX.areEqual(str, str2);
    }

    public int hashCode() {
        return this.A01.hashCode();
    }
}
