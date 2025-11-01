package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABBwPayPalExtension;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.LUo */
/* loaded from: classes9.dex */
public abstract class AbstractC45171LUo extends AbstractC49122Nh0 {
    public static final Set A06 = AbstractC23750vr.A07("h1:fb:control", "h1:fb:mfa", "h1:fb:meta_mfa");
    public final Intent A00;
    public final IABBwPayPalExtension A01;
    public final String A02;
    public final String A03;
    public final InterfaceC50550OYb A04;
    public final IABAdsContext A05;

    public AbstractC45171LUo(Intent intent, InterfaceC50550OYb interfaceC50550OYb) {
        this.A00 = intent;
        this.A04 = interfaceC50550OYb;
        IabCommonTrait iabCommonTrait = (IabCommonTrait) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("EXTRA_IAB_CONTEXT", IabCommonTrait.class) : intent.getParcelableExtra("EXTRA_IAB_CONTEXT"));
        IABAdsContext iABAdsContext = (iabCommonTrait == null || !(iabCommonTrait instanceof IABAdsContext)) ? null : (IABAdsContext) iabCommonTrait;
        this.A05 = iABAdsContext;
        this.A01 = iABAdsContext != null ? iABAdsContext.A05 : null;
        this.A02 = iABAdsContext != null ? iABAdsContext.A0K : null;
        this.A03 = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
    }

    public void A00() {
        List list;
        LUn lUn = (LUn) this;
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(lUn.A00);
        IABBwPayPalExtension iABBwPayPalExtension = ((AbstractC45171LUo) lUn).A01;
        if (iABBwPayPalExtension == null || (list = iABBwPayPalExtension.A03) == null) {
            AbstractC44810L6p.A1K(C1CO.A08(), 36324617187579649L);
        } else {
            list.contains("cta_footer_one_button");
        }
    }

    public void A01() {
        synchronized (this) {
            IABBwPayPalExtension iABBwPayPalExtension = this.A01;
            if (iABBwPayPalExtension != null && iABBwPayPalExtension.A05) {
                A00();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x009c  */
    @Override // p000X.InterfaceC50583Oaz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void newWebViewCreated(LVK lvk) {
        String str;
        C24750yX.A0G(lvk, 0);
        synchronized (lvk) {
            LUn lUn = (LUn) this;
            C47901MqB c47901MqB = lUn.A02;
            C24750yX.A0G(c47901MqB, 2);
            C46924MWn c46924MWn = new C46924MWn();
            c46924MWn.A01 = this;
            c46924MWn.A00 = c47901MqB;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                if (NC9.A00("WEB_MESSAGE_LISTENER")) {
                    M1G m1gA05 = lvk.A05();
                    if (m1gA05 instanceof WebView) {
                        WebViewCompat.A05(m1gA05, new C48913NdF(c46924MWn), "BuyWithPayPalMessageHandler", NKd.A01);
                    }
                } else {
                    lvk.A0Q(c46924MWn, "BuyWithPayPalMessageHandler");
                }
            } catch (Exception e) {
                NBY.A01.A02("BwPayPalJSBridgeBase", "Failed to add BuyWithPayPalMessageHandler to WebView", e, new Object[0]);
            }
            String str2 = this.A03;
            IABBwPayPalExtension iABBwPayPalExtension = this.A01;
            C47901MqB.A00(c47901MqB);
            C1NF c1nf = (C1NF) c47901MqB.A00;
            C1OD c1od = C1OD.A02;
            C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "client_start_acctlinkingiabinteraction_init");
            if (c62112rgA00.isSampled()) {
                LOI loi = new LOI();
                loi.A07("event_target", AbstractC47022Map.A00(C0RG.A00));
                AbstractC44815L6u.A1A(loi);
                if (str2 != null) {
                    loi.A07("iab_session_id", str2);
                }
                if (iABBwPayPalExtension != null) {
                    loi.A03("enable_cta", Boolean.valueOf(iABBwPayPalExtension.A05));
                    loi.A03("accelerate_checkout", Boolean.valueOf(iABBwPayPalExtension.A04));
                    String str3 = iABBwPayPalExtension.A01;
                    if (str3 != null) {
                        boolean z = AbstractC18130li.A0Q(str3);
                        loi.A03("offer_present", AbstractC22353AkE.A0q(z));
                        loi.A07("test_variant", iABBwPayPalExtension.A02);
                        List list = iABBwPayPalExtension.A03;
                        if (list != null) {
                            loi.A08("experiences", AnonymousClass001.A0v(list));
                        }
                    }
                }
                C48125MuD.A00(loi);
                AbstractC93734aB.A1L(c62112rgA00, c47901MqB.A01);
                AbstractC22363AkO.A15(EnumC56835SXy.A0M, loi, c62112rgA00);
                c62112rgA00.Beo();
            }
            if (AbstractC12100Xa.A15(A06, iABBwPayPalExtension != null ? iABBwPayPalExtension.A02 : null)) {
                NP8.A03();
            }
            if (iABBwPayPalExtension != null && iABBwPayPalExtension.A04) {
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(lvk.A03());
                String str4 = ((AbstractC45171LUo) lUn).A02;
                if (str4 != null && (str = ((AbstractC45171LUo) lUn).A03) != null) {
                    Context contextA03 = lvk.A03();
                    C45170LUm c45170LUm = lUn.A03;
                    C24750yX.A0G(fbUserSessionA0M, 3);
                    C47901MqB c47901MqB2 = c45170LUm.A00;
                    C47901MqB.A00(c47901MqB2);
                    C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, c47901MqB2.A00, "client_fetch_paypallogin_init");
                    if (c62112rgA0K.isSampled()) {
                        B2J b2j = new B2J();
                        Long lA0g = AbstractC18180ln.A0g(str4);
                        if (lA0g != null) {
                            b2j.A06("ad_id", lA0g);
                        }
                        b2j.A07("iab_session_id", str);
                        AbstractC93734aB.A1L(c62112rgA0K, c47901MqB2.A01);
                        AbstractC22363AkO.A15(EnumC56835SXy.A0M, b2j, c62112rgA0K);
                        c62112rgA0K.Beo();
                    }
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str4, "ad_id");
                    C06T.A00(c06tA0Q, str, "iab_session_id");
                    try {
                        Object objA0n = AbstractC93754aD.A0n(C48440N5f.class);
                        C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.bwpaypal.graphql.PAYGraphQLLoginCookieMutation.BuilderForInput");
                        C49426Nnt c49426Nnt = (C49426Nnt) objA0n;
                        GraphQlQueryParamSet.A00(c06tA0Q, c49426Nnt.A01, "input");
                        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSessionA0M, C49426Nnt.A00(c49426Nnt));
                        N07 n07 = new N07(contextA03, c45170LUm, new C22939AuB(c45170LUm, str, str4, 0), new C29717DxA(c45170LUm, str, str4, 0));
                        try {
                            C1E6.A0E(LFk.A00(n07, 3), settableFutureA0T, ECH.A18(c45170LUm.A01));
                        } catch (Exception e2) {
                            n07.A00(e2);
                        }
                    } catch (Exception e3) {
                        if (!(e3 instanceof ClassNotFoundException) && !(e3 instanceof IllegalAccessException) && !(e3 instanceof InstantiationException) && !(e3 instanceof InvocationTargetException) && !(e3 instanceof NoSuchMethodException)) {
                            throw e3;
                        }
                        throw AnonymousClass001.A0U(e3);
                    }
                }
            }
        }
    }

    @Override // p000X.OW1
    public void onExtensionCreated(Context context, Intent intent, View view, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, OZ4 oz4) {
        AbstractC22360AkL.A1N(intent, interfaceC50550OYb);
        if (LUn.A05 != null) {
            LUn.A05 = new LUn(intent, new NKd(), new C45170LUm(), interfaceC50550OYb);
        }
    }

    @Override // p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
        A01();
    }
}
