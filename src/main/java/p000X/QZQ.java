package p000X;

import android.content.Intent;
import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.facebook.iorg.common.upsell.server.ZeroRecommendedPromoResult;
import java.util.HashMap;

/* loaded from: classes10.dex */
public abstract class QZQ {
    public PromoDataModel A00;
    public C51755P0n A01;

    public static FYP A00() {
        return (FYP) AbstractC272018e.A04(C272518j.A01(), 69372).orNull();
    }

    public static void A01(FYP fyp) {
        if (fyp != null) {
            fyp.A01.Cur(new Intent(C18M.A00(21)).putExtra(AbstractC36434HSp.A00(10), "upsell"));
        }
    }

    public HashMap A02() {
        PromoDataModel promoDataModel = this.A00;
        if (promoDataModel == null) {
            return AnonymousClass001.A0w();
        }
        String str = promoDataModel.A05;
        String strA00 = AbstractC57475So8.A00(promoDataModel.A01);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("promo_id", str);
        mapA0w.put("location", strA00);
        return mapA0w;
    }

    public void A03(C37329Hno c37329Hno) {
        String string;
        EnumC52191Pew enumC52191Pew;
        if (this instanceof P0X) {
            P0X p0x = (P0X) this;
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            PromoDataModel promoDataModel = ((QZQ) p0x).A00;
            String str6 = promoDataModel != null ? promoDataModel.A08 : null;
            C51755P0n c51755P0n = ((QZQ) p0x).A01;
            ZeroRecommendedPromoResult zeroRecommendedPromoResult = c51755P0n.A02;
            String str7 = zeroRecommendedPromoResult != null ? zeroRecommendedPromoResult.A03 : "";
            String str8 = promoDataModel.A02;
            P0i p0i = new P0i(c51755P0n, p0x, p0x.A00, p0x.A01, p0x.A02);
            boolean zA0A = AbstractC29281Ij.A0A(promoDataModel.A03);
            PromoDataModel promoDataModel2 = ((QZQ) p0x).A00;
            if (zA0A) {
                str = promoDataModel2.A03;
                str2 = promoDataModel2.A06;
                str3 = promoDataModel2.A07;
                str4 = promoDataModel2.A04;
                string = ((QZQ) p0x).A01.getString(2132035051);
                enumC52191Pew = EnumC52191Pew.PROMOS_LIST;
            } else {
                enumC52191Pew = promoDataModel2.A00;
                if (enumC52191Pew == null) {
                    enumC52191Pew = EnumC52191Pew.PROMOS_LIST;
                }
                str5 = promoDataModel2.A03;
                string = ((QZQ) p0x).A01.getString(2132035045);
            }
            C37329Hno.A00(null, p0i, new ViewOnClickListenerC54167QxX(enumC52191Pew, p0x, 0), null, null, c37329Hno, str, str2, str3, str4, null, str5, str8, string, null, str6, str7, 0, 0, false, true, false);
        }
    }
}
