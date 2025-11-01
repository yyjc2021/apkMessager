package p000X;

import android.graphics.Typeface;
import java.io.File;

/* renamed from: X.4G4, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C4G4 {
    public static final C50022Ig A00 = C50022Ig.A00;
    public static final C4G4 A01 = new C4G4() { // from class: X.2Ih
        @Override // p000X.C4G4
        public /* bridge */ /* synthetic */ Object AIN(File file) {
            return file;
        }
    };
    public static final C4G4 A02 = new C4G4() { // from class: X.2Ii
        @Override // p000X.C4G4
        public /* bridge */ /* synthetic */ Object AIN(File file) {
            Typeface typefaceCreateFromFile = null;
            if (file == null) {
                return null;
            }
            try {
                typefaceCreateFromFile = Typeface.createFromFile(file);
                return typefaceCreateFromFile;
            } catch (RuntimeException unused) {
                return typefaceCreateFromFile;
            }
        }
    };

    Object AIN(File file);
}
