package p000X;

import android.net.Uri;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.GameShareIntentModel;
import com.facebook.quicksilver.common.sharing.GameAsyncShareExtras;
import com.facebook.quicksilver.common.sharing.GameEntityShareExtras;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtC */
/* loaded from: classes7.dex */
public final class C35487GtC implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return GameShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        String str;
        String str2;
        String str3;
        GameShareIntentModel gameShareIntentModel = (GameShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(gameShareIntentModel, 0);
        GameShareExtras gameShareExtras = gameShareIntentModel.A01;
        Integer numA00 = gameShareExtras.A00();
        if (numA00 == C0RG.A0C) {
            GameEntityShareExtras gameEntityShareExtras = (GameEntityShareExtras) gameShareExtras;
            str = gameEntityShareExtras.A02;
            str2 = ((GameShareExtras) gameEntityShareExtras).A02;
            str3 = gameEntityShareExtras.A03;
        } else {
            GameAsyncShareExtras gameAsyncShareExtras = (GameAsyncShareExtras) gameShareExtras;
            str = gameAsyncShareExtras.A04;
            str2 = gameAsyncShareExtras.A06;
            str3 = null;
        }
        C35451GsV c35451GsV = new C35451GsV();
        if (str == null) {
            str = "";
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c35451GsV.A00 = uriA04;
        c35451GsV.A03 = str2;
        c35451GsV.A02 = str3;
        c35451GsV.A01 = numA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C34320GIa(c35451GsV);
    }
}
