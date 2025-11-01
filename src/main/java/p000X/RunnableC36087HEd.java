package p000X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.io.File;

/* renamed from: X.HEd */
/* loaded from: classes7.dex */
public final class RunnableC36087HEd implements Runnable {
    public static final String __redex_internal_original_name = "MsysAdvancedCryptoAttachmentForwardHelper$sendDocAttachmentMessage$1";
    public final /* synthetic */ Message A00;
    public final /* synthetic */ HNB A01;
    public final /* synthetic */ GJH A02;
    public final /* synthetic */ String A03;

    public RunnableC36087HEd(Message message, HNB hnb, GJH gjh, String str) {
        this.A00 = message;
        this.A02 = gjh;
        this.A03 = str;
        this.A01 = hnb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message message = this.A00;
        ImmutableList immutableList = message.A18;
        C24750yX.A0C(immutableList);
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Message Threadkey isnull");
        }
        C0CO.A07(AnonymousClass001.A1P(immutableList.size(), 1), "Attachments' size doesn't equal to 1", new Object[0]);
        MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
        GJH gjh = this.A02;
        Uri uri = mediaResourceA0r.A0G;
        if (uri == null) {
            throw AnonymousClass001.A0P("Attachment uri is null");
        }
        String path = uri.getPath();
        if (path == null) {
            throw AnonymousClass001.A0P("The path of attachment's uri is null");
        }
        if (GGQ.A01(uri) != C0RG.A01 && GGQ.A01(uri) == C0RG.A00) {
            try {
                Cursor cursorA01 = C09J.A01(gjh.A00.getContentResolver(), uri, null, null, null, null, 850875015);
                if (cursorA01 != null) {
                    try {
                        cursorA01.moveToFirst();
                        String string = cursorA01.getString(0);
                        if (string != null) {
                            path = string;
                        }
                    } catch (SecurityException unused) {
                    } finally {
                        cursorA01.close();
                    }
                }
            } catch (SecurityException unused2) {
            }
        }
        C0MD c0md = new C0MD();
        File fileA0G = AnonymousClass001.A0G(path);
        C0P9 c0p9 = C0P9.A02;
        Context context = gjh.A00;
        C24750yX.A0B(context);
        C0PK c0pkA00 = c0p9.A00(context);
        c0md.A05 = fileA0G;
        c0md.A01 = c0pkA00;
        c0md.A06 = true;
        C09370Kj c09370KjA0A = c0md.A0A();
        if (!c09370KjA0A.exists()) {
            C273418w.A06(gjh.A03).DBJ("MsysSendMessage", "Local file for file send can't be found", 1);
            return;
        }
        C273418w.A0G(gjh.A05);
        String str = message.A1r;
        String str2 = message.A1g;
        LoggingOption loggingOptionA01 = C112735Qb.A01(null, 13, str2 != null ? C18O.A0c(str2) : null, str, null, this.A03);
        C877146l c877146l = (C877146l) C273418w.A0D(gjh.A07);
        String strA00 = C112785Qg.A00(gjh.A09, threadKey);
        String strA13 = AbstractC93734aB.A13(message);
        String name = c09370KjA0A.getName();
        String path2 = c09370KjA0A.getPath();
        String str3 = mediaResourceA0r.A0y;
        if (str3 == null) {
            throw AnonymousClass001.A0O();
        }
        c877146l.A0R(loggingOptionA01, null, null, strA00, strA13, name, path2, str3).A00(EDK.A01(this.A01, gjh, 30));
    }
}
