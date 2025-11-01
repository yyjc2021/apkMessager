package p000X;

import android.os.Process;
import com.facebook.systrace.Systrace;
import com.facebook.systrace.TraceDirect;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1HU */
/* loaded from: classes2.dex */
public final class C1HU extends C4I6 {
    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        AnonymousClass055 anonymousClass055 = Systrace.A0F(4L) ? AnonymousClass055.A01 : AnonymousClass055.A03;
        C24750yX.A0E(anonymousClass055);
        return anonymousClass055;
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "systrace";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerAnnotate(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        if (Systrace.A0F(4L)) {
            long jAvW = interfaceC09780Mr.AvW();
            int markerId = interfaceC09780Mr.getMarkerId();
            int iBLs = interfaceC09780Mr.BLs();
            String strAvM = interfaceC09780Mr.AvM();
            C24750yX.A0C(strAvM);
            String strAvN = interfaceC09780Mr.AvN();
            long nanos = TimeUnit.MILLISECONDS.toNanos(jAvW);
            Systrace.A0E(String.valueOf(markerId), AbstractC10760Rg.A0x("<ANNOTATION>=", strAvM, "->", strAvN), markerId ^ (iBLs * 179426549), 274877906944L, nanos);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) throws IOException {
        C24750yX.A0G(interfaceC09780Mr, 0);
        if (Systrace.A0F(4L)) {
            int markerId = interfaceC09780Mr.getMarkerId();
            int iBLs = interfaceC09780Mr.BLs();
            String strValueOf = String.valueOf(markerId);
            int i = markerId ^ (iBLs * 179426549);
            if (Systrace.A0F(4L)) {
                if (TraceDirect.checkNative()) {
                    TraceDirect.nativeAsyncTraceCancel(strValueOf, i);
                    return;
                }
                FileOutputStream fileOutputStream = AbstractC20550q5.A00;
                C20680qL c20680qL = new C20680qL('F');
                c20680qL.A01(Process.myPid());
                c20680qL.A03(strValueOf);
                c20680qL.A02("<X>");
                c20680qL.A01(i);
                AbstractC20550q5.A00(c20680qL.toString());
            }
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerPoint(InterfaceC09780Mr interfaceC09780Mr, String str, C06S c06s, long j, long j2, boolean z, int i) {
        C24750yX.A0I(interfaceC09780Mr, str);
        if (Systrace.A0F(4L)) {
            int markerId = interfaceC09780Mr.getMarkerId();
            int iBLs = interfaceC09780Mr.BLs();
            String strValueOf = String.valueOf(markerId);
            int i2 = markerId ^ (iBLs * 179426549);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Systrace.A0E(strValueOf, str, i2, 4L, timeUnit.toNanos(j));
            if (c06s != null) {
                Systrace.A0E(strValueOf, AbstractC10760Rg.A0Z("<PDATA>=", C24750yX.A03(c06s)), i2, 274877906944L, timeUnit.toNanos(j));
            }
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        onMarkerStart(interfaceC09780Mr);
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        String strA0j;
        C24750yX.A0G(interfaceC09780Mr, 0);
        if (Systrace.A0F(4L)) {
            int markerId = interfaceC09780Mr.getMarkerId();
            int iBLs = interfaceC09780Mr.BLs();
            long jB10 = interfaceC09780Mr.B10();
            String strValueOf = String.valueOf(markerId);
            int i = markerId ^ (iBLs * 179426549);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Systrace.A09(strValueOf, i, timeUnit.toNanos(jB10));
            List listBHq = interfaceC09780Mr.BHq();
            C24750yX.A0C(listBHq);
            if (listBHq.isEmpty() || (strA0j = C18O.A0j(", ", listBHq, null)) == null) {
                return;
            }
            Systrace.A0E(strValueOf, AbstractC10760Rg.A0Z("<TAG>=", strA0j), i, 274877906944L, timeUnit.toNanos(jB10));
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        if (Systrace.A0F(4L)) {
            short sAvJ = interfaceC09780Mr.AvJ();
            long jAvW = interfaceC09780Mr.AvW();
            int markerId = interfaceC09780Mr.getMarkerId();
            int iBLs = interfaceC09780Mr.BLs();
            String strValueOf = String.valueOf(markerId);
            int i = markerId ^ (iBLs * 179426549);
            Systrace.A0A(strValueOf, i, TimeUnit.MILLISECONDS.toNanos(jAvW));
            Systrace.A0C(strValueOf, i, AbstractC10760Rg.A0A('-', markerId, sAvJ));
        }
    }
}
