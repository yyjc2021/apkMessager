package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceRequest;
import com.facebook.orca.R;

/* renamed from: X.Ngy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49120Ngy implements InterfaceC50582Oay {
    public Intent A00;
    public Bundle A01;
    public InterfaceC50561OYr A02;
    public InterfaceC50550OYb A03;
    public C46888MUu A04;
    public String A05;

    public void A00(Integer num) {
        int i;
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        if (iA0E != 0) {
            i = R.string._name_removed__res_0x7f14007e;
            if (iA0E != 1) {
                i = R.string._name_removed__res_0x7f14007c;
            }
        } else {
            i = R.string._name_removed__res_0x7f14007d;
        }
        View view = ((LLK) this.A02).A0D;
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
        if (C45169LUl.A00 == null) {
            AbstractC93754aD.A13(context);
            C45169LUl.A01.A00(intent, interfaceC50561OYr, interfaceC50550OYb);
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

    @Override // p000X.InterfaceC50582Oay
    public boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        return false;
    }

    @Override // p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
    }
}
