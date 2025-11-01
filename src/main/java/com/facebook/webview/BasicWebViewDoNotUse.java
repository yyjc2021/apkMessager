package com.facebook.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.securewebview.SecureWebView;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC13030bB;
import p000X.AbstractC18500mL;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0NH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C21180rE;
import p000X.C21210rH;
import p000X.C21230rJ;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C49807Nzk;
import p000X.C49817Nzu;
import p000X.C59202lr;
import p000X.C61282qC;
import p000X.ECG;
import p000X.InterfaceC21270rN;
import p000X.JSE;
import p000X.L6W;
import p000X.M14;
import p000X.MT5;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class BasicWebViewDoNotUse extends SecureWebView {
    public C0NH A00;
    public InterfaceC21270rN A01;
    public MT5 A02;

    public BasicWebViewDoNotUse(Context context) {
        this(context, null, 0);
    }

    public void A09(Context context) {
        C59202lr c59202lr = (C59202lr) C272118f.A01(16856);
        String str = (String) AbstractC272018e.A05(101313);
        C0NH c0nhA0D = C18O.A0D();
        C61282qC c61282qC = (C61282qC) C272118f.A01(67652);
        InterfaceC21270rN interfaceC21270rN = (InterfaceC21270rN) C272118f.A01(148534);
        this.A00 = c0nhA0D;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        MT5 mt5 = new MT5();
        mt5.A00 = fbUserSessionA0N;
        mt5.A01 = c59202lr;
        mt5.A02 = c61282qC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = mt5;
        this.A01 = interfaceC21270rN;
        C49807Nzk c49807Nzk = new C49807Nzk(c0nhA0D, this);
        AbstractC18500mL abstractC18500mL = AbstractC13030bB.A00;
        C24750yX.A0H(str, 1, abstractC18500mL);
        super.A01 = new C21180rE(c49807Nzk, new C21230rJ(), AnonymousClass001.A0t(), ECG.A15(abstractC18500mL));
        setHapticFeedbackEnabled(false);
        setLongClickable(true);
        setOnLongClickListener(new View.OnLongClickListener() { // from class: X.0s4
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return true;
            }
        });
        WebSettings settings = getSettings();
        C24750yX.A0C(settings);
        settings.setUserAgentString(AbstractC10760Rg.A0b(settings.getUserAgentString(), str, ' '));
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e) {
            Log.w("BasicWebViewMigrationUtils", "JavaScript enabled error", e);
        }
        A05(new M14(this));
    }

    @Override // com.facebook.secure.securewebview.SecureWebView, android.webkit.WebView
    public void loadUrl(String str, Map map) {
        resumeTimers();
        HashMap mapA0w = AnonymousClass001.A0w();
        if (map != null) {
            mapA0w.putAll(map);
        }
        MT5 mt5 = this.A02;
        if (mt5 != null) {
            C59202lr c59202lr = mt5.A01;
            mapA0w.put("x-fb-net-hni", c59202lr.A03());
            mapA0w.put("x-fb-sim-hni", c59202lr.A05());
            mapA0w.put("x-fb-net-sid", c59202lr.A04());
            C61282qC c61282qC = mt5.A02;
            C24750yX.A0G(mt5.A00, 0);
            if (C18P.A1P(114732) && !C18N.A1X(C1CO.A08(), 36319497585835372L)) {
                mapA0w.putAll(c61282qC.A00);
            }
        }
        InterfaceC21270rN interfaceC21270rN = this.A01;
        if (interfaceC21270rN == null) {
            super.loadUrl(str, map);
        } else {
            JSE jseCss = ((L6W) ((C49817Nzu) interfaceC21270rN).A00.get()).Css(str);
            super.loadUrl(jseCss.A02 ? jseCss.A01 : jseCss.A00, map);
        }
    }

    public BasicWebViewDoNotUse(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C21210rH c21210rH = new C21210rH();
        c21210rH.A02();
        super.A01 = c21210rH.A01();
        A09(context);
    }

    public BasicWebViewDoNotUse(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
