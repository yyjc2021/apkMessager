package p000X;

import android.net.Uri;
import com.facebook.mig.favicon.MigFaviconColorMapping;
import java.util.Locale;

/* renamed from: X.83H, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C83H {
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7 A[Catch: IllegalArgumentException | UnsupportedOperationException -> 0x00ed, TryCatch #0 {IllegalArgumentException | UnsupportedOperationException -> 0x00ed, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x0014, B:8:0x0018, B:10:0x0020, B:12:0x0023, B:14:0x002b, B:16:0x002e, B:18:0x0036, B:20:0x0039, B:22:0x0041, B:24:0x0044, B:26:0x004c, B:28:0x004f, B:30:0x0057, B:32:0x005a, B:34:0x0062, B:36:0x0065, B:38:0x006d, B:40:0x0070, B:42:0x0078, B:44:0x007b, B:46:0x0083, B:48:0x0086, B:50:0x008e, B:58:0x00a1, B:60:0x00a7, B:53:0x0094, B:55:0x009c, B:62:0x00aa, B:64:0x00b2, B:66:0x00b5, B:68:0x00bd, B:70:0x00c0, B:72:0x00c8, B:74:0x00cb, B:76:0x00d3, B:78:0x00d6, B:80:0x00de, B:82:0x00e1, B:84:0x00e9), top: B:88:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MigFaviconColorMapping A00(Uri uri, String str) {
        String str2;
        try {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                String lowerCase = queryParameter.toLowerCase(Locale.ROOT);
                C24750yX.A0C(lowerCase);
                switch (lowerCase.hashCode()) {
                    case -1556627714:
                        if (lowerCase.equals("nux_glyph")) {
                            return MigFaviconColorMapping.A0E;
                        }
                        break;
                    case -1386581995:
                        if (lowerCase.equals("black4")) {
                            return MigFaviconColorMapping.A06;
                        }
                        break;
                    case -1386581993:
                        if (lowerCase.equals("black6")) {
                            return MigFaviconColorMapping.A08;
                        }
                        break;
                    case -976943172:
                        if (lowerCase.equals("purple")) {
                            return MigFaviconColorMapping.A0F;
                        }
                        break;
                    case -734239628:
                        if (lowerCase.equals("yellow")) {
                            return MigFaviconColorMapping.A0K;
                        }
                        break;
                    case -34368928:
                        if (lowerCase.equals("black12")) {
                            return MigFaviconColorMapping.A03;
                        }
                        break;
                    case -34368899:
                        if (lowerCase.equals("black20")) {
                            return MigFaviconColorMapping.A04;
                        }
                        break;
                    case -34368864:
                        if (lowerCase.equals("black34")) {
                            return MigFaviconColorMapping.A05;
                        }
                        break;
                    case -34368806:
                        if (lowerCase.equals("black50")) {
                            return MigFaviconColorMapping.A07;
                        }
                        break;
                    case 112785:
                        if (lowerCase.equals("red")) {
                            return MigFaviconColorMapping.A0G;
                        }
                        break;
                    case 3027034:
                        if (lowerCase.equals("blue")) {
                            return MigFaviconColorMapping.A09;
                        }
                        break;
                    case 3387192:
                        str2 = "none";
                        if (lowerCase.equals(str2)) {
                            return MigFaviconColorMapping.A0I;
                        }
                        break;
                    case 93818879:
                        if (lowerCase.equals("black")) {
                            return MigFaviconColorMapping.A02;
                        }
                        break;
                    case 94746189:
                        str2 = "clear";
                        if (lowerCase.equals(str2)) {
                        }
                        break;
                    case 98619139:
                        if (lowerCase.equals("green")) {
                            return MigFaviconColorMapping.A0C;
                        }
                        break;
                    case 99461947:
                        if (lowerCase.equals("honey")) {
                            return MigFaviconColorMapping.A0D;
                        }
                        break;
                    case 113101865:
                        if (lowerCase.equals("white")) {
                            return MigFaviconColorMapping.A0J;
                        }
                        break;
                    case 536107668:
                        if (lowerCase.equals("bluegrey50")) {
                            return MigFaviconColorMapping.A0A;
                        }
                        break;
                    case 536107735:
                        if (lowerCase.equals("bluegrey75")) {
                            return MigFaviconColorMapping.A0B;
                        }
                        break;
                    case 907399803:
                        if (lowerCase.equals("staticwhite")) {
                            return MigFaviconColorMapping.A0H;
                        }
                        break;
                    default:
                        return null;
                }
            }
            return null;
        } catch (IllegalArgumentException | UnsupportedOperationException unused) {
            return null;
        }
    }
}
