package p000X;

import android.os.Build;

/* renamed from: X.SuU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57746SuU {
    public static final TZU A00;

    static {
        A00 = C24750yX.A04(Build.FINGERPRINT).equals("robolectric") ? new TZU() : null;
    }
}
