package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C69723Hb {
    public long A00;
    public C119195jf A01;

    @NeverInline
    public C69723Hb(C119195jf c119195jf, long j) {
        this.A01 = c119195jf;
        this.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
