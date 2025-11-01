package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;

/* loaded from: classes9.dex */
public final class LV7 extends NH4 implements InterfaceC50581Oax {
    public static final ImmutableSet A00 = new SingletonImmutableSet("fbrpc://facebook/");

    @Override // p000X.NH4, p000X.InterfaceC50581Oax
    public boolean onJsPrompt(String str, String str2, String str3, ORV orv) {
        C18O.A1L(str2, 1, orv);
        Uri uriA01 = C0C4.A01(new C83953vD(C18P.A0O(), "BizApp.BizAppBrowserExtensionController"), str2);
        if (uriA01 != null) {
            C4GG c4ggA0e = C18N.A0e(A00);
            while (c4ggA0e.hasNext()) {
                String strA0h = AnonymousClass001.A0h(c4ggA0e);
                String strA03 = C24750yX.A03(uriA01);
                C24750yX.A0F(strA0h);
                if (C24750yX.A0W(strA0h, 1, strA03)) {
                    ((C49136NhJ) orv).A00.cancel();
                    return true;
                }
            }
        }
        return false;
    }
}
