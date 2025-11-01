package p000X;

import java.text.NumberFormat;
import java.util.Locale;

/* renamed from: X.5PY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5PY {
    public static final NumberFormat A00;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        A00 = numberFormat;
        numberFormat.setGroupingUsed(false);
        numberFormat.setMaximumFractionDigits(3);
    }
}
