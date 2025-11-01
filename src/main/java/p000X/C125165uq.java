package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.webrtc.config.WebrtcConfigInterface;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.base.Function;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5uq */
/* loaded from: classes4.dex */
public final class C125165uq implements InterfaceC22341Ak2 {
    public AnonymousClass469 A00;
    public SettableFuture A01;
    public SettableFuture A02;
    public final Context A03;
    public final C1Ae A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C125175ur A0D;
    public volatile Integer A0E;

    public C125165uq(C1Ae c1Ae) {
        this.A04 = c1Ae;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A03 = contextA00;
        this.A07 = C273518x.A00(65750);
        this.A06 = C273518x.A00(16750);
        this.A09 = C27791Ba.A00(contextA00, 16843);
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A0B = C273318u.A03(interfaceC76673fl, 66465);
        this.A05 = C273518x.A00(16406);
        this.A08 = C273318u.A03(interfaceC76673fl, 65912);
        this.A0C = C273318u.A03(interfaceC76673fl, 67575);
        this.A02 = new SettableFuture();
        this.A01 = new SettableFuture();
        this.A0D = new C125175ur();
        this.A0E = C0RG.A00;
        this.A0A = C273518x.A00(68950);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(this.A04.A00.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A00 = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor(new ThreadFactoryC125195ut((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36596587400924616L), "Rtc_Engine")));
    }

    @Override // p000X.InterfaceC22240AiK
    public void ARJ(String str, int i) {
        this.A0D.A00(new C190718yS(this, new AOD(i, str), 0), this.A00);
    }

    @Override // p000X.InterfaceC22240AiK
    public ListenableFuture AZj() {
        return C2AA.A01(AO9.A00, this.A01);
    }

    @Override // p000X.InterfaceC22341Ak2
    public C8LD Afh(final String str, final String str2, final boolean z) {
        return new C8LD(this.A0D.A00(new C190718yS(this, new Function() { // from class: X.8JP
            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                return ((C8RR) obj).A08(str, str2, z);
            }
        }, 1), this.A00), this.A0E != C0RG.A0C);
    }

    @Override // p000X.InterfaceC22341Ak2
    public ListenableFuture AmL() {
        return C2AA.A01(new C187318rZ((Function1) C160687fu.A00, 15), this.A01);
    }

    @Override // p000X.InterfaceC22341Ak2
    public ListenableFuture AmM() {
        return C2AA.A02(new C187318rZ((Function1) C152317Ao.A00, 15), this.A01, C1E5.A01);
    }

    @Override // p000X.InterfaceC22341Ak2, p000X.InterfaceC22240AiK
    public Integer AmN() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC22240AiK
    public LogFile Aws() {
        try {
            return (LogFile) C2AA.A01(new C187488rs(10), this.A01).get();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    @Override // p000X.InterfaceC22240AiK
    public InterfaceC22235AiE AyM() {
        try {
            return (InterfaceC22235AiE) C2AA.A02(new Function() { // from class: X.8FD
                @Override // com.google.common.base.Function
                public /* bridge */ /* synthetic */ Object apply(Object obj) {
                    return ((C8RR) obj).A0A.A00.get();
                }
            }, this.A01, C1E5.A01).get();
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0H("WebrtcManagerAsync", "MediaCaptureSink is null.", e);
            return null;
        }
    }

    @Override // p000X.InterfaceC22341Ak2
    public void BTb(FbUserSession fbUserSession, C8BY c8by, WebrtcConfigInterface webrtcConfigInterface) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC22341Ak2
    public synchronized ListenableFuture BTc(final FbUserSession fbUserSession, final WebrtcConfigInterface webrtcConfigInterface, final Supplier supplier, final boolean z) {
        ListenableFuture listenableFutureAmM;
        C24750yX.A0G(webrtcConfigInterface, 1);
        Integer num = this.A0E;
        Integer num2 = C0RG.A01;
        if (num == num2 || this.A0E == C0RG.A0C) {
            listenableFutureAmM = AmM();
        } else {
            this.A0E = num2;
            Callable callable = new Callable() { // from class: X.8Qs
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    Object obj = supplier.get();
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C8BY c8by = (C8BY) obj;
                    C125165uq c125165uq = this;
                    if (c125165uq != c8by.A0A) {
                        c8by.A0A = c125165uq;
                    }
                    FbUserSession fbUserSession2 = fbUserSession;
                    C125165uq c125165uq2 = this;
                    ((C8RC) AbstractC165617oR.A0m(c125165uq2.A04, fbUserSession2, 66394)).A04.setWebrtcInteractor(c125165uq);
                    Context context = c125165uq2.A03;
                    WebrtcConfigInterface webrtcConfigInterface2 = webrtcConfigInterface;
                    Object objA0D = C273418w.A0D(c125165uq2.A0B);
                    C5v7 c5v7 = (C5v7) C273418w.A0D(c125165uq2.A0C);
                    C8RE c8re = (C8RE) C273418w.A0D(((C125155up) C273418w.A0D(c125165uq2.A08)).A00);
                    boolean z2 = z;
                    C24750yX.A0G(objA0D, 7);
                    AbstractC165637oT.A1O(c5v7, c8re);
                    return c8re.A00(context, fbUserSession2, (SignalingTransportProxy) C1C7.A05(fbUserSession2, 66394), c8by, c5v7, webrtcConfigInterface2, z2);
                }
            };
            C125175ur c125175ur = this.A0D;
            AnonymousClass469 anonymousClass469 = this.A00;
            this.A01.setFuture(c125175ur.A01(callable, anonymousClass469));
            C1E6.A0E(new C8sM(this, 15), this.A01, anonymousClass469);
            listenableFutureAmM = AmM();
        }
        return listenableFutureAmM;
    }

    @Override // p000X.InterfaceC22341Ak2
    public void CDJ() {
        this.A0D.A01(new CallableC187768sW(this, 8), this.A00);
    }

    @Override // p000X.InterfaceC22341Ak2
    public void CGM(final EnumC125695vq enumC125695vq, final Long l, final byte[] bArr, final long j, final boolean z, final boolean z2) {
        C24750yX.A0G(enumC125695vq, 1);
        C02M.A05("WebrtcManagerAsync.onMultiwayMessage", -2067184863);
        try {
            C2AA.A02(new Function() { // from class: X.97o
                @Override // com.google.common.base.Function
                public /* bridge */ /* synthetic */ Object apply(Object obj) {
                    C8RR c8rr = (C8RR) obj;
                    C02M.A05("onMultiwayMessage.run", -673442895);
                    try {
                        C273418w.A0G(this.A01.A0A);
                        long j2 = j;
                        if (j2 < -99 || j2 > 500000) {
                            j2 = -94;
                        }
                        c8rr.A0D(enumC125695vq, l, bArr, j2, z, z2);
                        C02M.A00(1196403101);
                        return C0Es.A00;
                    } catch (Throwable th) {
                        C02M.A00(512317841);
                        throw th;
                    }
                }
            }, this.A01, C1E5.A01);
            C02M.A00(550417114);
        } catch (Throwable th) {
            C02M.A00(137224108);
            throw th;
        }
    }

    @Override // p000X.InterfaceC22240AiK
    public void CGN() {
        C2AA.A02(new C187488rs(11), this.A01, C1E5.A01);
    }

    @Override // p000X.InterfaceC22240AiK
    public void CGO() {
        C2AA.A02(new C187488rs(12), this.A01, C1E5.A01);
    }

    @Override // p000X.InterfaceC22240AiK
    public void Cuv(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C2AA.A00(new C187888sk(fbWebrtcDataMessage, 3), this.A01, C1E5.A01);
    }

    @Override // p000X.InterfaceC22240AiK
    public void Cux(FbWebrtcDataMessage fbWebrtcDataMessage) {
        C2AA.A00(new C187888sk(fbWebrtcDataMessage, 4), this.A01, C1E5.A01);
    }
}
