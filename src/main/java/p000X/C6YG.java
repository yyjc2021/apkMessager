package p000X;

import android.view.View;

/* renamed from: X.6YG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YG implements InterfaceC165447ny, InterfaceC161587hM {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // p000X.InterfaceC165447ny
    public Class Avz() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6YG) {
                C6YG c6yg = (C6YG) obj;
                if (!C24750yX.areEqual(this.A02, c6yg.A02) || !C24750yX.areEqual(this.A00, c6yg.A00) || !C24750yX.areEqual(this.A03, c6yg.A03) || !C24750yX.areEqual(this.A04, c6yg.A04) || !C24750yX.areEqual(this.A01, c6yg.A01) || !C24750yX.areEqual(this.A05, c6yg.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A03(this.A02) * 31)) * 31)));
    }
}
