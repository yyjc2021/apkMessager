package p000X;

import android.os.Environment;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5P3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5P3 implements InterfaceC164917my {
    public static final long A05 = TimeUnit.MINUTES.toMillis(30);
    public final InterfaceC89704Gj A00;
    public final InterfaceC17960lN A01;
    public final File A02;
    public final File A03;
    public final boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5P3(InterfaceC89704Gj interfaceC89704Gj, File file, int i) throws IOException {
        File file2;
        String canonicalPath;
        this.A02 = file;
        boolean zContains = false;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                String string = externalStorageDirectory.toString();
                try {
                    canonicalPath = file.getCanonicalPath();
                } catch (IOException e) {
                    e = e;
                    canonicalPath = null;
                }
                try {
                    zContains = canonicalPath.contains(string);
                } catch (IOException e2) {
                    e = e2;
                    interfaceC89704Gj.Bfd(C5P3.class, C0RG.A08, AbstractC10760Rg.A0Z("failed to read folder to check if external: ", canonicalPath), e);
                    this.A04 = zContains;
                    this.A03 = new File(file, String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i)));
                    this.A00 = interfaceC89704Gj;
                    file2 = this.A02;
                    if (!file2.exists()) {
                    }
                    this.A01 = C17980lP.A00;
                }
            }
        } catch (Exception e3) {
            interfaceC89704Gj.Bfd(C5P3.class, C0RG.A08, "failed to get the external storage directory!", e3);
        }
        this.A04 = zContains;
        this.A03 = new File(file, String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i)));
        this.A00 = interfaceC89704Gj;
        file2 = this.A02;
        if (!file2.exists()) {
            try {
                C5P2.A00(this.A03);
            } catch (C155087Md unused) {
                InterfaceC89704Gj interfaceC89704Gj2 = this.A00;
                Integer num = C0RG.A02;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("version directory could not be created: ");
                interfaceC89704Gj2.Bfd(C5P3.class, num, AnonymousClass001.A0b(this.A03, sbA0k), null);
            }
        } else if (!this.A03.exists()) {
            C0PT.A02(file2);
            C5P2.A00(this.A03);
        }
        this.A01 = C17980lP.A00;
    }

    public static File A00(C5P3 c5p3, String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = new StringBuilder();
        sb.append(c5p3.A03);
        sb.append(File.separator);
        sb.append(strValueOf);
        return new File(sb.toString());
    }

    public File A01(String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = new StringBuilder();
        sb.append(this.A03);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(strValueOf);
        return new File(AbstractC10760Rg.A0x(sb.toString(), str2, str, ".cnt"));
    }

    @Override // p000X.InterfaceC164917my
    public void AFG() {
        C0PT.A01(this.A02);
    }

    @Override // p000X.InterfaceC164917my
    public boolean AI4(String str, Object obj) {
        return A01(str).exists();
    }

    @Override // p000X.InterfaceC164917my
    public /* bridge */ /* synthetic */ Collection AmQ() {
        C5P4 c5p4 = new C5P4(this);
        C0PT.A00(c5p4, this.A03);
        return Collections.unmodifiableList(c5p4.A00);
    }

    @Override // p000X.InterfaceC164917my
    public InterfaceC76133eY BAk(Object obj, String str) {
        File fileA01 = A01(str);
        if (!fileA01.exists()) {
            return null;
        }
        fileA01.setLastModified(this.A01.now());
        return new C114045Wp(fileA01);
    }

    @Override // p000X.InterfaceC164917my
    public InterfaceC164117lc BUF(Object obj, String str) throws Throwable {
        InterfaceC89704Gj interfaceC89704Gj;
        Integer num;
        File fileA00 = A00(this, str);
        if (fileA00.exists()) {
            return new C44865L9d(this, File.createTempFile(AbstractC10760Rg.A0Z(str, "."), ".tmp", fileA00), str);
        }
        try {
            C5P2.A00(fileA00);
            try {
                return new C44865L9d(this, File.createTempFile(AbstractC10760Rg.A0Z(str, "."), ".tmp", fileA00), str);
            } catch (IOException e) {
                e = e;
                interfaceC89704Gj = this.A00;
                num = C0RG.A0j;
            }
        } catch (C155087Md e2) {
            e = e2;
            interfaceC89704Gj = this.A00;
            num = C0RG.A02;
        }
        interfaceC89704Gj.Bfd(C5P3.class, num, "insert", e);
        throw e;
    }

    @Override // p000X.InterfaceC164917my
    public void Cjq() {
        C0PT.A00(new NjY(this), this.A02);
    }

    @Override // p000X.InterfaceC164917my
    public long Cnv(InterfaceC164427m9 interfaceC164427m9) {
        File file = ((C158477bv) interfaceC164427m9).A02.A00;
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    @Override // p000X.InterfaceC164917my
    public long Cnw(String str) {
        File fileA01 = A01(str);
        if (!fileA01.exists()) {
            return 0L;
        }
        long length = fileA01.length();
        if (fileA01.delete()) {
            return length;
        }
        return -1L;
    }

    @Override // p000X.InterfaceC164917my
    public boolean isExternal() {
        return this.A04;
    }
}
