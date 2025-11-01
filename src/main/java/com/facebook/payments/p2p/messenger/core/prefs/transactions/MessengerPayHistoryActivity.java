package com.facebook.payments.p2p.messenger.core.prefs.transactions;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.transactionhub.views.HubSettingsRowView;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C18N;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C35291fi;
import p000X.C37441Hqi;
import p000X.C37654HuT;
import p000X.C45074LNr;
import p000X.C45075LNs;
import p000X.C45148LTc;
import p000X.C45801zo;
import p000X.C6UO;
import p000X.EnumC46559MFm;
import p000X.K07;
import p000X.K36;
import p000X.MJ0;
import p000X.MLA;
import p000X.MZp;
import p000X.NOr;

/* loaded from: classes8.dex */
public class MessengerPayHistoryActivity extends FbFragmentActivity {
    public C0M4 A00;
    public C0M4 A01;
    public final C0M4 A02 = AbstractC36436HSr.A0c();
    public final C0M4 A03 = AbstractC36439HSu.A0Q();
    public final C0M4 A04 = C271818c.A00(49324);

    public static MJ0 A1A(int i) {
        int iIntValue = AbstractC22354AkF.A1b()[i].intValue();
        if (iIntValue == 0) {
            return MJ0.ALL;
        }
        if (iIntValue == 1) {
            return MJ0.OUTGOING;
        }
        if (iIntValue == 2) {
            return MJ0.INCOMING;
        }
        throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("%s View Pager cannot view page with index %d", MessengerPayHistoryActivity.class.getName(), Integer.valueOf(i)));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        C6UO c6uo = (C6UO) this.A04.get();
        A2g();
        MZp mZpA04 = C45074LNr.A04("custom");
        mZpA04.A05("payments_transaction_history_impression");
        mZpA04.A01(MLA.A0K);
        c6uo.A06(mZpA04);
        EnumC46559MFm enumC46559MFm = (EnumC46559MFm) getIntent().getSerializableExtra("messenger_pay_history_mode");
        int iOrdinal = enumC46559MFm.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1 && iOrdinal != 2) {
                throw AnonymousClass002.A05(enumC46559MFm, "Unknown MessengerPayHistoryMode provided ", AnonymousClass001.A0k());
            }
            setContentView(C01932._name_removed__res_0x7f1e0234);
            Toolbar toolbar = (Toolbar) A2e(R.id._name_removed__res_0x7f0b1731);
            toolbar.A0L(enumC46559MFm == EnumC46559MFm.INCOMING_PAYMENT_REQUESTS ? 2132023832 : 2132029929);
            K07.A02(toolbar, this, 34);
            if (BH4().A0X(R.id._name_removed__res_0x7f0b08f5) == null) {
                C45148LTc c45148LTc = new C45148LTc();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("messenger_pay_history_mode", enumC46559MFm);
                c45148LTc.setArguments(bundleA0G);
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                c0a7A0F.A0P(c45148LTc, R.id._name_removed__res_0x7f0b08f5);
                c0a7A0F.A06();
                return;
            }
            return;
        }
        setContentView(C01932._name_removed__res_0x7f1e042d);
        this.A00.get();
        if (NOr.A01()) {
            HubSettingsRowView hubSettingsRowView = (HubSettingsRowView) findViewById(R.id._name_removed__res_0x7f0b177e);
            hubSettingsRowView.setVisibility(0);
            String string = getString(2132018561);
            if (string != null) {
                hubSettingsRowView.A01.setText(string);
                hubSettingsRowView.A01.setVisibility(0);
            }
            C45801zo c45801zo = (C45801zo) this.A02.get();
            getResources();
            Drawable drawableA01 = c45801zo.A01(C01892.fb_ic_chevron_right_outline_24, -10723742);
            ImageView imageView = hubSettingsRowView.A00;
            if (imageView != null) {
                imageView.setImageDrawable(drawableA01);
                hubSettingsRowView.A00.setVisibility(0);
            }
            K07.A01(hubSettingsRowView, this, 32);
            findViewById(R.id._name_removed__res_0x7f0b06e5).setVisibility(0);
        }
        C37654HuT c37654HuTA00 = C37654HuT.A00((C35291fi) this.A01.get());
        C45075LNs c45075LNs = new C45075LNs("p2p_history_visible_tab");
        c45075LNs.A0E("pigeon_reserved_keyword_module", "p2p_settings");
        c45075LNs.A0E("tab_name", MJ0.ALL.toString());
        c37654HuTA00.A03(c45075LNs);
        ViewPager viewPager = (ViewPager) findViewById(R.id._name_removed__res_0x7f0b0e44);
        viewPager.A0T(new C37441Hqi(BH4(), this));
        TabbedViewPagerIndicator tabbedViewPagerIndicator = (TabbedViewPagerIndicator) findViewById(R.id._name_removed__res_0x7f0b0e45);
        tabbedViewPagerIndicator.A07(viewPager);
        K36 k36 = new K36(this, 3);
        ViewPager viewPager2 = tabbedViewPagerIndicator.A03;
        if (viewPager2 != null) {
            viewPager2.A0U(k36);
        }
        tabbedViewPagerIndicator.A0A.add(k36);
        Toolbar toolbar2 = (Toolbar) A2e(R.id._name_removed__res_0x7f0b1731);
        toolbar2.A0L(2132030249);
        K07.A02(toolbar2, this, 33);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A01 = C271818c.A00(65723);
        this.A00 = C271918d.A00(132039);
        setTheme(C01942._name_removed__res_0x7f1f0220);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C37654HuT c37654HuTA00 = C37654HuT.A00((C35291fi) this.A01.get());
        C45075LNs c45075LNs = new C45075LNs("p2p_cancel_history");
        c45075LNs.A0E("pigeon_reserved_keyword_module", "p2p_settings");
        c37654HuTA00.A03(c45075LNs);
        super.onBackPressed();
    }
}
