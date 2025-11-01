package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceRequest;
import com.facebook.orca.R;

/* renamed from: X.Ngz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49121Ngz implements InterfaceC50582Oay, OW1 {
    public static C49121Ngz A0A;
    public static final C48218MwD A0B = new C48218MwD();
    public Intent A00;
    public Bundle A01;
    public InterfaceC50561OYr A02;
    public InterfaceC50550OYb A03;
    public MUG A04;
    public C46888MUu A05;
    public C273418w A06;
    public C273418w A07;
    public String A08;
    public boolean A09;

    public static final void A00(C49121Ngz c49121Ngz, Integer num) {
        int i;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            i = R.string._name_removed__res_0x7f140083;
            if (iIntValue != 1) {
                i = R.string._name_removed__res_0x7f14007f;
            }
        } else {
            i = R.string._name_removed__res_0x7f140081;
        }
        View view = ((LLK) c49121Ngz.A02).A0D;
        if (view != null) {
            C39319Imt.A01(view, i).A06();
        }
    }

    @Override // p000X.OW1
    public void destroy() {
    }

    @Override // p000X.InterfaceC50582Oay
    public void doUpdateVisitedHistory(LVK lvk, String str, boolean z) {
    }

    @Override // p000X.OW1
    public void onExtensionCreated(Context context, Intent intent, View view, InterfaceC50561OYr interfaceC50561OYr, InterfaceC50550OYb interfaceC50550OYb, OZ4 oz4) {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, intent, interfaceC50561OYr, interfaceC50550OYb);
        if (A0A == null) {
            AbstractC93754aD.A13(context);
            A0B.A00(intent, interfaceC50561OYr, interfaceC50550OYb);
        }
    }

    @Override // p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void onUrlMayChange(String str) {
    }

    @Override // p000X.InterfaceC50582Oay
    public void shouldInterceptRequestInternal(LVK lvk, WebResourceRequest webResourceRequest) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    @Override // p000X.InterfaceC50582Oay
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        String str2;
        C24750yX.A0G(str, 1);
        C48706NLt c48706NLt = C48706NLt.A08;
        if (c48706NLt != null && c48706NLt.A04()) {
            Boolean bool3 = true;
            if (bool3.equals(bool) && !c48706NLt.A05(str)) {
                if (this.A09) {
                    if (!C24750yX.A0W("https://www.facebook.com/oauth_account_linking_mobile/login_redirect", 1, str) && !C24750yX.A0W("https://facebook.com/oauth_account_linking_mobile/login_redirect", 1, str) && !C24750yX.A0W("https://m.facebook.com/oauth_account_linking_mobile/login_redirect", 1, str) && !C24750yX.A0W(AbstractC10760Rg.A0Z(C33651cP.A1C, "oauth_account_linking/?state="), 1, str) && !C24750yX.A0W("instagram://oauth_account_linking/?state=", 1, str) && !C24750yX.A0W("https://www.instagram.com/oauth_account_linking_mobile/login_redirect", 1, str)) {
                        str2 = "https://instagram.com/oauth_account_linking_mobile/login_redirect";
                        if (!str.startsWith(str2)) {
                            NBY.A01.A04("FBBwPUserEventHandler", "Request not from allowed BwP domain", new Object[0]);
                            return true;
                        }
                    }
                } else if (!C24750yX.A0W("instagram://bwp_login/?state=", 1, str) && !C24750yX.A0W(AbstractC10760Rg.A0Z(C33651cP.A1C, "bwp_login/?state="), 1, str) && !C24750yX.A0W("https://facebook.com/amazon_bwp/login_redirect/", 1, str)) {
                    str2 = "https://m.facebook.com/amazon_bwp/login_redirect/";
                    if (!str.startsWith(str2)) {
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
    }
}
