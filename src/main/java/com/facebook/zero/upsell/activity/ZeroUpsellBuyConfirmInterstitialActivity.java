package com.facebook.zero.upsell.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.google.common.base.Charsets;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC76793hO;
import p000X.AbstractC93744aC;
import p000X.C0C4;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C50887OgO;
import p000X.C51755P0n;
import p000X.C54414R4v;
import p000X.EnumC52191Pew;
import p000X.PfB;

/* loaded from: classes10.dex */
public class ZeroUpsellBuyConfirmInterstitialActivity extends FbFragmentActivity {
    public C50887OgO A00;
    public final C0M4 A01 = AbstractC93744aC.A0G();

    private String A1A(Uri uri, String str) {
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter == null) {
            return null;
        }
        try {
            return URLDecoder.decode(queryParameter, Charsets.UTF_8.name());
        } catch (UnsupportedEncodingException e) {
            ((C0NH) this.A01.get()).softReport(ZeroUpsellBuyConfirmInterstitialActivity.class.getSimpleName(), AbstractC10760Rg.A0Z("Error decoding query param ", str), e);
            return queryParameter;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009b  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        Parcelable parcelable;
        super.A31(bundle);
        this.A00 = (C50887OgO) AbstractC272018e.A05(148538);
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent != null) {
                Parcelable parcelableExtra = intent.getParcelableExtra("promo_data_model");
                parcelable = parcelableExtra;
                if (parcelableExtra == null) {
                    String stringExtra = intent.getStringExtra(AbstractC76793hO.A00(152));
                    if (stringExtra != null) {
                        Uri uriA04 = C0C4.A04(stringExtra);
                        String strA1A = A1A(uriA04, "promo_id");
                        String strA1A2 = A1A(uriA04, "title");
                        String strA1A3 = A1A(uriA04, "top_message");
                        String strA1A4 = A1A(uriA04, "promo_name");
                        String strA1A5 = A1A(uriA04, "promo_price");
                        String strA1A6 = A1A(uriA04, "message");
                        String strA1A7 = A1A(uriA04, "button_text");
                        String strA1A8 = A1A(uriA04, "extra_text");
                        Integer num = C0RG.A00;
                        PromoDataModel promoDataModel = new PromoDataModel();
                        promoDataModel.A00 = null;
                        promoDataModel.A05 = strA1A;
                        promoDataModel.A08 = strA1A2;
                        promoDataModel.A09 = strA1A3;
                        promoDataModel.A03 = strA1A4;
                        promoDataModel.A07 = strA1A5;
                        promoDataModel.A06 = strA1A6;
                        promoDataModel.A02 = strA1A7;
                        promoDataModel.A04 = strA1A8;
                        promoDataModel.A01 = num;
                        parcelable = promoDataModel;
                    } else {
                        parcelable = null;
                    }
                }
            }
            this.A00.A06(new C54414R4v(this), "buy_confirm_interstitial", null);
            C50887OgO c50887OgO = this.A00;
            C0X0 c0x0BH4 = BH4();
            c50887OgO.A04();
            if (c0x0BH4 == null || c0x0BH4.A0a("buy_confirm_interstitial") == null) {
                C51755P0n.A07(EnumC52191Pew.BUY_CONFIRM, PfB.UPSELL, parcelable, null, "buy_confirm_interstitial").A0x(c0x0BH4, "buy_confirm_interstitial");
            }
        }
    }
}
