package p000X;

import com.facebook.privacy.zone.policy.ZonePolicy;

/* loaded from: classes9.dex */
public final class NyB implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f2953$t;
    public final Object A00;

    public NyB(C48341Mzc c48341Mzc, int i) {
        this.f2953$t = i;
        this.A00 = c48341Mzc;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        if (this.f2953$t != 0) {
            return AbstractC130916Dv.A00(new NyB((C48341Mzc) this.A00, 0), ZonePolicy.A04);
        }
        ((C48341Mzc) this.A00).A00();
        return C0Es.A00;
    }
}
