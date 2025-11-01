package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.GPp */
/* loaded from: classes7.dex */
public final class C34401GPp {
    public static final CallerContext A09;
    public final C273418w A06 = C273518x.A00(131280);
    public final Context A00 = FbInjector.A00();
    public final C0M4 A01 = C273518x.A00(49259);
    public final C273418w A03 = C273518x.A00(16900);
    public final C273418w A07 = C273518x.A00(16901);
    public final C273418w A05 = C273518x.A00(16903);
    public final C273418w A02 = C273518x.A00(65870);
    public final C273418w A04 = C273318u.A00(67727);
    public final HashMap A08 = AnonymousClass001.A0w();

    static {
        Map map = C08O.A03;
        AbstractC069208n.A01(C34401GPp.class);
        A09 = CallerContext.A0B(AbstractC069208n.A01(C34401GPp.class));
    }

    public static final Uri A00(Uri uri, C34401GPp c34401GPp, C60262oM c60262oM) {
        Uri uri2;
        String path;
        String strA03 = C24750yX.A03(uri);
        HashMap map = c34401GPp.A08;
        Uri uri3 = (Uri) map.get(strA03);
        if (uri3 == null || (path = uri3.getPath()) == null || !AnonymousClass001.A1V(path)) {
            uri3 = null;
        }
        if (uri3 != null) {
            return uri3;
        }
        Uri uri4 = Uri.EMPTY;
        try {
            ImmutableMap immutableMap = C112425Or.A06;
            L9S l9s = (L9S) C273418w.A0D(c34401GPp.A06);
            String str = null;
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "";
            }
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(lastPathSegment);
            if (fileExtensionFromUrl != null && fileExtensionFromUrl.length() != 0) {
                str = fileExtensionFromUrl;
            }
            C24750yX.A0G(l9s, 1);
            H5P h5p = new H5P();
            h5p.A00 = l9s;
            h5p.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            uri2 = (Uri) c60262oM.A02(new C112425Or(uri, A09, h5p));
            try {
                map.put(uri.toString(), uri2);
            } catch (IOException unused) {
                uri4 = uri2;
                uri2 = uri4;
                C24750yX.A0F(uri2);
                return uri2;
            }
        } catch (IOException unused2) {
        }
        C24750yX.A0F(uri2);
        return uri2;
    }
}
