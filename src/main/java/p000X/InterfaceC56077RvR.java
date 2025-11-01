package p000X;

import android.net.Uri;
import java.io.File;
import java.net.URL;

/* renamed from: X.RvR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56077RvR {
    static C53733QZw A00(InterfaceC56077RvR interfaceC56077RvR, File file) {
        Uri uriFromFile = Uri.fromFile(file);
        C24750yX.A0C(uriFromFile);
        return interfaceC56077RvR.AT2(uriFromFile);
    }

    C53733QZw AT2(Uri uri);

    C53733QZw AT3(URL url);
}
