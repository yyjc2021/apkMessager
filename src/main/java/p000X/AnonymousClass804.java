package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.804 */
/* loaded from: classes5.dex */
public final class AnonymousClass804 {
    public final C273418w A02 = C273318u.A00(69308);
    public final C273418w A01 = C273518x.A00(68070);
    public final C273418w A00 = C273518x.A00(68506);

    public static final C2ON A00(C70z c70z) {
        C24750yX.A0G(c70z, 0);
        switch (c70z.ordinal()) {
            case 0:
                return C2ON.A0z;
            case 1:
            case 2:
                return C2ON.A0y;
            case 3:
                return C2ON.A11;
            case 4:
                return C2ON.A10;
            case 5:
                return C2ON.A0b;
            case 6:
                return C2ON.A14;
            case 7:
                return C2ON.A15;
            case 8:
                return C2ON.A12;
            case 9:
                return C2ON.A13;
            default:
                throw C18N.A16();
        }
    }

    public static final C2J8 A01(AnonymousClass804 anonymousClass804) {
        return (C2J8) C273418w.A0D(anonymousClass804.A02);
    }

    private final String A02(FbUserSession fbUserSession, C70z c70z) {
        int iOrdinal = c70z.ordinal();
        if (iOrdinal == 3) {
            C273418w.A0G(this.A01);
            return C146706t0.A01(fbUserSession, false) ? "write_with_ai_tooltip_one_tap" : "write_with_ai_tooltip";
        }
        if (iOrdinal == 4) {
            return "write_with_ai_inline_pills";
        }
        if (iOrdinal == 1) {
            return "write_with_ai_contextual_always_on";
        }
        if (iOrdinal == 2) {
            return "write_with_ai_contextual_composer";
        }
        if (iOrdinal == 5) {
            return "marketplace_meta_ai_buyer_ai_question_pill";
        }
        C273418w.A0G(this.A01);
        return C146706t0.A01(fbUserSession, false) ? "write_with_ai_icon_one_tap" : "write_with_ai_icon";
    }

    public static final void A03(Context context, FbUserSession fbUserSession, ThreadKey threadKey, Function1 function1) {
        if (threadKey == null || !threadKey.A15()) {
            function1.invoke(null);
            return;
        }
        C24750yX.A0F(((C112715Pz) C1C7.A02(context, fbUserSession, 66406)).A01(new C187358rd(function1, 13), threadKey.A01));
    }

    public static final void A04(ThreadKey threadKey, AnonymousClass804 anonymousClass804, C70z c70z, String str, int i) {
        if (C18N.A1X(C273418w.A09(anonymousClass804.A01), 36322976509873741L)) {
            C2J8 c2j8A01 = A01(anonymousClass804);
            C2J8.A0E(A00(c70z), threadKey, c2j8A01, str, null, c2j8A01.A00.A01.toString(), i, 27);
        }
    }

    public final void A05(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, String str, String str2, int i) {
        String str3;
        String str4 = str;
        C18O.A1N(c70z, 0, fbUserSession);
        if (threadKey == null || !threadKey.A15()) {
            str3 = str4;
            if (str == null) {
                str3 = "generate";
            }
        } else {
            str3 = "query_trigger";
        }
        if (C24750yX.areEqual(str4, COD.A04.promptTextForLogging)) {
            str4 = "generate";
        }
        A03(context, fbUserSession, threadKey, new C21750AZl(fbUserSession, threadKey, this, c70z, str4, str3, str2, i));
    }

    @NeverInline
    public final void A06(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, String str, boolean z) {
        C18P.A1K(fbUserSession, context);
        A03(context, fbUserSession, threadKey, new AnonymousClass811(A00(c70z), fbUserSession, threadKey, this, A02(fbUserSession, c70z), str, z));
    }

    public final void A07(FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, String str, String str2) {
        C18O.A1M(fbUserSession, 2, c70z);
        String strA02 = A02(fbUserSession, c70z);
        if (threadKey == null || threadKey.A15()) {
            A01(this).A0d(null, threadKey, strA02, str2, null, 92);
            return;
        }
        JHM.A00(fbUserSession, new MetaAILoggingParams(EnumC40066Izg.REWRITE_THREAD_VIEW, null, str2, null, null, strA02, null, null, null, null, null)).A03(str);
        if (c70z == C70z.A0A) {
            C168827uu.A00((C168827uu) C273418w.A0D(this.A00), null, null, threadKey.A0w(), 3L, 3L, true);
        }
    }
}
