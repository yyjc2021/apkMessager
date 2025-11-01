package p000X;

import com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.EJw */
/* loaded from: classes7.dex */
public final class C30364EJw implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f1674$t;
    public final Object A00;

    @NeverInline
    public C30364EJw(Object obj, int i) {
        this.f1674$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        AtomicBoolean atomicBoolean;
        switch (this.f1674$t) {
            case 0:
                atomicBoolean = ((C30362EJu) this.A00).A00.A07;
                break;
            case 1:
                ((AbstractC62992t9) this.A00).setException(th);
                return;
            case 2:
                atomicBoolean = ((InspirationSproutSurfaceDiskStorage) this.A00).A06;
                break;
            case 3:
                C18960nH.A0H("MediaReceiverFetchGraphQLFetcher", "GraphQL request failed", th);
                InterfaceC36334HOj interfaceC36334HOj = (InterfaceC36334HOj) this.A00;
                C24750yX.A0F(th);
                interfaceC36334HOj.onFailure(th);
                return;
            case 4:
                ((C35958H8w) this.A00).onFailure(th);
                return;
            case 5:
                ((HPL) this.A00).CSD(FO9.NO_INTERNET);
                return;
            case 6:
                C18960nH.A0N("DeltaPageHMPSStateHandler", "fetchHMPSStatus onFailure: %s", th.getMessage());
                return;
            case 7:
                InterfaceC36353HPe interfaceC36353HPe = (InterfaceC36353HPe) this.A00;
                C24750yX.A0F(th);
                interfaceC36353HPe.onFailure(th);
                return;
            case 8:
                ((InterfaceC36354HPf) this.A00).C4j(th);
                return;
            default:
                H91 h91 = (H91) this.A00;
                AbstractC93754aD.A1J(th);
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) h91.A01;
                C39433Iox c39433Iox = new C39433Iox(new C25876CHw(th));
                if (interfaceC89104Dm == null || !interfaceC89104Dm.BV1()) {
                    return;
                }
                interfaceC89104Dm.resumeWith(c39433Iox);
                return;
        }
        atomicBoolean.set(false);
    }
}
