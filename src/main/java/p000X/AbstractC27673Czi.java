package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.Czi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27673Czi {
    public static final Uri A00(Context context, Uri uri, FbUserSession fbUserSession) {
        AbstractC93764aE.A13(context, uri, fbUserSession);
        File fileA01 = ((N22) C1C7.A02(null, fbUserSession, 114893)).A01("action_drawer_temp_file", ".png");
        try {
            C41873Jqt.A00(context, uri, fileA01);
            return Uri.fromFile(fileA01);
        } catch (IOException e) {
            C18960nH.A0H("MetaAiActionDrawerUtils", "Failed to copy uri into file", e);
            return null;
        }
    }

    public static final String A01(C113955Wf c113955Wf) {
        C130906Du c130906Du;
        Uri uri;
        C24750yX.A0G(c113955Wf, 0);
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        String queryParameter = null;
        if ((interfaceC1519178w instanceof C130906Du) && (c130906Du = (C130906Du) interfaceC1519178w) != null && (uri = c130906Du.A00) != null) {
            Iterator<String> it = uri.getQueryParameterNames().iterator();
            while (it.hasNext()) {
                queryParameter = uri.getQueryParameter(AnonymousClass001.A0h(it));
                if (URLUtil.isValidUrl(queryParameter)) {
                }
            }
            return uri.toString();
        }
        return queryParameter;
    }
}
