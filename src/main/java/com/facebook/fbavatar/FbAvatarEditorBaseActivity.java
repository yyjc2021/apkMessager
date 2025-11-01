package com.facebook.fbavatar;

import android.content.Intent;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.fbavatar.navigation.NavigationParams;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC08940Hq;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC18130li;
import p000X.AbstractC21730s9;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36448HTg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC76793hO;
import p000X.AbstractC76803hP;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass473;
import p000X.C0DX;
import p000X.C0FX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C208359us;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28061Ce;
import p000X.C28231Dh;
import p000X.C34074G3k;
import p000X.C37774HxE;
import p000X.C42028Ju8;
import p000X.C44832L7p;
import p000X.C44B;
import p000X.C45208LZs;
import p000X.C46887MUt;
import p000X.C46939MXd;
import p000X.C47142Md2;
import p000X.C47712Mmx;
import p000X.C48122Mu7;
import p000X.C48392N2j;
import p000X.C48674NGj;
import p000X.C4AW;
import p000X.C50366OOc;
import p000X.C5U1;
import p000X.C64B;
import p000X.C6XW;
import p000X.C8I7;
import p000X.C91B;
import p000X.C95214d3;
import p000X.ECF;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC876245z;
import p000X.JPY;
import p000X.MGE;
import p000X.N1O;
import p000X.N2U;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class FbAvatarEditorBaseActivity extends FbFragmentActivity implements InterfaceC83863v3, C44B {
    public C48674NGj A00;
    public C42028Ju8 A02;
    public C208359us A04;
    public String A05;
    public String A06;
    public C46887MUt A07;
    public C47142Md2 A08;
    public C6XW A09;
    public C46939MXd A0A;
    public final C0K4 A0I = AnonymousClass016.A00(C0RG.A0C, new C50366OOc(this, 6));
    public final C273418w A0E = C273518x.A00(99751);
    public final C273418w A0B = C273518x.A00(131991);
    public final C273418w A0G = C273518x.A00(131380);
    public final C273418w A0C = C273518x.A00(147456);
    public final C273418w A0D = C273518x.A00(115607);
    public final C273418w A0F = C273318u.A00(147624);
    public final C273418w A0H = C273518x.A00(67689);
    public AvatarScubaLoggerParams A03 = new AvatarScubaLoggerParams(XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN);
    public final C47712Mmx A0J = new C47712Mmx(this);
    public MGE A01 = MGE.A04;
    public final C45208LZs A0K = new C45208LZs(this, 0);

    public static String A1A(BaseBundle baseBundle, String str, String str2) {
        String string = baseBundle.getString(str, XplatRemoteAsset.UNKNOWN);
        if (C24750yX.areEqual(string, XplatRemoteAsset.UNKNOWN)) {
            return str2;
        }
        C24750yX.A0F(string);
        C24750yX.A0G(string, 0);
        return string;
    }

    private final void A1B() throws C0FX {
        Bundle bundleA0B;
        if (isFinishing() || (bundleA0B = AbstractC22356AkH.A0B(this)) == null || !bundleA0B.getBoolean("is_request_from_sdk_login")) {
            return;
        }
        AbstractC21730s9.A00.A00(this, AbstractC76803hP.A03(), -1);
        finishActivity(2211);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public Integer A2j() {
        this.A0I.getValue();
        return C18N.A1X(C1CO.A03(), 72339992432676695L) ? C0RG.A00 : C0RG.A0C;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        ((AbstractC36448HTg) C273418w.A0D(this.A0H)).A08(this.A0K);
        this.A0I.getValue();
        if (C18N.A1X(C1CO.A03(), 72339094784442424L)) {
            ((C95214d3) C273418w.A0D(((C34074G3k) C273418w.A0D(this.A0E)).A01)).A0C();
        }
        C273418w.A0G(this.A0F);
        C48674NGj c48674NGj = this.A00;
        if (c48674NGj == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        c48674NGj.A00 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0127 A[PHI: r5
      0x0127: PHI (r5v8 java.lang.String) = 
      (r5v7 java.lang.String)
      (r5v9 java.lang.String)
      (r5v10 java.lang.String)
      (r5v11 java.lang.String)
      (r5v11 java.lang.String)
      (r5v12 java.lang.String)
     binds: [B:21:0x00fd, B:23:0x0105, B:25:0x010d, B:27:0x0114, B:31:0x0124, B:32:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0291  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String str;
        String str2;
        ImmutableList immutableListBuild;
        String str3;
        boolean zEquals;
        C48674NGj c48674NGj;
        this.A09 = (C6XW) AbstractC272018e.A07(this, 132832);
        this.A04 = (C208359us) AbstractC272018e.A05(66474);
        this.A08 = (C47142Md2) C28231Dh.A01(this, 132839);
        this.A0A = (C46939MXd) AbstractC272018e.A07(this, 132761);
        this.A02 = (C42028Ju8) C28231Dh.A01(this, 115562);
        this.A07 = (C46887MUt) C28231Dh.A01(this, 132824);
        this.A00 = (C48674NGj) C28231Dh.A01(this, 132825);
        ((AbstractC36448HTg) C273418w.A0D(this.A0H)).A09(this.A0K);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        window.setFlags(1024, 1024);
        super.A31(bundle);
        C6XW c6xw = this.A09;
        if (c6xw != null) {
            C0K4 c0k4 = this.A0I;
            FbUserSession fbUserSession = (FbUserSession) c0k4.getValue();
            C24750yX.A0G(fbUserSession, 0);
            C6XW.A00(c6xw).A03(fbUserSession, C5U1.A09, true);
            C42028Ju8 c42028Ju8 = this.A02;
            String str4 = "avatarScubaLogger";
            if (c42028Ju8 != null) {
                c42028Ju8.A08 = false;
                c42028Ju8.A02.A00 = C18O.A0e();
                Bundle bundleA0B = AbstractC22356AkH.A0B(this);
                String strA1A = XplatRemoteAsset.UNKNOWN;
                String strA1A2 = XplatRemoteAsset.UNKNOWN;
                String strA1A3 = XplatRemoteAsset.UNKNOWN;
                String strA1A4 = XplatRemoteAsset.UNKNOWN;
                if (bundleA0B != null) {
                    String string = bundleA0B.getString(AbstractC76793hO.A00(1));
                    if (string != null) {
                        strA1A = string;
                        strA1A2 = "qp_primary_action_click";
                    }
                    strA1A = A1A(bundleA0B, "surface", strA1A);
                    strA1A2 = A1A(bundleA0B, "mechanism", strA1A2);
                    strA1A3 = A1A(bundleA0B, "referrer_surface", XplatRemoteAsset.UNKNOWN);
                    strA1A4 = A1A(bundleA0B, "referrer_mechanism", XplatRemoteAsset.UNKNOWN);
                }
                AvatarScubaLoggerParams avatarScubaLoggerParams = new AvatarScubaLoggerParams(strA1A2, strA1A, strA1A4, strA1A3);
                this.A03 = avatarScubaLoggerParams;
                C42028Ju8 c42028Ju82 = this.A02;
                if (c42028Ju82 != null) {
                    c42028Ju82.A01 = avatarScubaLoggerParams;
                    C48674NGj c48674NGj2 = this.A00;
                    str4 = "navigationManager";
                    if (c48674NGj2 != null) {
                        Bundle bundleA0B2 = AbstractC22356AkH.A0B(this);
                        String str5 = "unspecified";
                        str = "unspecified";
                        if (bundleA0B2 != null) {
                            String string2 = bundleA0B2.getString(AbstractC76793hO.A00(84), "unspecified");
                            String str6 = "none";
                            if (!"none".equalsIgnoreCase(string2)) {
                                str6 = "profile_picture";
                                if (!"profile_picture".equalsIgnoreCase(string2)) {
                                    str6 = "share_to_feed";
                                    if (!"share_to_feed".equalsIgnoreCase(string2)) {
                                        str6 = "unspecified";
                                        if ("unspecified".equalsIgnoreCase(string2)) {
                                            str5 = str6;
                                        } else {
                                            str5 = "profile_upsell";
                                            if (!"profile_upsell".equalsIgnoreCase(string2)) {
                                                if ("close_all".equalsIgnoreCase(string2)) {
                                                    str6 = "close_all";
                                                }
                                                str5 = str6;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (str5.equals("share_to_feed")) {
                            str5 = str;
                        }
                        str = str5.equals("profile_picture") ? "unspecified" : str5;
                        String string3 = bundleA0B2 != null ? bundleA0B2.getString("redirect_url", null) : null;
                        Bundle bundleA0B3 = AbstractC22356AkH.A0B(this);
                        String strA0i = bundleA0B3 == null ? "" : AbstractC44810L6p.A0i(bundleA0B3, AbstractC76793hO.A00(521), "");
                        NavigationParams navigationParams = new NavigationParams();
                        navigationParams.A00 = strA0i;
                        navigationParams.A05 = false;
                        navigationParams.A01 = "";
                        navigationParams.A02 = "";
                        navigationParams.A03 = str;
                        navigationParams.A04 = string3;
                        navigationParams.A06 = false;
                        navigationParams.A07 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c48674NGj2.A02 = navigationParams;
                        Bundle bundleA0B4 = AbstractC22356AkH.A0B(this);
                        String str7 = "default";
                        if (bundleA0B4 != null) {
                            String string4 = bundleA0B4.getString("destination", "default");
                            String str8 = "stickers_list";
                            if (!"stickers_list".equalsIgnoreCase(string4)) {
                                str8 = "home_with_share_options";
                                if (!"home_with_share_options".equalsIgnoreCase(string4)) {
                                    str8 = "share_to_feed";
                                    if (!"share_to_feed".equalsIgnoreCase(string4)) {
                                        str8 = "profile_picture_flow";
                                        if (!"profile_picture_flow".equalsIgnoreCase(string4)) {
                                            str8 = "profile_upsell_flow";
                                            if (!"profile_upsell_flow".equalsIgnoreCase(string4)) {
                                                str8 = "editor";
                                                if (!"editor".equalsIgnoreCase(string4)) {
                                                    str8 = "default";
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            str7 = str8;
                        }
                        ((JPY) C273418w.A0D(this.A0D)).A00 = AnonymousClass001.A1S(getIntent().getStringExtra(AbstractC76793hO.A00(1)));
                        Bundle bundleA0B5 = AbstractC22356AkH.A0B(this);
                        this.A06 = bundleA0B5 != null ? bundleA0B5.getString("target_user_id", null) : null;
                        Bundle bundleA0B6 = AbstractC22356AkH.A0B(this);
                        this.A05 = bundleA0B6 != null ? bundleA0B6.getString("deeplink_url", null) : null;
                        View viewInflate = LayoutInflater.from(this).inflate(C01932._name_removed__res_0x7f1e01f7, (ViewGroup) null);
                        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                        setContentView(viewInflate);
                        Bundle bundleA0B7 = AbstractC22356AkH.A0B(this);
                        C24750yX.areEqual(bundleA0B7 != null ? bundleA0B7.getString("referrer_mechanism", XplatRemoteAsset.UNKNOWN) : null, "profile");
                        C6XW c6xw2 = this.A09;
                        if (c6xw2 != null) {
                            FbUserSession fbUserSession2 = (FbUserSession) c0k4.getValue();
                            if (bundleA0B7 != null && bundleA0B7.getString("surface") != null) {
                                C24750yX.areEqual(bundleA0B7.getString("surface", XplatRemoteAsset.UNKNOWN), "conversation_guide_cta");
                            }
                            C24750yX.A0G(fbUserSession2, 0);
                            C64B c64bA00 = C6XW.A00(c6xw2);
                            C28061Ce c28061Ce = C5U1.A0A;
                            c64bA00.A03(fbUserSession2, c28061Ce, C6XW.A00(c6xw2).A05(fbUserSession2, c28061Ce));
                            if (bundle == null) {
                                N2U n2u = (N2U) C273418w.A0D(this.A0B);
                                ((N1O) C273418w.A0D(n2u.A06)).A00 = ImmutableList.m410of();
                                n2u.A07.clear();
                                n2u.A01 = "";
                                n2u.A03 = false;
                                n2u.A00 = C48122Mu7.A04;
                                n2u.A02 = "";
                                C273418w.A0G(this.A0G);
                                if (BH4().A0X(R.id._name_removed__res_0x7f0b0811) != null) {
                                    C48674NGj c48674NGj3 = this.A00;
                                    if (c48674NGj3 != null) {
                                        C48674NGj.A00(c48674NGj3).A03(null);
                                        if (this.A04 == null) {
                                        }
                                    }
                                } else if (this.A04 == null) {
                                    BH4();
                                    switch (str7.hashCode()) {
                                        case -1307827859:
                                            str3 = "editor";
                                            zEquals = str7.equals(str3);
                                            if (!zEquals) {
                                                c48674NGj = this.A00;
                                                if (c48674NGj != null) {
                                                    c48674NGj.A04("default", this.A06, this.A05);
                                                    break;
                                                }
                                            } else {
                                                C48674NGj c48674NGj4 = this.A00;
                                                if (c48674NGj4 != null) {
                                                    c48674NGj4.A04(str7, this.A06, this.A05);
                                                    break;
                                                }
                                            }
                                            break;
                                        case -1042977307:
                                            str3 = "home_with_share_options";
                                            zEquals = str7.equals(str3);
                                            if (!zEquals) {
                                            }
                                            break;
                                        case 692348581:
                                            if (str7.equals("profile_picture_flow")) {
                                                C42028Ju8 c42028Ju83 = this.A02;
                                                if (c42028Ju83 == null) {
                                                    str4 = "avatarScubaLogger";
                                                    break;
                                                } else {
                                                    AvatarScubaLoggerParams avatarScubaLoggerParams2 = this.A03;
                                                    String str9 = avatarScubaLoggerParams2.A01;
                                                    String str10 = avatarScubaLoggerParams2.A00;
                                                    c42028Ju83.A07 = str9;
                                                    c42028Ju83.A06 = str10;
                                                    c48674NGj = this.A00;
                                                    if (c48674NGj != null) {
                                                    }
                                                }
                                            }
                                            break;
                                        case 1544803905:
                                            zEquals = str7.equals("default");
                                            if (!zEquals) {
                                            }
                                            break;
                                        case 2016485479:
                                            if (str7.equals("stickers_list")) {
                                                C48674NGj c48674NGj5 = this.A00;
                                                if (c48674NGj5 != null) {
                                                    Bundle bundleA0B8 = AbstractC22356AkH.A0B(this);
                                                    if (bundleA0B8 == null) {
                                                        immutableListBuild = ImmutableList.m410of();
                                                    } else {
                                                        ImmutableList.Builder builder = ImmutableList.builder();
                                                        ArrayList<String> stringArrayList = bundleA0B8.getStringArrayList("new_stickers_template_ids");
                                                        if (stringArrayList != null) {
                                                            builder.addAll(stringArrayList);
                                                        }
                                                        immutableListBuild = builder.build();
                                                    }
                                                    C24750yX.A0C(immutableListBuild);
                                                    int i = C24750yX.areEqual(this.A03.A03, "notification_new_stickers") ? 2 : 0;
                                                    C48392N2j c48392N2jA00 = C48674NGj.A00(c48674NGj5);
                                                    C37774HxE c37774HxE = new C37774HxE();
                                                    Bundle bundleA0G = C18N.A0G();
                                                    bundleA0G.putInt("source_location", i);
                                                    bundleA0G.putStringArrayList("new_stickers_template_ids", AnonymousClass001.A0v(immutableListBuild));
                                                    bundleA0G.putBoolean("show_exit_button", true);
                                                    c37774HxE.setArguments(bundleA0G);
                                                    c48392N2jA00.A02(c37774HxE, null, 1, false);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    str4 = "avatarEditorRtcSetup";
                                }
                            }
                            C273418w.A0G(this.A0C);
                            AbstractC165637oT.A12(FbInjector.A00());
                            if (C18N.A1X(C1CO.A08(), 36318724492245095L)) {
                                AbstractC93764aE.A0h();
                                if (C18N.A1X(C1CO.A08(), 36318724494735478L)) {
                                    C91B c91b = C91B.A06;
                                    C91B.A00(c91b);
                                    if (!c91b.A02 || (str2 = Build.CPU_ABI) == null || !AbstractC18130li.A0V(AbstractC76803hP.A0I(str2), BuildConfig.CPU_FILTERS, false)) {
                                        return;
                                    }
                                }
                                C44832L7p.A01(this, AbstractC93754aD.A10(), 46);
                                return;
                            }
                            return;
                        }
                        C24750yX.A0O("avatarUserPreferences");
                    }
                }
            }
            C24750yX.A0O(str4);
        } else {
            C24750yX.A0O("avatarUserPreferences");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A3F() throws C0FX {
        Integer num;
        String str;
        boolean z;
        Intent intentA03 = AbstractC76803hP.A03();
        int iA0D = AbstractC36436HSr.A0D(this.A01, 0);
        if (iA0D == 0) {
            num = C0RG.A00;
        } else if (iA0D == 1) {
            num = C0RG.A01;
        } else if (iA0D != 2) {
            if (iA0D != 3) {
                throw C18N.A16();
            }
            num = C0RG.A00;
        } else {
            num = C0RG.A0C;
        }
        switch (num.intValue()) {
            case 0:
                str = "NONE";
                break;
            case 1:
                str = "CREATE";
                break;
            default:
                str = "DELETE";
                break;
        }
        intentA03.putExtra("intent_extra_key_avatar_editor_result", str);
        if (num != C0RG.A01) {
            z = num == C0RG.A0C;
        }
        AbstractC21730s9.A00.A00(this, intentA03, z ? -1 : 0);
        C46887MUt c46887MUt = this.A07;
        if (c46887MUt != null) {
            Set set = c46887MUt.A05;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((C4AW) it.next()).dispose();
            }
            set.clear();
        }
        if (this.A04 != null) {
            AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A0I.getValue();
            C24750yX.A0G(anonymousClass473, 0);
            ((C8I7) C1C7.A05(anonymousClass473, 66475)).A07 = false;
        }
        A1B();
    }

    public final void A3G() {
        A3F();
        super.onBackPressed();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return this.A03.A01;
    }

    @Override // p000X.C44B
    public Map Ail() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Map map = ((N2U) C273418w.A0D(this.A0B)).A07;
        int i = 0;
        String[] strArrA1b = C18N.A1b(AbstractC12100Xa.A0j(map.keySet()), 0);
        ArrayList arrayListA1D = AbstractC16250gj.A1D(Arrays.copyOf(strArrA1b, strArrA1b.length));
        String[] strArrA1b2 = C18N.A1b(AbstractC12100Xa.A0j(map.values()), 0);
        ArrayList arrayListA1D2 = AbstractC16250gj.A1D(Arrays.copyOf(strArrA1b2, strArrA1b2.length));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{");
        int size = arrayListA1D.size();
        while (i < size) {
            sbA0k.append("\"");
            sbA0k.append(AbstractC44810L6p.A0t(arrayListA1D, i));
            sbA0k.append("\": \"");
            sbA0k.append(AbstractC44810L6p.A0t(arrayListA1D2, i));
            sbA0k.append("\"");
            sbA0k.append(i == ECF.A06(arrayListA1D) ? "\n" : ",\n");
            i++;
        }
        sbA0k.append("}");
        AbstractC93744aC.A1M(sbA0k, "Avatar Config", mapA0w);
        return mapA0w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws C0FX {
        AbstractC08940Hq.A00(this);
        C48674NGj c48674NGj = this.A00;
        if (c48674NGj == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(this.A0I.getValue(), 0);
        List listA11 = AbstractC22353AkE.A11(C48392N2j.A00(C48674NGj.A00(c48674NGj)));
        Object obj = null;
        if (listA11 != null) {
            Iterator it = listA11.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next != null) {
                    obj = next;
                    break;
                }
            }
            Fragment fragment = (Fragment) obj;
            if (fragment != 0 && fragment.isVisible() && (fragment instanceof InterfaceC876245z) && ((InterfaceC876245z) fragment).Bqr()) {
                return;
            }
        }
        A1B();
        A3G();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-331404759);
        super.onPause();
        if (this.A08 == null) {
            C24750yX.A0O("shareToFeedPostEventsReceiver");
            throw C0RU.createAndThrow();
        }
        C0DX.A07(-2092391383, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-810232070);
        super.onResume();
        if (this.A08 == null) {
            C24750yX.A0O("shareToFeedPostEventsReceiver");
            throw C0RU.createAndThrow();
        }
        this.A0I.getValue();
        C0DX.A07(912889742, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-669696604);
        super.onStart();
        if (this.A04 == null) {
            C24750yX.A0O("avatarEditorRtcSetup");
            throw C0RU.createAndThrow();
        }
        ((C8I7) C1C7.A05(AbstractC165617oR.A0i(this.A0I.getValue()), 66475)).A07 = true;
        C0DX.A07(-1538805809, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(669975034);
        super.onStop();
        if (this.A04 == null) {
            C24750yX.A0O("avatarEditorRtcSetup");
            throw C0RU.createAndThrow();
        }
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A0I.getValue();
        C24750yX.A0G(anonymousClass473, 0);
        ((C8I7) C1C7.A05(anonymousClass473, 66475)).A07 = false;
        C0DX.A07(-1408377402, iA00);
    }
}
