package p000X;

import android.os.StrictMode;
import com.facebook.soloader.SoLoaderULErrorFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.144, reason: invalid class name */
/* loaded from: classes.dex */
public class AnonymousClass144 extends C15G {
    public int A00;
    public final File A01;

    @Override // p000X.C15G
    public int A04(StrictMode.ThreadPolicy threadPolicy, String str, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File file = this.A01;
        if (C20050pB.A05 == null) {
            throw AnonymousClass001.A0P("SoLoader.init() not yet called");
        }
        File fileA09 = A09(str);
        if (fileA09 == null) {
            file.getCanonicalPath();
            return 0;
        }
        String canonicalPath = fileA09.getCanonicalPath();
        if ((i & 1) != 0 && (this.A00 & 2) != 0) {
            return 2;
        }
        if ((this.A00 & 1) != 0) {
            C00V c00v = new C00V();
            c00v.A00 = fileA09;
            FileInputStream fileInputStream = new FileInputStream(fileA09);
            c00v.A01 = fileInputStream;
            c00v.A02 = fileInputStream.getChannel();
            try {
                C23090uW.A03(threadPolicy, c00v, str, i);
                c00v.close();
            } catch (Throwable th) {
                try {
                    c00v.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
        try {
            C20050pB.A05.load(canonicalPath, i);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            throw SoLoaderULErrorFactory.create(str, e);
        }
    }

    @Override // p000X.C15G
    public String A06() {
        return "DirectorySoSource";
    }

    public File A09(String str) {
        File file = new File(this.A01, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    @Override // p000X.C15G
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.A01.getCanonicalPath());
        } catch (IOException unused) {
            name = this.A01.getName();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(A06());
        sbA0k.append("[root = ");
        sbA0k.append(name);
        sbA0k.append(" flags = ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0g(sbA0k, ']');
    }

    public AnonymousClass144(File file, int i) {
        this.A01 = file;
        this.A00 = i;
    }

    @Override // p000X.C15G
    public String[] A02(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File fileA09 = A09(str);
        if (fileA09 == null) {
            return null;
        }
        C00V c00v = new C00V();
        c00v.A00 = fileA09;
        FileInputStream fileInputStream = new FileInputStream(fileA09);
        c00v.A01 = fileInputStream;
        c00v.A02 = fileInputStream.getChannel();
        try {
            String[] strArrA06 = C23090uW.A06(c00v, str);
            c00v.close();
            return strArrA06;
        } catch (Throwable th) {
            try {
                c00v.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.C15G
    public File A05(String str) {
        return A09(str);
    }

    @Override // p000X.C15G
    public String A07(String str) {
        File fileA09 = A09(str);
        if (fileA09 == null) {
            return null;
        }
        return fileA09.getCanonicalPath();
    }
}
