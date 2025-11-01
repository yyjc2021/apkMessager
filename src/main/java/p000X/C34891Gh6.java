package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Gh6 */
/* loaded from: classes7.dex */
public final class C34891Gh6 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SendMessageToMontageMethod";
    public FbUserSession A00;
    public C868742j A01;
    public C34124G8a A02;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A02.A00((Message) obj, null, null, arrayListA0t);
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "sendMessage");
        ECH.A1H(c864640t, "me/montage_thread_messages", arrayListA0t);
        return c864640t.A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws NumberFormatException {
        boolean z;
        Uri uri;
        Uri uri2;
        String string;
        String strA0q;
        Message message = (Message) obj;
        String strA0J = C0FA.A0J(c867842a.A01().A0G("thread_fbid"), null);
        AnonymousClass066.A00(strA0J);
        long j = Long.parseLong(strA0J);
        ImmutableList immutableListA0E = C0FA.A0E(c867842a.A01(), "mentioned_message_recipients_ids");
        if (!immutableListA0E.isEmpty()) {
            C1OF c1of = (C1OF) C272118f.A01(16587);
            String strA0q2 = AbstractC93744aC.A0q(c867842a.A01(), "story_card_fbid", null);
            ImmutableList immutableList = message.A18;
            if (immutableList.isEmpty() || AbstractC93734aB.A0r(immutableList, 0).A0y == null) {
                z = false;
                boolean z2 = immutableList.isEmpty() && AbstractC93734aB.A0r(immutableList, 0).A0L != null;
                if (!z || z2) {
                    uri = AbstractC93734aB.A0r(immutableList, 0).A0F;
                    MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
                    if (uri == null) {
                        uri2 = mediaResourceA0r.A0F;
                    } else {
                        if (mediaResourceA0r.A0G != null) {
                            uri2 = AbstractC93734aB.A0r(immutableList, 0).A0G;
                        }
                        strA0q = AbstractC93744aC.A0q(c867842a.A01(), C18M.A00(586), null);
                        if (strA0q2 != null && !string.equals("null_uri") && strA0q != null) {
                            c1of.A0F(message, immutableListA0E, strA0q2, string, strA0q, null, false);
                        }
                    }
                    string = uri2.toString();
                    strA0q = AbstractC93744aC.A0q(c867842a.A01(), C18M.A00(586), null);
                    if (strA0q2 != null) {
                        c1of.A0F(message, immutableListA0E, strA0q2, string, strA0q, null, false);
                    }
                } else {
                    string = AbstractC93744aC.A0q(c867842a.A01(), "thumbnail_image_uri", null) != null ? AbstractC93744aC.A0q(c867842a.A01(), "thumbnail_image_uri", null) : "null_uri";
                    strA0q = AbstractC93744aC.A0q(c867842a.A01(), C18M.A00(586), null);
                    if (strA0q2 != null) {
                    }
                }
            } else {
                z = true;
                if (!AbstractC93734aB.A0r(immutableList, 0).A0y.equals("video/mp4")) {
                }
                if (immutableList.isEmpty()) {
                    if (z) {
                        uri = AbstractC93734aB.A0r(immutableList, 0).A0F;
                        MediaResource mediaResourceA0r2 = AbstractC93734aB.A0r(immutableList, 0);
                        if (uri == null) {
                        }
                        string = uri2.toString();
                        strA0q = AbstractC93744aC.A0q(c867842a.A01(), C18M.A00(586), null);
                        if (strA0q2 != null) {
                        }
                    }
                }
            }
        }
        return C868742j.A00(j);
    }
}
