package com.meta.mfa.blokswebview.impl;

import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC47069Mbn;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C28997Dkn;
import p000X.C39702ItU;
import p000X.C45173LUq;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC90234Iy;
import p000X.MZT;
import p000X.NP8;

/* loaded from: classes9.dex */
public final class BloksWebViewMfaController {
    public WebView A00;
    public FragmentActivity A01;
    public InterfaceC12540aG A02;
    public FbUserSession A03;
    public InterfaceC90234Iy A04;
    public C45173LUq A05;
    public Set A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(BloksWebViewMfaController bloksWebViewMfaController, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        String strA00;
        if (C28997Dkn.A00(40, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(bloksWebViewMfaController, interfaceC09350Kg, 40);
            }
        }
        Object objA00 = c28997Dkn.A03;
        Object obj = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            strA00 = AbstractC47069Mbn.A00(str);
            if (strA00 == null || !bloksWebViewMfaController.A06.contains(strA00)) {
                strA00 = "https://www.paypal.com";
            }
            c28997Dkn.A01 = bloksWebViewMfaController;
            c28997Dkn.A02 = strA00;
            c28997Dkn.A00 = 1;
            objA00 = null;
            MfaPlatformCredentialManager mfaPlatformCredentialManagerA00 = new C39702ItU().A00(bloksWebViewMfaController.A01, null, C0RG.A01);
            if (mfaPlatformCredentialManagerA00 != null && (objA00 = MfaPlatformCredentialManager.A00(mfaPlatformCredentialManagerA00, strA00, c28997Dkn)) == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            strA00 = (String) c28997Dkn.A02;
            bloksWebViewMfaController = (BloksWebViewMfaController) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        MZT mzt = (MZT) objA00;
        if (mzt != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            NP8 np8 = NP8.A00;
            arrayListA0t.add(np8.A05(strA00, mzt.A02));
            arrayListA0t.add(np8.A06(strA00, mzt.A00, bloksWebViewMfaController.A06));
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptThirdPartyCookies(bloksWebViewMfaController.A00, true);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                cookieManager.setCookie(strA00, AnonymousClass001.A0h(it));
            }
            cookieManager.flush();
        }
        return C0Es.A00;
    }
}
