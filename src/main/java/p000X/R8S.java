package p000X;

import android.media.CamcorderProfile;
import java.io.File;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R8S implements InterfaceC55867RrL {
    public InterfaceC22331Ajs A00;
    public InterfaceC55935Rsm A01;
    public C52751Psm A02;
    public C53759QaS A03;
    public File A04;
    public CountDownLatch A05;
    public final InterfaceC22228Ai6 A06 = new R73(this);
    public volatile C9TU A07;
    public final /* synthetic */ P2V A08;

    public R8S(P2V p2v) {
        this.A08 = p2v;
    }

    @Override // p000X.InterfaceC55867RrL
    public /* synthetic */ C53759QaS DCu(CamcorderProfile camcorderProfile, FileDescriptor fileDescriptor, int i, int i2, boolean z, boolean z2, boolean z3) {
        throw AnonymousClass001.A0q("Recording to a FileDescriptor not supported");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0076  */
    @Override // p000X.InterfaceC55867RrL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53759QaS DCv(CamcorderProfile camcorderProfile, String str, long[] jArr, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        int i3;
        int i4;
        boolean z5;
        int i5;
        int i6;
        this.A04 = AnonymousClass001.A0G(str);
        P2V p2v = this.A08;
        int i7 = p2v.A03;
        int i8 = p2v.A01;
        int i9 = p2v.A00;
        int i10 = p2v.A02;
        InterfaceC22331Ajs interfaceC22331Ajs = this.A00;
        R76 r76 = new R76();
        r76.A03 = "";
        C53508QKt c53508QKt = new C53508QKt();
        r76.A01 = c53508QKt;
        R76.A01(interfaceC22331Ajs, r76, camcorderProfile.videoFrameRate);
        if (i2 == 90 || i2 == 270) {
            i3 = camcorderProfile.videoFrameHeight;
            i4 = camcorderProfile.videoFrameWidth;
        } else {
            i3 = camcorderProfile.videoFrameWidth;
            i4 = camcorderProfile.videoFrameHeight;
        }
        if (i7 != 0) {
            int i11 = i8;
            if ((i10 + i9) % 180 == 0) {
                i11 = i7;
                i7 = i8;
            }
            float f = i3;
            float f2 = i4;
            float f3 = i11 / i7;
            if (f / f2 > f3) {
                i3 = (int) (f2 * f3);
            } else {
                i4 = (int) (f / f3);
            }
        }
        c53508QKt.A05 = i3 - (i3 % 16);
        c53508QKt.A04 = i4 - (i4 % 16);
        C53771Qak c53771Qak = new C53771Qak(c53508QKt);
        r76.A02 = c53771Qak;
        r76.A03 = R76.A00(interfaceC22331Ajs, c53771Qak);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (i2 != 90) {
            z5 = i2 != 270;
        }
        C53771Qak c53771Qak2 = r76.A02;
        if (z5) {
            i5 = c53771Qak2.A05;
            i6 = c53771Qak2.A04;
        } else {
            i5 = c53771Qak2.A04;
            i6 = c53771Qak2.A05;
        }
        QZ4 qz4 = new QZ4(null, str, i5, i6, i2, i);
        qz4.A01(C53759QaS.A0N, Integer.valueOf(z2 ? camcorderProfile.audioCodec : -1));
        qz4.A01(C53759QaS.A0a, Integer.valueOf(camcorderProfile.videoCodec));
        this.A03 = new C53759QaS(qz4);
        InterfaceC55935Rsm interfaceC55935Rsm = this.A01;
        if (interfaceC55935Rsm != null && interfaceC55935Rsm.B93() == C0RG.A0u) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(2);
            arrayListA0u.add(new C21272AFb(this.A00, null, null, null, null));
            arrayListA0u.add(r76);
            InterfaceC55935Rsm interfaceC55935Rsm2 = this.A01;
            C203519kw c203519kw = new C203519kw();
            File file = this.A04;
            Integer num = C0RG.A0C;
            C52667PrK c52667PrK = new C52667PrK();
            c52667PrK.A02 = file;
            c52667PrK.A05 = false;
            c52667PrK.A00 = Long.MAX_VALUE;
            c52667PrK.A01 = null;
            c52667PrK.A03 = num;
            c52667PrK.A04 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC55935Rsm2.DCc(c203519kw, c52667PrK, this.A06, arrayListA0u);
        }
        return this.A03;
    }

    @Override // p000X.InterfaceC55867RrL
    public void DDR(String str) {
        Integer numB93;
        InterfaceC55935Rsm interfaceC55935Rsm = this.A01;
        if (interfaceC55935Rsm == null || (numB93 = interfaceC55935Rsm.B93()) == C0RG.A0j || numB93 == C0RG.A0u) {
            return;
        }
        if (this.A05 != null) {
            C18960nH.A0E("SurfaceRecorder", "Unfinished previous recording state");
            throw AnonymousClass001.A0P("LiteVideoRecorder: Unfinished previous recording state");
        }
        this.A07 = null;
        this.A05 = AbstractC50863Ofy.A17();
        this.A01.DDN(false);
        try {
            try {
                this.A05.await();
                if (this.A07 != null) {
                    throw this.A07;
                }
            } catch (InterruptedException e) {
                C18960nH.A0H("SurfaceRecorder", "Thread interrupted while recording", e);
            }
        } finally {
            this.A05 = null;
        }
    }
}
