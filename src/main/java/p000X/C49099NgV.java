package p000X;

import android.content.Context;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.chrome.container.DefaultBrowserLiteChrome;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.NgV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49099NgV implements OTE {
    public final FbUserSession A00;
    public final /* synthetic */ DefaultBrowserLiteChrome A01;

    public C49099NgV(FbUserSession fbUserSession, DefaultBrowserLiteChrome defaultBrowserLiteChrome) {
        this.A01 = defaultBrowserLiteChrome;
        this.A00 = fbUserSession;
    }

    private void A00(String str, String str2) {
        DefaultBrowserLiteChrome defaultBrowserLiteChrome = this.A01;
        if (defaultBrowserLiteChrome.A07 != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("action", str);
            mapA0w.put("url", str2);
            NOT.A00().A07(defaultBrowserLiteChrome.A02, mapA0w);
        }
    }

    @Override // p000X.OTE
    public void Buf(NLh nLh) throws Throwable {
        ImageView imageViewA0k;
        String str;
        DefaultBrowserLiteChrome defaultBrowserLiteChrome = this.A01;
        if (defaultBrowserLiteChrome.A07 == null || defaultBrowserLiteChrome.A06 == null) {
            return;
        }
        String str2 = nLh.A02;
        if (!"SAVE_LINK".equals(str2) || (imageViewA0k = AbstractC36435HSq.A0k(defaultBrowserLiteChrome.A04.getListView(), R.id._name_removed__res_0x7f0b0313)) == null || (str = ((LLK) defaultBrowserLiteChrome.A07).A0n) == null) {
            InterfaceC50550OYb interfaceC50550OYb = defaultBrowserLiteChrome.A07;
            nLh.A02(defaultBrowserLiteChrome.A00, defaultBrowserLiteChrome.A02, defaultBrowserLiteChrome.A06, interfaceC50550OYb);
            if ("OPEN_SAVED_LINKS".equals(str2)) {
                defaultBrowserLiteChrome.A06.AGL(null);
            }
            C45005LJk c45005LJk = defaultBrowserLiteChrome.A04;
            if (c45005LJk == null || !c45005LJk.isShowing()) {
                return;
            }
            defaultBrowserLiteChrome.A04.dismiss();
            defaultBrowserLiteChrome.A04 = null;
            return;
        }
        Context context = defaultBrowserLiteChrome.A00;
        C24750yX.A0G(context, 0);
        C41601rw c41601rwA0e = AbstractC36437HSs.A0e(context);
        HashSet hashSet = defaultBrowserLiteChrome.A0A;
        if (hashSet.contains(str)) {
            hashSet.remove(str);
            imageViewA0k.setImageResource(C01892.fb_ic_bookmark_outline_24);
            AbstractC44811L6q.A0s(context, imageViewA0k, C01872._name_removed__res_0x7f180230);
            if (AbstractC47077Mbv.A00(context)) {
                imageViewA0k.setColorFilter(c41601rwA0e.A00(EnumC41571rt.A1U));
            }
            A00("UNSAVE_LINK", str);
            return;
        }
        hashSet.add(str);
        imageViewA0k.setImageResource(C01892.fb_ic_bookmark_filled_24);
        AbstractC44811L6q.A0s(context, imageViewA0k, C01872._name_removed__res_0x7f180031);
        if (AbstractC47077Mbv.A00(context)) {
            imageViewA0k.setColorFilter(c41601rwA0e.A00(EnumC41571rt.A2I));
        }
        A00("SAVE_LINK", str);
    }
}
