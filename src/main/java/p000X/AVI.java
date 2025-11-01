package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AVI implements Runnable {
    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentPause$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC21943Ad2 A01;
    public final /* synthetic */ C6Xc A02;
    public final /* synthetic */ InterfaceC22081AfH A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    @NeverInline
    public AVI(InterfaceC21943Ad2 interfaceC21943Ad2, C6Xc c6Xc, InterfaceC22081AfH interfaceC22081AfH, String str, String str2, long j) {
        this.A03 = interfaceC22081AfH;
        this.A05 = str;
        this.A02 = c6Xc;
        this.A01 = interfaceC21943Ad2;
        this.A04 = str2;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC55946Rsz interfaceC55946RszCjg;
        InterfaceC22081AfH interfaceC22081AfH = this.A03;
        if (interfaceC22081AfH != null) {
            interfaceC55946RszCjg = interfaceC22081AfH.Cjg();
            interfaceC55946RszCjg.D0G(this.A05);
        } else {
            interfaceC55946RszCjg = null;
        }
        C6Xc c6Xc = this.A02;
        String strBLr = this.A01.BLr();
        String str = this.A04;
        long j = this.A00;
        C24750yX.A0G(strBLr, 1);
        C135566Xe c135566Xe = c6Xc.A03;
        synchronized (c135566Xe) {
            Map map = c135566Xe.A09;
            C184638mJ c184638mJ = (C184638mJ) map.get(strBLr);
            if (c184638mJ == null) {
                if (!c135566Xe.A01.A01) {
                    c184638mJ = new C184638mJ(strBLr, str);
                    map.put(strBLr, c184638mJ);
                }
            }
            if (interfaceC55946RszCjg != null) {
                c184638mJ.A00 = interfaceC55946RszCjg;
            }
            C135566Xe.A06(c184638mJ, null, null, 0, null, null, null, null, null, 0, null, j);
            Op1 op1A00 = C135566Xe.A00(c135566Xe, c184638mJ);
            String str2 = op1A00.A05;
            Object obj = true;
            obj.equals(obj);
            C6Xc.A00(op1A00, c6Xc, str2, true);
            map.remove(strBLr);
        }
    }
}
