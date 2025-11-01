package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186078pP {
    public final C273418w A00 = C273318u.A00(67794);

    @NeverInline
    public C186078pP() {
    }

    public static final String A00(BubbleView bubbleView, boolean z) {
        String strAYy;
        if (!z) {
            return AbstractC76793hO.A00(370);
        }
        if (bubbleView != null) {
            UB0 ub0 = (UB0) bubbleView.A0M.get(bubbleView.A07);
            if (ub0 != null && (strAYy = ub0.AYy()) != null) {
                return strAYy;
            }
        }
        return XplatRemoteAsset.UNKNOWN;
    }

    public final void A01(FbUserSession fbUserSession, BubbleView bubbleView, ThreadKey threadKey, String str, boolean z) {
        AbstractC93754aD.A1L(fbUserSession, threadKey);
        ((C35211fZ) C273418w.A0D(this.A00)).A02(fbUserSession, threadKey, A00(bubbleView, z), str);
    }
}
