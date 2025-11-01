package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes7.dex */
public final class G7i {
    public final C273418w A00 = C273518x.A00(67777);

    public final void A00(Context context, FbUserSession fbUserSession, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C24750yX.A0G(str6, 7);
        C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
        if (c45611zVA0f.A0I() || !c45611zVA0f.A0J(context, fbUserSession)) {
            String strA0i = C18P.A0i();
            C0M4 c0m4 = this.A00.A00;
            C45651zZ c45651zZ = (C45651zZ) c0m4.get();
            C45651zZ.A02(c45651zZ, C0RG.A0W, C0RG.A01, strA0i, C18M.A00(440), c45651zZ.A02);
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A1E, str2, str3, Uri.encode(str4), str5, str, str6, str7);
            C24750yX.A0C(strLocaleSafe);
            Intent intentAddCategory = new Intent("android.intent.action.VIEW", C0C4.A04(strLocaleSafe)).addCategory("android.intent.category.DEFAULT").addCategory("android.intent.category.BROWSABLE");
            C24750yX.A0C(intentAddCategory);
            ((C45651zZ) c0m4.get()).A09(C0RG.A0j);
            C7Zk.A01(intentAddCategory, strA0i);
            boolean zA0B = C09a.A00().A0D().A0B(context, intentAddCategory);
            C45651zZ c45651zZ2 = (C45651zZ) c0m4.get();
            if (zA0B) {
                c45651zZ2.A08();
            } else {
                c45651zZ2.A06();
            }
        }
    }
}
