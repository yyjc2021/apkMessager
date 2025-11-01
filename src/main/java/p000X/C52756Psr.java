package p000X;

import android.net.Uri;
import java.util.HashMap;

/* renamed from: X.Psr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52756Psr {
    public Uri A00;
    public String A01;

    public final HashMap A00() {
        HashMap mapA0w;
        String str;
        String strValueOf;
        if (this.A01 == null) {
            if (this.A00 == null) {
                throw AnonymousClass001.A0P("fbuploaderHandler & uri null");
            }
            mapA0w = AnonymousClass001.A0w();
            mapA0w.put("type", "remote_uri");
            Uri uri = this.A00;
            if (uri != null) {
                str = "value";
                strValueOf = String.valueOf(uri);
            }
            return mapA0w;
        }
        mapA0w = AnonymousClass001.A0w();
        mapA0w.put("type", "fbuploader_handle");
        str = "value";
        strValueOf = this.A01;
        mapA0w.put(str, strValueOf);
        return mapA0w;
    }
}
