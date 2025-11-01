package p000X;

import java.io.File;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5P4 */
/* loaded from: classes4.dex */
public final class C5P4 implements InterfaceC17060jZ {
    public final List A00 = AnonymousClass001.A0t();
    public final /* synthetic */ C5P3 A01;

    public C5P4(C5P3 c5p3) {
        this.A01 = c5p3;
    }

    @Override // p000X.InterfaceC17060jZ
    public void Ci0(File file) {
    }

    @Override // p000X.InterfaceC17060jZ
    public void Ci9(File file) {
    }

    @Override // p000X.InterfaceC17060jZ
    public void DLB(File file) {
        C5P3 c5p3 = this.A01;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            String strSubstring = name.substring(iLastIndexOf);
            String str = ".cnt";
            if (!".cnt".equals(strSubstring)) {
                str = ".tmp";
                if (!".tmp".equals(strSubstring)) {
                    return;
                }
            }
            String strSubstring2 = name.substring(0, iLastIndexOf);
            if (str.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring2.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return;
                } else {
                    strSubstring2 = strSubstring2.substring(0, iLastIndexOf2);
                }
            }
            if (C5P3.A00(c5p3, strSubstring2).equals(file.getParentFile()) && str == ".cnt") {
                List list = this.A00;
                C158477bv c158477bv = new C158477bv();
                C0CO.A02(strSubstring2);
                c158477bv.A03 = strSubstring2;
                c158477bv.A02 = new C114045Wp(file);
                c158477bv.A00 = -1L;
                c158477bv.A01 = -1L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(c158477bv);
            }
        }
    }
}
