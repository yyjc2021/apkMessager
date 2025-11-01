package p000X;

import android.net.Uri;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: X.Apc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22676Apc {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0028 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Uri A00(String str) {
        String str2;
        URL url = null;
        try {
            url = new URL(str);
        } catch (SecurityException e) {
            e = e;
            str2 = "Bad Uri";
            C18960nH.A0H("AvatarStickerMapper", str2, e);
            Uri uriA04 = null;
            if (url == null) {
            }
        } catch (MalformedURLException e2) {
            e = e2;
            str2 = "Bad URL";
            C18960nH.A0H("AvatarStickerMapper", str2, e);
            Uri uriA042 = null;
            if (url == null) {
            }
        }
        Uri uriA0422 = null;
        if (url == null) {
            return null;
        }
        try {
            uriA0422 = C0C4.A04(url.toString());
            return uriA0422;
        } catch (SecurityException e3) {
            C18960nH.A0H("AvatarStickerMapper", "Bad Uri", e3);
            return uriA0422;
        }
    }
}
