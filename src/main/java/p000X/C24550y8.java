package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.0y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24550y8 {
    public static final C0y7 A02 = new C0y7();
    public int A00;
    public long A01;

    @NeverInline
    public C24550y8(long j, int i) {
        this.A01 = j;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
