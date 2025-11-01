package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GLh */
/* loaded from: classes7.dex */
public final class C34388GLh {
    public static final Message A00(Message message) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(message.A18);
        while (c4ggA0e.hasNext()) {
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(c4ggA0e);
            C5VS c5vsA00 = C5VS.A00();
            C24750yX.A0F(mediaResourceA0q);
            c5vsA00.A08(mediaResourceA0q);
            c5vsA00.A19 = true;
            ECG.A1O(c5vsA00, builder);
        }
        C5QF c5qfA0k = ECF.A0k(message);
        c5qfA0k.A0H(builder.build());
        return AbstractC93734aB.A0g(c5qfA0k);
    }

    public static final boolean A01(FbUserSession fbUserSession, Message message) {
        C4GG c4ggA0m = ECI.A0m(message.A18);
        while (c4ggA0m.hasNext()) {
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(c4ggA0m);
            if (((C117495fe) C1C7.A05(fbUserSession, 132626)).A00(GLD.A00(mediaResourceA0q)) != null || mediaResourceA0q.A0U != null) {
                return true;
            }
        }
        return false;
    }
}
