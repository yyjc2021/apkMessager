package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.4SS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4SS extends Exception {
    public int errorCode;

    public C4SS(String str) {
        super(str);
        this.errorCode = 4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
