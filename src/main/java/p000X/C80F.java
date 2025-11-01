package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.80F, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C80F {
    public final C273418w A00 = C273518x.A00(148138);

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r8.equals("video/mp4") != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C118365ha A00(MessengerExternalMediaResource messengerExternalMediaResource) {
        String str;
        String string;
        C24750yX.A0G(messengerExternalMediaResource, 0);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        MediaResource mediaResource = messengerExternalMediaResource.A02;
        String str2 = mediaResource != null ? mediaResource.A0i : null;
        C118365ha c118365ha = new C118365ha();
        if (mediaResource != null && (str = mediaResource.A0y) != null) {
            if (!C24750yX.A0W("image/", 1, str)) {
                AbstractC165617oR.A19(this.A00, fbUserSessionA02, 0);
                if (C18N.A1X(C1CO.A08(), 36322937854447143L)) {
                }
            }
            C130776Dg c130776Dg = new C130776Dg();
            c130776Dg.A06 = mediaResource;
            Uri uri = messengerExternalMediaResource.A01;
            if (uri == null || (string = uri.toString()) == null) {
                string = "";
            }
            c130776Dg.A0H = string;
            c130776Dg.A02 = mediaResource.A04;
            c130776Dg.A01 = mediaResource.A00;
            c130776Dg.A0K = true;
            c118365ha.A00 = AbstractC93734aB.A0y(new Photo(c130776Dg));
            if (str2 != null) {
                c118365ha.A01(C113925Wb.A00, new C186288pk(str2, 1));
            }
            return c118365ha;
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0a("Unsupported mimetype {", null, '}'));
    }
}
