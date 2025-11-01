package p000X;

import com.facebook.systrace.Systrace;
import java.io.IOException;

/* renamed from: X.O0l */
/* loaded from: classes9.dex */
public final class C49833O0l implements InterfaceC75983eJ {
    public final /* synthetic */ int A00;
    public final /* synthetic */ OW8 A01;
    public final /* synthetic */ C48360Mzy A02;

    public C49833O0l(OW8 ow8, C48360Mzy c48360Mzy, int i) {
        this.A02 = c48360Mzy;
        this.A00 = i;
        this.A01 = ow8;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC75983eJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bwb(C60942pY c60942pY) throws IOException {
        C09E c09eA01;
        Throwable e;
        OW8 ow8;
        Systrace.A05(16L, "slam_tracer_foreground", this.A00);
        if (!c60942pY.A09() || c60942pY.A04() == null || !AbstractC44810L6p.A0U(c60942pY).A04) {
            c09eA01 = C09D.A01("SlamVoltronManager", "failed to download module slam");
            if (c60942pY.A03() != null) {
                e = c60942pY.A03();
            }
            C18N.A0I(this.A02.A01).DBN(new C09D(c09eA01));
            ow8 = this.A01;
            if (ow8 == null) {
                ow8.C4G();
                return;
            }
            return;
        }
        try {
            C20050pB.loadLibrary("slam-native");
            C48360Mzy.A03 = true;
            OW8 ow82 = this.A01;
            if (ow82 != null) {
                ow82.BwZ();
                return;
            }
            return;
        } catch (Exception | UnsatisfiedLinkError e2) {
            e = e2;
            c09eA01 = C09D.A01("SlamVoltronManager", "failed to load module slam");
        }
        c09eA01.A04 = e;
        C18N.A0I(this.A02.A01).DBN(new C09D(c09eA01));
        ow8 = this.A01;
        if (ow8 == null) {
        }
    }
}
