package p000X;

import android.net.Uri;

/* renamed from: X.Fq3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33464Fq3 {
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Uri uri) {
        boolean z;
        String path;
        C14000cq c14000cq = new C14000cq();
        c14000cq.A03("messaging_commerce");
        boolean zA01 = c14000cq.A00().A01(uri);
        C14000cq c14000cq2 = new C14000cq();
        c14000cq2.A03("payments");
        boolean zA012 = c14000cq2.A00().A01(uri);
        if (uri == null || (path = uri.getPath()) == null) {
            z = false;
        } else {
            z = true;
            if (!AbstractC18130li.A0V(path, "/checkout", false)) {
            }
        }
        return zA01 || (zA012 && z);
    }
}
