package p000X;

import android.content.Context;

/* renamed from: X.0Mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C09740Mk implements InterfaceC13230bV {
    public Context A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0I;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        if (this.A05) {
            this.A01 = AbstractC12590aM.A02("ro.lmk.critical_upgrade");
            this.A03 = AbstractC12590aM.A02("ro.lmk.upgrade_pressure");
            this.A04 = AbstractC12590aM.A02("ro.lmk.use_minfree_levels");
            this.A02 = AbstractC12590aM.A02("ro.config.low_ram");
            this.A05 = false;
        }
        String str = this.A01;
        if (str != null && !str.isEmpty()) {
            c19700oY.A0A(AbstractC19630oQ.A7E, str);
        }
        String str2 = this.A03;
        if (str2 != null && !str2.isEmpty()) {
            c19700oY.A0A(AbstractC19630oQ.A7G, str2);
        }
        String str3 = this.A04;
        if (str3 != null && !str3.isEmpty()) {
            c19700oY.A0A(AbstractC19630oQ.A7H, str3);
        }
        String str4 = this.A02;
        if (str4 == null || str4.isEmpty()) {
            return;
        }
        c19700oY.A0A(AbstractC19630oQ.A7F, str4);
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
