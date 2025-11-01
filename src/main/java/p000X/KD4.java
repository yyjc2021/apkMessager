package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class KD4 implements InterfaceC44446Kwo {
    public Context A00;
    public FbUserSession A01;
    public CallerContext A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C42041JuR A0A;
    public C40903JXg A0B;
    public C40653JMv A0C;
    public C40904JXh A0D;
    public InterfaceC44290KuB A0E;
    public InterfaceC44557Kyd A0F;
    public InterfaceC44525Ky7 A0G;
    public InterfaceC44621Kzf A0H;
    public MediaResource A0I;
    public Executor A0J;

    public static final ListenableFuture A00(Uri uri, FbUserSession fbUserSession, KD4 kd4) {
        Context context = kd4.A00;
        return ((C41873Jqt) C273418w.A0D(C273318u.A01(context, 114956))).A02(context, uri, ((N22) AbstractC29061Hl.A04(context, fbUserSession, 114893)).A01("media_editing", ".tmp"));
    }

    public static final void A01(FbUserSession fbUserSession, C40821JTx c40821JTx, KD4 kd4, MediaResource mediaResource, int i, boolean z) {
        EnumC131556Ha enumC131556Ha = i == 3 ? EnumC131556Ha.A03 : EnumC131556Ha.A04;
        if (AnonymousClass001.A1S(mediaResource.A0M)) {
            C40903JXg c40903JXg = kd4.A0B;
            C42349K4c c42349K4c = c40903JXg.A00;
            CallerContext callerContext = C42349K4c.A1j;
            if (c42349K4c.A1D.A0B.A05 != null) {
                C40346JAp c40346JAp = (C40346JAp) C273418w.A0D(kd4.A08);
                ThreadKey threadKey = c40903JXg.A00.A1D.A0B.A05;
                if (threadKey == null) {
                    throw AnonymousClass001.A0O();
                }
                C2AH c2ahA0Z = ECJ.A0Z(c40346JAp.A01, new C42726KIy(fbUserSession, (JTO) C273418w.A0D(c40346JAp.A02)), new C1FJ(mediaResource));
                C24750yX.A0F(c2ahA0Z);
                kd4.A0D.A01(C2AA.A00(AbstractC36439HSu.A0Y(threadKey, fbUserSession, c40346JAp, null, false), c2ahA0Z, C1E5.A01));
                throw C0RU.createAndThrow();
            }
        }
        if (mediaResource.A03()) {
            kd4.A0H.D2o(mediaResource.A0G, c40821JTx, enumC131556Ha, C5VV.A04, C0RG.A00, null, null, i);
            kd4.A0F.D9i(false);
        } else {
            C5VO c5vo = C5VO.A0G;
            C5VO c5vo2 = mediaResource.A0R;
            if (c5vo == c5vo2) {
                kd4.A0H.D2k(mediaResource.A0G, c40821JTx, enumC131556Ha, C5VV.A04, mediaResource.A0v, i);
                kd4.A0F.D9g();
            } else if (c5vo2 == C5VO.A0I || c5vo2 == C5VO.A07) {
                kd4.A0G.DKK(fbUserSession, c40821JTx, enumC131556Ha, mediaResource, i, z);
            } else {
                C18960nH.A0O(C42349K4c.__redex_internal_original_name, "Unknown MediaResource.type: %s", c5vo2);
            }
        }
        kd4.A0D.A00();
        kd4.A0C.A00.A0T();
        kd4.A0I = mediaResource;
    }

    public void A02(FbUserSession fbUserSession, C40821JTx c40821JTx, Message message, MediaResource mediaResource, int i, boolean z) {
        GDL gdl = (GDL) C273418w.A0D(this.A07);
        C40903JXg c40903JXg = this.A0B;
        gdl.A01(fbUserSession, c40903JXg.A01(), mediaResource);
        C5VO c5vo = mediaResource.A0R;
        if (c5vo == C5VO.A0I || c5vo == C5VO.A07) {
            C40755JRa c40755JRa = (C40755JRa) C273418w.A0D(this.A09);
            C40810JTl c40810JTl = new C40810JTl(fbUserSession, c40821JTx, message, this, i, z);
            C1E6.A0E(new KJI(mediaResource, c40810JTl, 4), ECH.A0p(c40755JRa.A00).submit(new CallableC36777Hd7(3, fbUserSession, mediaResource, c40755JRa)), c40755JRa.A02);
            return;
        }
        if (!C24750yX.areEqual(mediaResource.A0G.getScheme(), "file")) {
            C273418w.A0G(this.A06);
            if (C81463qK.A04(fbUserSession, c40903JXg.A01(), C0RG.A01)) {
                A03(fbUserSession, mediaResource, i);
                return;
            }
        }
        A01(fbUserSession, c40821JTx, this, mediaResource, i, false);
    }

    public void A03(FbUserSession fbUserSession, MediaResource mediaResource, int i) {
        ((GDL) C273418w.A0D(this.A07)).A01(fbUserSession, this.A0B.A01(), mediaResource);
        C5VO c5vo = C5VO.A0G;
        C5VO c5vo2 = mediaResource.A0R;
        if (c5vo != c5vo2) {
            C18960nH.A0N(C42349K4c.__redex_internal_original_name, "%s not supported for remix flow", c5vo2);
        }
        String strA02 = mediaResource.A02();
        if (strA02 == null) {
            C273418w.A0G(this.A04);
        }
        ListenableFuture listenableFutureA00 = A00(mediaResource.A0G, fbUserSession, this);
        if (listenableFutureA00 != null) {
            C1E6.A0E(new KJN(fbUserSession, this, mediaResource, strA02, i), listenableFutureA00, this.A0J);
        }
    }

    @Override // p000X.InterfaceC44446Kwo
    public MediaResource AvY() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC44446Kwo
    public void DHw() {
        this.A0C.A00.A0T();
    }
}
