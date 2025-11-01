package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79453mb extends RuntimeException {
    public C2CF encodedImage;

    public C79453mb(C2CF c2cf) {
        super("unknown image format");
        this.encodedImage = c2cf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
