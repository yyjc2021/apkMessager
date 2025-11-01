package p000X;

import android.opengl.GLES20;
import android.os.SystemClock;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6E implements InterfaceC55910RsC, InterfaceC55911RsD, InterfaceC55684Rml {
    public int A00;
    public int A01;
    public InterfaceC55992Rtt A02;
    public C54443R6b A03 = new C54443R6b();
    public AbstractC54072Qnj A04 = new C51793P2y();
    public boolean A05 = false;
    public volatile InterfaceC55685Rmm A06;

    public R6E() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(R6E r6e) {
        C54443R6b c54443R6b;
        QPw qPw;
        if (r6e.A02 == null || (qPw = (c54443R6b = r6e.A03).A04) == null) {
            return;
        }
        qPw.A01();
        c54443R6b.A04 = null;
    }

    public static void A01(R6E r6e) {
        if (r6e.A02 != null) {
            C54443R6b c54443R6b = r6e.A03;
            if (c54443R6b.A04 == null) {
                C53901QiH c53901QiH = new C53901QiH();
                c53901QiH.A03 = 3553;
                c53901QiH.A04 = 8;
                c53901QiH.A02 = 8;
                C53901QiH.A01(c53901QiH);
                QPw qPw = new QPw(c53901QiH);
                if (r6e.A05) {
                    int i = qPw.A00;
                    int[] iArr = new int[1];
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    GLES20.glBindFramebuffer(36160, iArr[0]);
                    GLES20.glBindTexture(3553, i);
                    GLES20.glTexImage2D(3553, 0, 6408, 8, 8, 0, 6408, 5121, null);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16640);
                    AbstractC50863Ofy.A1Q("after clear color");
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glBindFramebuffer(36160, 0);
                    GLES20.glDeleteFramebuffers(1, iArr, 0);
                }
                c54443R6b.A04 = qPw;
            }
            InterfaceC55685Rmm interfaceC55685Rmm = r6e.A06;
            if (interfaceC55685Rmm != null) {
                interfaceC55685Rmm.onFrameAvailable();
            }
        }
    }

    public C53554QNu A02(int i, int i2, int i3) {
        AbstractC54072Qnj abstractC54072Qnj = this.A04;
        abstractC54072Qnj.A0A(this.A01, this.A00, i, i2, 0, false, false);
        this.A03.A01 = i3;
        return abstractC54072Qnj.A09();
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        this.A02 = interfaceC55992Rtt;
        A01(this);
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        A00(this);
        this.A02 = null;
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ InterfaceC55999Ru2 Apr(Long l) {
        C54443R6b c54443R6b = this.A03;
        c54443R6b.A05 = this.A04.A09();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        Boolean boolA0K = AnonymousClass001.A0K();
        EnumC52162Pdq enumC52162Pdq = EnumC52162Pdq.REALTIME;
        c54443R6b.A03 = jElapsedRealtimeNanos;
        c54443R6b.A09 = boolA0K;
        c54443R6b.A08 = enumC52162Pdq;
        return c54443R6b;
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ int AtD() {
        return 0;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ void Czg(C52376PmE c52376PmE) {
    }

    @Override // p000X.InterfaceC55911RsD
    public void D1y(InterfaceC55685Rmm interfaceC55685Rmm) {
        this.A06 = interfaceC55685Rmm;
    }

    @Override // p000X.InterfaceC55684Rml
    public C53554QNu DIF(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        return A02(i, i2, i6);
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }
}
