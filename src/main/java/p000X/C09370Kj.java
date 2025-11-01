package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Kj */
/* loaded from: classes.dex */
public final class C09370Kj extends File {
    public final String extension;
    public final String mimeType;

    public final C12950b3 A00() {
        C0Zy c0Zy = new C0Zy();
        C12950b3 c12950b3 = new C12950b3();
        c12950b3.A00 = this;
        c12950b3.A01 = c0Zy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c12950b3;
    }

    public final C12950b3 A01() {
        C12400Yy c12400Yy = new C12400Yy();
        C12950b3 c12950b3 = new C12950b3();
        c12950b3.A00 = this;
        c12950b3.A01 = c12400Yy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c12950b3;
    }

    public C09370Kj(String str, String str2, String str3) {
        super(str);
        this.extension = str2;
        this.mimeType = str3;
    }
}
