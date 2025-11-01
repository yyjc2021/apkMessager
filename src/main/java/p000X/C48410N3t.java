package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.N3t */
/* loaded from: classes9.dex */
public final class C48410N3t {
    public OYB A00;
    public NMD A01;
    public final Context A02;
    public final C273418w A03;
    public final NH0 A04;
    public final LJU A05;
    public final FbUserSession A06;

    public C48410N3t(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A02 = context;
        this.A03 = C273518x.A00(132785);
        this.A04 = ((C47838Mp9) C28231Dh.A01(context, 132801)).A00;
        final LJU lju = new LJU(context, null, 0);
        lju.A05 = C271818c.A00(132785);
        lju.A06 = C271818c.A00(132789);
        lju.A0F = true;
        lju.A03 = AbstractC36435HSq.A0s(499);
        lju.A00 = context;
        lju.A04 = ECF.A0U(context, 132782);
        View.inflate(lju.getContext(), C01932._name_removed__res_0x7f1e06a6, lju);
        lju.A01 = (ViewGroup) lju.findViewById(R.id._name_removed__res_0x7f0b1268);
        lju.A02 = AbstractC36435HSq.A0k(lju, R.id._name_removed__res_0x7f0b1508);
        lju.A07 = AbstractC22352AkD.A0R(lju, R.id._name_removed__res_0x7f0b0144);
        lju.A09 = AbstractC22352AkD.A0R(lju, R.id._name_removed__res_0x7f0b170b);
        LithoView lithoViewA0R = AbstractC22352AkD.A0R(lju, R.id._name_removed__res_0x7f0b1509);
        lju.A08 = lithoViewA0R;
        lju.A0E = true;
        lju.A0D = false;
        if (lithoViewA0R != null) {
            C1GB c1gbA00 = ((C27402CuP) C28231Dh.A01(context.getApplicationContext(), 115102)).A00(AbstractC22352AkD.A0L(context), new InterfaceC30090E8c() { // from class: X.Nyl
                @Override // p000X.InterfaceC30090E8c
                public final void Bp4() {
                    LJU lju2 = lju;
                    InterfaceC50540OXo interfaceC50540OXo = lju2.A0A;
                    if (interfaceC50540OXo != null) {
                        interfaceC50540OXo.CVR();
                    } else {
                        lju2.A0D = AnonymousClass001.A0K();
                    }
                }
            });
            lju.A0E = false;
            lithoViewA0R.A10(c1gbA00);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = lju;
    }

    public final void A00() {
        NMD nmd = this.A01;
        if (nmd != null) {
            synchronized (nmd) {
                nmd.A03 = true;
                nmd.A07();
            }
        }
    }

    public final void A01() {
        NMD nmd = this.A01;
        if (nmd != null) {
            ValueAnimator valueAnimator = nmd.A00;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            synchronized (nmd) {
                nmd.A06 = true;
                nmd.A07();
            }
            nmd.A02.C7N();
        }
    }

    public final void A02() {
        NMD nmd = this.A01;
        if (nmd != null) {
            if (C48290Myh.A00(nmd.A0D)) {
                C48215Mw4 c48215Mw4 = nmd.A0G.A09;
                NP2 np2A01 = NMD.A01(nmd);
                ImmutableList immutableList = c48215Mw4 == null ? null : c48215Mw4.A0N;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("permissions", new JSONArray((Collection) immutableList).toString());
                np2A01.A0C(EnumC46668MKu.A0c, mapA0w);
            }
            nmd.A02.By5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x00f8 A[Catch: all -> 0x01fb, TryCatch #3 {, blocks: (B:98:0x0001, B:100:0x0007, B:102:0x000b, B:104:0x000f, B:106:0x003b, B:107:0x0040, B:108:0x004c, B:109:0x004f, B:136:0x00f8, B:138:0x0103, B:137:0x00fe, B:110:0x0053, B:112:0x0057, B:116:0x006a, B:118:0x007d, B:120:0x0085, B:123:0x008b, B:125:0x00a4, B:127:0x00aa, B:130:0x00ba, B:115:0x0068, B:131:0x00d0, B:133:0x00da, B:134:0x00e1, B:139:0x0125, B:141:0x0129, B:175:0x01f4, B:179:0x01f8, B:142:0x012a, B:144:0x0138, B:146:0x0149, B:148:0x014f, B:150:0x0153, B:152:0x0159, B:155:0x0171, B:157:0x0177, B:159:0x017d, B:166:0x01bb, B:168:0x01d4, B:174:0x01f1, B:163:0x01aa, B:160:0x0196, B:162:0x01a3, B:161:0x019d, B:169:0x01e0, B:171:0x01e9, B:173:0x01ed), top: B:187:0x0001, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00fe A[Catch: all -> 0x01fb, TryCatch #3 {, blocks: (B:98:0x0001, B:100:0x0007, B:102:0x000b, B:104:0x000f, B:106:0x003b, B:107:0x0040, B:108:0x004c, B:109:0x004f, B:136:0x00f8, B:138:0x0103, B:137:0x00fe, B:110:0x0053, B:112:0x0057, B:116:0x006a, B:118:0x007d, B:120:0x0085, B:123:0x008b, B:125:0x00a4, B:127:0x00aa, B:130:0x00ba, B:115:0x0068, B:131:0x00d0, B:133:0x00da, B:134:0x00e1, B:139:0x0125, B:141:0x0129, B:175:0x01f4, B:179:0x01f8, B:142:0x012a, B:144:0x0138, B:146:0x0149, B:148:0x014f, B:150:0x0153, B:152:0x0159, B:155:0x0171, B:157:0x0177, B:159:0x017d, B:166:0x01bb, B:168:0x01d4, B:174:0x01f1, B:163:0x01aa, B:160:0x0196, B:162:0x01a3, B:161:0x019d, B:169:0x01e0, B:171:0x01e9, B:173:0x01ed), top: B:187:0x0001, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01d4 A[Catch: all -> 0x01f6, TryCatch #2 {, blocks: (B:142:0x012a, B:144:0x0138, B:146:0x0149, B:148:0x014f, B:150:0x0153, B:152:0x0159, B:155:0x0171, B:157:0x0177, B:159:0x017d, B:166:0x01bb, B:168:0x01d4, B:174:0x01f1, B:163:0x01aa, B:160:0x0196, B:162:0x01a3, B:161:0x019d, B:169:0x01e0, B:171:0x01e9, B:173:0x01ed), top: B:185:0x012a, outer: #3, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01e9 A[Catch: all -> 0x01f6, TryCatch #2 {, blocks: (B:142:0x012a, B:144:0x0138, B:146:0x0149, B:148:0x014f, B:150:0x0153, B:152:0x0159, B:155:0x0171, B:157:0x0177, B:159:0x017d, B:166:0x01bb, B:168:0x01d4, B:174:0x01f1, B:163:0x01aa, B:160:0x0196, B:162:0x01a3, B:161:0x019d, B:169:0x01e0, B:171:0x01e9, B:173:0x01ed), top: B:185:0x012a, outer: #3, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A03() {
        NP2 np2A01;
        String str;
        Uri uriA04;
        MJ3 mj3;
        LJU lju;
        String str2;
        Context contextA0D;
        NMD m0f;
        NMD nmd;
        NH0 nh0 = this.A04;
        C48215Mw4 c48215Mw4 = nh0.A09;
        if (c48215Mw4 != null && (mj3 = c48215Mw4.A0B) != null) {
            MJ3 mj32 = MJ3.SANDBOX_ONBOARDING;
            if (mj3 == mj32) {
                Context context = this.A02;
                lju = this.A05;
                OYB oyb = this.A00;
                NPR npr = (NPR) C273418w.A0D(this.A03);
                M0I m0i = new M0I(context, oyb, nh0, lju);
                m0i.A02 = false;
                m0i.A00 = C271818c.A00(131979);
                if (!((C48412N3v) C272118f.A01(132789)).A0H) {
                    M0I.A00(m0i.A0C, m0i);
                }
                m0i.A01 = npr;
                ((NMD) m0i).A02.Cwt(new Nz5(m0i, lju));
                nmd = m0i;
            } else if (mj3 == MJ3.SANDBOX_NEW_GAME_NOTICE) {
                Context context2 = this.A02;
                lju = this.A05;
                M0G m0g = new M0G(context2, this.A00, nh0, lju);
                C48215Mw4 c48215Mw42 = nh0.A09;
                InterfaceC50615ObV interfaceC50615ObV = c48215Mw42 == null ? null : c48215Mw42.A0D;
                C48412N3v c48412N3v = (C48412N3v) C272118f.A01(132789);
                QuicksilverWebviewService quicksilverWebviewServiceA00 = c48412N3v.A00();
                m0g.A00 = quicksilverWebviewServiceA00;
                nmd = m0g;
                if (!c48412N3v.A0H) {
                    AbstractC272018e.A05(148108);
                    if (c48215Mw42 == null || (str2 = c48215Mw42.A0f) == null) {
                        str2 = "";
                    }
                    final C46937MXb c46937MXb = new C46937MXb();
                    c46937MXb.A00 = new N0K(MKO.SBX_NEW_GAME_LOADING, str2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context2);
                    Context context3 = m0g.A0C;
                    if (quicksilverWebviewServiceA00 == null || !quicksilverWebviewServiceA00.A0E() || (contextA0D = ((C1GO) C272118f.A01(65725)).A0D()) == null) {
                        contextA0D = context3;
                    }
                    AbstractC41110JcJ.A00(contextA0D, fbUserSessionA0N, new C49345NmV(c46937MXb, 1), new C49346NmW(c46937MXb, 2), interfaceC50615ObV, new Runnable() { // from class: X.O8o
                        public static final String __redex_internal_original_name = "QuicksilverSandboxNewGameStartScreenControllerHandler$$ExternalSyntheticLambda2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            c46937MXb.A00();
                        }
                    });
                    nmd = m0g;
                }
            } else {
                MJ3 mj33 = MJ3.NONE;
                Context context4 = this.A02;
                lju = this.A05;
                OYB oyb2 = this.A00;
                if (mj3 == mj33) {
                    m0f = new M0F(context4, oyb2, nh0, lju);
                    this.A01 = m0f;
                    lju.A0C = mj3 != mj32 ? new NzO() : new C42640KFj();
                    lju.A0C.BU7(lju.getContext(), (FrameLayout) lju.findViewById(R.id._name_removed__res_0x7f0b0935), lju.A09, lju.A07, lju.A0A, (C48412N3v) lju.A06.get());
                } else {
                    final M0H m0h = new M0H(context4, oyb2, nh0, lju);
                    m0h.A00 = new C49358Nmi(m0h);
                    m0h.A01 = new E78() { // from class: X.Nmk
                        @Override // p000X.E78
                        public final void DIb(int i) {
                            OYB oyb3 = ((NMD) m0h).A01;
                            if (oyb3 != null) {
                                oyb3.DIc(i);
                            }
                        }
                    };
                    nmd = m0h;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            m0f = nmd;
            this.A01 = m0f;
            lju.A0C = mj3 != mj32 ? new NzO() : new C42640KFj();
            lju.A0C.BU7(lju.getContext(), (FrameLayout) lju.findViewById(R.id._name_removed__res_0x7f0b0935), lju.A09, lju.A07, lju.A0A, (C48412N3v) lju.A06.get());
        }
        NMD nmd2 = this.A01;
        if (nmd2 != null) {
            synchronized (nmd2) {
                NMD.A02(nmd2);
                nmd2.A09 = true;
                NH0 nh02 = nmd2.A0G;
                C48215Mw4 c48215Mw43 = nh02.A09;
                if (c48215Mw43 != null) {
                    String str3 = c48215Mw43.A0o;
                    String str4 = c48215Mw43.A0n;
                    String str5 = c48215Mw43.A0k;
                    boolean z = c48215Mw43.A0v;
                    boolean zA1W = C18O.A1W(c48215Mw43.A0A, EnumC46636MIs.HORIZON);
                    if (c48215Mw43.A09 == EnumC25981CMb.LANDSCAPE && !nh02.A0P && !Platform.stringIsNullOrEmpty(str4)) {
                        nmd2.A0E.get();
                        C1BN.A09();
                        if (C18N.A1X(C1CO.A08(), 36311964217774240L)) {
                            str3 = str4;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            uriA04 = C0C4.A04(str3);
                        } catch (NullPointerException unused) {
                            np2A01 = NMD.A01(nmd2);
                            str = "Invalid splash URL received with NPE: %s";
                            np2A01.A0J("quicksilver_view_error", StringFormatUtil.formatStrLocaleSafe(str, str3));
                            NMD.A01(nmd2).A0J("quicksilver_view_error", StringFormatUtil.formatStrLocaleSafe("Invalid splash URL received: %s", str3));
                            if (z) {
                                nmd2.A0E.get();
                                C18P.A0v();
                                if (!C18N.A1V(C1DO.A0A, C1CO.A03(), 72341723304435244L)) {
                                }
                                AbstractC44812L6r.A1F(nmd2.A0C);
                                if (nmd2.A09) {
                                    nmd2.A05();
                                }
                            }
                            nmd2.A07 = false;
                            AbstractC44812L6r.A1F(nmd2.A0C);
                            if (nmd2.A09) {
                            }
                        } catch (SecurityException unused2) {
                            np2A01 = NMD.A01(nmd2);
                            str = "Invalid splash URL received with Security Exception: %s";
                            np2A01.A0J("quicksilver_view_error", StringFormatUtil.formatStrLocaleSafe(str, str3));
                            NMD.A01(nmd2).A0J("quicksilver_view_error", StringFormatUtil.formatStrLocaleSafe("Invalid splash URL received: %s", str3));
                            if (z) {
                            }
                            nmd2.A07 = false;
                            AbstractC44812L6r.A1F(nmd2.A0C);
                            if (nmd2.A09) {
                            }
                        }
                        if (uriA04 != null) {
                            LJU lju2 = nmd2.A02;
                            C53G c53gA0E = AbstractC165607oQ.A0E();
                            ((HTF) c53gA0E).A0B = true;
                            AbstractC1286864n.A01(uriA04, lju2.A02, new C53F(c53gA0E), LJU.A0I);
                        } else {
                            NMD.A01(nmd2).A0J("quicksilver_view_error", StringFormatUtil.formatStrLocaleSafe("Invalid splash URL received: %s", str3));
                        }
                        if (z && str5 != null) {
                            nmd2.A0E.get();
                            C18P.A0v();
                            if (!C18N.A1V(C1DO.A0A, C1CO.A03(), 72341723304435244L)) {
                                LJU lju3 = nmd2.A02;
                                lju3.A0G = str5;
                                lju3.A0F = AbstractC22353AkE.A0q(zA1W);
                                nmd2.A07 = true;
                            }
                        }
                        nmd2.A07 = false;
                    }
                }
                AbstractC44812L6r.A1F(nmd2.A0C);
                if (nmd2.A09 && nmd2.A0B) {
                    nmd2.A05();
                }
            }
        }
    }

    public final synchronized void A04() {
        NMD nmd = this.A01;
        if (nmd != null) {
            synchronized (nmd) {
                nmd.A0B = true;
                if (nmd.A09) {
                    nmd.A05();
                }
            }
        }
    }

    public final synchronized void A05(OYB oyb) {
        Context context;
        int i;
        this.A00 = oyb;
        C0M4 c0m4 = this.A03.A00;
        c0m4.get();
        if (NPR.A05()) {
            c0m4.get();
            C1BN.A09();
            f = C18N.A1X(C1CO.A08(), 36311964218298535L) ? 1.0f : 0.3f;
            context = this.A02;
            i = C01872._name_removed__res_0x7f18000c;
        } else {
            context = this.A02;
            i = C01872._name_removed__res_0x7f180238;
        }
        ColorDrawable colorDrawable = new ColorDrawable(context.getColor(i));
        LJU lju = this.A05;
        lju.A02.setAlpha(f);
        lju.A01.setBackground(colorDrawable);
    }
}
