package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.16W */
/* loaded from: classes.dex */
public final class C16W extends C16Y {
    public int A00;
    public boolean A01;
    public boolean A02;
    public File[] A03;
    public final /* synthetic */ C16P A04;

    public C16W(File file, C16P c16p) {
        this.A04 = c16p;
        super.A00 = file;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC266616b
    public File A00() {
        int i;
        if (!this.A01 && this.A03 == null) {
            File[] fileArrListFiles = super.A00.listFiles();
            this.A03 = fileArrListFiles;
            if (fileArrListFiles == null) {
                this.A01 = true;
            }
        }
        File[] fileArr = this.A03;
        if (fileArr != null && (i = this.A00) < fileArr.length) {
            this.A00 = i + 1;
            return fileArr[i];
        }
        if (this.A02) {
            return null;
        }
        this.A02 = true;
        return super.A00;
    }
}
