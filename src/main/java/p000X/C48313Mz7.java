package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import java.io.File;
import java.io.IOException;

/* renamed from: X.Mz7 */
/* loaded from: classes9.dex */
public final class C48313Mz7 {
    public final Context A01 = FbInjector.A00();
    public final C273418w A00 = C273518x.A00(131280);

    public File A00(Uri uri, Integer num, String str, String str2, String str3) throws IOException {
        C18P.A1K(str3, num);
        if (!C24750yX.A0W(AbstractC34271GFu.A00(C0RG.A0u), 1, str2)) {
            return ((L9S) C273418w.A0D(this.A00)).A08(num, str, str3);
        }
        Context context = this.A01;
        String strA00 = AbstractC155987Tk.A00(context, uri);
        C0MD c0md = new C0MD();
        C24750yX.A0B(context);
        C0MD.A04(context, uri, c0md, C0XS.A03);
        C09370Kj c09370KjA0A = c0md.A0A();
        File file = new File(c09370KjA0A.getParent(), strA00);
        if (file.getParent() != null && !C24750yX.areEqual(file.getParent(), c09370KjA0A.getParent())) {
            throw new SecurityException("Attempted to reach a different destination with a probably malicious file name");
        }
        AbstractC44812L6r.A1T(file);
        if (c09370KjA0A.renameTo(file)) {
            return file;
        }
        throw AnonymousClass001.A0H("Can't copy file to temp cache folder");
    }
}
