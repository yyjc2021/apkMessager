package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.8Rf */
/* loaded from: classes5.dex */
public final class C177148Rf {
    public final C0M4 A00;
    public final InterfaceC90164Io A01;

    public C177148Rf() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A00 = new C271818c(65663);
        this.A01 = (InterfaceC90164Io) c273418wA00.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C174358Cc A00() {
        int iAxI;
        C28051Cd c28051Cd = AbstractC114915ar.A0X;
        boolean z = false;
        C0M4 c0m4 = this.A00;
        String strBGI = ((FbSharedPreferences) c0m4.get()).BGI(c28051Cd, null);
        int iAxI2 = AbstractC29281Ij.A0A(strBGI) ? 0 : Integer.parseInt(strBGI);
        String strBGI2 = ((FbSharedPreferences) c0m4.get()).BGI(AbstractC114915ar.A0V, null);
        int iAxI3 = AbstractC29281Ij.A0A(strBGI2) ? 0 : Integer.parseInt(strBGI2);
        if (iAxI2 <= 0 || iAxI3 <= 0) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A01;
            if (((int) mobileConfigUnsafeContext.AxI(36593744132245239L)) > 0) {
                iAxI2 = (int) mobileConfigUnsafeContext.AxI(36593744132441850L);
                iAxI3 = (int) mobileConfigUnsafeContext.AxI(36593744132376313L);
                iAxI = (int) mobileConfigUnsafeContext.AxI(36593744132310776L);
            } else {
                iAxI = -1;
            }
        }
        if (iAxI2 <= 0 || iAxI3 <= 0) {
            iAxI2 = HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT;
            iAxI3 = HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) this.A01;
        if (mobileConfigUnsafeContext2.AxI(36593744132245239L) == 1 && mobileConfigUnsafeContext2.AxI(36593744132507387L) == 1) {
            z = true;
        }
        C174358Cc c174358Cc = new C174358Cc();
        c174358Cc.A02 = iAxI2;
        c174358Cc.A01 = iAxI3;
        c174358Cc.A00 = iAxI;
        c174358Cc.A03 = z;
        return c174358Cc;
    }
}
