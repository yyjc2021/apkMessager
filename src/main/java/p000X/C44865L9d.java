package p000X;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.L9d */
/* loaded from: classes9.dex */
public final class C44865L9d implements InterfaceC164117lc {
    public final File A00;
    public final String A01;
    public final /* synthetic */ C5P3 A02;

    public C44865L9d(C5P3 c5p3, File file, String str) {
        this.A02 = c5p3;
        this.A01 = str;
        this.A00 = file;
    }

    @Override // p000X.InterfaceC164117lc
    public boolean AFA() {
        File file = this.A00;
        return !file.exists() || file.delete();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0040  */
    @Override // p000X.InterfaceC164117lc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C114045Wp AGw() throws C46546MEw {
        Integer num;
        C5P3 c5p3 = this.A02;
        long jNow = c5p3.A01.now();
        File fileA01 = c5p3.A01(this.A01);
        try {
            C5P2.A01(this.A00, fileA01);
            if (fileA01.exists()) {
                fileA01.setLastModified(jNow);
            }
            return new C114045Wp(fileA01);
        } catch (C46546MEw e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                num = C0RG.A1O;
            } else if (cause instanceof C46539MEl) {
                num = C0RG.A1G;
            } else if (cause instanceof FileNotFoundException) {
                num = C0RG.A15;
            }
            c5p3.A00.Bfd(C5P3.class, num, "commit", e);
            throw e;
        }
    }

    @Override // p000X.InterfaceC164117lc
    public void DMF(InterfaceC75553dF interfaceC75553dF) throws IOException {
        try {
            File file = this.A00;
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
            try {
                C44864L9c c44864L9c = new C44864L9c(fileOutputStreamA0b);
                c44864L9c.A00 = 0L;
                interfaceC75553dF.DM5(c44864L9c);
                c44864L9c.flush();
                long j = c44864L9c.A00;
                fileOutputStreamA0b.close();
                if (file.length() != j) {
                    throw new C46545MEv(AbstractC10760Rg.A0j("File was not written completely. Expected: ", ", found: ", j, file.length()));
                }
            } catch (Throwable th) {
                fileOutputStreamA0b.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            this.A02.A00.Bfd(C5P3.class, C0RG.A0u, "updateResource", e);
            throw e;
        }
    }
}
