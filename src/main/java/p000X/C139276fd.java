package p000X;

import android.net.Uri;
import com.facebook.stickers.model.Sticker;
import java.util.List;

/* renamed from: X.6fd */
/* loaded from: classes4.dex */
public final class C139276fd {
    public final C273418w A00 = C273518x.A00(131160);
    public final C53A A01 = (C53A) AbstractC272018e.A05(49252);

    public static final Long A00(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("oe");
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty() || !pathSegments.contains("v") || queryParameter == null) {
            return null;
        }
        return Long.valueOf(Long.parseLong(queryParameter, 16) * 1000);
    }

    public static final boolean A01(Uri uri) {
        if (uri == null) {
            return false;
        }
        String path = uri.getPath();
        if (path != null) {
            return AnonymousClass001.A1V(path);
        }
        throw AnonymousClass001.A0O();
    }

    public static final boolean A02(Uri uri, String str) {
        String path;
        String host;
        String queryParameter;
        C24750yX.A0G(str, 1);
        return uri == null || !((path = uri.getPath()) == null || C24750yX.A0W("/messaging/lightspeed/media_fallback/", 1, path)) || (!((host = uri.getHost()) == null || host.endsWith(".facebook.com")) || (queryParameter = uri.getQueryParameter(AbstractC36434HSp.A00(43))) == null || !queryParameter.equals(str) || uri.getQueryParameter("entity_type") == null);
    }

    public final Uri A03(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        Uri uri = sticker.A00;
        if (uri == null || !A01(uri)) {
            return null;
        }
        return uri;
    }

    public final Uri A04(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        Uri uri = sticker.A01;
        if (A0B(uri)) {
            return null;
        }
        return uri;
    }

    public final Uri A05(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        Uri uri = sticker.A01;
        if (A02(uri, sticker.A0D)) {
            return null;
        }
        return uri;
    }

    public final Uri A06(Sticker sticker) {
        Uri uri = sticker.A04;
        if (A0B(uri)) {
            return null;
        }
        return uri;
    }

    public final Uri A07(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        Uri uri = sticker.A05;
        if (uri == null || !A01(uri)) {
            return null;
        }
        return uri;
    }

    public final Uri A08(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        Uri uri = sticker.A06;
        if (A0B(uri)) {
            return null;
        }
        return uri;
    }

    public final Uri A09(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        Uri uri = sticker.A07;
        if (uri == null || !A01(uri)) {
            return null;
        }
        return uri;
    }

    public final Uri A0A(Sticker sticker) {
        if (sticker != null) {
            Uri uri = sticker.A08;
            if (!A0B(uri)) {
                return uri;
            }
        }
        return null;
    }

    public final boolean A0B(Uri uri) {
        Long lA00;
        if (uri == null) {
            return false;
        }
        if (!C53A.A00(uri) || (lA00 = A00(uri)) == null) {
            return true;
        }
        return ((InterfaceC17960lN) this.A00.A00.get()).now() >= lA00.longValue();
    }
}
