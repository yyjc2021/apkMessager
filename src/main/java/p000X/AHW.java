package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.webrtc.config.WebrtcConfigInterface;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: classes5.dex */
public final class AHW implements InterfaceC22341Ak2 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ListenableFuture A07;
    public volatile C8RR A08;
    public volatile Integer A09;

    private final synchronized C8RR A00() {
        return this.A08;
    }

    @Override // p000X.InterfaceC22240AiK
    public void ARJ(String str, int i) {
        C8RR c8rrA00 = A00();
        if (c8rrA00 != null) {
            c8rrA00.A0B(str, i);
        } else {
            new FJ2().setException(new AWT());
        }
    }

    @Override // p000X.InterfaceC22240AiK
    public ListenableFuture AZj() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22341Ak2
    public C8LD Afh(String str, String str2, boolean z) {
        C8RR c8rrA00 = A00();
        if (c8rrA00 != null) {
            return new C8LD(c8rrA00.A08(str, str2, z));
        }
        return null;
    }

    @Override // p000X.InterfaceC22341Ak2
    public ListenableFuture AmL() {
        ListenableFuture listenableFutureA09 = C1E6.A09(A00());
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }

    @Override // p000X.InterfaceC22341Ak2
    public ListenableFuture AmM() {
        throw AnonymousClass001.A0q("This method is not expected to be called.");
    }

    @Override // p000X.InterfaceC22341Ak2, p000X.InterfaceC22240AiK
    public Integer AmN() {
        return this.A09;
    }

    @Override // p000X.InterfaceC22240AiK
    public LogFile Aws() {
        String str;
        C8RR c8rrA00 = A00();
        if (c8rrA00 == null || (str = c8rrA00.A0P) == null) {
            return null;
        }
        return c8rrA00.A0J.Awr(str);
    }

    @Override // p000X.InterfaceC22240AiK
    public InterfaceC22235AiE AyM() {
        C8RR c8rrA00 = A00();
        if (c8rrA00 != null) {
            return (C8MW) C273418w.A0D(c8rrA00.A0A);
        }
        C18960nH.A0E("WebrtcManagerImpl", "MediaCaptureSink is null.");
        return null;
    }

    @Override // p000X.InterfaceC22341Ak2
    public synchronized void BTb(FbUserSession fbUserSession, C8BY c8by, WebrtcConfigInterface webrtcConfigInterface) {
        C18P.A1I(c8by, webrtcConfigInterface);
        C273418w.A0G(this.A01);
        try {
            if (this != c8by.A0A) {
                c8by.A0A = this;
            }
            C8RC c8rc = (C8RC) AbstractC165617oR.A0m(this.A00, fbUserSession, 66394);
            c8rc.A04.setWebrtcInteractor(this);
            if (this.A08 == null) {
                this.A09 = C0RG.A01;
                C8RE c8re = (C8RE) C273418w.A0D(((C125155up) C273418w.A0D(this.A03)).A00);
                Context context = (Context) C273418w.A0D(this.A02);
                C8RD c8rd = (C8RD) C273418w.A0D(this.A05);
                C5v7 c5v7 = (C5v7) C273418w.A0D(this.A06);
                boolean zA0U = C24750yX.A0U(c8re, context);
                AbstractC93744aC.A1L(c8rd, 9, c5v7);
                this.A08 = c8re.A00(context, fbUserSession, c8rc, c8by, c5v7, webrtcConfigInterface, zA0U);
            }
            this.A09 = C0RG.A0C;
        } catch (Exception e) {
            throw new ExecutionException(e);
        }
    }

    @Override // p000X.InterfaceC22341Ak2
    public synchronized ListenableFuture BTc(FbUserSession fbUserSession, WebrtcConfigInterface webrtcConfigInterface, Supplier supplier, boolean z) {
        throw AnonymousClass001.A0q("async engine api only");
    }

    @Override // p000X.InterfaceC22341Ak2
    public void CDJ() {
        C8RR c8rr;
        synchronized (this) {
            c8rr = null;
            if (this.A08 != null) {
                C8RR c8rr2 = this.A08;
                this.A08 = null;
                this.A09 = C0RG.A00;
                c8rr = c8rr2;
            }
        }
        if (c8rr != null) {
            c8rr.A0C();
        }
    }

    @Override // p000X.InterfaceC22341Ak2
    public void CGM(EnumC125695vq enumC125695vq, Long l, byte[] bArr, long j, boolean z, boolean z2) {
        long j2 = j;
        C24750yX.A0G(enumC125695vq, 1);
        C8RR c8rrA00 = A00();
        if (c8rrA00 != null) {
            C273418w.A0G(this.A04);
            if (j < -99 || j > 500000) {
                j2 = -93;
            }
            c8rrA00.A0D(enumC125695vq, l, bArr, j2, z, z2);
        }
    }

    @Override // p000X.InterfaceC22240AiK
    public void CGN() {
        synchronized (this) {
        }
    }

    @Override // p000X.InterfaceC22240AiK
    public void CGO() {
        synchronized (this) {
        }
    }

    @Override // p000X.InterfaceC22240AiK
    public void Cuv(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C8RR c8rrA00 = A00();
        if (c8rrA00 != null) {
            c8rrA00.A09(fbWebrtcDataMessage);
        } else {
            new FJ2().setException(new AWT());
        }
    }

    @Override // p000X.InterfaceC22240AiK
    public void Cux(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C8RR c8rrA00 = A00();
        if (c8rrA00 != null) {
            c8rrA00.A0A(fbWebrtcDataMessage);
        } else {
            new FJ2().setException(new AWT());
        }
    }
}
