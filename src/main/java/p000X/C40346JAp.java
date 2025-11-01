package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.JAp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40346JAp {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;

    public final C2AC A00(FbUserSession fbUserSession, C2D2 c2d2, ThreadKey threadKey, EnumC131556Ha enumC131556Ha, C5VV c5vv, EnumC113715Vc enumC113715Vc, MediaResource mediaResource, MediaResourceCameraPosition mediaResourceCameraPosition, MediaResourceSendSource mediaResourceSendSource, String str, String str2, int i) {
        C18O.A1M(fbUserSession, 0, c5vv);
        C24750yX.A0G(enumC113715Vc, 10);
        C2D2 c2d2A07 = c2d2.A07();
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeature = (i == 6 && mediaResourceSendSource.A00 == C5VY.A0p) ? MsgrGenAiImagineIntentFeature.A02 : null;
        ListenableFuture listenableFutureA09 = C1E6.A09(c2d2.A09());
        JTO jto = (JTO) C273418w.A0D(this.A02);
        C2AH c2ahA0Z = ECJ.A0Z(this.A01, new KJ0(fbUserSession, (N22) C1C7.A03(jto.A03, fbUserSession, 114893), jto, new C40825JUc(null, c5vv, C5VT.A0S, enumC113715Vc, mediaResourceCameraPosition, mediaResourceSendSource, enumC131556Ha != null ? enumC131556Ha.toString() : null, msgrGenAiImagineIntentFeature != null ? msgrGenAiImagineIntentFeature.value : null, str2, str, i, 0)), listenableFutureA09);
        c2ahA0Z.addListener(new KS4(c2d2A07), C273418w.A0E(this.A06));
        return C2AA.A00(AbstractC36439HSu.A0Y(threadKey, fbUserSession, this, mediaResource, false), c2ahA0Z, C1E5.A01);
    }

    public final C2AC A01(FbUserSession fbUserSession, C2D2 c2d2, ThreadKey threadKey, EnumC131556Ha enumC131556Ha, C5VV c5vv, C5VO c5vo, MediaResource mediaResource, MediaResource mediaResource2, MediaResourceCameraPosition mediaResourceCameraPosition, MediaResourceSendSource mediaResourceSendSource, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C1FJ c1fj = new C1FJ(mediaResource);
        JTO jto = (JTO) C273418w.A0D(this.A02);
        C2AH c2ahA0Z = ECJ.A0Z(this.A01, new KJ4(fbUserSession, c2d2, (N22) C1C7.A03(jto.A03, fbUserSession, 114893), jto, threadKey, c5vv, c5vo, mediaResourceCameraPosition, mediaResourceSendSource, AbstractC93754aD.A0s(enumC131556Ha), z), c1fj);
        C24750yX.A0F(c2ahA0Z);
        return C2AA.A00(AbstractC36439HSu.A0Y(threadKey, fbUserSession, this, mediaResource2, z), c2ahA0Z, C1E5.A01);
    }

    public final ListenableFuture A02(FbUserSession fbUserSession, ThreadKey threadKey, MediaResource mediaResource, MediaResource mediaResource2, boolean z) {
        ThreadKey threadKeyA00 = threadKey;
        C24750yX.A0G(fbUserSession, 0);
        String strA00 = C51X.A00(this.A07);
        if (threadKey == null) {
            threadKeyA00 = ((C868442g) C273418w.A0D(this.A05)).A00(fbUserSession);
        }
        C5VS c5vsA00 = C5VS.A00();
        if (mediaResource == null) {
            throw AnonymousClass001.A0O();
        }
        c5vsA00.A08(mediaResource);
        c5vsA00.A0z = strA00;
        c5vsA00.A0K = threadKeyA00;
        c5vsA00.A1C = z;
        c5vsA00.A0S = mediaResource2;
        C273418w.A0G(this.A04);
        c5vsA00.A03(((C5VN) C273418w.A0D(this.A03)).A0A(fbUserSession, mediaResource).A0G);
        ListenableFuture listenableFutureA09 = C1E6.A09(((A6P) C273418w.A0D(this.A08)).A0H(fbUserSession, threadKeyA00, AbstractC93734aB.A0p(c5vsA00), "", strA00));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
