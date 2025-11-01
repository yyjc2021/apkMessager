package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.1Tv, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1Tv {
    public static final double A00(long j) {
        if (j < 0 || j > Long.MAX_VALUE) {
            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Invalid input: %d", Long.valueOf(j)));
        }
        return j / 1000.0d;
    }
}
