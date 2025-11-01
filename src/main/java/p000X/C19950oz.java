package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19950oz implements InterfaceC13230bV {
    public final File A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0E;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String string;
        C21660s1 c21660s1 = C19510oB.A04;
        if (c21660s1 != null) {
            ReportFieldString reportFieldString = AbstractC19630oQ.A6J;
            File file = this.A00;
            if (file != null) {
                File fileA0F = AnonymousClass001.A0F(file, "navmodules.txt");
                string = null;
                try {
                } catch (Exception e) {
                    AbstractC23000uN.A00().C3q("StartupConfigGEReading", e, null);
                }
                if (fileA0F.exists()) {
                    try {
                        BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0F);
                        try {
                            String line = bufferedReaderA0E.readLine();
                            bufferedReaderA0E.close();
                            string = line;
                        } finally {
                        }
                    } catch (IOException e2) {
                        AbstractC23000uN.A02("lacrima", "Reading granular exposures failed", e2).C3q("StartupConfigGEReading", e2, null);
                    }
                }
            } else {
                StringBuilder sb = c21660s1.A08;
                synchronized (sb) {
                    string = sb.toString();
                }
            }
            c19700oY.A0A(reportFieldString, string);
        }
    }

    public C19950oz(File file) {
        this.A00 = file;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }

    public C19950oz() {
        this.A00 = null;
    }
}
