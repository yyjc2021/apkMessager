package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;

/* renamed from: X.Gsu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35473Gsu implements HQH {
    public FbUserSession A00;
    public A6P A01;

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        SendTamXMAMessageParams sendTamXMAMessageParams;
        FacebookStoryIntentModel facebookStoryIntentModel = (FacebookStoryIntentModel) broadcastFlowIntentModel;
        C24750yX.A0I(threadKey, facebookStoryIntentModel);
        String str2 = facebookStoryIntentModel.A06;
        String str3 = (str2 == null || str2.length() == 0 || !"mediaGalleryFooter".equalsIgnoreCase(str2) || ((sendTamXMAMessageParams = facebookStoryIntentModel.A00.A03) != null && "fb_feed".equalsIgnoreCase(sendTamXMAMessageParams.A0K))) ? null : facebookStoryIntentModel.A07;
        A6P a6p = this.A01;
        FbUserSession fbUserSession = this.A00;
        Share share = facebookStoryIntentModel.A00;
        C5QF c5qfA04 = A6P.A04(fbUserSession, threadKey, a6p);
        SendTamXMAMessageParams sendTamXMAMessageParams2 = share.A03;
        if (sendTamXMAMessageParams2 != null) {
            c5qfA04.A0S = GF5.A00(null, share, sendTamXMAMessageParams2);
        }
        if (str == null) {
            str = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        String strTrim = AbstractC10760Rg.A0b(str, str3, '\n').trim();
        if (!AbstractC29281Ij.A0A(strTrim)) {
            C5QF.A00(c5qfA04, strTrim);
        }
        return AbstractC93734aB.A0y(AbstractC93734aB.A0g(c5qfA04));
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AL8(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        FacebookStoryIntentModel facebookStoryIntentModel = (FacebookStoryIntentModel) broadcastFlowIntentModel;
        C24750yX.A0I(threadKey, facebookStoryIntentModel);
        ImmutableList.Builder builder = ImmutableList.builder();
        A6P a6p = this.A01;
        FbUserSession fbUserSession = this.A00;
        Share share = facebookStoryIntentModel.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str2 = facebookStoryIntentModel.A04;
        if (str2 != null) {
            mapA0w.put("mib_surface", str2);
        }
        String str3 = facebookStoryIntentModel.A02;
        if (str3 != null) {
            mapA0w.put("mib_entrypoint", str3);
        }
        String str4 = facebookStoryIntentModel.A03;
        if (str4 != null) {
            mapA0w.put("share_source", str4);
        }
        String str5 = facebookStoryIntentModel.A05;
        if (str5 != null) {
            mapA0w.put(AbstractC93724aA.A00(207), str5);
        }
        C5QF c5qfA04 = A6P.A04(fbUserSession, threadKey, a6p);
        c5qfA04.A0J(mapA0w);
        c5qfA04.A0S = GF5.A01(share);
        c5qfA04.A02(null);
        c5qfA04.A1Q = null;
        C5QF.A00(c5qfA04, str);
        return AbstractC22358AkJ.A0r(builder, AbstractC93734aB.A0g(c5qfA04));
    }

    @Override // p000X.HQH
    public Class BH7() {
        return FacebookStoryIntentModel.class;
    }
}
