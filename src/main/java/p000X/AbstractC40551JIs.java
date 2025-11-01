package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.JIs */
/* loaded from: classes8.dex */
public abstract class AbstractC40551JIs {
    public static String A00;

    public static final void A00(Context context, C0X0 c0x0, LifecycleCoroutineScope lifecycleCoroutineScope, FbUserSession fbUserSession, ThreadKey threadKey, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, C40953JZi c40953JZi) {
        C40933JYn c40933JYnA00;
        AbstractC93764aE.A13(context, lifecycleCoroutineScope, c0x0);
        String str = c40953JZi.A07;
        C272118f.A01(67919);
        C113225St c113225St = (C113225St) C272118f.A01(68529);
        if (C18N.A1X(C1CO.A08(), 36323766785888899L)) {
            String strA0i = C18P.A0i();
            String strValueOf = String.valueOf(c113225St.A02(threadKey));
            c40933JYnA00 = JHM.A00(fbUserSession, new MetaAILoggingParams(EnumC40066Izg.INTENT_CARD, AbstractC77253iK.A00(threadKey), strA0i, strValueOf, null, null, null, null, null, null, null));
        } else {
            c40933JYnA00 = null;
        }
        Pio pioA03 = AbstractC53952Qjk.A03(str);
        C113225St.A00(EnumC52252Pix.RESPONSE_CARD, pioA03, null, EnumC40070Izk.A0D, EnumC26019CNt.BOTTOM_SHEET, null, threadKey, c113225St, null);
        JXL jxl = new JXL(context, c0x0, lifecycleCoroutineScope, pioA03, fbUserSession, threadKey, c113225St, onThreadOpenSendMessageParamsMetadata, c40953JZi, c40933JYnA00, str);
        C39664Iss c39664Iss = new C39664Iss(fbUserSession, C0RG.A0N, 48);
        c39664Iss.A01 = fbUserSession;
        c39664Iss.A02 = c40953JZi;
        c39664Iss.A00 = jxl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC41147Jcw.A01(context, null, null, null, c39664Iss, "AI_LOOKUP_IMPLEMENTATION", true);
    }
}
