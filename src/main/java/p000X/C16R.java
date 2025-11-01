package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.16R */
/* loaded from: classes.dex */
public final class C16R extends C16Y {
    public int A00;
    public boolean A01;
    public File[] A02;
    public final /* synthetic */ C16P A03;

    public C16R(File file, C16P c16p) {
        this.A03 = c16p;
        super.A00 = file;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0012, code lost:
    
        if (r4.A00 < r1.length) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0014, code lost:
    
        r2 = r4.A00;
        r4.A00 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x001c, code lost:
    
        return r1[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0028, code lost:
    
        if (r1.length != 0) goto L27;
     */
    @Override // p000X.AbstractC266616b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File A00() {
        if (!this.A01) {
            this.A01 = true;
            return super.A00;
        }
        File[] fileArrListFiles = this.A02;
        if (fileArrListFiles == null) {
            fileArrListFiles = super.A00.listFiles();
            this.A02 = fileArrListFiles;
            if (fileArrListFiles != null) {
            }
            return null;
        }
    }
}
