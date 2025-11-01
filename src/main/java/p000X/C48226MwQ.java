package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.MwQ */
/* loaded from: classes9.dex */
public final class C48226MwQ {
    public boolean A00(Uri uri, FbUserSession fbUserSession) {
        if (uri == null || uri.getPath() == null) {
            return false;
        }
        if (!NQ1.A05(uri) && (uri.getHost() == null || !uri.getHost().equals("business.facebook.com"))) {
            return false;
        }
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        if ((uri.getPath() == null || !uri.getPath().equals(AbstractC10760Rg.A0k("/", str, "/settings/message_settings/frequently_asked_questions/"))) && ((uri.getPath() == null || !uri.getPath().equals("/page/set/send_message_cta/") || uri.getQueryParameter("page_id") == null || !uri.getQueryParameter("page_id").equals(str)) && ((uri.getPath() == null || !uri.getPath().equals("/page_promotions/create/") || uri.getQueryParameter("objective") == null || !uri.getQueryParameter("objective").equals("boosted_post")) && ((uri.getPath() == null || !uri.getPath().equals("/pages/boosted_component_v2/view/") || uri.getQueryParameter("entry_point") == null || !uri.getQueryParameter("entry_point").equals("promote_action_button") || uri.getQueryParameter("page_id") == null || !uri.getQueryParameter("page_id").equals(str) || uri.getQueryParameter("product") == null || !uri.getQueryParameter("product").equals("boosted_cta")) && ((uri.getPath() == null || !uri.getPath().equals(AbstractC10760Rg.A0k("/pages/", str, "/manage_promotions/")) || uri.getQueryParameter("ref") == null || !uri.getQueryParameter("ref").equals("business_inbox_in_messenger_setting")) && ((uri.getPath() == null || !uri.getPath().equals(ECE.A00(235))) && ((uri.getPath() == null || !uri.getPath().matches("/business\\/help\\/[0-9]*")) && !uri.getPath().equals("/legal/product_catalog_terms/") && !uri.getPath().equals("/legal/commerce_product_merchant_agreement") && !uri.getPath().equals("/mcom_uot/")))))))) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (uri.getPath() == null || uri.getHost() == null || !uri.getHost().equals("business.facebook.com") || !C18N.A1X(interfaceC90164IoA08, 36326133310184382L)) {
                return false;
            }
        }
        return true;
    }
}
