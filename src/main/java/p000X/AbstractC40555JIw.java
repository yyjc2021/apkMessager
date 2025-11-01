package p000X;

import android.os.Build;

/* renamed from: X.JIw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40555JIw {
    public static C40841JUt A00;

    static {
        A00 = Build.VERSION.SDK_INT >= 29 ? new C38810IaP() : new C40841JUt();
    }
}
