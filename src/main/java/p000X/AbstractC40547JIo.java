package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.JIo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40547JIo {
    public static boolean A00;

    public static final void A00(Context context, FbUserSession fbUserSession, EnumC32499FMr enumC32499FMr, String str, Function0 function0, Function1 function1) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        if (A00) {
            return;
        }
        A00 = zA0Q;
        LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
        JSONObject jSONObjectPut = AnonymousClass001.A15().put("entrypoint", enumC32499FMr).put("fc_session_id", C18P.A0i());
        C24750yX.A0C(jSONObjectPut);
        String strA03 = C24750yX.A03(jSONObjectPut);
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context, AbstractC93754aD.A0Y(context).Ajy());
        dialogC37896Hzm.A04(context.getString(2132024797));
        dialogC37896Hzm.show();
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        new BitSet(0);
        if (str == null) {
            str = "";
        }
        mapA0w.put("weburl", str);
        mapA0w.put("serialized_logging_context", strA03);
        AbstractC165637oT.A0s(new C42740KJn(zA0Q ? 1 : 0, function1, dialogC37896Hzm, function0), "com.bloks.www.yp.familycenter.async", mapA0w, mapA0w2).A00(context, lAoA00);
    }
}
