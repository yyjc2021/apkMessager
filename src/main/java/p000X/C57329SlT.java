package p000X;

import java.util.List;

/* renamed from: X.SlT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57329SlT {
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public C57329SlT A09;
    public List A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public final void A00() {
        C57329SlT c57329SlT = this.A09;
        if (c57329SlT != null) {
            c57329SlT.A00();
        } else {
            this.A0B = true;
            this.A0C = true;
        }
    }

    public final boolean A01() {
        C57329SlT c57329SlT = this.A09;
        return c57329SlT != null ? c57329SlT.A01() : this.A0B || this.A0C;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PointerInputChange(id=");
        sbA0k.append((Object) AbstractC10760Rg.A0S("PointerId(value=", ')', this.A02));
        sbA0k.append(", uptimeMillis=");
        sbA0k.append(this.A08);
        sbA0k.append(", position=");
        C58570TUn.A04(this.A04, sbA0k);
        sbA0k.append(", pressed=");
        sbA0k.append(this.A0D);
        sbA0k.append(", pressure=");
        sbA0k.append(this.A00);
        sbA0k.append(", previousUptimeMillis=");
        sbA0k.append(this.A06);
        sbA0k.append(", previousPosition=");
        C58570TUn.A04(this.A05, sbA0k);
        sbA0k.append(", previousPressed=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isConsumed=");
        sbA0k.append(A01());
        sbA0k.append(", type=");
        int i = this.A01;
        sbA0k.append((Object) (i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sbA0k.append(", historical=");
        Object obj = this.A0A;
        if (obj == null) {
            obj = C17700kr.A00;
        }
        sbA0k.append(obj);
        sbA0k.append(",scrollDelta=");
        C58570TUn.A04(this.A07, sbA0k);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
