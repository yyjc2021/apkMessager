package p000X;

import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: X.55L, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C55L {
    public static boolean A00(String str) {
        if (str == null || !(str.startsWith("https://") || str.startsWith("http://"))) {
            return false;
        }
        try {
            new URL(str);
            return true;
        } catch (MalformedURLException e) {
            AbstractC19000nL.A04("KeyFramesUtil", "Malformed URL when checking if string is valid URL", e);
            return false;
        }
    }
}
