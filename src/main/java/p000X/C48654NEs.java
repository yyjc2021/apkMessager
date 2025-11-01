package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.p123io.FileWriteMode;
import com.google.common.p123io.Files;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* renamed from: X.NEs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48654NEs {
    public Context A00;
    public C273418w A01;

    public static final void A00(Uri uri, C48654NEs c48654NEs) {
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.setData(uri);
        intentA0C.addFlags(1);
        Context context = c48654NEs.A00;
        if (intentA0C.resolveActivity(context.getPackageManager()) == null) {
            intentA0C.setDataAndType(uri, "text/html");
        }
        AbstractC10200Or.A0B(context, intentA0C);
    }

    public static final void A01(Doc doc, C48654NEs c48654NEs, InputStream inputStream) {
        String str = doc.A03;
        String strA02 = Files.A02(str);
        C24750yX.A0C(strA02);
        String strReplace = strA02.replace('/', '_');
        C24750yX.A0C(strReplace);
        String strReplace2 = strReplace.replace('\\', '_');
        C24750yX.A0C(strReplace2);
        String strA01 = Files.A01(str);
        File fileA09 = AbstractC44814L6t.A0F().A09(C0RG.A00, "", AbstractC10760Rg.A0N(strA01, '.'), strReplace2);
        if (fileA09 == null || inputStream == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileA09, RegularImmutableSet.A05.contains(FileWriteMode.A01));
            fileOutputStream = fileOutputStream2;
            AbstractC112445Ot.A00(inputStream, fileOutputStream2);
            C0MD c0md = new C0MD();
            c0md.A05 = fileA09;
            A00(c0md.A0A().A01().A00(c48654NEs.A00), c48654NEs);
            fileOutputStream2.close();
        } catch (Throwable th) {
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    public final void A02(FbUserSession fbUserSession, Doc doc, Integer num, boolean z) {
        C24750yX.A0I(fbUserSession, doc);
        AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16433);
        C1E6.A0E(L9u.A00(this, num, 38), anonymousClass469.submit(new OHD(3, this, doc, fbUserSession, z)), anonymousClass469);
    }
}
