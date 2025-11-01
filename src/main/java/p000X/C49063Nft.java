package p000X;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;

/* renamed from: X.Nft, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49063Nft implements OTB {
    public static String A02 = "";
    public Context A00;
    public NGe A01;

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    @Override // p000X.OTB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String Cu7() {
        StringBuilder sbA0k;
        String str;
        String message;
        InputStreamReader inputStreamReaderA0a;
        String str2 = A02;
        if (str2.length() != 0) {
            return str2;
        }
        String str3 = "";
        NGe nGe = this.A01;
        int iA00 = ECG.A00();
        try {
            nGe.A02(iA00);
            nGe.A04(iA00, "file_name", "f6b02df5baf23e15db556a2cfd4565fd935a4d93.js");
            nGe.A04(iA00, "js_name", "ai_agent_web_chat_suppression_ota");
            inputStreamReaderA0a = AbstractC44815L6u.A0a(this.A00, "f6b02df5baf23e15db556a2cfd4565fd935a4d93.js");
        } catch (FileNotFoundException e) {
            e = e;
            sbA0k = AnonymousClass001.A0k();
            str = "file_not_found_exception ";
            sbA0k.append(str);
            message = e.getMessage();
            if (message == null) {
                message = "";
            }
            nGe.A03(iA00, AnonymousClass001.A0e(message, sbA0k));
            nGe.A01(iA00);
            if (str3.length() != 0) {
            }
            return str3;
        } catch (Exception e2) {
            e = e2;
            sbA0k = AnonymousClass001.A0k();
            str = "unknown error ";
            sbA0k.append(str);
            message = e.getMessage();
            if (message == null) {
            }
            nGe.A03(iA00, AnonymousClass001.A0e(message, sbA0k));
            nGe.A01(iA00);
            if (str3.length() != 0) {
            }
            return str3;
        }
        try {
            String strA00 = AnonymousClass063.A00(inputStreamReaderA0a);
            NGe.A00(nGe, inputStreamReaderA0a, strA00, iA00);
            str3 = strA00;
            if (str3.length() != 0) {
                A02 = str3;
            }
            return str3;
        } finally {
        }
    }
}
