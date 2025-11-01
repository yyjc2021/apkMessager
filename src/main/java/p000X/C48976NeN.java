package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.NeN */
/* loaded from: classes9.dex */
public final class C48976NeN implements InterfaceC161947hw {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC161947hw
    public C2R7 AVk(String str, long j) {
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(1202));
        c2r7A0H.A01 = j;
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "device");
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(c38941mF);
        long length = 0;
        try {
            File parentFile = this.A00.getFilesDir().getParentFile();
            Preconditions.checkNotNull(parentFile);
            File[] fileArrListFiles = new File(parentFile.getPath(), AbstractC93724aA.A00(329)).listFiles();
            ArrayList arrayListA00 = AbstractC29301Ir.A00(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    length += file.length();
                    C47999Mrp c47999Mrp = new C47999Mrp();
                    c47999Mrp.A01 = file.getName();
                    c47999Mrp.A00 = file.length();
                    arrayListA00.add(c47999Mrp);
                }
            }
            Collections.sort(arrayListA00, C47999Mrp.A02);
            for (C47999Mrp c47999Mrp2 : arrayListA00.subList(0, Math.min(50, arrayListA00.size()))) {
                C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w.A0r("name", c47999Mrp2.A01);
                c2l6A0w.A0o("size", c47999Mrp2.A00);
                c77173i9A0W.A0h(c2l6A0w);
            }
        } catch (Exception unused) {
        }
        c2r7A0H.A0D("db_folder_size", length);
        c2r7A0H.A09(c77173i9A0W, "db_top_sizes");
        return c2r7A0H;
    }
}
