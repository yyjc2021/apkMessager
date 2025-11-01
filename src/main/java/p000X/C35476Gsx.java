package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.OpenGraphShareIntentModel;
import com.facebook.share.model.ShareItem;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Gsx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35476Gsx implements HQH {
    public FbUserSession A00;
    public C33155Fks A01;
    public A6P A02;
    public C51X A03;

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        return C18N.A0c();
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AL8(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        Message messageA0F;
        String str2 = str;
        OpenGraphShareIntentModel openGraphShareIntentModel = (OpenGraphShareIntentModel) broadcastFlowIntentModel;
        boolean zA0V = C24750yX.A0V(threadKey, openGraphShareIntentModel);
        FbUserSession fbUserSession = this.A00;
        if (str == null) {
            str2 = "";
        }
        ImmutableList immutableList = openGraphShareIntentModel.A03;
        if (immutableList != null) {
            messageA0F = this.A02.A0D(fbUserSession, null, threadKey, str2, immutableList);
        } else {
            ShareItem shareItem = openGraphShareIntentModel.A02;
            if (shareItem == null) {
                throw AnonymousClass001.A0L("The sender params must not be empty.");
            }
            A6P a6p = this.A02;
            String strValueOf = String.valueOf(this.A03.A02());
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String str3 = shareItem.A02;
            ShareMedia shareMedia = new ShareMedia(ShareMedia.Type.A02, str3, null, shareItem.A03, null);
            C24750yX.A0C(Collections.emptyList());
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            String str4 = shareItem.A05;
            if (str4 == null) {
                str4 = null;
            } else {
                String[] strArrSplit = str4.split("_");
                if (strArrSplit.length >= 2) {
                    str4 = strArrSplit[zA0V ? 1 : 0];
                }
            }
            String str5 = shareItem.A08;
            messageA0F = a6p.A0F(fbUserSession, GF5.A01(new Share(null, null, null, null, shareItem.A00.A01, "", null, null, shareItem.A07, str4, str3, str5, null, null, null, null, null, null, AbstractC93734aB.A0y(shareMedia), listEmptyList)), threadKey, null, ImmutableList.m410of(), strValueOf, str2, immutableListM410of, immutableListM410of2, RegularImmutableMap.A03, 0L);
        }
        return AbstractC93734aB.A0y(AbstractC93734aB.A0g(ECF.A0k(messageA0F)));
    }

    @Override // p000X.HQH
    public Class BH7() {
        return OpenGraphShareIntentModel.class;
    }
}
