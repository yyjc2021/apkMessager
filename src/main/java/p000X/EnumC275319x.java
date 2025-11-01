package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.19x */
/* loaded from: classes2.dex */
public final class EnumC275319x extends Enum {
    public static final /* synthetic */ EnumC275319x[] A00;
    public static final EnumC275319x A01;
    public static final EnumC275319x A02;
    public static final EnumC275319x A03;
    public static final EnumC275319x A04;
    public static final EnumC275319x A05;
    public static final EnumC275319x A06;
    public static final EnumC275319x A07;
    public final int mAndroidThreadPriority;
    public final EnumC275419y mThreadPriority;
    public final char mToken;

    static {
        EnumC275319x enumC275319x = new EnumC275319x(EnumC275419y.A02, "BACKGROUND", 'B', 0);
        A01 = enumC275319x;
        EnumC275319x enumC275319x2 = new EnumC275319x(EnumC275419y.A06, "NORMAL", 'N', 1);
        A05 = enumC275319x2;
        EnumC275319x enumC275319x3 = new EnumC275319x(EnumC275419y.A04, "FOREGROUND", 'F', 2);
        A03 = enumC275319x3;
        EnumC275319x enumC275319x4 = new EnumC275319x(EnumC275419y.A05, "IMPORTANT", 'O', 3);
        A04 = enumC275319x4;
        EnumC275319x enumC275319x5 = new EnumC275319x(EnumC275419y.A08, "URGENT", 'U', 4);
        A07 = enumC275319x5;
        EnumC275319x enumC275319x6 = new EnumC275319x();
        A06 = enumC275319x6;
        EnumC275319x enumC275319x7 = new EnumC275319x(EnumC275419y.A03, "BLOCKING_UI", 'X', 6);
        A02 = enumC275319x7;
        A00 = new EnumC275319x[]{enumC275319x, enumC275319x2, enumC275319x3, enumC275319x4, enumC275319x5, enumC275319x6, enumC275319x7};
    }

    public EnumC275319x(EnumC275419y enumC275419y, String str, char c, int i) {
        super(str, i);
        this.mToken = c;
        this.mThreadPriority = enumC275419y;
        this.mAndroidThreadPriority = Integer.MIN_VALUE;
    }

    public static EnumC275319x A00(int i) {
        for (EnumC275319x enumC275319x : values()) {
            int i2 = enumC275319x.mAndroidThreadPriority;
            if (i2 != Integer.MIN_VALUE && i2 == i) {
                return enumC275319x;
            }
        }
        EnumC275419y enumC275419yA00 = AbstractC80363oB.A00(i);
        if (enumC275419yA00.androidThreadPriority != i) {
            C18960nH.A0N("Priority", "Unknown androidThreadPriority:%d.  Mapped to %s", Integer.valueOf(i), enumC275419yA00);
        }
        return A01(enumC275419yA00);
    }

    public static EnumC275319x A01(EnumC275419y enumC275419y) {
        for (EnumC275319x enumC275319x : values()) {
            EnumC275419y enumC275419y2 = enumC275319x.mThreadPriority;
            if (enumC275419y2 != null && enumC275419y2 == enumC275419y) {
                return enumC275319x;
            }
        }
        int iOrdinal = enumC275419y.ordinal();
        if (iOrdinal == 0) {
            return A07;
        }
        if (iOrdinal == 1) {
            return A02;
        }
        C18960nH.A0N("Priority", "Unknown threadPriority %s", enumC275419y);
        return A01;
    }

    public static EnumC275319x valueOf(String str) {
        return (EnumC275319x) Enum.valueOf(EnumC275319x.class, str);
    }

    public static EnumC275319x[] values() {
        return (EnumC275319x[]) A00.clone();
    }

    @NeverInline
    public int A02() {
        EnumC275419y enumC275419y;
        int i = this.mAndroidThreadPriority;
        if (i == Integer.MIN_VALUE ? (enumC275419y = this.mThreadPriority) != null : (enumC275419y = this.mThreadPriority) == null) {
            return enumC275419y != null ? enumC275419y.androidThreadPriority : i;
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }

    public EnumC275319x() {
        super("SUPER_HIGH", 5);
        this.mToken = 'S';
        this.mThreadPriority = null;
        this.mAndroidThreadPriority = 0;
    }
}
