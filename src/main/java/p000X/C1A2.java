package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.1A2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1A2 {
    public final C4AV A00;
    public final File A01;
    public final File A02;
    public final File A03;

    public C1A2(C4AV c4av, File file, String str) {
        File file2 = new File(file, str);
        File file3 = new File(file, AbstractC10760Rg.A0Z(str, ".tmp"));
        File file4 = new File(file, AbstractC10760Rg.A0Z(str, ".old"));
        this.A00 = c4av;
        this.A02 = file2;
        this.A03 = file3;
        this.A01 = file4;
    }

    public Object A00() {
        File file = this.A02;
        if (file.exists()) {
            try {
                return this.A00.Ckn(file);
            } catch (IOException e) {
                C18960nH.A0I("AtomicFileHelper", "Cannot read file", e);
            }
        }
        File file2 = this.A01;
        if (!file2.exists()) {
            return null;
        }
        try {
            return this.A00.Ckn(file2);
        } catch (IOException e2) {
            C18960nH.A0I("AtomicFileHelper", "Cannot read file", e2);
            return null;
        }
    }

    public boolean A01(Object obj) {
        try {
            C4AV c4av = this.A00;
            File file = this.A03;
            c4av.DM4(file, obj);
            File file2 = this.A01;
            if (!file2.exists() || file2.delete()) {
                File file3 = this.A02;
                if (!file3.exists() || file3.renameTo(file2)) {
                    if (file.renameTo(file3)) {
                        return true;
                    }
                    file.delete();
                    file2.renameTo(file3);
                    return false;
                }
            }
            file.delete();
            return false;
        } catch (IOException e) {
            C18960nH.A0I("AtomicFileHelper", "Cannot write data to file", e);
            this.A03.delete();
            return false;
        }
    }
}
