package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.8Ec */
/* loaded from: classes5.dex */
public final class C174838Ec implements OXZ {
    public final Map A01 = new HashMap();
    public final C273418w A00 = C273518x.A00(65727);

    @NeverInline
    public C174838Ec() {
    }

    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) throws IOException {
        C24750yX.A0G(file, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        Map map = this.A01;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            try {
                String strA0Z = AbstractC10760Rg.A0Z(strA0h, ".txt");
                String strA0c = AnonymousClass001.A0c(strA0h, map);
                C24750yX.A0G(strA0Z, 2);
                C38161kz c38161kz = new C38161kz(file, strA0Z);
                PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(c38161kz.BP7()));
                try {
                    printWriter.print(strA0c);
                    printWriter.close();
                    Uri uriFromFile = Uri.fromFile(c38161kz);
                    C24750yX.A0C(uriFromFile);
                    AbstractC93744aC.A1M(uriFromFile, AbstractC10760Rg.A0Z(strA0h, ".txt"), mapA0w);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(printWriter, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                C273418w.A06(this.A00).DBI("AREngineServices::CameraARBugReportLogger", "Exception getting report data");
            }
        }
        return mapA0w;
    }

    @Override // p000X.OXZ
    public String getName() {
        return "CameraAR";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return false;
    }
}
