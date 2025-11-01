package p000X;

import android.view.View;

/* renamed from: X.GCa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34197GCa {
    public final View.OnClickListener A00;
    public final String A01;
    public final String A02;

    public C34197GCa(View.OnClickListener onClickListener, String str, String str2) {
        this.A01 = str;
        this.A00 = onClickListener;
        ECF.A1Y(str2);
        this.A02 = str2;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34197GCa) {
                C34197GCa c34197GCa = (C34197GCa) obj;
                if (!C24750yX.areEqual(this.A01, c34197GCa.A01) || !C24750yX.areEqual(this.A00, c34197GCa.A00) || !C24750yX.areEqual(this.A02, c34197GCa.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A01)));
    }
}
