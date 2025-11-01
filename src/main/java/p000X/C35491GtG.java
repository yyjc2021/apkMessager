package p000X;

import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.OpenGraphShareIntentModel;
import com.facebook.share.model.LinksPreview;
import com.facebook.share.model.ShareItem;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtG */
/* loaded from: classes7.dex */
public final class C35491GtG implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return OpenGraphShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        String strA00;
        String str;
        String str2;
        String str3;
        String strA01;
        InterfaceC36310HNl c35454GsY;
        OpenGraphShareIntentModel openGraphShareIntentModel = (OpenGraphShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(openGraphShareIntentModel, 0);
        LinksPreview linksPreview = openGraphShareIntentModel.A01;
        if (linksPreview != null) {
            strA00 = linksPreview.A00();
            str = linksPreview.name;
            str2 = linksPreview.description;
            str3 = linksPreview.caption;
            strA01 = linksPreview.A01();
        } else {
            ImmutableList immutableList = openGraphShareIntentModel.A03;
            if (immutableList != null) {
                C35446GsQ c35446GsQ = new C35446GsQ();
                c35446GsQ.A00 = immutableList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35454GsY = c35446GsQ;
                return new C34320GIa(c35454GsY);
            }
            ShareItem shareItem = openGraphShareIntentModel.A02;
            if (shareItem == null) {
                return new C34320GIa(C0RG.A00, ECF.A1I("No link, media, or share in platform share"));
            }
            strA00 = shareItem.A03;
            str = shareItem.A08;
            str2 = shareItem.A06;
            str3 = shareItem.A07;
            strA01 = null;
        }
        c35454GsY = new C35454GsY(strA00, str, str2, str3, strA01);
        return new C34320GIa(c35454GsY);
    }
}
