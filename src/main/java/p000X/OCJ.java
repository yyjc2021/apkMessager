package p000X;

import com.facebook.storage.ionic.fbapps.IonicFBAppConnection;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OCJ implements Runnable {
    public static final String __redex_internal_original_name = "IonicFBAppConnection$BatchedOperationTask";
    public final List A00;
    public final /* synthetic */ IonicFBAppConnection A01;

    public OCJ(IonicFBAppConnection ionicFBAppConnection, List list) {
        this.A01 = ionicFBAppConnection;
        this.A00 = list;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        JSONObject jSONObjectA15;
        IonicFBAppConnection ionicFBAppConnection;
        File file;
        String strA00;
        File absoluteFile;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (MVS mvs : this.A00) {
            try {
                jSONObjectA15 = AnonymousClass001.A15();
                ionicFBAppConnection = this.A01;
                file = mvs.A05;
            } catch (JSONException e) {
                C273418w.A06(this.A01.A03).softReport("IOnic", "Failed creating json for path", e);
            }
            if (file == null) {
                strA00 = "__null__";
            } else {
                C103354sR c103354sR = ionicFBAppConnection.A06;
                try {
                    absoluteFile = file.getCanonicalFile();
                } catch (IOException unused) {
                    absoluteFile = file.getAbsoluteFile();
                    C24750yX.A0F(absoluteFile);
                }
                if (absoluteFile == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C103364sS c103364sS = c103354sR.A03;
                if (c103364sS != null) {
                    if (absoluteFile == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (c103364sS.A00(absoluteFile) != null) {
                        Stack stack = new Stack();
                        do {
                            String strA002 = c103364sS.A00(absoluteFile);
                            C24750yX.A0F(strA002);
                            if (strA002.length() == 0) {
                                break;
                            }
                            stack.add(c103354sR.A00(absoluteFile));
                            stack.add(File.separator);
                            absoluteFile = absoluteFile.getParentFile();
                        } while (absoluteFile != null);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        while (!stack.isEmpty()) {
                            sbA0k.append((String) stack.pop());
                        }
                        if (!file.isFile()) {
                            sbA0k.append(File.separator);
                        }
                        strA00 = sbA0k.toString();
                        if (strA00 == null) {
                        }
                    }
                }
                strA00 = C18M.A00(148);
                C273418w.A06(this.A01.A03).softReport("IOnic", "Failed creating json for path", e);
            }
            jSONObjectA15.put("sanitised_path", strA00);
            jSONObjectA15.put("io_bytes", mvs.A01);
            jSONObjectA15.put("success", mvs.A06);
            jSONObjectA15.put("timestamp_ms", mvs.A03);
            jSONObjectA15.put(C18M.A00(403), mvs.A02 - mvs.A04);
            jSONObjectA15.put("io_type", mvs.A00 == 0 ? "read" : "write");
            arrayListA0t.add(C24750yX.A03(jSONObjectA15));
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01.A05), C18M.A00(1435));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7u("io_data", arrayListA0t);
            c62112rgA0A.Beo();
        }
    }
}
