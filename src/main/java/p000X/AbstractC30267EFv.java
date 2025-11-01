package p000X;

import java.util.regex.Pattern;

/* renamed from: X.EFv */
/* loaded from: classes7.dex */
public abstract class AbstractC30267EFv {
    public static final Pattern A00 = Pattern.compile("^(https?:\\/\\/)?(www\\.)?meta\\.ai/@[a-zA-Z0-9_.-]+/post/[a-zA-Z0-9_-]+(?:[/?].*)?$");
    public static final Pattern A02 = Pattern.compile("^(https?:\\/\\/)?(www\\.)?meta\\.ai/media-share/[a-zA-Z0-9_-]+(?:[/?].*)?$");
    public static final Pattern A01 = Pattern.compile("^(https?:\\/\\/)?(www\\.)?meta\\.ai/@[a-zA-Z0-9_.-]+\\/?(?:\\?.*)?$");

    public static final boolean A00(String str) {
        C24750yX.A0G(str, 0);
        return C18O.A1V(str, A00) || C18O.A1V(str, A02) || C18O.A1V(str, A01);
    }
}
