package com.facebook.quicksilver.webviewservice;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC08940Hq;
import p000X.AbstractC125515vV;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC203609l5;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41811Jo4;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC57862iU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C02P;
import p000X.C06T;
import p000X.C0C4;
import p000X.C0CS;
import p000X.C0DK;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C2FW;
import p000X.C34143G8v;
import p000X.C42373K5b;
import p000X.C44996LIr;
import p000X.C45230LaI;
import p000X.C48645NEf;
import p000X.C49Y;
import p000X.C53F;
import p000X.C53G;
import p000X.C53V;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC40079Izt;
import p000X.EnumC40081Izv;
import p000X.EnumC41571rt;
import p000X.EnumC46568MFv;
import p000X.EnumC46642MIy;
import p000X.EnumC46648MKa;
import p000X.HTF;
import p000X.JB9;
import p000X.JYR;
import p000X.K4Z;
import p000X.LFk;
import p000X.LgZ;
import p000X.MKO;
import p000X.N0K;
import p000X.SY2;
import p000X.ViewOnClickListenerC48815NbS;
import p000X.ViewOnClickListenerC48816NbT;

/* loaded from: classes9.dex */
public class QuicksilverSandboxConsentBottomSheetActivity extends FbFragmentActivity {
    public static final CallerContext A0Q = CallerContext.A0B("QuicksilverSandboxConsentBottomSheetActivity");
    public Handler A00;
    public EnumC46642MIy A01;
    public FbUserSession A02;
    public C49Y A03;
    public EnumC46568MFv A04;
    public C0M4 A05;
    public Boolean A06;
    public Boolean A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public GlyphView A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final N0K A0N;
    public final C0M4 A0O;
    public final C0M4 A0M = AbstractC36439HSu.A0Q();
    public final C0M4 A0P = C271818c.A00(131979);

    public QuicksilverSandboxConsentBottomSheetActivity() {
        Boolean boolA0g = C18N.A0g();
        this.A06 = boolA0g;
        this.A01 = EnumC46642MIy.STANDARD;
        this.A07 = boolA0g;
        this.A0K = C271818c.A00(115091);
        this.A0O = C271818c.A00(16437);
        this.A0L = C271818c.A00(132785);
        String str = this.A08;
        this.A0N = new N0K(MKO.SBX_ONBOARDING, str == null ? ConstantsKt.CAMERA_ID_FRONT : str);
        this.A05 = C271818c.A00(131141);
    }

    private JB9 A1A(View view) {
        JYR jyrA00 = AbstractC41811Jo4.A00(AbstractC22352AkD.A0L(this));
        jyrA00.A01 = this;
        jyrA00.A03 = view;
        jyrA00.A06 = new C42373K5b(this, 5);
        JB9 jb9A01 = jyrA00.A01(A0Q);
        jb9A01.A02();
        return jb9A01;
    }

    private C44996LIr A1B(EnumC46648MKa enumC46648MKa, String str) {
        this.A0N.A00(enumC46648MKa, "impression");
        return new C44996LIr(enumC46648MKa, this, str, 1);
    }

    public static void A1C(Drawable drawable, C0DK c0dk, FbTextView fbTextView) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            drawable.setColorFilter(EnumC41571rt.A1O.lightModeFallBackColorInt, PorterDuff.Mode.SRC_IN);
            c0dk.A04(" ", "[icon]", new Object[]{new ImageSpan(drawable, 2)}, 33);
            AbstractC36439HSu.A1E(fbTextView);
            AbstractC44813L6s.A0t(fbTextView, c0dk);
        }
    }

    private void A1D(View view) {
        View viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b1477);
        View viewFindViewById3 = view.findViewById(R.id._name_removed__res_0x7f0b1479);
        ThreadTileView threadTileView = (ThreadTileView) view.findViewById(R.id._name_removed__res_0x7f0b11c9);
        ImageView imageViewA0k = AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b0451);
        this.A0J = (GlyphView) view.findViewById(R.id._name_removed__res_0x7f0b11c8);
        this.A0L.get();
        C1BN.A09();
        if (C18N.A1X(C1CO.A08(), 36311088086977203L) && (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b05a9)) != null) {
            viewFindViewById.setVisibility(0);
            ViewOnClickListenerC48815NbS.A01(viewFindViewById, this, 56);
        }
        if (viewFindViewById2 == null || viewFindViewById3 == null || threadTileView == null || imageViewA0k == null || this.A0H == null) {
            finish();
            return;
        }
        EnumC46568MFv enumC46568MFv = (!this.A06.booleanValue() || this.A0D == null || this.A0E == null) ? EnumC46568MFv.A04 : EnumC46568MFv.A03;
        viewFindViewById2.setBackground(AbstractC203609l5.A00(C0CS.A00(this, 8.0f), AbstractC22353AkE.A03(this, EnumC41571rt.A08)));
        threadTileView.A01(((C34143G8v) C28231Dh.A01(getBaseContext(), 100068)).A00(C0C4.A04(this.A0H), ImmutableList.builder().build()));
        imageViewA0k.setImageDrawable(((K4Z) this.A0K.get()).A03(this, SY2.A5P));
        viewFindViewById2.setClickable(true);
        ViewOnClickListenerC48816NbT.A00(viewFindViewById2, this, view, 42);
        A1E(view, enumC46568MFv, this, "FRIENDS_AND_MUTUAL_GAME_PLAYERS", null, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A1E(View view, EnumC46568MFv enumC46568MFv, QuicksilverSandboxConsentBottomSheetActivity quicksilverSandboxConsentBottomSheetActivity, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        TextView textViewA0D;
        int i;
        String string;
        K4Z k4z;
        SY2 sy2;
        Drawable drawableA05;
        boolean zA1X = AbstractC93744aC.A1X(quicksilverSandboxConsentBottomSheetActivity.A04, enumC46568MFv);
        boolean z = enumC46568MFv == EnumC46568MFv.A02 && !(str2 == null && str3 == null);
        if (zA1X || z) {
            TextView textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b1479);
            ThreadTileView threadTileView = (ThreadTileView) view.findViewById(R.id._name_removed__res_0x7f0b11c9);
            if (textViewA0D2 != null && threadTileView != null) {
                if (str2 != null) {
                    quicksilverSandboxConsentBottomSheetActivity.A0B = str2;
                }
                if (str3 != null) {
                    quicksilverSandboxConsentBottomSheetActivity.A0C = str3;
                }
                if (enumC46568MFv == EnumC46568MFv.A04) {
                    str4 = quicksilverSandboxConsentBottomSheetActivity.A0G;
                    str5 = quicksilverSandboxConsentBottomSheetActivity.A0H;
                } else if (enumC46568MFv == EnumC46568MFv.A03) {
                    str4 = quicksilverSandboxConsentBottomSheetActivity.A0D;
                    str5 = quicksilverSandboxConsentBottomSheetActivity.A0E;
                } else {
                    str4 = quicksilverSandboxConsentBottomSheetActivity.A0B;
                    str5 = quicksilverSandboxConsentBottomSheetActivity.A0C;
                }
                String[] strArr = {str4, str5};
                String str7 = strArr[0];
                String str8 = strArr[1];
                textViewA0D2.setText(str7);
                threadTileView.A01(((C34143G8v) C28231Dh.A01(quicksilverSandboxConsentBottomSheetActivity.getBaseContext(), 100068)).A00(C0C4.A04(str8), ImmutableList.builder().build()));
                str6 = quicksilverSandboxConsentBottomSheetActivity.A0I;
                if (str6 != null || !str6.equals(str)) {
                    textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b1478);
                    if (textViewA0D != null) {
                        C0DK c0dkA0M = AbstractC44812L6r.A0M(quicksilverSandboxConsentBottomSheetActivity);
                        c0dkA0M.A03(quicksilverSandboxConsentBottomSheetActivity.getString(2132031328));
                        boolean zA1G = quicksilverSandboxConsentBottomSheetActivity.A1G();
                        int iHashCode = str.hashCode();
                        switch (iHashCode) {
                            case -595646709:
                                if (str.equals("ONLY_ME")) {
                                    i = 2132031329;
                                    string = quicksilverSandboxConsentBottomSheetActivity.getString(i);
                                    break;
                                }
                                string = "";
                                break;
                            case -291702466:
                                if (str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                                    i = 2132031327;
                                    if (zA1G) {
                                        i = 2132023588;
                                    }
                                    string = quicksilverSandboxConsentBottomSheetActivity.getString(i);
                                    break;
                                }
                                string = "";
                                break;
                            case 117888373:
                                if (str.equals("FRIENDS")) {
                                    i = 2132031326;
                                    if (zA1G) {
                                        i = 2132023587;
                                    }
                                    string = quicksilverSandboxConsentBottomSheetActivity.getString(i);
                                    break;
                                }
                                string = "";
                                break;
                            case 1064604011:
                                if (str.equals("EVERYONE")) {
                                    i = 2132031330;
                                    string = quicksilverSandboxConsentBottomSheetActivity.getString(i);
                                    break;
                                }
                                string = "";
                                break;
                            default:
                                string = "";
                                break;
                        }
                        c0dkA0M.A04(string, "[privacy_setting]", new Object[0], 33);
                        AbstractC44813L6s.A0t(textViewA0D, c0dkA0M);
                        GlyphView glyphView = quicksilverSandboxConsentBottomSheetActivity.A0J;
                        if (glyphView != null) {
                            switch (iHashCode) {
                                case -595646709:
                                    if (str.equals("ONLY_ME")) {
                                        k4z = (K4Z) quicksilverSandboxConsentBottomSheetActivity.A0K.get();
                                        sy2 = SY2.AFv;
                                        drawableA05 = k4z.A05(quicksilverSandboxConsentBottomSheetActivity, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                        break;
                                    }
                                    drawableA05 = null;
                                    break;
                                case -291702466:
                                    if (str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                                        k4z = (K4Z) quicksilverSandboxConsentBottomSheetActivity.A0K.get();
                                        sy2 = SY2.A9L;
                                        drawableA05 = k4z.A05(quicksilverSandboxConsentBottomSheetActivity, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                        break;
                                    }
                                    drawableA05 = null;
                                    break;
                                case 117888373:
                                    if (str.equals("FRIENDS")) {
                                        k4z = (K4Z) quicksilverSandboxConsentBottomSheetActivity.A0K.get();
                                        sy2 = SY2.A9H;
                                        drawableA05 = k4z.A05(quicksilverSandboxConsentBottomSheetActivity, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                        break;
                                    }
                                    drawableA05 = null;
                                    break;
                                case 1064604011:
                                    if (str.equals("EVERYONE")) {
                                        k4z = (K4Z) quicksilverSandboxConsentBottomSheetActivity.A0K.get();
                                        sy2 = SY2.AAH;
                                        drawableA05 = k4z.A05(quicksilverSandboxConsentBottomSheetActivity, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                        break;
                                    }
                                    drawableA05 = null;
                                    break;
                                default:
                                    drawableA05 = null;
                                    break;
                            }
                            glyphView.setImageDrawable(drawableA05);
                        }
                    }
                }
                quicksilverSandboxConsentBottomSheetActivity.A04 = enumC46568MFv;
                quicksilverSandboxConsentBottomSheetActivity.A0I = str;
                return;
            }
        } else {
            str6 = quicksilverSandboxConsentBottomSheetActivity.A0I;
            if (str6 != null) {
            }
            textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b1478);
            if (textViewA0D != null) {
            }
        }
        quicksilverSandboxConsentBottomSheetActivity.finish();
    }

    public static void A1F(EnumC46648MKa enumC46648MKa, QuicksilverSandboxConsentBottomSheetActivity quicksilverSandboxConsentBottomSheetActivity, String str) {
        if (quicksilverSandboxConsentBottomSheetActivity.A04 == null || quicksilverSandboxConsentBottomSheetActivity.A0I == null) {
            quicksilverSandboxConsentBottomSheetActivity.finish();
            return;
        }
        Handler handler = quicksilverSandboxConsentBottomSheetActivity.A00;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        quicksilverSandboxConsentBottomSheetActivity.A0N.A00(enumC46648MKa, str);
        ((C48645NEf) quicksilverSandboxConsentBottomSheetActivity.A0P.get()).A00(quicksilverSandboxConsentBottomSheetActivity.A04.toString());
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, quicksilverSandboxConsentBottomSheetActivity.A08, "app_id");
        C06T.A00(c06tA0Q, quicksilverSandboxConsentBottomSheetActivity.A04.toString(), "login_profile_type");
        C06T.A00(c06tA0Q, quicksilverSandboxConsentBottomSheetActivity.A0I, "app_visibility_option");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(LgZ.class, "InstantGameSandboxEnrollmentWithUserPreferenceMutation", null, "data", "fbandroid", 2117115513, 384, 4105779363L, 4105779363L, false, true));
        FbUserSession fbUserSession = quicksilverSandboxConsentBottomSheetActivity.A02;
        AnonymousClass066.A00(fbUserSession);
        ListenableFuture listenableFutureA04 = C1O9.A02(fbUserSession).A04(c99824lLA02);
        C1E6.A0C(quicksilverSandboxConsentBottomSheetActivity.A0O, LFk.A00(quicksilverSandboxConsentBottomSheetActivity, 46), listenableFutureA04);
    }

    private boolean A1G() {
        if (this.A01 != EnumC46642MIy.HORIZON_AVATAR_REWARDS) {
            return false;
        }
        this.A0L.get();
        C18P.A0v();
        return C18N.A1X(C1CO.A03(), 72341723304959536L);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public Integer A2j() {
        return C0RG.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0314 A[PHI: r4 r5
      0x0314: PHI (r4v1 X.JB9) = (r4v0 X.JB9), (r4v0 X.JB9), (r4v3 X.JB9) binds: [B:52:0x02d3, B:53:0x02d5, B:33:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r5v1 android.view.View) = (r5v0 android.view.View), (r5v0 android.view.View), (r5v4 android.view.View) binds: [B:52:0x02d3, B:53:0x02d5, B:33:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009c  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        View viewA06;
        final JB9 jb9A1A;
        TextView textViewA0D;
        C0DK c0dk;
        super.A31(bundle);
        this.A02 = AbstractC36438HSt.A0Z(this);
        this.A03 = (C49Y) AbstractC93734aB.A12(this);
        Intent intent = getIntent();
        this.A08 = intent.getStringExtra("app_id");
        this.A0G = intent.getStringExtra("real_profile_name");
        this.A0H = intent.getStringExtra("real_profile_picture_url");
        this.A0B = intent.getStringExtra("gaming_profile_name");
        this.A0C = intent.getStringExtra("gaming_profile_picture_url");
        this.A06 = Boolean.valueOf(intent.getBooleanExtra("should_show_horizon_profile", false));
        String stringExtra = intent.getStringExtra("zero_permission_onboarding_flow");
        this.A01 = stringExtra != null ? EnumC46642MIy.valueOf(stringExtra) : EnumC46642MIy.STANDARD;
        this.A0D = intent.getStringExtra("horizon_profile_name");
        this.A0E = intent.getStringExtra("horizon_profile_picture_url");
        this.A0F = intent.getStringExtra("sbx_onboarding_learn_more_cta_redirect_url");
        this.A0A = intent.getStringExtra("sbx_onboarding_game_privacy_cta_redirect_url");
        this.A09 = intent.getStringExtra("sbx_onboarding_eu_resident_disclosure_cta_redirect_url");
        this.A07 = Boolean.valueOf(intent.getBooleanExtra("sbx_onboarding_show_eu_resident_disclosure_cta", false));
        C0M4 c0m4 = this.A05;
        if ((c0m4 == null || c0m4.get() != C02P.A0Q) && !A1G()) {
            if (this.A01 != EnumC46642MIy.HORIZON_AVATAR_REWARDS) {
                this.A0L.get();
                if (!C18N.A1X(ECJ.A0S(), 36320429595836768L)) {
                    if (A1G()) {
                        View viewA062 = AbstractC44810L6p.A06(getLayoutInflater(), C01932._name_removed__res_0x7f1e0285);
                        A1A(viewA062);
                        View viewFindViewById = viewA062.findViewById(R.id._name_removed__res_0x7f0b09f2);
                        String str = this.A0E;
                        if (str != null && viewFindViewById != null) {
                            Uri uriA04 = C0C4.A04(str);
                            C53G c53gA0E = AbstractC165607oQ.A0E();
                            ((HTF) c53gA0E).A05 = C53V.A05;
                            AbstractC1286864n.A01(uriA04, viewFindViewById, new C53F(c53gA0E), A0Q);
                        }
                        FbTextView fbTextViewA0z = AbstractC36435HSq.A0z(viewA062, R.id._name_removed__res_0x7f0b07e8);
                        if (fbTextViewA0z == null) {
                            finish();
                        } else {
                            String string = getString(2132023585);
                            C0DK c0dkA0M = AbstractC44812L6r.A0M(this);
                            c0dkA0M.A03(string);
                            Drawable drawableA01 = AbstractC125515vV.A01(getDrawable(C01892.fb_ic_instant_article_circle_filled_16));
                            if (drawableA01 instanceof C2FW) {
                                C2FW c2fw = (C2FW) drawableA01;
                                if (c2fw.A0A()) {
                                    A1C(drawableA01, c0dkA0M, fbTextViewA0z);
                                } else {
                                    AbstractC36439HSu.A1E(fbTextViewA0z);
                                    AbstractC44813L6s.A0t(fbTextViewA0z, c0dkA0M);
                                    c2fw.A0C(new C45230LaI(drawableA01, c0dkA0M, this, fbTextViewA0z, 1));
                                    Resources resources = getResources();
                                    C24750yX.A0G(resources, 0);
                                    AbstractC57862iU.A00(resources, AbstractC57862iU.A00, C01892.fb_ic_instant_article_circle_filled_16);
                                }
                            }
                        }
                        A1D(viewA062);
                        TextView textViewA0D2 = ECF.A0D(viewA062, R.id._name_removed__res_0x7f0b042f);
                        if (textViewA0D2 == null) {
                            finish();
                        } else {
                            C0DK c0dkA0M2 = AbstractC44812L6r.A0M(this);
                            c0dkA0M2.A03(getString(2132023584));
                            c0dkA0M2.A04(getString(2132023586), "[game_privacy_cta]", new Object[]{A1B(EnumC46648MKa.GAMING_PRIVACY_CTA, this.A0A)}, 33);
                            SpannableString spannableStringA00 = c0dkA0M2.A00();
                            AbstractC36439HSu.A1E(textViewA0D2);
                            textViewA0D2.setText(spannableStringA00);
                        }
                    } else {
                        AnonymousClass066.A00(this.A02);
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36320429595771231L);
                        LayoutInflater layoutInflater = getLayoutInflater();
                        if (zA1X) {
                            viewA06 = AbstractC44810L6p.A06(layoutInflater, C01932._name_removed__res_0x7f1e06a5);
                            jb9A1A = A1A(viewA06);
                            FbTextView fbTextViewA0z2 = AbstractC36435HSq.A0z(viewA06, R.id._name_removed__res_0x7f0b07e8);
                            if (fbTextViewA0z2 != null) {
                                String string2 = getString(2132031325);
                                C0DK c0dkA0M3 = AbstractC44812L6r.A0M(this);
                                c0dkA0M3.A03(string2);
                                c0dkA0M3.A04(getString(2132031324), "[cta]", new Object[]{A1B(EnumC46648MKa.HEXBOLT_STATEMENT_LEARN_MORE_CTA, this.A0F)}, 33);
                                Drawable drawableA012 = AbstractC125515vV.A01(getDrawable(C01892.fb_ic_instant_article_circle_filled_16));
                                if (drawableA012 instanceof C2FW) {
                                    C2FW c2fw2 = (C2FW) drawableA012;
                                    if (c2fw2.A0A()) {
                                        A1C(drawableA012, c0dkA0M3, fbTextViewA0z2);
                                    } else {
                                        AbstractC36439HSu.A1E(fbTextViewA0z2);
                                        AbstractC44813L6s.A0t(fbTextViewA0z2, c0dkA0M3);
                                        c2fw2.A0C(new C45230LaI(drawableA012, c0dkA0M3, this, fbTextViewA0z2, 0));
                                        Resources resources2 = getResources();
                                        C24750yX.A0G(resources2, 0);
                                        AbstractC57862iU.A00(resources2, AbstractC57862iU.A00, C01892.fb_ic_instant_article_circle_filled_16);
                                    }
                                }
                            } else {
                                finish();
                            }
                            A1D(viewA06);
                            textViewA0D = ECF.A0D(viewA06, R.id._name_removed__res_0x7f0b042f);
                            if (textViewA0D != null) {
                                finish();
                            } else {
                                boolean zBooleanValue = this.A07.booleanValue();
                                Resources resources3 = getResources();
                                if (zBooleanValue) {
                                    c0dk = new C0DK(resources3);
                                    c0dk.A03(getString(2132031321));
                                    c0dk.A04(getString(2132031319), "[game_privacy_cta]", new Object[]{A1B(EnumC46648MKa.GAMING_PRIVACY_CTA, this.A0A)}, 33);
                                    c0dk.A04(getString(2132031322), "[eu_resident_disclosure_cta]", new Object[]{A1B(EnumC46648MKa.EU_RESIDENT_DISCLOSURE_CTA, this.A09)}, 33);
                                } else {
                                    c0dk = new C0DK(resources3);
                                    c0dk.A03(getString(2132031320));
                                    c0dk.A04(getString(2132031319), "[game_privacy_cta]", new Object[]{A1B(EnumC46648MKa.GAMING_PRIVACY_CTA, this.A0A)}, 33);
                                }
                                SpannableString spannableStringA002 = c0dk.A00();
                                AbstractC36439HSu.A1E(textViewA0D);
                                textViewA0D.setText(spannableStringA002);
                            }
                            this.A0L.get();
                            if (C18N.A1X(ECJ.A0S(), 36311088087042740L)) {
                                Handler handler = new Handler();
                                this.A00 = handler;
                                handler.postDelayed(new Runnable() { // from class: X.OCC
                                    public static final String __redex_internal_original_name = "QuicksilverSandboxConsentBottomSheetActivity$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        QuicksilverSandboxConsentBottomSheetActivity quicksilverSandboxConsentBottomSheetActivity = this;
                                        jb9A1A.A01();
                                        QuicksilverSandboxConsentBottomSheetActivity.A1F(EnumC46648MKa.MAIN_ONBOARDING_VIEW, quicksilverSandboxConsentBottomSheetActivity, "auto_dismiss");
                                    }
                                }, 10000L);
                            }
                        } else {
                            viewA06 = AbstractC44810L6p.A06(layoutInflater, C01932._name_removed__res_0x7f1e06a4);
                            jb9A1A = A1A(viewA06);
                            K4Z k4z = (K4Z) C272118f.A01(115091);
                            ImageView imageViewA0k = AbstractC36435HSq.A0k(viewA06, R.id._name_removed__res_0x7f0b027d);
                            TextView textViewA0D3 = ECF.A0D(viewA06, R.id._name_removed__res_0x7f0b07e8);
                            if (imageViewA0k != null && textViewA0D3 != null) {
                                String string3 = getString(2132031323);
                                imageViewA0k.setImageDrawable(k4z.A03(this, SY2.ABU));
                                C0DK c0dkA0M4 = AbstractC44812L6r.A0M(this);
                                c0dkA0M4.A03(string3);
                                c0dkA0M4.A04(getString(2132031324), "[cta]", new Object[]{A1B(EnumC46648MKa.HEXBOLT_STATEMENT_LEARN_MORE_CTA, this.A0F)}, 33);
                                SpannableString spannableStringA003 = c0dkA0M4.A00();
                                AbstractC36439HSu.A1E(textViewA0D3);
                                textViewA0D3.setText(spannableStringA003);
                            }
                            A1D(viewA06);
                            textViewA0D = ECF.A0D(viewA06, R.id._name_removed__res_0x7f0b042f);
                            if (textViewA0D != null) {
                            }
                            this.A0L.get();
                            if (C18N.A1X(ECJ.A0S(), 36311088087042740L)) {
                            }
                        }
                    }
                }
            }
            EnumC46568MFv enumC46568MFv = (!this.A06.booleanValue() || this.A0D == null || this.A0E == null) ? EnumC46568MFv.A04 : EnumC46568MFv.A03;
            AbstractC272018e.A05(82939);
            String.valueOf(this.A01);
            String.valueOf(enumC46568MFv);
        }
        this.A0N.A00(EnumC46648MKa.MAIN_ONBOARDING_VIEW, "impression");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        Handler handler = this.A00;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
