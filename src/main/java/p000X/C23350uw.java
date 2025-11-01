package p000X;

import android.content.Context;
import com.facebook.acra.util.InputStreamField;
import com.facebook.acra.util.JsonReportWriter;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23350uw implements InterfaceC23310us {
    public Context A00;
    public C23400v1 A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    @Override // p000X.InterfaceC23310us
    public boolean Cuq(InterfaceC20860qg interfaceC20860qg, File file, String str, Map map, int i) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            File file2 = (File) entryA13.getValue();
            if (file2.exists()) {
                mapA0w.put(entryA13.getKey(), new InputStreamField(new FileInputStream(file2), true, true, file2.length()));
            } else {
                C18960nH.A0O("lacrima", "Attachment missing: %s %s", entryA13.getKey(), file2.getPath());
            }
        }
        C23400v1 c23400v1 = this.A01;
        HashMap mapA01 = mapA0w;
        if (c23400v1 != null) {
            if (c23400v1.A05) {
                interfaceC20860qg = new C23380uz(interfaceC20860qg, c23400v1);
            }
            mapA01 = c23400v1.A01(mapA0w);
        }
        File fileA0F = AnonymousClass001.A0F(this.A00.getDir("errorreporting", 0), "reports_upload");
        fileA0F.mkdirs();
        if (file != null) {
            return JsonReportWriter.writeGzipJsonReport(interfaceC20860qg.Aay(), mapA01, AbstractC10760Rg.A01(file.getName(), ".gz", fileA0F));
        }
        C18960nH.A0N("lacrima", "Could not write report %s", str);
        return false;
    }

    @Override // p000X.InterfaceC23310us
    public boolean ADf(Context context) {
        return true;
    }
}
