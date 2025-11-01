package p000X;

import androidx.fragment.app.Fragment;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtS */
/* loaded from: classes7.dex */
public final class C33664FtS {
    public final C32791Fbu A00;

    public C33664FtS(Fragment fragment, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32791Fbu c32791Fbu = new C32791Fbu();
        c32791Fbu.A01 = C1Y9.A02;
        c32791Fbu.A04 = C1YE.A01;
        c32791Fbu.A00 = fragment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32791Fbu;
    }
}
