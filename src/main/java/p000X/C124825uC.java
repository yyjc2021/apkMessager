package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5uC */
/* loaded from: classes4.dex */
public final class C124825uC {
    public final C273418w A00;

    public C124825uC(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 49308);
    }

    public static final String A00(EnumC124815uB enumC124815uB) {
        int iOrdinal = enumC124815uB.ordinal();
        if (iOrdinal == 0) {
            return "qp_impression_counter";
        }
        if (iOrdinal == 1) {
            return "qp_primary_action_counter";
        }
        if (iOrdinal == 2) {
            return "qp_secondary_action_counter";
        }
        if (iOrdinal == 3) {
            return "qp_dismiss_action_counter";
        }
        if (iOrdinal == 4) {
            return "qp_dismiss_event_counter";
        }
        throw AnonymousClass001.A0P("Unknown CounterType");
    }

    public final int A01(EnumC124815uB enumC124815uB, String str) {
        C24750yX.A0G(str, 0);
        C124835uD c124835uD = (C124835uD) this.A00.A00.get();
        return ((FbSharedPreferences) c124835uD.A00.get()).Atr(C124835uD.A00(c124835uD, A00(enumC124815uB), str), 0);
    }

    public final long A02(QuickPromotionDefinition quickPromotionDefinition, EnumC124815uB enumC124815uB) {
        C124835uD c124835uD = (C124835uD) C273418w.A0D(this.A00);
        return C18O.A06(C18N.A0Q(c124835uD.A00), C124835uD.A01(c124835uD, A00(enumC124815uB), quickPromotionDefinition._promotionId));
    }

    public final void A03(EnumC124815uB enumC124815uB, String str) {
        C24750yX.A0G(enumC124815uB, 1);
        C124835uD c124835uD = (C124835uD) C273418w.A0D(this.A00);
        String strA00 = A00(enumC124815uB);
        C48c c48cA0V = C18P.A0V(c124835uD.A00);
        c48cA0V.Co4(C124835uD.A00(c124835uD, strA00, str));
        c48cA0V.Co4(C124835uD.A01(c124835uD, strA00, str));
        c48cA0V.commit();
    }

    @NeverInline
    public final void A04(EnumC124815uB enumC124815uB, String str) {
        ((C124835uD) C273418w.A0D(this.A00)).A02(A00(enumC124815uB), str);
    }
}
