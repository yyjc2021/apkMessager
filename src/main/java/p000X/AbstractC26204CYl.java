package p000X;

import android.content.Context;

/* renamed from: X.CYl */
/* loaded from: classes6.dex */
public abstract class AbstractC26204CYl {
    public String A00;

    public void A00(Context context, String str) {
        if (this instanceof C4g) {
            C24750yX.A0G(str, 1);
            C23104AxB.A00(context, ((C4g) this).A01, C0RG.A01, str);
        } else {
            C24750yX.A0G(str, 1);
            ((C25687C4h) this).A02.A05(context, C0RG.A01, str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC26204CYl) {
            return C24750yX.areEqual(this.A00, ((AbstractC26204CYl) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
