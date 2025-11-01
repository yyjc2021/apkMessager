package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Nhh */
/* loaded from: classes9.dex */
public final class C49157Nhh implements OXZ {
    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) {
        C24750yX.A0G(file, 0);
        Map mapA0A = C05A.A0A(NBP.A01);
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            synchronized (this) {
                Iterator itA12 = AnonymousClass001.A12(mapA0A);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    StringBuilder sb = (StringBuilder) entryA13.getValue();
                    String strA0Z = AbstractC10760Rg.A0Z(strA0j, ".txt");
                    File fileA0F = AnonymousClass001.A0F(file, strA0Z);
                    PrintStream printStream = new PrintStream(fileA0F);
                    printStream.print(sb.toString());
                    printStream.flush();
                    printStream.close();
                    AbstractC93744aC.A1M(Uri.fromFile(fileA0F), strA0Z, mapA0w);
                }
            }
            return C05A.A0A(mapA0w);
        } catch (IOException unused) {
            return C05A.A0E();
        }
    }

    @Override // p000X.OXZ
    public String getName() {
        return "BloksClient";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return C18N.A1X(AbstractC44812L6r.A0e(ECG.A0M()), 18311932368935977L);
    }
}
