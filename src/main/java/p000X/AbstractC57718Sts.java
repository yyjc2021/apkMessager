package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Sts */
/* loaded from: classes11.dex */
public abstract class AbstractC57718Sts {
    public static SRC A00(SU6 su6, String str, byte[] bArr) {
        if (!"".isEmpty()) {
            throw C18O.A0W("Missing required properties:", "");
        }
        SRC src = new SRC();
        src.A01 = str;
        src.A02 = bArr;
        src.A00 = su6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return src;
    }
}
