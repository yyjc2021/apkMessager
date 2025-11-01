package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KYE implements Runnable {
    public static final String __redex_internal_original_name = "UIControlServiceCommonDelegate$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ R3V A01;
    public final /* synthetic */ InterfaceC44215Ksx A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public KYE(R3V r3v, InterfaceC44215Ksx interfaceC44215Ksx, String str, int i, boolean z) {
        this.A01 = r3v;
        this.A03 = str;
        this.A04 = z;
        this.A00 = i;
        this.A02 = interfaceC44215Ksx;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC44216Ksy interfaceC44216Ksy = this.A01.A04;
        String str = this.A03;
        boolean z = this.A04;
        int i = this.A00;
        if (i >= 0 && i < C0RG.A00(3).length) {
            C0RG.A00(3);
        }
        C40149J2n c40149J2n = new C40149J2n();
        c40149J2n.A00 = str;
        c40149J2n.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC44216Ksy.C37(c40149J2n, this.A02);
    }
}
