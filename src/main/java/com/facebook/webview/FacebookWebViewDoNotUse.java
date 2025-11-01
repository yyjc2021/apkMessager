package com.facebook.webview;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C1CO;
import p000X.C272118f;
import p000X.C41581Jjx;
import p000X.C47854MpP;
import p000X.C47855MpQ;
import p000X.C83953vD;
import p000X.ECH;
import p000X.EXt;
import p000X.InterfaceC44224Kt6;
import p000X.InterfaceC50487OUz;
import p000X.InterfaceC90164Io;
import p000X.MU4;
import p000X.Mjf;
import p000X.OKE;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class FacebookWebViewDoNotUse extends BasicWebViewDoNotUse implements InterfaceC44224Kt6 {
    public Map A00;
    public C83953vD A01;
    public MU4 A02;
    public EXt A03;
    public C41581Jjx A04;
    public FbSharedPreferences A05;

    public FacebookWebViewDoNotUse(Context context) {
        this(context, null);
    }

    @Override // com.facebook.webview.BasicWebViewDoNotUse
    public void A09(Context context) {
        super.A09(context);
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        EXt eXt = (EXt) C272118f.A01(101169);
        C41581Jjx c41581Jjx = (C41581Jjx) AbstractC272018e.A05(115398);
        AbstractC93764aE.A0i();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A05 = fbSharedPreferencesA0W;
        this.A03 = eXt;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        mobileConfigUnsafeContext.Ac4(36310542578876854L);
        mobileConfigUnsafeContext.Ac4(2342154999196422538L);
        mobileConfigUnsafeContext.BGD(36874939936080346L);
        this.A01 = new C83953vD(((BasicWebViewDoNotUse) this).A00, "com.facebook.webview.FacebookWebViewDoNotUse");
        this.A04 = c41581Jjx;
        this.A00 = AnonymousClass001.A0w();
        MU4 mu4 = new MU4();
        mu4.A00 = new C47855MpQ(mu4);
        mu4.A01 = AnonymousClass001.A0w();
        mu4.A02 = AnonymousClass001.A0w();
        mu4.A03 = new AtomicInteger();
        C47854MpP c47854MpP = new C47854MpP(mu4);
        Map map = mu4.A01;
        Set setA0x = (Set) map.get("call_return");
        if (setA0x == null) {
            setA0x = AnonymousClass001.A0x();
            map.put("call_return", setA0x);
        }
        setA0x.add(c47854MpP);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = mu4;
        if (this.A00.put("fbrpc", mu4.A00) != null) {
            throw new OKE();
        }
    }

    @Override // p000X.InterfaceC44224Kt6
    public boolean ADd(Integer num) {
        List list = Mjf.A00;
        String url = getUrl();
        if (url == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((InterfaceC50487OUz) it.next()).BcH(url)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        MU4 mu4 = this.A02;
        if (mu4 != null) {
            mu4.A01.clear();
        }
        try {
            super.destroy();
        } catch (IllegalArgumentException e) {
            ((BasicWebViewDoNotUse) this).A00.softReport("webview_destroy_exception", e);
        }
    }

    public FacebookWebViewDoNotUse(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public FacebookWebViewDoNotUse(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
