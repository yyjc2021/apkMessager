package p000X;

import com.facebook.inject.FbInjector;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.McE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47096McE {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0AK] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static List A00(File file, Function1 function1, boolean z) {
        ?? A0u;
        Object objInvoke = function1.invoke(file);
        AbstractC165637oT.A12(FbInjector.A00());
        int iA08 = C18N.A08(C1CO.A08(), 36592056215339373L);
        if (iA08 > 0) {
            String str = z ? "[dry-run] " : "";
            long length = file.length();
            if (length == 0 || length < iA08) {
                file.getPath();
            } else {
                String canonicalPath = ((File) function1.invoke(file)).getCanonicalPath();
                AbstractC93764aE.A0h();
                int iA082 = C18N.A08(C1CO.A08(), 36592056215404910L);
                if (iA082 > 0) {
                    int iCeil = (int) Math.ceil(length / iA082);
                    byte[] bArrA03 = z ? new byte[0] : C0KJ.A03(file);
                    try {
                        C066307b c066307bA09 = AbstractC066207a.A09(0, iCeil);
                        A0u = AnonymousClass177.A1R(c066307bA09);
                        Iterator it = c066307bA09.iterator();
                        while (it.hasNext()) {
                            int iA03 = AbstractC22352AkD.A03(it);
                            int i = iA03 + 1;
                            File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0r(canonicalPath, "@chunk_", "_of_", i, iCeil));
                            if (!z) {
                                byte[] bArrA0K = AbstractC061004r.A0K(AbstractC066207a.A09(iA03 * iA082, Math.min(i * iA082, (int) length)), bArrA03);
                                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0G);
                                try {
                                    fileOutputStreamA0b.write(bArrA0K);
                                    fileOutputStreamA0b.close();
                                } finally {
                                }
                            }
                            A0u.add(fileA0G);
                        }
                    } catch (Throwable th) {
                        A0u = AbstractC22352AkD.A0u(th);
                    }
                    boolean z2 = A0u instanceof C0AK;
                    if (!z2) {
                        file.getPath();
                    }
                    Throwable thA00 = C0AW.A00(A0u);
                    if (thA00 != null) {
                        C18960nH.A0I("AttachmentChunker", AbstractC10760Rg.A0k(str, "Failed to chunk ", file.getPath()), thA00);
                    }
                    List listA07 = C24750yX.A07(objInvoke);
                    List list = A0u;
                    if (z2) {
                        list = listA07;
                    }
                    return list;
                }
            }
        }
        return C24750yX.A07(objInvoke);
    }
}
