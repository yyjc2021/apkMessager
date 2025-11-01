package p000X;

import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.File;
import java.io.IOException;
import java.net.URLConnection;
import java.util.ArrayList;

/* renamed from: X.Noa */
/* loaded from: classes9.dex */
public final class C49454Noa implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "BugReportAttachmentUploadMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) throws IOException {
        MUm mUm = (MUm) obj;
        C24750yX.A0G(mUm, 0);
        C06T c06tA02 = AnonymousClass067.A00().A02();
        c06tA02.A0A(C06U.A00());
        String str = mUm.A02;
        if (str != null) {
            C06T.A00(c06tA02, str, FalcoACSProvider.CONFIG_ID);
        }
        String str2 = mUm.A03;
        C06T.A00(c06tA02, str2, "id");
        C06T.A00(c06tA02, mUm.A05 ? "CLIENT_USER_GENERATED" : "CLIENT_DIAGNOSTIC", Property.SYMBOL_Z_ORDER_SOURCE);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        File file = mUm.A00;
        String str3 = mUm.A01;
        if (!file.exists()) {
            throw C18O.A0S("Attachment file ", str3, " does not exist.");
        }
        String strA00 = AbstractC47441MiB.A00(file);
        if (strA00 == null && (strA00 = URLConnection.getFileNameMap().getContentTypeFor(str3)) == null) {
            strA00 = "application/octet-stream";
        }
        C864640t c864640tA0M = ECK.A0M(new C864240o(new C46049Loc(file, strA00, str3, 0L, file.length()), str3), arrayListA0t);
        ECF.A1P(c864640tA0M, "bugReportAttachmentUpload");
        c864640tA0M.A0F = AbstractC10760Rg.A0Z(str2, "/attachments");
        c864640tA0M.A0I = arrayListA0t;
        c864640tA0M.A06 = C0RG.A01;
        c864640tA0M.A01 = c06tA02;
        if (mUm.A04) {
            c864640tA0M.A0Q = true;
            c864640tA0M.A0L = true;
        }
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        return Boolean.valueOf(AnonymousClass001.A1P(c867842a.A00, 200));
    }
}
