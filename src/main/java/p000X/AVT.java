package p000X;

import java.util.Map;

/* loaded from: classes5.dex */
public final class AVT implements Runnable {
    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentResume$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC21943Ad2 A01;
    public final /* synthetic */ C6Xc A02;
    public final /* synthetic */ InterfaceC55946Rsz A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ C0CN A05;
    public final /* synthetic */ C0CN A06;

    public AVT(InterfaceC21943Ad2 interfaceC21943Ad2, C6Xc c6Xc, InterfaceC55946Rsz interfaceC55946Rsz, String str, C0CN c0cn, C0CN c0cn2, long j) {
        this.A02 = c6Xc;
        this.A01 = interfaceC21943Ad2;
        this.A04 = str;
        this.A00 = j;
        this.A06 = c0cn;
        this.A05 = c0cn2;
        this.A03 = interfaceC55946Rsz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6Xc c6Xc = this.A02;
        String strBLr = this.A01.BLr();
        String str = this.A04;
        long j = this.A00;
        Integer numValueOf = Integer.valueOf(this.A06.element);
        Integer numValueOf2 = Integer.valueOf(this.A05.element);
        InterfaceC55946Rsz interfaceC55946Rsz = this.A03;
        C24750yX.A0G(strBLr, 1);
        C135566Xe c135566Xe = c6Xc.A03;
        synchronized (c135566Xe) {
            Map map = c135566Xe.A09;
            C184638mJ c184638mJ = (C184638mJ) map.get(strBLr);
            if (c184638mJ == null) {
                c184638mJ = new C184638mJ(strBLr, str);
                map.put(strBLr, c184638mJ);
            }
            if (interfaceC55946Rsz != null) {
                c184638mJ.A00 = interfaceC55946Rsz;
            }
            C135566Xe.A06(c184638mJ, null, null, numValueOf2, null, null, null, null, null, numValueOf, null, j);
        }
    }
}
