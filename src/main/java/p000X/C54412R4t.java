package p000X;

import com.facebook.iorg.common.upsell.model.PromoDataModel;

/* renamed from: X.R4t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54412R4t implements InterfaceC55665RmS {
    public final C40691qE A00 = (C40691qE) C272118f.A01(16674);

    @Override // p000X.InterfaceC55665RmS
    public C09Z Aju(C5UP c5up, Object obj, String str) {
        PromoDataModel promoDataModel = new PromoDataModel();
        promoDataModel.A08 = c5up.A05;
        promoDataModel.A03 = c5up.A03;
        EnumC52191Pew enumC52191Pew = EnumC52191Pew.FETCH_UPSELL;
        if (this.A00.A02()) {
            enumC52191Pew = EnumC52191Pew.ZERO_BALANCE_SPINNER;
        }
        return C51755P0n.A07(enumC52191Pew, PfB.UPSELL, promoDataModel, obj, str);
    }
}
