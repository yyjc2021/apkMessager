package p000X;

import java.io.File;

/* loaded from: classes9.dex */
public final class NjY implements InterfaceC17060jZ {
    public boolean A00;
    public final /* synthetic */ C5P3 A01;

    public NjY(C5P3 c5p3) {
        this.A01 = c5p3;
    }

    @Override // p000X.InterfaceC17060jZ
    public void Ci0(File file) {
        C5P3 c5p3 = this.A01;
        if (!c5p3.A02.equals(file) && !this.A00) {
            file.delete();
        }
        if (this.A00 && file.equals(c5p3.A03)) {
            this.A00 = false;
        }
    }

    @Override // p000X.InterfaceC17060jZ
    public void Ci9(File file) {
        if (this.A00 || !file.equals(this.A01.A03)) {
            return;
        }
        this.A00 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0027 A[PHI: r5
      0x0027: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v2 java.lang.String) binds: [B:35:0x001d, B:37:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004c  */
    @Override // p000X.InterfaceC17060jZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DLB(File file) {
        if (this.A00) {
            C5P3 c5p3 = this.A01;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf > 0) {
                String strSubstring = name.substring(iLastIndexOf);
                String str = ".cnt";
                if (!".cnt".equals(strSubstring)) {
                    str = ".tmp";
                    if (".tmp".equals(strSubstring)) {
                        String strSubstring2 = name.substring(0, iLastIndexOf);
                        if (str.equals(".tmp")) {
                            int iLastIndexOf2 = strSubstring2.lastIndexOf(46);
                            if (iLastIndexOf2 > 0) {
                                strSubstring2 = strSubstring2.substring(0, iLastIndexOf2);
                                if (C5P3.A00(c5p3, strSubstring2).equals(file.getParentFile())) {
                                }
                            }
                        } else if (C5P3.A00(c5p3, strSubstring2).equals(file.getParentFile())) {
                            if (str != ".tmp") {
                                C0CO.A04(str == ".cnt");
                                return;
                            } else if (file.lastModified() > c5p3.A01.now() - C5P3.A05) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        file.delete();
    }
}
