package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.concurrent.TimeUnit;

/* renamed from: X.LCh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44917LCh implements InterfaceC22176Ah4 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ LCi A01;
    public final /* synthetic */ EnumC125695vq A02;
    public final /* synthetic */ Long A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ byte[] A06;

    public C44917LCh(LCi lCi, EnumC125695vq enumC125695vq, Long l, byte[] bArr, long j, boolean z, boolean z2) {
        this.A01 = lCi;
        this.A03 = l;
        this.A04 = z;
        this.A05 = z2;
        this.A06 = bArr;
        this.A02 = enumC125695vq;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C30(FbUserSession fbUserSession, boolean z) {
        LCi lCi = this.A01;
        C48058Mss c48058Mss = (C48058Mss) C273418w.A0D(lCi.A0C);
        C49W c49w = (C49W) C1C7.A05(fbUserSession, 65713);
        if (!c49w.BV1()) {
            synchronized (c48058Mss) {
                if (!c49w.BV1()) {
                    ((C97354h6) C273418w.A0D(c48058Mss.A01)).A00(true);
                    C0M4 c0m4 = c48058Mss.A00.A00;
                    ((C8CD) c0m4.get()).A05("TransitionalWakeLockHandler");
                    C8CD c8cd = (C8CD) c0m4.get();
                    synchronized (c8cd) {
                        c8cd.A03 = true;
                    }
                    AbstractC93754aD.A0z(c48058Mss.A02).schedule(new RunnableC44922LCp(c49w, c48058Mss), 4000L, TimeUnit.MILLISECONDS);
                }
            }
        }
        InterfaceC22341Ak2 interfaceC22341Ak2 = lCi.A0E;
        byte[] bArr = this.A06;
        EnumC125695vq enumC125695vq = this.A02;
        Long l = this.A03;
        interfaceC22341Ak2.CGM(enumC125695vq, l, bArr, this.A00, this.A04, C18P.A1Z(lCi.A0H));
        AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(lCi.A0A);
        AbstractC22375Akb.A01(abstractC22375Akb, new C22392Aks(abstractC22375Akb, 45));
        if (l != null) {
            C186958qt c186958qt = (C186958qt) C273418w.A0D(lCi.A01);
            C186958qt.A08(c186958qt, new C190528y9(c186958qt, 18), l.longValue());
        }
        String str = lCi.A0G;
        if (str != null) {
            C191158zE c191158zE = (C191158zE) C273418w.A0D(lCi.A02);
            Long lValueOf = Long.valueOf(C273418w.A01(lCi.A05));
            if (C191158zE.A02(c191158zE)) {
                ConnectFunnel.CProxy.markPoint(str, 11, lValueOf);
            }
        }
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C31(Throwable th) {
        Long l;
        if (this.A05 && (l = this.A03) != null) {
            LCi lCi = this.A01;
            LCi.A01(lCi, C0RG.A03, l);
            C186958qt c186958qt = (C186958qt) C273418w.A0D(lCi.A01);
            C186958qt.A08(c186958qt, new C22538AnI(11, th, c186958qt), l.longValue());
        }
        C78343kV.A03.A01("RtcSignalingLauncherImpl", "Dropping incoming message: engine not loaded", th, new Object[0]);
        LCi lCi2 = this.A01;
        String str = lCi2.A0G;
        if (str != null) {
            C191158zE c191158zE = (C191158zE) C273418w.A0D(lCi2.A02);
            Long lValueOf = Long.valueOf(C273418w.A01(lCi2.A05));
            if (C191158zE.A02(c191158zE)) {
                ConnectFunnel.CProxy.markPoint(str, 12, lValueOf);
            }
        }
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C32(Integer num) {
        String str;
        LCi lCi = this.A01;
        Long l = this.A03;
        String str2 = num == C0RG.A0C ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT;
        switch (num.intValue()) {
            case 1:
                str = "INITIALIZING";
                break;
            case 2:
                str = "INITIALIZED";
                break;
            default:
                str = "NOTINITIALIZED";
                break;
        }
        LCi.A02(lCi, null, str);
        if (l != null) {
            C5v7 c5v7 = (C5v7) C273418w.A0D(lCi.A07);
            long jLongValue = l.longValue();
            c5v7.A05(jLongValue, "isEngineInited", str2);
            C186958qt c186958qt = (C186958qt) C273418w.A0D(lCi.A01);
            C186958qt.A08(c186958qt, new C22481AmL(str, c186958qt, 29), jLongValue);
        }
        AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(lCi.A0A);
        AbstractC22375Akb.A01(abstractC22375Akb, new C22410AlA(str2, abstractC22375Akb, 17));
    }
}
