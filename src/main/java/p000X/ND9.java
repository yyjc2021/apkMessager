package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class ND9 {
    public static LZI A02;
    public final C273418w A00;
    public final Pattern A01;

    @NeverInline
    public ND9(boolean z) {
        this.A01 = AbstractC36436HSr.A0r("(^|\\D)(\\d{4,10})($|\\D)");
        this.A00 = C273318u.A00(131826);
    }

    public ND9() {
        this(false);
    }
}
