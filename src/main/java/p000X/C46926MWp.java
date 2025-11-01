package p000X;

import android.os.Bundle;
import com.google.common.base.Platform;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.MWp */
/* loaded from: classes9.dex */
public final class C46926MWp {
    public HTL A00;
    public InterfaceC76673fl A01;

    public boolean A00(Bundle bundle, String str, List list) {
        AbstractC62122ri abstractC62122riA00;
        if (!Platform.stringIsNullOrEmpty(str)) {
            try {
                URI uri = new URI(str);
                if (uri.getHost() == null || uri.getScheme() == null || !uri.getScheme().equalsIgnoreCase("https") || !(uri.getPort() == 443 || uri.getPort() == -1)) {
                    return false;
                }
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        URI uriCreate = URI.create(AnonymousClass001.A0h(it));
                        if (uriCreate != null && uriCreate.getHost() != null && uriCreate.getHost().equals(uri.getHost())) {
                            return true;
                        }
                    }
                }
                J6L j6lA02 = this.A00.A02(ECF.A0A(this.A01), bundle);
                String strA0Z = AbstractC10760Rg.A0Z("Url not safe for extension: ", str);
                for (C49150Nha c49150Nha : j6lA02.A08) {
                    if (c49150Nha.BRt(bundle) && (abstractC62122riA00 = C49150Nha.A00(null, c49150Nha, "browser_extensions_error")) != null) {
                        abstractC62122riA00.A09("error_tag", "BrowserExtensionsHelpers");
                        abstractC62122riA00.A09("error_message", strA0Z);
                        abstractC62122riA00.A09("page_id", null);
                        abstractC62122riA00.A09("ad_id", "");
                        abstractC62122riA00.A03();
                        C18N.A0I(c49150Nha.A01).DBI("BrowserExtensionsHelpers", strA0Z);
                    }
                }
            } catch (URISyntaxException unused) {
            }
        }
        return false;
    }
}
