package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.9vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208649vm {
    public final Context A00 = C18N.A0D();

    public final Message A00(FbUserSession fbUserSession, Message message) {
        C5Yc c5Yc;
        C5QF c5qf;
        Resources resources;
        int i;
        boolean zA0V = C24750yX.A0V(fbUserSession, message);
        if (C18N.A1X(C1CO.A08(), 36310478154170746L) && (c5Yc = message.A0C) != C5Yc.NONE && c5Yc != null) {
            int iOrdinal = c5Yc.ordinal();
            if (iOrdinal == zA0V) {
                c5qf = new C5QF(message);
                resources = this.A00.getResources();
                i = 2132021816;
            } else if (iOrdinal == 2) {
                c5qf = new C5QF(message);
                resources = this.A00.getResources();
                i = 2132021818;
            } else if (iOrdinal == 3) {
                c5qf = new C5QF(message);
                resources = this.A00.getResources();
                i = 2132021819;
            }
            C5QF.A00(c5qf, resources.getString(i));
            return AbstractC93734aB.A0g(c5qf);
        }
        return message;
    }
}
