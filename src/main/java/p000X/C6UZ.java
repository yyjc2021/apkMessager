package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.model.messages.Message;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;

/* renamed from: X.6UZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UZ extends L8R {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public C6UZ() {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C2EZ c2ez = (C2EZ) C272118f.A01(16768);
        C60212oG c60212oG = (C60212oG) C272118f.A01(16901);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        C122355pR c122355pR = new C122355pR();
        c122355pR.A01 = "audio";
        c122355pR.A00 = "audio";
        AnonymousClass456 anonymousClass456 = (AnonymousClass456) C272118f.A01(65878);
        super(c2ez, c60212oG, (InterfaceC89704Gj) C272118f.A01(65994), (InterfaceC76643fi) C272118f.A01(131147), c0nh, anonymousClass456, interfaceC17960lN, c122355pR, new InterfaceC161567hK() { // from class: X.6Ua
        });
        this.A03 = C273318u.A00(131265);
        this.A00 = C273518x.A00(32879);
        this.A01 = C273518x.A00(148438);
        this.A02 = C273318u.A00(16396);
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
    }

    public final void A02(Uri uri) {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C273418w.A0G(this.A03);
        InterfaceC76133eY interfaceC76133eYBAh = super.A01.BAh(L9X.A00(uri, fbUserSessionA03).A00());
        if (interfaceC76133eYBAh == null || !(interfaceC76133eYBAh instanceof C114045Wp)) {
            return;
        }
        File file = ((C114045Wp) interfaceC76133eYBAh).A00;
        Uri uriFromFile = Uri.fromFile(file);
        try {
            if (!file.delete()) {
                C18960nH.A0G("AudioCache", "Audio file was not successfully deleted.");
            }
        } catch (SecurityException e) {
            C18960nH.A0J("AudioCache", "Audio file was not successfully deleted.", e);
        }
        AbstractC93754aD.A0I(this.A02).post(new RunnableC21556ARg(uriFromFile, this));
    }

    @NeverInline
    public final void A03(FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 0);
        AudioAttachmentData audioAttachmentDataA0A = ((C83343tv) C273418w.A0D(this.A00)).A0A(message, null);
        if (audioAttachmentDataA0A != null) {
            Uri uri = audioAttachmentDataA0A.A01;
            C24750yX.A0C(uri);
            A02(uri);
        }
    }
}
