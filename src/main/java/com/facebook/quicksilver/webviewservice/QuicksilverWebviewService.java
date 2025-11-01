package com.facebook.quicksilver.webviewservice;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverWebViewParams;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10200Or;
import p000X.AbstractC10760Rg;
import p000X.AbstractC19000nL;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC40275J7u;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47357Mgm;
import p000X.AbstractC47513Mja;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass071;
import p000X.C02P;
import p000X.C02S;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C104794vW;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1CI;
import p000X.C1CO;
import p000X.C1Vd;
import p000X.C23416B7l;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28231Dh;
import p000X.C37343HoH;
import p000X.C40294J8p;
import p000X.C40340JAj;
import p000X.C40965JZu;
import p000X.C41717JmN;
import p000X.C41721JmR;
import p000X.C41724JmU;
import p000X.C41911Jra;
import p000X.C43Z;
import p000X.C45007LJn;
import p000X.C45008LJq;
import p000X.C45907LmD;
import p000X.C46938MXc;
import p000X.C46952MXu;
import p000X.C47151MdE;
import p000X.C47367Mgw;
import p000X.C47838Mp9;
import p000X.C47979MrU;
import p000X.C48177MvN;
import p000X.C48201Mvq;
import p000X.C48215Mw4;
import p000X.C48322MzG;
import p000X.C48352Mzq;
import p000X.C48382N1l;
import p000X.C48407N3n;
import p000X.C48410N3t;
import p000X.C48412N3v;
import p000X.C48738NPt;
import p000X.C49151Nhb;
import p000X.C49772Nyb;
import p000X.C49783Nym;
import p000X.C49787Nyq;
import p000X.C49789Nys;
import p000X.C4GG;
import p000X.C8IE;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECJ;
import p000X.EnumC25981CMb;
import p000X.EnumC46668MKu;
import p000X.HTL;
import p000X.InterfaceC058803j;
import p000X.InterfaceC50558OYn;
import p000X.InterfaceC50565OYz;
import p000X.InterfaceC89084Dk;
import p000X.J5d;
import p000X.L0J;
import p000X.LID;
import p000X.MJ1;
import p000X.MJ3;
import p000X.MJD;
import p000X.MRJ;
import p000X.MVQ;
import p000X.MX0;
import p000X.MXX;
import p000X.N1m;
import p000X.N36;
import p000X.N3O;
import p000X.N6M;
import p000X.NFN;
import p000X.NFY;
import p000X.NH0;
import p000X.NMD;
import p000X.NP2;
import p000X.NPR;
import p000X.NQ6;
import p000X.NjB;
import p000X.Nq4;
import p000X.NzE;
import p000X.NzI;
import p000X.NzK;
import p000X.OF8;
import p000X.OX0;

/* loaded from: classes9.dex */
public final class QuicksilverWebviewService extends Service implements InterfaceC50565OYz, InterfaceC058803j {
    public Intent A01;
    public Messenger A02;
    public ContextThemeWrapper A03;
    public ViewGroup A04;
    public ViewGroup A05;
    public ViewGroup A06;
    public DialogInterfaceC37358Hog A07;
    public DialogInterfaceC37358Hog A08;
    public C8IE A0A;
    public C48410N3t A0B;
    public NFN A0C;
    public C48382N1l A0D;
    public NH0 A0E;
    public NQ6 A0F;
    public C40965JZu A0G;
    public C48177MvN A0H;
    public C46938MXc A0I;
    public N3O A0J;
    public QuicksilverIntentExtras A0K;
    public C40294J8p A0L;
    public C48201Mvq A0M;
    public C47367Mgw A0N;
    public C45008LJq A0O;
    public C48738NPt A0P;
    public C45007LJn A0Q;
    public NFY A0R;
    public MVQ A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public JSONObject A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public Messenger A0a;
    public C47151MdE A0b;
    public boolean A0c;
    public final AnonymousClass071 A1D = new AnonymousClass071();
    public final C273418w A0h = C27791Ba.A00(this, 115290);
    public final C273418w A0l = C27791Ba.A00(this, 115100);
    public final C273418w A0p = C27791Ba.A00(this, 132801);
    public final C273418w A0v = AbstractC44813L6s.A0G();
    public final C273418w A0g = C273518x.A00(65725);
    public final C273418w A0u = C27791Ba.A00(this, 132797);
    public final C273418w A0t = C27791Ba.A00(this, 115637);
    public final C273418w A11 = C27791Ba.A00(this, 132680);
    public final C273418w A0q = C27791Ba.A00(this, 115416);
    public final C273418w A12 = C27791Ba.A00(this, 132782);
    public final C273418w A1A = C27791Ba.A00(this, 132795);
    public final C273418w A0x = C27791Ba.A00(this, 132566);
    public final C273418w A14 = C27791Ba.A00(this, 132816);
    public final C273418w A0w = C273318u.A00(498);
    public final C273418w A0f = AbstractC93734aB.A0W();
    public final C273418w A0y = C273318u.A00(83224);
    public final C273418w A15 = C273518x.A00(132818);
    public final C273418w A0z = C273318u.A00(132796);
    public final C273418w A1B = C273318u.A00(65780);
    public final C273418w A19 = C273518x.A00(16711);
    public final C273418w A0r = C273518x.A00(32861);
    public final C273418w A10 = C273518x.A00(132781);
    public int A00 = 1;
    public MXX A09 = (MXX) C28231Dh.A01(this, 132784);
    public final C273418w A18 = C273318u.A00(132793);
    public final C273418w A0m = C273318u.A00(115311);
    public final C273418w A13 = C27791Ba.A00(this, 132780);
    public final C273418w A1E = C273518x.A00(132789);
    public final C273418w A0o = C273518x.A00(65574);
    public final C273418w A17 = C27791Ba.A00(this, 132803);
    public final C273418w A0e = C27791Ba.A00(this, 115101);
    public final C273418w A0k = AbstractC93734aB.A0d();
    public final C273418w A0i = C27791Ba.A00(this, 115097);
    public final C273418w A0s = C27791Ba.A00(this, 132692);
    public final C273418w A16 = C273318u.A00(32928);
    public final C273418w A0j = C273518x.A00(66262);
    public final C273418w A0n = C273518x.A00(131140);
    public final AtomicBoolean A1F = AbstractC93744aC.A10();
    public final L0J A0d = new Nq4(this);
    public final OX0 A1C = new NzI(this);

    public static final C48412N3v A00(QuicksilverWebviewService quicksilverWebviewService) {
        return (C48412N3v) C273418w.A0D(quicksilverWebviewService.A1E);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(QuicksilverWebviewService quicksilverWebviewService) {
        String strA0U;
        MVQ mvq;
        C48215Mw4 c48215Mw4;
        String str;
        NH0 nh0 = quicksilverWebviewService.A0E;
        if (nh0 != null) {
            strA0U = nh0.A0F;
            if (strA0U == null) {
                strA0U = nh0.A0N;
            }
            if (strA0U == null) {
            }
            mvq = quicksilverWebviewService.A0S;
            if (mvq != null) {
                String str2 = mvq.A01;
                if (strA0U == null) {
                    return null;
                }
                if (str2 != null) {
                    try {
                        Uri uriA0C = AbstractC44812L6r.A0C(strA0U);
                        if (uriA0C != null) {
                            Uri.Builder builderBuildUpon = uriA0C.buildUpon();
                            builderBuildUpon.appendQueryParameter("payload", str2);
                            strA0U = AbstractC44811L6q.A0U(builderBuildUpon);
                            return strA0U;
                        }
                    } catch (NullPointerException e) {
                        NP2.A04((NP2) C273418w.A0D(quicksilverWebviewService.A12), "Error appending json payload to url", e);
                        return strA0U;
                    }
                }
            }
            return strA0U;
        }
        strA0U = null;
        if (nh0 == null || (c48215Mw4 = nh0.A09) == null || (str = c48215Mw4.A0f) == null) {
            ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0J("async_share_failure", "No link or game ID could be found for share url");
        } else {
            strA0U = AbstractC10760Rg.A0Z("https://fb.gg/play/", str);
        }
        mvq = quicksilverWebviewService.A0S;
        if (mvq != null) {
        }
        return strA0U;
    }

    private final void A02() {
        int i;
        C48215Mw4 c48215Mw4;
        NH0 nh0 = this.A0E;
        EnumC25981CMb enumC25981CMb = (nh0 == null || (c48215Mw4 = nh0.A09) == null) ? null : c48215Mw4.A09;
        if (EnumC25981CMb.PORTRAIT == enumC25981CMb) {
            i = 1;
        } else if (EnumC25981CMb.LANDSCAPE != enumC25981CMb) {
            return;
        } else {
            i = 11;
        }
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(FbUserSession fbUserSession, C48215Mw4 c48215Mw4, QuicksilverWebviewService quicksilverWebviewService) {
        C48410N3t c48410N3t;
        boolean z;
        C23416B7l c23416B7lA0w;
        C23416B7l c23416B7lA0w2;
        String str;
        ImmutableList immutableListA00;
        NH0 nh0;
        C48215Mw4 c48215Mw42;
        C48215Mw4 c48215Mw43;
        NH0 nh02;
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A07();
        int i = c48215Mw4.A06;
        if (i != 0) {
            ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0I("instance_id", String.valueOf(i));
        }
        if (c48215Mw4.A0w) {
            ((C48407N3n) C273418w.A0D(quicksilverWebviewService.A0x)).A02(fbUserSession, quicksilverWebviewService.A1C, new NzK(quicksilverWebviewService));
        }
        if (c48215Mw4.A0B == MJ3.SANDBOX_ONBOARDING && (nh02 = quicksilverWebviewService.A0E) != null) {
            nh02.A0Q = true;
        }
        NQ6 nq6 = quicksilverWebviewService.A0F;
        if (nq6 != null) {
            nq6.A0G();
        }
        C48410N3t c48410N3t2 = quicksilverWebviewService.A0B;
        if (c48410N3t2 != null) {
            c48410N3t2.A03();
        }
        ((C41721JmR) C273418w.A0D(quicksilverWebviewService.A11)).A03(fbUserSession);
        String str2 = c48215Mw4.A0f;
        NH0 nh03 = quicksilverWebviewService.A0E;
        if (nh03 == null) {
            c48410N3t = quicksilverWebviewService.A0B;
            if (c48410N3t != null) {
                c48410N3t.A00();
            }
        } else {
            N36 n36 = nh03.A0B;
            if (n36 == null || n36.A00() == MJ1.SOLO || str2 == null) {
                nh03.A08(null);
                c48410N3t = quicksilverWebviewService.A0B;
                if (c48410N3t != null) {
                }
            } else {
                C48382N1l c48382N1l = quicksilverWebviewService.A0D;
                if (c48382N1l != null) {
                    c48382N1l.A00(fbUserSession, new C49783Nym(quicksilverWebviewService, 3), n36, str2);
                }
            }
        }
        if (quicksilverWebviewService.A0E() || quicksilverWebviewService.A0F()) {
            quicksilverWebviewService.A02();
            return;
        }
        Intent intentA0E = C18N.A0E(quicksilverWebviewService, QuicksilverWebViewActivity.class);
        intentA0E.addFlags(335544320);
        QuicksilverWebViewParams quicksilverWebViewParams = new QuicksilverWebViewParams();
        quicksilverWebViewParams.A08 = str2;
        quicksilverWebViewParams.A09 = c48215Mw4.A0h;
        C0M4 c0m4 = quicksilverWebviewService.A0v.A00;
        c0m4.get();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            C1BN.A0G(AbstractC272018e.A05(65552));
            JSONArray jSONArray = new JSONArray(C18N.A0v(C1CO.A08(), 36874038033711384L));
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                C18N.A1L(jSONArray.get(i2), arrayListA0t);
            }
        } catch (JSONException e) {
            AbstractC19000nL.A04("QuicksilverMobileConfig", "Failed to parse allowlist domains for game URL", e);
        }
        quicksilverWebViewParams.A0D = arrayListA0t;
        c0m4.get();
        quicksilverWebViewParams.A0C = NPR.A00();
        NH0 nh04 = quicksilverWebviewService.A0E;
        if (nh04 == null || (c48215Mw43 = nh04.A09) == null) {
            z = false;
        } else {
            boolean z2 = c48215Mw43.A0x;
            z = true;
            if (!z2) {
            }
        }
        quicksilverWebViewParams.A0I = z;
        if (nh04 != null && nh04.A09 != null) {
            quicksilverWebViewParams.A0J = ((quicksilverWebviewService.getApplicationInfo().flags & 2) == 0 && ((nh0 = quicksilverWebviewService.A0E) == null || (c48215Mw42 = nh0.A09) == null || !c48215Mw42.A0y)) ? false : true;
            quicksilverWebviewService.A02();
        }
        quicksilverWebViewParams.A03 = quicksilverWebviewService.getString(2132023013);
        quicksilverWebViewParams.A02 = quicksilverWebviewService.getString(2132023016);
        quicksilverWebViewParams.A04 = quicksilverWebviewService.getString(2132023017);
        quicksilverWebViewParams.A05 = quicksilverWebviewService.getString(2132031333);
        quicksilverWebViewParams.A01 = quicksilverWebviewService.getString(2132031288);
        quicksilverWebViewParams.A00 = quicksilverWebviewService.A00;
        quicksilverWebViewParams.A0K = true;
        quicksilverWebViewParams.A0F = c48215Mw4.A0i != null;
        InterfaceC89084Dk interfaceC89084Dk = (InterfaceC89084Dk) C273418w.A0D(quicksilverWebviewService.A0j);
        ArrayList arrayListA0t2 = null;
        if (interfaceC89084Dk != null && (str = interfaceC89084Dk.Ax1().mSessionCookiesString) != null && (immutableListA00 = ((C43Z) C273418w.A0D(quicksilverWebviewService.A16)).A00(str)) != null) {
            arrayListA0t2 = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(immutableListA00);
            while (c4ggA0e.hasNext()) {
                C18N.A1L(c4ggA0e.next(), arrayListA0t2);
            }
        }
        quicksilverWebViewParams.A0E = arrayListA0t2;
        quicksilverWebViewParams.A06 = c48215Mw4.A0g;
        quicksilverWebViewParams.A07 = c48215Mw4.A0b;
        C45907LmD c45907LmD = c48215Mw4.A0C;
        quicksilverWebViewParams.A0A = (c45907LmD == null || (c23416B7lA0w2 = c45907LmD.A0w()) == null) ? null : c23416B7lA0w2.A0t(-1891164985);
        quicksilverWebViewParams.A0B = (c45907LmD == null || (c23416B7lA0w = c45907LmD.A0w()) == null) ? null : c23416B7lA0w.A0t(-867963657);
        c0m4.get();
        quicksilverWebViewParams.A0G = NPR.A02();
        intentA0E.putExtra("webview_params_intent", quicksilverWebViewParams);
        QuicksilverIntentExtras quicksilverIntentExtras = quicksilverWebviewService.A0K;
        if (quicksilverIntentExtras != null) {
            intentA0E.putExtra("quicksilver_intent", quicksilverIntentExtras);
        }
        AbstractC10200Or.A09(quicksilverWebviewService, intentA0E);
    }

    public static final void A04(QuicksilverWebviewService quicksilverWebviewService, String str) {
        String str2;
        String str3;
        if (str == null || str.length() == 0) {
            str = A01(quicksilverWebviewService);
        }
        if (str == null) {
            MVQ mvq = quicksilverWebviewService.A0S;
            if (mvq == null) {
                return;
            }
            String str4 = mvq.A03;
            str2 = str4 != null ? str4 : "";
            str3 = "There was an error while opening the share dialog";
        } else {
            NH0 nh0 = quicksilverWebviewService.A0E;
            if (nh0 != null && nh0.A09 != null) {
                AbstractC272018e.A05(147497);
                return;
            }
            MVQ mvq2 = quicksilverWebviewService.A0S;
            if (mvq2 == null) {
                return;
            }
            String str5 = mvq2.A03;
            str2 = str5 != null ? str5 : "";
            str3 = "Game information is null while opening the share dialog";
        }
        quicksilverWebviewService.Cmi(str2, str3, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        N6M.A01("Exception when trying to close overlay dialog activity", A00(quicksilverWebviewService).A08);
        C40965JZu c40965JZu = quicksilverWebviewService.A0G;
        if (c40965JZu != null) {
            c40965JZu.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C37343HoH A05(Context context) {
        boolean z;
        String strValueOf;
        C48215Mw4 c48215Mw4;
        String str;
        C24750yX.A0G(context, 0);
        QuicksilverIntentExtras quicksilverIntentExtras = this.A0K;
        if (quicksilverIntentExtras == null || (str = quicksilverIntentExtras.A0I) == null) {
            z = false;
        } else {
            z = true;
            if (!str.equals("COPLAY")) {
            }
        }
        C37343HoH c37343HoH = new C37343HoH(context);
        c37343HoH.A06 = z;
        C37343HoH.A00(c37343HoH);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        if (this.A0W == null) {
            N6M.A01("Exception when trying to close overlay dialog activity", A00(this).A06);
            return null;
        }
        this.A0L = ((HTL) C273418w.A0D(this.A0w)).A1I(fbUserSessionA0K, c37343HoH);
        NH0 nh0 = this.A0E;
        ImmutableList immutableList = (nh0 == null || (c48215Mw4 = nh0.A09) == null) ? null : c48215Mw4.A0M;
        try {
            JSONObject jSONObject = this.A0W;
            strValueOf = String.valueOf(jSONObject != null ? jSONObject.getString("dialog_type") : null);
        } catch (JSONException e) {
            NP2.A04((NP2) C273418w.A0D(this.A12), "Error getting dialog type in renderNTDialogView", e);
            strValueOf = "";
        }
        C40294J8p c40294J8p = this.A0L;
        if (c40294J8p != null) {
            c40294J8p.A01(fbUserSessionA0K, (AbstractC40275J7u) C273418w.A0D(this.A0l), new NzE(fbUserSessionA0K, this), immutableList, strValueOf, String.valueOf(this.A0W), this.A0V);
        }
        this.A0V = null;
        this.A0W = null;
        return c37343HoH;
    }

    public final void A06() {
        NH0 nh0;
        J5d j5d;
        if (((C46952MXu) C273418w.A0D(this.A1A)).A04 || (nh0 = this.A0E) == null || nh0.A09 == null) {
            return;
        }
        C273418w.A0G(this.A0v);
        C1BN.A09();
        if (C18N.A1X(C1CO.A08(), 36320429594329422L) || (j5d = ((C41724JmU) C273418w.A0D(this.A0h)).A0G) == null || j5d.A00 == null || !AbstractC44812L6r.A1Y(this.A1F)) {
            return;
        }
        ((C41717JmN) C273418w.A0D(this.A0i)).A00();
        C18P.A0v();
        C273418w.A0G(this.A0l);
    }

    public final void A07() {
        NH0 nh0;
        if (((C46952MXu) C273418w.A0D(this.A1A)).A04) {
            return;
        }
        try {
            QuicksilverIntentExtras quicksilverIntentExtras = this.A0K;
            if ((quicksilverIntentExtras == null || !quicksilverIntentExtras.A0T || this.A01 != null || !this.A1F.compareAndSet(false, true) || (nh0 = this.A0E) == null || nh0.A09 == null) && this.A0X) {
                this.A1F.compareAndSet(false, true);
            }
        } catch (Exception e) {
            ((NP2) C273418w.A0D(this.A12)).A0L("exception_message", AbstractC10760Rg.A1C("Redirection failed w/ exception ", e), e);
        }
    }

    public final void A08() {
        C18P.A0v();
        N6M.A01("Exception when trying to close overlay dialog activity", A00(this).A05);
        String str = this.A0U;
        if (str != null) {
            Cmi(str, "The player dismissed the dialog", "USER_INPUT");
            this.A0U = null;
        }
    }

    public final void A09() {
        QuicksilverIntentExtras quicksilverIntentExtras;
        NH0 nh0 = this.A0E;
        if (nh0 != null) {
            nh0.A07(C0RG.A01);
        }
        ((C41721JmR) C273418w.A0D(this.A11)).A02();
        NQ6 nq6 = this.A0F;
        if (nq6 != null) {
            CvB(MJD.A03, nq6.A0F());
        }
        A00(this).A02();
        ((NP2) C273418w.A0D(this.A12)).A0A(EnumC46668MKu.A0L);
        C49151Nhb c49151Nhb = (C49151Nhb) C273418w.A0D(this.A10);
        Integer num = C0RG.A0N;
        C24750yX.A0G(num, 0);
        c49151Nhb.A03 = num;
        ((NP2) C273418w.A0D(this.A12)).A0A(EnumC46668MKu.A0B);
        if (((NjB) C273418w.A0D(this.A17)).A03() && !A0E() && !A0F() && ((quicksilverIntentExtras = this.A0K) == null || (!quicksilverIntentExtras.A0O && !quicksilverIntentExtras.A0N))) {
            A0C(null, C0RG.A01, null);
        }
        C273418w.A0G(this.A0v);
        C1BN.A09();
        int iA00 = C1Vd.A00(AbstractC47513Mja.A00, C1CO.A08(), 0);
        if (iA00 > 0) {
            ((C46952MXu) C273418w.A0D(this.A1A)).A00(iA00);
        }
    }

    public final synchronized void A0A() {
        N3O n3o;
        C48215Mw4 c48215Mw4;
        if ((A0E() || A0F()) && !this.A0c && (n3o = this.A0J) != null && this.A02 != null) {
            String strA00 = n3o.A00();
            if ("SUPPORTED".equals(strA00) || "USER_CAN_ONLY_PLAY_ON_FB".equals(strA00)) {
                Bundle bundleA0G = C18N.A0G();
                NH0 nh0 = this.A0E;
                if (nh0 != null && (c48215Mw4 = nh0.A09) != null) {
                    bundleA0G.putString("game_uri", c48215Mw4.A0h);
                }
                A0B(bundleA0G, MJD.A02);
            } else {
                A0B(null, MJD.A02);
            }
            this.A0c = true;
        }
    }

    public final void A0B(Bundle bundle, MJD mjd) {
        NH0 nh0;
        String string;
        if (this.A02 != null) {
            Message messageObtain = Message.obtain();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("type", mjd);
            if (bundle != null) {
                bundleA0G.putParcelable("content", bundle);
                FbUserSession fbUserSessionA0K = C18P.A0K();
                C0M4 c0m4 = this.A0v.A00;
                c0m4.get();
                if (C18N.A1X(C1CO.A0A(fbUserSessionA0K), 36311088085535409L) && (((nh0 = this.A0E) == null || !nh0.A0P) && (string = bundle.getString("data")) != null)) {
                    try {
                        JSONObject jSONObjectA18 = C18N.A18(string);
                        c0m4.get();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        try {
                            JSONArray jSONArray = new JSONArray(C18N.A0v(ECJ.A0S(), 36874038039019804L));
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                C18N.A1L(jSONArray.get(i), arrayListA0t);
                            }
                        } catch (JSONException e) {
                            AbstractC19000nL.A04("QuicksilverMobileConfig", "Failed to parse sensitive field list", e);
                        }
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            if (jSONObjectA18.has(AnonymousClass001.A0h(it))) {
                                ((NP2) C273418w.A0D(this.A12)).A0L("webview_service_message_send_fail", "Message send contains sensitive info when not TOSed", null);
                                return;
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
            messageObtain.obj = bundleA0G;
            try {
                Messenger messenger = this.A02;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            } catch (RemoteException unused2) {
            } catch (Exception e2) {
                ((NP2) C273418w.A0D(this.A12)).A0L("webview_service_message_send_fail", "Message send failed with non remote exception", e2);
            }
        }
    }

    public final void A0C(C47979MrU c47979MrU, Integer num, String str) {
        C48215Mw4 c48215Mw4;
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C1CI c1ciA07 = C273418w.A07(this.A0f);
        if (c1ciA07 != null) {
            c1ciA07.A06(new OF8(fbUserSessionA0K, c47979MrU, this, num));
        }
        Intent intentA0E = C18N.A0E(this, QuicksilverHSShortcutActivity.class);
        intentA0E.putExtra("promiseID", str);
        intentA0E.setFlags(268500992);
        AbstractC10200Or.A09(this, intentA0E);
        ((NjB) C273418w.A0D(this.A17)).A07 = true;
        MX0 mx0 = (MX0) C273418w.A0D(this.A0s);
        NH0 nh0 = this.A0E;
        String str2 = null;
        if (nh0 != null && (c48215Mw4 = nh0.A09) != null) {
            str2 = c48215Mw4.A0f;
        }
        mx0.A00(fbUserSessionA0K, str2);
    }

    public final void A0D(String str, String str2, String str3) {
        QuicksilverIntentExtras quicksilverIntentExtras;
        QuicksilverIntentExtras quicksilverIntentExtras2;
        MJ1 mj1;
        Intent intent;
        ((NP2) C273418w.A0D(this.A12)).A0A(EnumC46668MKu.A0P);
        ((C41911Jra) C273418w.A0D(this.A0q)).A03(C18P.A0K());
        if (str3 == null) {
            Integer num = C0RG.A02;
            C273418w.A0G(this.A0e);
            Integer num2 = C0RG.A0j;
            Integer num3 = C0RG.A0R;
            C18Q.A0W(num2, num, num3);
            str3 = AbstractC47357Mgm.A00(num3, num);
        }
        Intent intentA0E = C18N.A0E(this, QuicksilverActivity.class);
        this.A01 = intentA0E;
        intentA0E.putExtra("app_id", str);
        Intent intent2 = this.A01;
        if (intent2 != null) {
            intent2.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, str3);
        }
        NH0 nh0 = this.A0E;
        if (nh0 != null && (quicksilverIntentExtras = nh0.A0A) != null) {
            Intent intent3 = this.A01;
            if (intent3 != null) {
                intent3.putExtra("source_id", quicksilverIntentExtras.A08);
            }
            NH0 nh02 = this.A0E;
            if (nh02 != null && (quicksilverIntentExtras2 = nh02.A0A) != null && (mj1 = quicksilverIntentExtras2.A01) != null && (intent = this.A01) != null) {
                intent.putExtra("source_context", String.valueOf(mj1));
            }
        }
        Intent intent4 = this.A01;
        if (intent4 != null) {
            intent4.putExtra("should_end_funnel", true);
        }
        Intent intent5 = this.A01;
        if (intent5 != null) {
            intent5.putExtra("entry_point_data", str2);
        }
        Intent intent6 = this.A01;
        if (intent6 != null) {
            intent6.putExtra("open_tab_on_close", true);
        }
        Intent intent7 = this.A01;
        if (intent7 != null) {
            intent7.putExtra("open_play_pivot_tab_on_close", true);
        }
        Intent intent8 = this.A01;
        if (intent8 != null) {
            intent8.addFlags(335544320);
        }
        A00(this).A06();
    }

    public final boolean A0E() {
        QuicksilverIntentExtras quicksilverIntentExtras = this.A0K;
        return quicksilverIntentExtras != null && quicksilverIntentExtras.A0P;
    }

    public final boolean A0F() {
        QuicksilverIntentExtras quicksilverIntentExtras = this.A0K;
        return quicksilverIntentExtras != null && quicksilverIntentExtras.A0Q;
    }

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A1D.A00(obj);
    }

    @Override // p000X.InterfaceC50565OYz
    public void Be5(String str) {
    }

    @Override // p000X.InterfaceC50565OYz
    public void Cmi(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        Bundle bundleA08 = AbstractC44814L6t.A08(str);
        bundleA08.putString("message", str2);
        bundleA08.putSerializable("code", str3);
        A0B(bundleA08, MJD.A0I);
    }

    @Override // p000X.InterfaceC50565OYz
    public void CsM(String str, Object obj) {
        String str2;
        String str3;
        C24750yX.A0G(str, 0);
        Bundle bundleA08 = AbstractC44814L6t.A08(str);
        if (obj != null) {
            AbstractC44814L6t.A13(bundleA08, obj, "data");
        }
        if (obj instanceof JSONArray) {
            str2 = "data_type";
            str3 = "data_type_json_array";
        } else if (obj instanceof JSONObject) {
            str2 = "data_type";
            str3 = "data_type_json_object";
        } else {
            if (!(obj instanceof String)) {
                return;
            }
            str2 = "data_type";
            str3 = "data_type_string";
        }
        bundleA08.putString(str2, str3);
        A0B(bundleA08, MJD.A0L);
    }

    @Override // p000X.InterfaceC50565OYz
    public void CvA(MJD mjd) {
        C24750yX.A0G(mjd, 0);
        A0B(null, mjd);
    }

    @Override // p000X.InterfaceC50565OYz
    public void CvB(MJD mjd, Object obj) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(mjd, 0);
        AbstractC44814L6t.A13(bundleA0C, obj, "data");
        A0B(bundleA0C, mjd);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        this.A1D.A01(obj, obj2);
    }

    @Override // p000X.InterfaceC50565OYz
    public void DAa() {
    }

    @Override // p000X.InterfaceC50565OYz
    public void destroy() {
        stopSelf();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resourcesA06 = AbstractC93744aC.A06(this.A0o);
        if (resourcesA06 != null) {
            return resourcesA06;
        }
        Resources resources = getApplicationContext().getResources();
        C24750yX.A0C(resources);
        return resources;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        N6M.A00(this);
        Messenger messenger = new Messenger(AbstractC93754aD.A0I(this.A0u));
        this.A0a = messenger;
        return messenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1741807339);
        int iA04 = C0DX.A04(-278031100);
        super.onCreate();
        this.A0E = ((C47838Mp9) C273418w.A0D(this.A0p)).A00;
        this.A0F = ((MRJ) C273418w.A0D(this.A13)).A01;
        this.A0A = (C8IE) AbstractC29061Hl.A06(C18P.A0K(), 67894);
        this.A0D = (C48382N1l) AbstractC272018e.A05(132799);
        this.A0I = (C46938MXc) AbstractC272018e.A07(this, 132691);
        this.A0N = (C47367Mgw) AbstractC272018e.A05(132819);
        this.A0C = (NFN) AbstractC272018e.A07(this, 132794);
        this.A0P = (C48738NPt) AbstractC272018e.A07(this, 132820);
        this.A0b = (C47151MdE) AbstractC272018e.A07(this, 132817);
        C0DX.A0A(-173078186, iA04);
        AbstractC07770Ce.A02(986876867, iA00);
    }

    @Override // android.app.Service
    public synchronized void onDestroy() {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        InterfaceC50558OYn interfaceC50558OYn;
        NMD nmd;
        int iA04 = C0DX.A04(1811853118);
        ((NP2) C273418w.A0D(this.A12)).A09();
        C46952MXu c46952MXu = (C46952MXu) C273418w.A0D(this.A1A);
        Runnable runnable = c46952MXu.A03;
        Handler handler = c46952MXu.A01;
        if (handler != null) {
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            c46952MXu.A01 = null;
        }
        C40340JAj c40340JAj = (C40340JAj) C273418w.A0D(this.A0t);
        c40340JAj.A07 = null;
        c40340JAj.A02 = null;
        c40340JAj.A01 = null;
        NQ6 nq6 = this.A0F;
        if (nq6 != null) {
            nq6.A0H(null);
        }
        FbUserSession fbUserSessionA0K = C18P.A0K();
        ((C41911Jra) C273418w.A0D(this.A0q)).A03(fbUserSessionA0K);
        C48410N3t c48410N3t = this.A0B;
        if (c48410N3t != null && (nmd = c48410N3t.A01) != null) {
            NMD.A02(nmd);
            nmd.A01 = null;
        }
        NH0 nh0 = this.A0E;
        if (nh0 != null) {
            NH0.A00(nh0);
            nh0.A0A = null;
            nh0.A07 = null;
            nh0.A06 = null;
        }
        NQ6 nq62 = this.A0F;
        if (nq62 != null) {
            ScheduledFuture scheduledFuture = nq62.A0S;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = nq62.A0R;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            nq62.A0W = false;
            nq62.A0U = false;
        }
        C273418w.A0D(this.A12);
        LID lid = (LID) C273418w.A0D(this.A0u);
        lid.A02.get();
        C48352Mzq c48352Mzq = (C48352Mzq) C273418w.A0D(lid.A0H);
        if (c48352Mzq != null && c48352Mzq.A00 && (interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lid.A0G)) != null) {
            interfaceC50558OYn.destroy();
        }
        lid.A0M = null;
        ((C104794vW) ((C48407N3n) C273418w.A0D(this.A0x)).A05.get()).onDestroy();
        A00(this).A01();
        C48738NPt c48738NPt = this.A0P;
        if (c48738NPt != null) {
            c48738NPt.A0A(fbUserSessionA0K);
        }
        QuicksilverScreenshotDetector quicksilverScreenshotDetector = (QuicksilverScreenshotDetector) C273418w.A0D(this.A15);
        if (quicksilverScreenshotDetector != null) {
            quicksilverScreenshotDetector.A00.clear();
        }
        C48322MzG c48322MzG = (C48322MzG) C273418w.A0D(this.A0z);
        if (c48322MzG != null) {
            c48322MzG.A01.clear();
        }
        MXX mxx = this.A09;
        if (mxx != null) {
            mxx.A01 = null;
            mxx.A03 = null;
        }
        NFY nfy = this.A0R;
        if (nfy != null) {
            nfy.A02(true);
        }
        super.onDestroy();
        Intent intent = this.A01;
        if (intent != null) {
            AbstractC10200Or.A09(this, intent);
        }
        this.A0G = null;
        this.A0H = null;
        this.A0L = null;
        this.A0V = null;
        this.A0U = null;
        this.A0W = null;
        this.A0Q = null;
        this.A04 = null;
        this.A03 = null;
        this.A0J = null;
        this.A01 = null;
        this.A0T = null;
        this.A0Z = false;
        this.A0Y = false;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = this.A07;
        if (dialogInterfaceC37358Hog2 != null && dialogInterfaceC37358Hog2.isShowing() && (dialogInterfaceC37358Hog = this.A07) != null) {
            dialogInterfaceC37358Hog.dismiss();
        }
        this.A07 = null;
        C0DX.A0A(1094859940, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // p000X.InterfaceC50565OYz
    public void onPause() {
        CvA(MJD.A0C);
    }

    @Override // p000X.InterfaceC50565OYz
    public void onResume() {
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0089 A[Catch: all -> 0x01ab, TryCatch #0 {, blocks: (B:104:0x0004, B:106:0x0014, B:107:0x001e, B:109:0x0023, B:114:0x002c, B:116:0x0030, B:118:0x0036, B:120:0x003a, B:122:0x003e, B:124:0x0044, B:126:0x004a, B:128:0x005f, B:129:0x0061, B:131:0x0069, B:133:0x006d, B:136:0x0074, B:138:0x007a, B:140:0x007e, B:141:0x0080, B:153:0x009e, B:193:0x01a6, B:144:0x0089, B:146:0x008d, B:148:0x0091, B:156:0x00ad, B:190:0x0186, B:191:0x0189, B:149:0x0093, B:151:0x0097, B:152:0x009b, B:157:0x00bc, B:159:0x00cb, B:160:0x00d5, B:162:0x00e0, B:163:0x00e5, B:165:0x0107, B:167:0x010b, B:169:0x0113, B:171:0x0119, B:172:0x011b, B:174:0x0129, B:175:0x0130, B:177:0x0136, B:179:0x013f, B:180:0x0149, B:181:0x0158, B:183:0x015c, B:185:0x0160, B:189:0x0179, B:186:0x016c, B:192:0x018a), top: B:199:0x0004 }] */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int onStartCommand(Intent intent, int i, int i2) {
        int i3;
        String str;
        IllegalStateException illegalStateExceptionA0O;
        int i4;
        String str2;
        String str3;
        String str4;
        String str5;
        int iA01 = AbstractC07770Ce.A01(this, -690165270);
        int iA04 = C0DX.A04(1676034360);
        super.onStartCommand(intent, i, i2);
        if (intent != null) {
            this.A0K = (QuicksilverIntentExtras) intent.getParcelableExtra("quicksilver_intent");
        }
        QuicksilverIntentExtras quicksilverIntentExtras = this.A0K;
        if ((quicksilverIntentExtras != null ? quicksilverIntentExtras.A0F : null) == null || quicksilverIntentExtras == null || (str = quicksilverIntentExtras.A0F) == null || str.length() == 0) {
            ((NP2) C273418w.A0D(this.A12)).A0J("webview_service_start_fail", "Empty quicksilver intent extra");
            stopSelf();
            C0DX.A0A(1371892858, iA04);
            i3 = 398136948;
        } else if (!this.A0Y || !this.A0Z || A0E() || A0F()) {
            this.A0T = str;
            this.A0Y = true;
            FbUserSession fbUserSessionA0K = C18P.A0K();
            CallerContext callerContext = C45008LJq.A05;
            ContextThemeWrapper contextThemeWrapper = this.A03;
            if (contextThemeWrapper == null) {
                contextThemeWrapper = new ContextThemeWrapper(this, C01942._name_removed__res_0x7f1f0310);
                this.A03 = contextThemeWrapper;
            }
            C45008LJq c45008LJq = new C45008LJq(contextThemeWrapper);
            this.A0O = c45008LJq;
            this.A0M = this.A0N != null ? new C48201Mvq(fbUserSessionA0K, c45008LJq) : null;
            A00(this).A0D = AbstractC93734aB.A1C(this);
            C0M4 c0m4 = this.A0u.A00;
            ((LID) c0m4.get()).A0M = this;
            LID lid = (LID) c0m4.get();
            QuicksilverIntentExtras quicksilverIntentExtras2 = this.A0K;
            lid.A0N = (quicksilverIntentExtras2 == null || (str2 = quicksilverIntentExtras2.A0I) == null || !str2.equals("COPLAY")) ? false : true;
            NQ6 nq6 = this.A0F;
            if (nq6 != null) {
                nq6.A0F = this;
            }
            ((N1m) C273418w.A0D(this.A14)).A00 = this;
            NQ6 nq62 = this.A0F;
            if (nq62 != null) {
                nq62.A0E = new C49789Nys(this);
            }
            if (!A0F()) {
                C273418w.A0G(this.A18);
                ContextThemeWrapper contextThemeWrapper2 = this.A03;
                if (contextThemeWrapper2 == null) {
                    contextThemeWrapper2 = new ContextThemeWrapper(this, C01942._name_removed__res_0x7f1f0310);
                    this.A03 = contextThemeWrapper2;
                }
                C48410N3t c48410N3t = new C48410N3t(fbUserSessionA0K, contextThemeWrapper2);
                this.A0B = c48410N3t;
                c48410N3t.A05(new C49772Nyb(this));
            }
            NH0 nh0 = this.A0E;
            if (nh0 != null) {
                QuicksilverIntentExtras quicksilverIntentExtras3 = this.A0K;
                if (quicksilverIntentExtras3 == null) {
                    illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0A(-1223303257, iA04);
                    i4 = -1197481321;
                    AbstractC07770Ce.A03(i4, iA01);
                    throw illegalStateExceptionA0O;
                }
                nh0.A0A = quicksilverIntentExtras3;
                nh0.A07 = new C49787Nyq(fbUserSessionA0K, this);
                nh0.A05();
            }
            C0DX.A0A(-451738124, iA04);
            i3 = 88250533;
        } else {
            N6M.A00(this);
            Intent intentA0E = C18N.A0E(this, QuicksilverWebViewActivity.class);
            intentA0E.addFlags(335544320);
            AbstractC10200Or.A09(this, intentA0E);
            QuicksilverIntentExtras quicksilverIntentExtras4 = this.A0K;
            if (C24750yX.areEqual(quicksilverIntentExtras4 != null ? quicksilverIntentExtras4.A0F : null, this.A0T)) {
                QuicksilverIntentExtras quicksilverIntentExtras5 = this.A0K;
                if (quicksilverIntentExtras5 != null && (str5 = quicksilverIntentExtras5.A08) != null && str5.length() != 0) {
                    NH0 nh02 = this.A0E;
                    if (!str5.equals(nh02 != null ? nh02.A0G : null)) {
                    }
                }
                C0DX.A0A(-1426810243, iA04);
                i3 = -333762889;
            } else {
                NH0 nh03 = this.A0E;
                if (nh03 != null) {
                    QuicksilverIntentExtras quicksilverIntentExtras6 = this.A0K;
                    if (quicksilverIntentExtras6 == null) {
                        illegalStateExceptionA0O = AnonymousClass001.A0O();
                        C0DX.A0A(-1213431138, iA04);
                        i4 = -522909101;
                        AbstractC07770Ce.A03(i4, iA01);
                        throw illegalStateExceptionA0O;
                    }
                    nh03.A0A = quicksilverIntentExtras6;
                }
                QuicksilverIntentExtras quicksilverIntentExtras7 = this.A0K;
                if (quicksilverIntentExtras7 != null) {
                    str3 = quicksilverIntentExtras7.A0F;
                    str4 = quicksilverIntentExtras7.A0M;
                } else {
                    str3 = null;
                    str4 = null;
                }
                A0D(str3, null, str4);
                C0DX.A0A(-1426810243, iA04);
                i3 = -333762889;
            }
        }
        AbstractC07770Ce.A03(i3, iA01);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        super.onUnbind(intent);
        synchronized (this) {
            this.A02 = null;
        }
        QuicksilverIntentExtras quicksilverIntentExtras = this.A0K;
        if ((quicksilverIntentExtras == null || (!quicksilverIntentExtras.A0O && !quicksilverIntentExtras.A0N)) && !A0F()) {
            C02S c02s = (C02S) C273418w.A0D(this.A0n);
            if ((c02s != null ? c02s.A02 : null) == C02P.A0D) {
                A06();
            } else {
                A07();
            }
        }
        stopSelf();
        return false;
    }

    @Override // p000X.InterfaceC50565OYz
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
    }
}
