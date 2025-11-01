package p000X;

import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.30a */
/* loaded from: classes2.dex */
public final class C667230a extends C62082rd {
    public static final String __redex_internal_original_name = "TokenFragment";
    public ImmutableList A00;
    public ImmutableList A01;
    public FbUserSession A02;
    public C1O2 A03;
    public Set A04;
    public InterfaceC12750aj A05;
    public final C0M4 A07 = C271818c.A00(65663);
    public final C0M4 A08 = C271918d.A00(67100);
    public final C0M4 A09 = C271818c.A00(101335);
    public final C0M4 A0A = C271918d.A00(65997);
    public final C0M4 A06 = C271818c.A00(65570);

    public static TextView A01(View view, int i) {
        return (TextView) view.requireViewById(i);
    }

    public static String A02(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", Locale.US).format(calendar.getTime());
    }

    public static void A03(TextView textView, ZeroUrlRewriteRule zeroUrlRewriteRule, ImmutableList immutableList) {
        if (immutableList != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ZeroUrlRewriteRule zeroUrlRewriteRule2 = (ZeroUrlRewriteRule) it.next();
                sbA0k.append(AbstractC10760Rg.A12("Matcher:  ", zeroUrlRewriteRule2.A02, "\nReplacer: ", zeroUrlRewriteRule2.A03, "\n\n"));
            }
            String strA0Z = AnonymousClass001.A0Z(sbA0k, " Rewrite rules: \n", AnonymousClass001.A0k());
            textView.setText(strA0Z, TextView.BufferType.SPANNABLE);
            if (zeroUrlRewriteRule != null) {
                Spannable spannable = (Spannable) textView.getText();
                String strA12 = AbstractC10760Rg.A12("Matcher:  ", zeroUrlRewriteRule.A02, "\nReplacer: ", zeroUrlRewriteRule.A03, "\n\n");
                int iIndexOf = strA0Z.indexOf(strA12);
                spannable.setSpan(new ForegroundColorSpan(-65536), iIndexOf, strA12.length() + iIndexOf, 33);
            }
        }
    }

    public static void A04(TextView textView, String str, String str2) {
        textView.setText(AbstractC10760Rg.A0Z(str, str2));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18O.A0C().A05(this);
        this.A05 = new L70(23);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A03 = AbstractC41861sQ.A01(bundle2.getString(AbstractC36434HSp.A00(433), "normal"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        String str;
        int iA02 = C0DX.A02(1113389392);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07c9, viewGroup, false);
        TextView textViewA01 = A01(viewInflate, R.id._name_removed__res_0x7f0b0617);
        TextView textViewA012 = A01(viewInflate, R.id._name_removed__res_0x7f0b172d);
        TextView textViewA013 = A01(viewInflate, R.id._name_removed__res_0x7f0b0810);
        TextView textViewA014 = A01(viewInflate, R.id._name_removed__res_0x7f0b0784);
        TextView textViewA015 = A01(viewInflate, R.id._name_removed__res_0x7f0b084b);
        TextView textViewA016 = A01(viewInflate, R.id._name_removed__res_0x7f0b17ff);
        TextView textViewA017 = A01(viewInflate, R.id._name_removed__res_0x7f0b089a);
        TextView textViewA018 = A01(viewInflate, R.id._name_removed__res_0x7f0b0c50);
        TextView textViewA019 = A01(viewInflate, R.id._name_removed__res_0x7f0b0f6c);
        TextView textViewA0110 = A01(viewInflate, R.id._name_removed__res_0x7f0b179f);
        TextView textViewA0111 = A01(viewInflate, R.id._name_removed__res_0x7f0b03dc);
        TextView textViewA0112 = A01(viewInflate, R.id._name_removed__res_0x7f0b18e8);
        TextView textViewA0113 = A01(viewInflate, R.id._name_removed__res_0x7f0b12d0);
        TextView textViewA0114 = A01(viewInflate, R.id._name_removed__res_0x7f0b040d);
        TextView textViewA0115 = A01(viewInflate, R.id._name_removed__res_0x7f0b0d64);
        TextView textViewA0116 = A01(viewInflate, R.id._name_removed__res_0x7f0b17d4);
        TextView textViewA0117 = A01(viewInflate, R.id._name_removed__res_0x7f0b17cd);
        TextView textViewA0118 = A01(viewInflate, R.id._name_removed__res_0x7f0b0ed5);
        TextView textViewA0119 = A01(viewInflate, R.id._name_removed__res_0x7f0b0819);
        TextView textViewA0120 = A01(viewInflate, R.id._name_removed__res_0x7f0b1319);
        TextView textViewA0121 = A01(viewInflate, R.id._name_removed__res_0x7f0b1317);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b131a);
        TextView textViewA0122 = A01(viewInflate, R.id._name_removed__res_0x7f0b1318);
        TextView textViewA0123 = A01(viewInflate, R.id._name_removed__res_0x7f0b01ec);
        View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b01ee);
        TextView textViewA0124 = A01(viewInflate, R.id._name_removed__res_0x7f0b01ed);
        TextView textViewA0125 = A01(viewInflate, R.id._name_removed__res_0x7f0b084d);
        C1O2 c1o2 = this.A03;
        InterfaceC12750aj interfaceC12750aj = this.A05;
        AnonymousClass066.A00(interfaceC12750aj);
        if (c1o2 == AbstractC41861sQ.A01((String) interfaceC12750aj.get())) {
            z = true;
            str = "ACTIVE TOKEN";
        } else {
            z = false;
            str = "INACTIVE TOKEN";
        }
        textViewA01.setText(str);
        C0M4 c0m4 = this.A0A;
        String strA0C = C18N.A0b(c0m4).A0C(this.A03);
        if (strA0C != null) {
            String[] strArrSplit = strA0C.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            if (strArrSplit.length > 1) {
                strA0C = strArrSplit[1];
            }
        }
        A04(textViewA014, "Tracer Hash: ", strA0C);
        if (strA0C != null) {
            textViewA014.setOnClickListener(new ViewOnClickListenerC42235Jzs(strA0C, this, 1));
        }
        String strA04 = ((C30841Pv) this.A06.get()).A04(C1QL.A16);
        A04(textViewA015, "FDID: ", strA04);
        if (strA04 != null) {
            textViewA015.setOnClickListener(new ViewOnClickListenerC42235Jzs(strA04, this, 1));
        }
        FbUserSession fbUserSession = this.A02;
        String str2 = fbUserSession != null ? ((FbUserSessionImpl) fbUserSession).A02 : "";
        A04(textViewA016, "User ID: ", str2);
        textViewA016.setOnClickListener(new ViewOnClickListenerC42235Jzs(str2, this, 1));
        C36881iW c36881iWA0b = C18N.A0b(c0m4);
        AnonymousClass066.A00(this.A02);
        String strA0F = c36881iWA0b.A0F(this.A03);
        A04(textViewA012, "Token Hash: ", strA0F);
        textViewA012.setOnClickListener(new ViewOnClickListenerC42235Jzs(strA0F, this, 1));
        String strA0E = C18N.A0b(c0m4).A0E(this.A03);
        A04(textViewA013, "Fast Token Hash: ", strA0E);
        textViewA013.setOnClickListener(new ViewOnClickListenerC42235Jzs(strA0E, this, 1));
        C36881iW c36881iWA0b2 = C18N.A0b(c0m4);
        C1O2 c1o22 = this.A03;
        C1BN.A0G(AbstractC272018e.A05(65552));
        A04(textViewA017, "Server fetch time: ", A02(C18N.A0Q(c36881iWA0b2.A01).Atr(C18N.A0S(C36881iW.A01(c1o22), "request_time"), 0) * 1000));
        long jA05 = C18N.A0b(c0m4).A05(this.A03);
        A04(textViewA018, "Client last (attempted) update time: ", A02(jA05));
        long jAtr = C18N.A0Q(C18N.A0b(c0m4).A01).Atr(C18N.A0S(C36881iW.A01(this.A03), "ttl"), 0) * 1000;
        A04(textViewA019, "Token fresh until: ", A02(jA05 + jAtr));
        A04(textViewA0110, "TTL: ", AbstractC70323Km.A00(jAtr));
        C36881iW c36881iWA0b3 = C18N.A0b(c0m4);
        AnonymousClass066.A00(this.A02);
        A04(textViewA0111, "Campaign ID: ", C19F.A03(C18N.A0S(C36881iW.A01(this.A03), "campaign"), C18N.A0Q(c36881iWA0b3.A01)));
        A04(textViewA0112, AnonymousClass000.A00(188), C18N.A0b(c0m4).A0I(C36881iW.A02(), ""));
        String strA0H = C18N.A0b(c0m4).A0H(this.A03, "");
        A04(textViewA0113, "Registration status: ", strA0H);
        textViewA0114.setText(AbstractC10760Rg.A0x("Carrier name: ", C18N.A0b(c0m4).A0G(this.A03, ""), " ID: ", C36881iW.A04(c0m4)));
        C28991He c28991HeA0N = C18O.A0N();
        C0M4 c0m42 = this.A07;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
        C28051Cd c28051CdA0T = C18N.A0T(c28991HeA0N.A09);
        C24750yX.A0G(c28051CdA0T, 1);
        A04(textViewA0115, "Stored MccMnc: ", ((C19F) fbSharedPreferencesA0Q).A3Y(c28051CdA0T, ""));
        int i = 0;
        textViewA0117.setText(AbstractC10760Rg.A1D("Unknown State: ", C18N.A0Q(c0m42).Ac7(C18N.A0T(c28991HeA0N.A0t), false)));
        if ("registered".equals(strA0H)) {
            textViewA0116.setVisibility(8);
        } else {
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(getContext(), null, 65552));
            A04(textViewA0116, "Unregistered Reason: ", C18N.A0b(c0m4).A0J(this.A03, ""));
            textViewA0116.setVisibility(0);
        }
        A04(textViewA0118, "MQTT Host: ", C19F.A03(C18N.A0S(C36881iW.A01(this.A03), "mqtt_host"), C18N.A0Q(C18N.A0b(c0m4).A01)));
        A04(textViewA0119, "FBNS Host: ", C19F.A03(C18N.A0S(C36881iW.A01(this.A03), "fbns_host"), C18N.A0Q(C18N.A0b(c0m4).A01)));
        String[] strArr = {"https://api.facebook.com/", "https://graph.facebook.com/", AbstractC93724aA.A00(86), "https://m.facebook.com/", "https://scontent.xx.fbcdn.net/"};
        StringBuilder sbA0k = AnonymousClass001.A0k();
        do {
            String str3 = strArr[i];
            JSE jseCss = ((L6W) this.A08.get()).Css(str3);
            C34159G9w c34159G9w = (C34159G9w) this.A09.get();
            String str4 = jseCss.A02 ? jseCss.A01 : jseCss.A00;
            String str5 = c34159G9w.A00(C0C4.A04(str4)) ? "008000" : "e83c3c";
            sbA0k.append(str3);
            sbA0k.append("  ->  ");
            sbA0k.append(StringFormatUtil.formatStrLocaleSafe("<font color=\"#%s\">%s</font>", str5, str4));
            sbA0k.append("<br/>");
            i++;
        } while (i < 5);
        String string = sbA0k.toString();
        if (string == null) {
            string = "";
        }
        textViewA0120.setText(Html.fromHtml(string));
        if (z) {
            textViewA0120.setVisibility(0);
        } else {
            textViewA0120.setVisibility(8);
        }
        C36881iW c36881iWA0b4 = C18N.A0b(c0m4);
        C1O2 c1o23 = this.A03;
        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c36881iWA0b4.A01);
        C28051Cd c28051CdA0S = C18N.A0S(C36881iW.A01(c1o23), "rewrite_rules");
        C24750yX.A0G(c28051CdA0S, 1);
        String strA3Y = ((C19F) fbSharedPreferencesA0Q2).A3Y(c28051CdA0S, "");
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552));
        this.A01 = C36881iW.A03(c36881iWA0b4, strA3Y);
        textViewA0121.addTextChangedListener(new C48777Nap(2, viewFindViewById, textViewA0122, this));
        A03(textViewA0122, null, this.A01);
        C36881iW c36881iWA0b5 = C18N.A0b(c0m4);
        AnonymousClass066.A00(this.A02);
        C1O2 c1o24 = this.A03;
        FbSharedPreferences fbSharedPreferencesA0Q3 = C18N.A0Q(c36881iWA0b5.A01);
        C28051Cd c28051CdA0S2 = C18N.A0S(C36881iW.A01(c1o24), "backup_rewrite_rules");
        C24750yX.A0G(c28051CdA0S2, 1);
        this.A00 = C36881iW.A03(c36881iWA0b5, ((C19F) fbSharedPreferencesA0Q3).A3Y(c28051CdA0S2, ""));
        textViewA0123.addTextChangedListener(new C48777Nap(3, viewFindViewById2, textViewA0124, this));
        A03(textViewA0124, null, this.A00);
        AnonymousClass066.A00(this.A02);
        C36881iW c36881iWA0b6 = C18N.A0b(c0m4);
        C1O2 c1o25 = this.A03;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c36881iWA0b6.A01.get();
        C28051Cd c28051Cd = (C28051Cd) C36881iW.A01(c1o25).A06("enabled_ui_features");
        C24750yX.A0G(c28051Cd, 1);
        ImmutableSet immutableSetA00 = AbstractC42361ta.A00(((C19F) fbSharedPreferences).A3Y(c28051Cd, ""));
        this.A04 = immutableSetA00;
        if (immutableSetA00.isEmpty()) {
            Toast.makeText(getContext(), "Error deserializing ui features", 0).show();
        } else {
            ArrayList arrayListA0v = AnonymousClass001.A0v(this.A04);
            Collections.sort(arrayListA0v, new C36851HeM(this, 5));
            A04(textViewA0125, " Features: \n", new Joiner("\n").join(arrayListA0v));
        }
        C0DX.A08(-157854974, iA02);
        return viewInflate;
    }
}
