package p000X;

import android.net.Uri;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.G6c */
/* loaded from: classes7.dex */
public final class C34113G6c {
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC32458FLa A00(Uri uri) {
        C24750yX.A0G(uri, 0);
        Map map = EnumC32458FLa.A01;
        EnumC32458FLa enumC32458FLa = (EnumC32458FLa) map.get(uri.getScheme());
        if (enumC32458FLa == EnumC32458FLa.A0F) {
            String host = uri.getHost();
            if (host != null) {
                Locale locale = Locale.ROOT;
                String strA1B = AbstractC93734aB.A1B(locale, host);
                if ("m.me".equalsIgnoreCase(uri.getHost())) {
                    return EnumC32458FLa.A09;
                }
                if ("www.facebook.com".equals(strA1B)) {
                    List<String> pathSegments = uri.getPathSegments();
                    if (pathSegments.size() == 4 && "groups".equals(AbstractC93734aB.A1B(locale, (String) AbstractC93744aC.A0g(pathSegments, 0))) && "chats".equals(AbstractC93734aB.A1B(locale, (String) AbstractC93744aC.A0g(pathSegments, 2)))) {
                        return EnumC32458FLa.A04;
                    }
                    if (pathSegments.size() >= 3 && "stories".equalsIgnoreCase(C18N.A0w(pathSegments, 0))) {
                        return EnumC32458FLa.A0D;
                    }
                } else {
                    if (AbstractC93724aA.A00(1717).equals(strA1B) && C18N.A1X(AbstractC93744aC.A0L(C140926iV.A0Q), 36319312901913780L)) {
                        return EnumC32458FLa.A0B;
                    }
                    if ("fb.gg".equals(strA1B)) {
                        return EnumC32458FLa.A07;
                    }
                    if ("extbrowser".equalsIgnoreCase(uri.getAuthority())) {
                        return EnumC32458FLa.A06;
                    }
                }
                enumC32458FLa = (EnumC32458FLa) map.get(uri.getScheme());
                if (enumC32458FLa != null) {
                }
            }
        } else if (enumC32458FLa != null) {
            return enumC32458FLa;
        }
        return EnumC32458FLa.A0E;
    }
}
