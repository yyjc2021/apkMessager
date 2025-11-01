package p000X;

import android.os.StrictMode;
import java.io.File;

/* renamed from: X.0sR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21900sR extends C15G {
    @Override // p000X.C15G
    public File A05(String str) {
        throw AnonymousClass001.A0q("unpacking not supported in test mode");
    }

    @Override // p000X.C15G
    public String A06() {
        return "NoopSoSource";
    }

    @Override // p000X.C15G
    public int A04(StrictMode.ThreadPolicy threadPolicy, String str, int i) {
        return 1;
    }
}
