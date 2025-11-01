package p000X;

import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.facebook.iorg.common.upsell.server.ZeroPromoResult;

/* loaded from: classes10.dex */
public final class RED implements C4LW {

    /* renamed from: $t */
    public final int f3187$t;
    public final Object A00;

    public RED(Object obj, int i) {
        this.f3187$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f3187$t == 0) {
            C51755P0n c51755P0n = ((AbstractViewOnClickListenerC54166QxV) this.A00).A00;
            c51755P0n.requireArguments().putParcelable("promo_data_model", new PromoDataModel());
            c51755P0n.A1M(EnumC52191Pew.BUY_FAILURE);
            return;
        }
        C24750yX.A0G(th, 0);
        C54003QlR c54003QlR = (C54003QlR) this.A00;
        C50899Ogd c50899Ogd = c54003QlR.A0G;
        c50899Ogd.A01("acp_start_error");
        c50899Ogd.A04("acp_start_error", AbstractC22810u3.A00(th));
        C54003QlR.A00(c54003QlR);
        c50899Ogd.A01("vmplayback_fail");
        c50899Ogd.A00();
        c54003QlR.A05 = null;
        C54003QlR.A02(c54003QlR, C0RG.A1G);
        C54003QlR.A01(c54003QlR);
        C54003QlR.A02(c54003QlR, C0RG.A01);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        C51755P0n c51755P0n;
        EnumC52191Pew enumC52191Pew;
        ZeroPromoResult.Page page;
        if (this.f3187$t != 0) {
            C54003QlR c54003QlR = (C54003QlR) this.A00;
            c54003QlR.A0G.A01("acp_start_ok");
            c54003QlR.A05 = null;
            C54003QlR.A02(c54003QlR, C0RG.A00);
            c54003QlR.A08.post(c54003QlR.A0H);
            return;
        }
        ZeroPromoResult zeroPromoResult = (ZeroPromoResult) obj;
        if (zeroPromoResult == null || (page = zeroPromoResult.A01) == null) {
            c51755P0n = ((AbstractViewOnClickListenerC54166QxV) this.A00).A00;
            c51755P0n.requireArguments().putParcelable("promo_data_model", new PromoDataModel());
            enumC52191Pew = EnumC52191Pew.BUY_FAILURE;
        } else {
            c51755P0n = ((AbstractViewOnClickListenerC54166QxV) this.A00).A00;
            c51755P0n.A01 = zeroPromoResult;
            PromoDataModel promoDataModel = new PromoDataModel();
            promoDataModel.A00 = null;
            promoDataModel.A08 = page.A03;
            promoDataModel.A09 = page.A04;
            promoDataModel.A03 = page.A01;
            promoDataModel.A06 = page.A02;
            promoDataModel.A02 = page.A00;
            Integer num = C0RG.A00;
            promoDataModel.A01 = num;
            c51755P0n.requireArguments().putParcelable("promo_data_model", promoDataModel);
            try {
                int i = Integer.parseInt(zeroPromoResult.A04);
                if (i != 0) {
                    num = i != 1 ? C0RG.A0C : C0RG.A01;
                }
            } catch (NumberFormatException e) {
                AbstractC19000nL.A04("ZeroPromoResult", "Failed to parse status code", e);
                num = C0RG.A0C;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                enumC52191Pew = EnumC52191Pew.BUY_SUCCESS;
            } else if (iIntValue != 1) {
                ZeroPromoResult zeroPromoResult2 = c51755P0n.A01;
                enumC52191Pew = (zeroPromoResult2 == null || zeroPromoResult2.A00 == null) ? EnumC52191Pew.BUY_FAILURE : EnumC52191Pew.SHOW_LOAN;
            } else {
                enumC52191Pew = EnumC52191Pew.BUY_MAYBE;
            }
        }
        c51755P0n.A1M(enumC52191Pew);
    }
}
