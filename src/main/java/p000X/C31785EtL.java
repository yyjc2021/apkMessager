package p000X;

import android.view.View;

/* renamed from: X.EtL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31785EtL extends C0JW implements E92 {
    public View.OnClickListener A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // p000X.E92
    public String BF6() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31785EtL) {
                C31785EtL c31785EtL = (C31785EtL) obj;
                if (!C24750yX.areEqual(this.A03, c31785EtL.A03) || !C24750yX.areEqual(this.A01, c31785EtL.A01) || !C24750yX.areEqual(this.A00, c31785EtL.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A03)));
    }
}
