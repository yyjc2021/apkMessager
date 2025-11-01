package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class LxJ extends Nv3 {
    public C46987MZi A00;
    public BTO A01;

    @Override // p000X.OYk
    public String B3d() {
        String str;
        BTO bto = this.A01;
        if (bto != null && (str = bto.A01) != null) {
            return str;
        }
        String str2 = this.A00.A01;
        C24750yX.A0C(str2);
        return str2;
    }

    @Override // p000X.OYk
    public String B7H() {
        String str;
        C48127MuF c48127MuFA00 = this.A00.A00();
        return (c48127MuFA00 == null || (str = c48127MuFA00.A01) == null) ? "" : str;
    }

    @Override // p000X.OYk
    public long B7I() {
        C48127MuF c48127MuFA00 = this.A00.A00();
        if (c48127MuFA00 != null) {
            return c48127MuFA00.A00;
        }
        return 0L;
    }

    @Override // p000X.OYk
    public String B7J() {
        String str;
        C48127MuF c48127MuFA00 = this.A00.A00();
        return (c48127MuFA00 == null || (str = c48127MuFA00.A02) == null) ? "" : str;
    }

    @Override // p000X.OYk
    public C23941BRs B8B() {
        return new C23941BRs((int) (B7I() / 10000), B7J(), 4);
    }

    @Override // p000X.OYk
    public String BEN() {
        String str = this.A00.A01;
        C24750yX.A0C(str);
        return str;
    }

    @Override // p000X.OYk
    public List BGh() {
        return null;
    }
}
