package p000X;

import android.hardware.Camera;
import android.media.CamcorderProfile;
import com.google.common.collect.ImmutableList;
import java.io.FileDescriptor;
import java.util.HashSet;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.RXy */
/* loaded from: classes10.dex */
public final class CallableC55036RXy implements Callable {

    /* renamed from: $t */
    public final int f3220$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public CallableC55036RXy(Object obj, Object obj2, String str, int i, long j) {
        this.f3220$t = i;
        this.A00 = j;
        this.A02 = obj2;
        this.A03 = str;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00d7  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        Integer num;
        int i;
        int iA05;
        if (this.f3220$t == 0) {
            return ((C463822g) C273418w.A0D((C273418w) this.A01)).A03((ImmutableList) this.A02, Long.valueOf(this.A00), this.A03);
        }
        R8H r8h = (R8H) this.A01;
        String str = this.A03;
        FileDescriptor fileDescriptor = (FileDescriptor) this.A02;
        long j = this.A00;
        C0T6.A01("Camera1Device.startVideoRecording.startVideoTask.call", 536833867);
        HashSet hashSet = TKY.A00;
        if (!AbstractC58553TNs.A02(hashSet)) {
            r8h.A09.A02();
        }
        AbstractC53883Qhv abstractC53883QhvA02 = r8h.A0E.A02(r8h.A00);
        r8h.A0S = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0W, abstractC53883QhvA02);
        C53393QFe c53393QFe = AbstractC53883Qhv.A0B;
        r8h.A02 = AbstractC50865Og0.A0D(c53393QFe, abstractC53883QhvA02);
        AbstractC53883Qhv abstractC53883QhvA022 = r8h.A0E.A02(r8h.A00);
        boolean zA02 = AbstractC58553TNs.A02(hashSet);
        InterfaceC56101Rvr interfaceC56101Rvr = r8h.A0I;
        C06D.A02(interfaceC56101Rvr);
        int iA01 = AnonymousClass001.A01(interfaceC56101Rvr.AWK(InterfaceC56101Rvr.A01));
        if (iA01 == -1 || !CamcorderProfile.hasProfile(r8h.A00, iA01)) {
            iA01 = 1;
        }
        CamcorderProfile camcorderProfile = CamcorderProfile.get(C53984QkP.A00(r8h.A08, r8h.A00), iA01);
        C53992Qki c53992QkiA0a = (C53992Qki) abstractC53883QhvA022.A05(AbstractC53883Qhv.A0z);
        if (c53992QkiA0a == null) {
            c53992QkiA0a = AbstractC50864Ofz.A0a(abstractC53883QhvA022);
        }
        InterfaceC56101Rvr interfaceC56101Rvr2 = r8h.A0I;
        C06D.A02(c53992QkiA0a);
        int i2 = c53992QkiA0a.A01;
        if (interfaceC56101Rvr2 instanceof P3O) {
            num = ((P3O) interfaceC56101Rvr2).A01;
            if (num != null) {
                camcorderProfile.videoBitRate = num.intValue();
            }
        } else {
            num = null;
        }
        if (!zA02 || iA01 == 1) {
            camcorderProfile.videoCodec = 2;
            camcorderProfile.videoFrameWidth = c53992QkiA0a.A02;
            camcorderProfile.videoFrameHeight = i2;
            camcorderProfile.videoFrameRate = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0x, abstractC53883QhvA022);
            if (num == null) {
                Object objAWK = r8h.A0I.AWK(InterfaceC56101Rvr.A0c);
                if (objAWK.equals(PfD.HIGH)) {
                    i = 5000000;
                } else if (objAWK.equals(PfD.MEDIUM)) {
                    i = 3000000;
                } else if (objAWK.equals(PfD.LOW)) {
                    i = 1000000;
                }
                camcorderProfile.videoBitRate = i;
            }
        }
        if (r8h.A0T) {
            iA05 = r8h.A08.A05(r8h.A00, r8h.A0Z);
            if (Integer.valueOf(iA05) == null) {
                iA05 = r8h.A08.A05(r8h.A00, r8h.A0Z);
            }
        }
        int i3 = r8h.A00;
        boolean zA1a = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0N, abstractC53883QhvA02);
        InterfaceC56020RuQ interfaceC56020RuQ = r8h.A0c;
        C06D.A02(interfaceC56020RuQ);
        InterfaceC55867RrL interfaceC55867RrLBNT = interfaceC56020RuQ.BNT();
        r8h.A0N = interfaceC55867RrLBNT;
        InterfaceC55867RrL interfaceC55867RrL = interfaceC55867RrLBNT;
        if (interfaceC55867RrLBNT == null) {
            if (AbstractC58553TNs.A02(hashSet)) {
                r8h.A09.A02();
            }
            C51803P3i c51803P3iA00 = r8h.A0E.A00(i3);
            boolean z = !AbstractC50865Og0.A1a(AbstractC53883Qhv.A0T, abstractC53883QhvA02);
            if (AbstractC50864Ofz.A1a(QYE.A0c, c51803P3iA00.A00)) {
                AbstractC53851QhI.A03(c53393QFe, c51803P3iA00, Integer.valueOf(z ? 3 : 0));
            }
            AbstractC53851QhI.A03(AbstractC53883Qhv.A0y, c51803P3iA00, Integer.valueOf(iA05));
            c51803P3iA00.A02();
            OYO c54467R7a = r8h.A07;
            if (c54467R7a == null) {
                c54467R7a = new C54467R7a(r8h);
                r8h.A07 = c54467R7a;
            }
            R8Q r8q = new R8Q();
            r8q.A00 = new N2I(c54467R7a);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r8h.A0N = r8q;
            interfaceC55867RrL = r8q;
        }
        try {
            if (str != null) {
                r8h.A0M = interfaceC55867RrL.DCv(camcorderProfile, str, new long[]{0}, i3, iA05, r8h.A0T, zA1a, false, false);
            } else {
                C06D.A02(fileDescriptor);
                r8h.A0M = interfaceC55867RrL.DCu(camcorderProfile, fileDescriptor, i3, iA05, r8h.A0T, zA1a, false);
            }
            Camera camera = r8h.A0a;
            C06D.A02(camera);
            camera.lock();
            C53759QaS c53759QaS = r8h.A0M;
            C06D.A02(c53759QaS);
            c53759QaS.A02(C53759QaS.A0W, Long.valueOf(j));
            C0T6.A00(-841608858);
            return r8h.A0M;
        } catch (Throwable th) {
            Camera camera2 = r8h.A0a;
            C06D.A02(camera2);
            camera2.lock();
            throw th;
        }
    }
}
