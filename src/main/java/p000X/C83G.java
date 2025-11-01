package p000X;

import android.net.Uri;
import com.facebook.mig.favicon.MigFaviconColorMapping;
import java.util.Locale;

/* renamed from: X.83G */
/* loaded from: classes5.dex */
public abstract class C83G {
    public static final C83K A00(Uri uri) {
        MigFaviconColorMapping migFaviconColorMappingA00;
        U9Q u9q;
        EnumC34131dQ enumC34131dQValueOf;
        String queryParameter;
        if ("ls".equals(uri.getScheme())) {
            migFaviconColorMappingA00 = C83H.A00(uri, "iconColor");
            if (migFaviconColorMappingA00 == null) {
                migFaviconColorMappingA00 = MigFaviconColorMapping.A0H;
            }
            U9Q u9qA00 = C83H.A00(uri, "circleColor");
            if (u9qA00 == null) {
                u9qA00 = EnumC45781zm.A0K;
            }
            u9q = u9qA00;
            enumC34131dQValueOf = null;
            String strA0Y = null;
            try {
                try {
                    queryParameter = uri.getQueryParameter("icon");
                } catch (IllegalArgumentException unused) {
                }
            } catch (IllegalArgumentException | UnsupportedOperationException unused2) {
            }
            if (queryParameter != null) {
                String upperCase = queryParameter.toUpperCase(Locale.ROOT);
                C24750yX.A0C(upperCase);
                strA0Y = AbstractC18140lj.A0Y(upperCase, "-", "_");
                if (strA0Y != null) {
                    enumC34131dQValueOf = EnumC34131dQ.valueOf(strA0Y);
                }
            }
        } else {
            migFaviconColorMappingA00 = MigFaviconColorMapping.A0H;
            u9q = EnumC45781zm.A0K;
            enumC34131dQValueOf = null;
        }
        return C83J.A00(enumC34131dQValueOf, migFaviconColorMappingA00, u9q);
    }

    public static final C83K A01(String str) {
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                return A00(uriA04);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        throw AnonymousClass001.A0O();
    }
}
