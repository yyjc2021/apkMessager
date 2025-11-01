package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TC6 {
    public long A00 = Long.MIN_VALUE;
    public String A01;

    public TC6(String str) {
        this.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
