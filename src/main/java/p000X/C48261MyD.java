package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import redex.C$StoreFenceHelper;

/* renamed from: X.MyD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48261MyD {
    public Context A00;

    public C48261MyD() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final boolean A00(FbUserSession fbUserSession, QuickPromotionDefinition quickPromotionDefinition) {
        C0NH c0nh;
        EnumC16870jG enumC16870jG;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        LF7 lf7A00 = quickPromotionDefinition.A00();
        if (lf7A00 == null) {
            return false;
        }
        C272118f.A01(148104);
        if (C18N.A1X(C1CO.A08(), 36310521104892335L)) {
            c0nh = (C0NH) C272118f.A01(65727);
            enumC16870jG = EnumC16870jG.MEDIUM_SEVERITY;
            str = "Received quick promotion but bloks action support is disabled";
        } else {
            L00 l00 = (L00) AbstractC272018e.A05(49419);
            HXU.A00(this.A00);
            JT1 jt1A00 = AbstractC36921HfV.A00(lf7A00, l00);
            if (jt1A00 != null) {
                AbstractC36766Hcw.A02(this.A00, jt1A00, AbstractC44889LAi.A00(this.A00, fbUserSession), C44871L9k.A01, C05A.A0E());
                return true;
            }
            c0nh = (C0NH) C272118f.A01(65727);
            enumC16870jG = EnumC16870jG.MEDIUM_SEVERITY;
            str = "Bloks parsed action to null";
        }
        c0nh.CqM(enumC16870jG, "QPBloksRunActionHelperBase", str);
        return false;
    }
}
