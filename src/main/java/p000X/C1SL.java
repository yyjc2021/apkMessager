package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.1SL */
/* loaded from: classes2.dex */
public final class C1SL {
    public C1SP A03;
    public C30651Ow A04;
    public String A05;
    public final C1SN A0B = C1SM.A00();
    public final C06W A0D = C06V.A00();
    public final C273418w A07 = C273518x.A00(67666);
    public final C273418w A08 = C273518x.A00(65824);
    public final C273418w A09 = C273518x.A00(16494);
    public int A00 = 1;
    public int A02 = 1;
    public int A01 = 1;
    public final InterfaceC90274Jd A0A = new C62272rx(this, 3);
    public final InterfaceC09490Kz A0C = new C62352s5(this, 2);
    public final C46Z A06 = new C62432sD(this, 1);

    public static void A00(C1SL c1sl, String str, int i) {
        String strA0V = AbstractC10760Rg.A0V(str, i);
        C30651Ow c30651Ow = c1sl.A04;
        if (c30651Ow != null) {
            ((QuickPerformanceLogger) c1sl.A09.A00.get()).markerPoint(c30651Ow.A01, c30651Ow.A00, strA0V);
        }
    }

    public final void A01() {
        C30651Ow c30651Ow = this.A04;
        if (c30651Ow != null) {
            MarkerEditor markerEditorWithMarker = ((QuickPerformanceLogger) this.A09.A00.get()).withMarker(c30651Ow.A01, c30651Ow.A00);
            markerEditorWithMarker.annotate("mqtt_connection_count", this.A02);
            markerEditorWithMarker.annotate("chatd_connection_count", this.A00);
            markerEditorWithMarker.annotate("dgw_connection_count", this.A01);
            markerEditorWithMarker.markerEditingCompleted();
        }
        A02("end");
        C1SN c1sn = this.A0B;
        InterfaceC90274Jd interfaceC90274Jd = this.A0A;
        C24750yX.A0G(interfaceC90274Jd, 0);
        List list = c1sn.A01;
        synchronized (list) {
            list.remove(interfaceC90274Jd);
        }
        C06W c06w = this.A0D;
        InterfaceC09490Kz interfaceC09490Kz = this.A0C;
        C24750yX.A0G(interfaceC09490Kz, 0);
        List list2 = c06w.A01;
        synchronized (list2) {
            list2.remove(interfaceC09490Kz);
        }
        C1SP c1sp = this.A03;
        if (c1sp != null) {
            LinkedList linkedList = c1sp.A02.A04;
            synchronized (linkedList) {
                linkedList.remove(c1sp);
            }
        }
        this.A03 = null;
        this.A04 = null;
        this.A05 = null;
    }

    public final void A02(String str) {
        boolean z;
        C30651Ow c30651Ow = this.A04;
        if (c30651Ow != null) {
            C0M4 c0m4 = this.A09.A00;
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
            int i = c30651Ow.A01;
            int i2 = c30651Ow.A00;
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(i, i2);
            markerEditorWithMarker.annotate(AbstractC10760Rg.A0Z(str, "_network_state"), ((FbNetworkManager) this.A08.A00.get()).A0R());
            String strA0Z = AbstractC10760Rg.A0Z(str, "_mqtt_state");
            C06W c06w = this.A0D;
            synchronized (c06w.A01) {
                z = c06w.A00;
            }
            markerEditorWithMarker.annotate(strA0Z, z);
            markerEditorWithMarker.annotate(AbstractC10760Rg.A0Z(str, "_chatd_state"), this.A0B.A02());
            markerEditorWithMarker.markerEditingCompleted();
            String str2 = this.A05;
            if (str2 != null) {
                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(i, i2, AbstractC10760Rg.A0Z(str, "_dgw_state"), ((C1SO) this.A07.A00.get()).A00(str2) == 1);
            }
        }
    }

    public final void A03(String str, int i, int i2) {
        this.A04 = new C30651Ow(i, i2, 0L);
        this.A05 = str;
        this.A0B.A00(this.A0A);
        this.A0D.A00(this.A0C);
        this.A03 = ((C1SO) this.A07.A00.get()).A01(this.A06, C1E5.A01);
        A02("start");
    }
}
