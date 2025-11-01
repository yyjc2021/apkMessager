package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GSH {
    public static final String TAG = "AbstractRequestHandler";

    public static ListenableFuture A01() {
        return C1E6.A09(error(FN3.A0B));
    }

    public static void A02(FN3 fn3, AbstractC62992t9 abstractC62992t9) {
        abstractC62992t9.set(error(fn3));
    }

    @NeverInline
    public static String error(FN3 fn3) {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("success", false);
            jSONObjectA15.put(TraceFieldType.ErrorCode, fn3.code);
            jSONObjectA15.put("error_message", fn3.message);
        } catch (JSONException e) {
            C18960nH.A0H(TAG, "Json error", e);
        }
        return jSONObjectA15.toString();
    }

    private String preConditionCheck(FbUserSession fbUserSession, Context context, C32759Fb1 c32759Fb1, C30384EKr c30384EKr) {
        String strLocaleSafe;
        Integer num;
        FN3 fn3;
        int iMinProtocolVersion = minProtocolVersion(c32759Fb1);
        int iMaxProtocolVersion = maxProtocolVersion(c32759Fb1);
        int i = c32759Fb1.A00;
        if (i < iMinProtocolVersion || i > iMaxProtocolVersion) {
            FLG flg = c32759Fb1.A02;
            if (i > iMaxProtocolVersion) {
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Action %s was already deprecated after version %d, but still receiving it in current version %d.", flg, Integer.valueOf(iMaxProtocolVersion), Integer.valueOf(i));
                C18960nH.A0G(TAG, strLocaleSafe);
                num = C0RG.A0d;
            } else {
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Action %s not supported before version %d, but current version %d.", flg, Integer.valueOf(iMinProtocolVersion), Integer.valueOf(i));
                num = C0RG.A0e;
            }
            c30384EKr.A05(num, strLocaleSafe, true);
            fn3 = FN3.A0Y;
        } else {
            if (!shouldCheckUserId()) {
                return null;
            }
            AnonymousClass466 anonymousClass466 = (AnonymousClass466) AbstractC272018e.A07(context, 67062);
            String strBGH = C273418w.A0B(anonymousClass466.A01).BGH(AnonymousClass466.A02);
            if (strBGH == null) {
                strBGH = "";
            }
            if (strBGH.equals("") || strBGH.equals(AbstractC93744aC.A0f(anonymousClass466.A00, 66274))) {
                return null;
            }
            Integer num2 = C0RG.A0D;
            c30384EKr.A04(num2, num2);
            fn3 = FN3.A02;
        }
        return error(fn3);
    }

    @NeverInline
    public static String success(Object obj) {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("success", true);
            jSONObjectA15.putOpt("result", obj);
        } catch (JSONException e) {
            C18960nH.A0H(TAG, "Json error", e);
        }
        return jSONObjectA15.toString();
    }

    public final ListenableFuture handleRequest(Context context, FLG flg, JSONObject jSONObject, JSONObject jSONObject2, C30384EKr c30384EKr, FbUserSession fbUserSession) {
        C32759Fb1 c32759Fb1 = new C32759Fb1();
        c32759Fb1.A02 = flg;
        c32759Fb1.A04 = jSONObject.optString("user_id");
        c32759Fb1.A03 = jSONObject.optString(TraceFieldType.RequestID);
        c32759Fb1.A00 = jSONObject.optInt(AbstractC44809L6o.A00(527));
        c32759Fb1.A01 = jSONObject.optLong("create_time", -1L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strPreConditionCheck = preConditionCheck(fbUserSession, context, c32759Fb1, c30384EKr);
        return !TextUtils.isEmpty(strPreConditionCheck) ? C1E6.A09(strPreConditionCheck) : handleRequest(context, c32759Fb1, jSONObject2, fbUserSession);
    }

    public abstract ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession);

    public int maxProtocolVersion(C32759Fb1 c32759Fb1) {
        return 2147483646;
    }

    public int minProtocolVersion(C32759Fb1 c32759Fb1) {
        return 2;
    }

    public boolean shouldCheckUserId() {
        return true;
    }
}
