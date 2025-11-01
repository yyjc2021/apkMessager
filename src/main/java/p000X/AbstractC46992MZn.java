package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.autofill.AutofillManager;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.MZn */
/* loaded from: classes9.dex */
public abstract class AbstractC46992MZn {
    public Context A03() {
        M1G m1g = ((LVJ) this).A02;
        if (m1g != null) {
            return AbstractC93734aB.A0B(m1g);
        }
        AbstractC44810L6p.A14();
        throw C0RU.createAndThrow();
    }

    public WebSettings A04() {
        MYB myb;
        LVJ lvj = (LVJ) this;
        M1G m1g = lvj.A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        WebSettings settings = m1g.getSettings();
        C24750yX.A0C(settings);
        C48216Mw7 c48216Mw7 = lvj.A0H;
        if (c48216Mw7 == null || !c48216Mw7.A00() || (myb = lvj.A0G) == null) {
            return settings;
        }
        C48216Mw7 c48216Mw72 = lvj.A0H;
        LJB ljb = new LJB();
        ljb.A00 = settings;
        ljb.A01 = myb;
        ljb.A02 = c48216Mw72;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ljb;
    }

    public M1G A05() {
        M1G m1g = ((LVJ) this).A02;
        if (m1g != null) {
            return m1g;
        }
        AbstractC44810L6p.A14();
        throw C0RU.createAndThrow();
    }

    public O6F A06() {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        WebBackForwardList webBackForwardListCopyBackForwardList = m1g.copyBackForwardList();
        C24750yX.A0C(webBackForwardListCopyBackForwardList);
        int size = webBackForwardListCopyBackForwardList.getSize();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iA09 = 0;
        while (iA09 < size) {
            WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(iA09);
            C24750yX.A0C(itemAtIndex);
            String url = itemAtIndex.getUrl();
            C24750yX.A0C(url);
            String originalUrl = itemAtIndex.getOriginalUrl();
            C24750yX.A0C(originalUrl);
            String title = itemAtIndex.getTitle();
            C24750yX.A0C(title);
            Bitmap favicon = itemAtIndex.getFavicon();
            O6G o6g = new O6G();
            o6g.A03 = url;
            o6g.A01 = originalUrl;
            o6g.A02 = title;
            o6g.A00 = favicon;
            iA09 = ECK.A09(o6g, arrayListA0t, iA09);
        }
        return new O6F(arrayListA0t, webBackForwardListCopyBackForwardList.getCurrentIndex());
    }

    public void A07() {
        AutofillManager.AutofillCallback autofillCallback;
        AutofillManager autofillManager;
        LVJ lvj = (LVJ) this;
        if (lvj.A03().getSystemService(AutofillManager.class) != null && (autofillCallback = lvj.A00) != null && (autofillManager = (AutofillManager) lvj.A03().getSystemService(AutofillManager.class)) != null) {
            autofillManager.unregisterCallback(autofillCallback);
        }
        M1G m1g = lvj.A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.destroy();
    }

    public void A08() {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.reload();
    }

    public void A09(int i) {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.setVisibility(i);
    }

    public void A0A(Bundle bundle) {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.saveState(bundle);
    }

    public void A0B(Runnable runnable) {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.post(runnable);
    }

    public void A0C(String str) {
        C24750yX.A0G(str, 0);
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.loadUrl(str);
    }

    public void A0D(String str, ValueCallback valueCallback) {
        C24750yX.A0G(str, 0);
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.evaluateJavascript(str, valueCallback);
    }
}
