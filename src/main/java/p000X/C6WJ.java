package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.6WJ */
/* loaded from: classes4.dex */
public final class C6WJ extends AbstractC1518678r {
    public final InterfaceC12750aj A00 = new C8sZ(AbstractC272018e.A09(null, 66026), this, 2);

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025209;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "SEE_DETAILS";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) throws NumberFormatException {
        String strA0m;
        C58462jc c58462jc = super.A00;
        if (c58462jc == null || (strA0m = c58462jc.A0m()) == null) {
            return;
        }
        String strA0t = c58462jc.A0t(593284404);
        if (strA0t != null) {
            ((C32846FdE) this.A00.get()).A00(context, fbUserSession, strA0t);
        } else {
            ((C32846FdE) this.A00.get()).A00(context, fbUserSession, StringFormatUtil.formatStrLocaleSafe("https://www.facebook.com/marketplace/item/%s/?ref=%s&showCheckout=%b&refCode=%s", strA0m, "MESSENGER_BANNER_SEE_DETAILS", false, "MESSENGER_BANNER_SEE_DETAILS"));
        }
    }
}
