package p000X;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;

/* renamed from: X.Inq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39369Inq extends AbstractC36927Hfd {
    public final BloksComponentQueryResources A00;
    public final long A01;
    public final LEF A02;

    public C39369Inq(LEF lef, BloksComponentQueryResources bloksComponentQueryResources, long j) {
        super(lef, null, j, false);
        this.A00 = bloksComponentQueryResources;
        this.A01 = j;
        this.A02 = lef;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39369Inq) {
                C39369Inq c39369Inq = (C39369Inq) obj;
                if (!C24750yX.areEqual(this.A00, c39369Inq.A00) || this.A01 != c39369Inq.A01 || this.A02 != c39369Inq.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, AbstractC22364AkP.A00(this.A01, AnonymousClass001.A00(this.A00) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CachedComponentQueryResource(resources=");
        sbA0k.append(this.A00);
        sbA0k.append(", responseTimestampMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", queryPurpose=");
        sbA0k.append(this.A02);
        sbA0k.append(", cleanup=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
