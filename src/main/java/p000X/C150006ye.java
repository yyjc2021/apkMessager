package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.6ye */
/* loaded from: classes4.dex */
public final class C150006ye {
    public final C273418w A00;
    public final Context A01;
    public final C1Ae A02;

    public C150006ye(C1Ae c1Ae) {
        this.A02 = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        this.A01 = context;
        this.A00 = C27791Ba.A00(context, 69572);
    }

    public Message A00(FbUserSession fbUserSession, ThreadKey threadKey, MediaResource mediaResource, CharSequence charSequence, String str) {
        String string;
        C24750yX.A0G(str, 4);
        A6P a6p = (A6P) C273418w.A0D(this.A00);
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        return a6p.A0H(fbUserSession, threadKey, mediaResource, string, str);
    }
}
