package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.IOException;

/* renamed from: X.63R */
/* loaded from: classes4.dex */
public final class C63R {
    public static final CallerContext A06 = CallerContext.A0C("MediaPreviewLoader", "set_cover_photo");
    public final C273418w A03 = C273518x.A00(32937);
    public final C273418w A05 = C273518x.A00(100480);
    public final C273418w A01 = C273518x.A00(68762);
    public final C273418w A00 = C273518x.A00(32785);
    public final C273418w A04 = C273518x.A00(68761);
    public final C273418w A02 = C273518x.A00(16422);

    public static final Uri A00(Context context, C63R c63r, File file) {
        try {
            C273418w.A0G(c63r.A05);
            C0MD c0md = new C0MD();
            c0md.A05 = file;
            return c0md.A0A().A01().A00(context);
        } catch (IOException e) {
            C18960nH.A0Q("MediaPreviewLoader", e, AnonymousClass001.A0Z(file, "error when retrieving uri for file: ", AnonymousClass001.A0k()));
            return null;
        }
    }

    public static final ListenableFuture A01(Context context, Uri uri, FbUserSession fbUserSession, Message message, C63R c63r, C63T c63t) {
        C876846i c876846i = (C876846i) C273418w.A0D(c63r.A03);
        C2F8 c2f8A01 = C2F8.A01(uri);
        C2CA c2ca = new C2CA();
        c2ca.A0C = true;
        c2ca.A0A = true;
        c2f8A01.A04 = new C2C8(c2ca);
        C4AG c4agA09 = c876846i.A05.A09(c2f8A01.A04(), C876846i.A0M);
        if (c4agA09 == null) {
            ListenableFuture listenableFuture = C1FJ.A01;
            C24750yX.A0C(listenableFuture);
            return listenableFuture;
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        c4agA09.DDv(new C31G(0, context, c63t, fbUserSession, message, c63r, settableFutureA0f), C273418w.A0E(c63r.A02));
        return settableFutureA0f;
    }

    public static final File A02(FbUserSession fbUserSession, Message message, C63R c63r) {
        String str = message.A1f;
        if (str == null) {
            throw AnonymousClass001.A0L("Message id can't be null for notification media previews");
        }
        C0M4 c0m4 = c63r.A01.A00;
        Uri uriA02 = ((C126785y7) c0m4.get()).A02(fbUserSession, message);
        if (uriA02 == null) {
            return null;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uriA02.toString());
        C24750yX.A0F(fileExtensionFromUrl);
        if (fileExtensionFromUrl.length() == 0) {
            C63T c63tA03 = ((C126785y7) c0m4.get()).A03(fbUserSession, message);
            fileExtensionFromUrl = c63tA03 != null ? c63tA03.A01 : "tmp";
        }
        return ((N22) AbstractC29061Hl.A06(fbUserSession, 114893)).A02("notif_", AbstractC10760Rg.A0N(fileExtensionFromUrl, '.'), str);
    }
}
