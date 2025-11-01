package p000X;

import java.util.List;

/* renamed from: X.CyV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27608CyV {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final String A04;
    public final List A05;
    public final /* synthetic */ C5AY A06;

    public C27608CyV(C5AY c5ay, String str, List list, int i, long j, long j2, long j3) {
        C18O.A1O(str, 3, list);
        this.A06 = c5ay;
        this.A02 = j;
        this.A04 = str;
        this.A01 = j2;
        this.A03 = j3;
        this.A05 = list;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C27608CyV)) {
            return false;
        }
        C27608CyV c27608CyV = (C27608CyV) obj;
        return c27608CyV.A02 == this.A02 && C24750yX.areEqual(c27608CyV.A04, this.A04) && c27608CyV.A01 == this.A01 && c27608CyV.A03 == this.A03 && C24750yX.areEqual(c27608CyV.A05, this.A05) && c27608CyV.A00 == this.A00;
    }

    public int hashCode() {
        return C0CV.A02(this.A04, Long.valueOf(this.A01), Long.valueOf(this.A03), this.A05);
    }
}
