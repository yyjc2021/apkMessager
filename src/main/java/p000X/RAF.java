package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.collect.SingletonImmutableSet;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RAF implements InterfaceC36363HPo {
    public static final Set A02;
    public static final Set A03 = new SingletonImmutableSet("CaptionOverlay");
    public C1Ae A00;
    public C273418w A01;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A02 = hashSetA0x;
        hashSetA0x.add(C51810P3s.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        InterfaceC55717RnI p0l;
        boolean zA0V = C24750yX.A0V(fbUserSession, persistedGLRenderer);
        RelativeImageOverlayParams relativeImageOverlayParamsA0Q = AbstractC50867Og2.A0Q(this.A00.A00.A00, persistedGLRenderer, zA0V ? 1 : 0);
        AbstractC272018e.A0F((C4MP) C273418w.A0D(this.A01));
        try {
            C24750yX.A0G(relativeImageOverlayParamsA0Q, 2);
            C51810P3s c51810P3s = new C51810P3s(relativeImageOverlayParamsA0Q);
            c51810P3s.A00 = fbUserSession;
            C271818c c271818cA00 = C271818c.A00(148423);
            InspirationCaptionStickerInfo inspirationCaptionStickerInfo = relativeImageOverlayParamsA0Q.A05;
            if (inspirationCaptionStickerInfo == null) {
                throw AnonymousClass001.A0L("CaptionOverlayRenderer: RelativeImageOverlayParams.getCaptionStickerInfo()== null");
            }
            C53688QWw c53688QWw = (C53688QWw) c271818cA00.get();
            int i = inspirationCaptionStickerInfo.A03;
            if (i == Pg3.A05.styleIndex) {
                p0l = new P0O(c53688QWw.A04, inspirationCaptionStickerInfo, (float) (inspirationCaptionStickerInfo.A00 + 0.5d), zA0V);
            } else if (i == Pg3.A03.styleIndex) {
                p0l = new P0N(c53688QWw.A04, inspirationCaptionStickerInfo, (float) (inspirationCaptionStickerInfo.A00 + 0.5d), zA0V);
            } else {
                int i2 = Pg3.A02.styleIndex;
                Context context = c53688QWw.A04;
                p0l = i == i2 ? new P0L(context, inspirationCaptionStickerInfo, zA0V) : new P0M(context, inspirationCaptionStickerInfo, (float) (inspirationCaptionStickerInfo.A00 + 0.5d), zA0V);
            }
            RA7 ra7 = c51810P3s.A01;
            RA7.A03(ra7, zA0V);
            C53908QiQ c53908QiQ = ra7.A0H;
            c53908QiQ.overlayUri = null;
            if (c53908QiQ.A00 != p0l) {
                c53908QiQ.A00 = p0l;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c51810P3s;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A03;
    }
}
