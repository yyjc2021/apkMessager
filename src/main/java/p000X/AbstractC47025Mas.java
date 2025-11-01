package p000X;

import java.net.URI;
import java.net.URISyntaxException;

/* renamed from: X.Mas */
/* loaded from: classes9.dex */
public abstract class AbstractC47025Mas {
    public static final String A00(String str) {
        try {
            String host = new URI(str).getHost();
            return host == null ? str : C24750yX.A0W("www.", 1, host) ? AbstractC93734aB.A18(host, 4) : host;
        } catch (URISyntaxException unused) {
            return str;
        }
    }
}
