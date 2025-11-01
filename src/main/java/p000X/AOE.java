package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.models.VoltronLoadingResult;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* loaded from: classes5.dex */
public final class AOE implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f826$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public AOE(int i, Object obj, Object obj2, Object obj3) {
        this.f826$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        MediaResource mediaResource;
        C117275fI c117275fI;
        switch (this.f826$t) {
            case 0:
                mediaResource = (MediaResource) this.A02;
                if (C183888l0.A01(mediaResource)) {
                    c117275fI = ((C117475fc) this.A00).A0J;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    c117275fI.A08(fbUserSession, mediaResource, C0RG.A0C, C0RG.A00);
                    return c117275fI.A04(fbUserSession, mediaResource);
                }
                return C1FJ.A01;
            case 1:
                mediaResource = (MediaResource) this.A02;
                if (C183888l0.A01(mediaResource)) {
                    c117275fI = (C117275fI) this.A00;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    c117275fI.A08(fbUserSession2, mediaResource, C0RG.A0C, C0RG.A00);
                    return c117275fI.A04(fbUserSession2, mediaResource);
                }
                return C1FJ.A01;
            case 2:
                InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
                if (interfaceC22266Aim == null) {
                    return AbstractC165617oR.A0h(AnonymousClass001.A0P("Cannot approve or deny participant on an ended ConferenceCall"));
                }
                Collection collection = (Collection) this.A01;
                Integer num = (Integer) this.A00;
                C24750yX.A0I(collection, num);
                ((C8LA) interfaceC22266Aim).A00.A9N(num, AnonymousClass001.A0v(collection));
                ListenableFuture listenableFuture = C1FJ.A01;
                C24750yX.A0C(listenableFuture);
                return listenableFuture;
            default:
                Boolean bool = (Boolean) obj;
                try {
                    C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                } catch (Throwable th) {
                    C18960nH.A0J(AbstractC93724aA.A00(643), "SoLoader pytorch library exception:", th);
                }
                boolean zBooleanValue = bool.booleanValue();
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
                abstractC62992t9.set(zBooleanValue ? new VoltronLoadingResult(false, true) : new VoltronLoadingResult(true, true));
                return abstractC62992t9;
        }
    }
}
