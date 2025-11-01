package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class GAJ {
    public int A00;
    public FbUserSession A01;
    public ThreadKey A02;

    public static final void A00(FOV fov, GAJ gaj) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(596));
        if (c62112rgA0A.isSampled()) {
            ThreadKey threadKey = gaj.A02;
            c62112rgA0A.A6X("user_id", Long.valueOf(threadKey.A05));
            c62112rgA0A.A6X("other_user", Long.valueOf(threadKey.A02));
            AbstractC165637oT.A19(c62112rgA0A, threadKey);
            c62112rgA0A.A5q(AbstractC77253iK.A00(threadKey), "thread_type");
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(threadKey.A19()));
            int i = gaj.A00;
            c62112rgA0A.A5q(i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? FO7.UNKNOWN : FO7.NEW_MESSAGE : FO7.NOTIFICATION : FO7.CHAT_HEAD : FO7.SEARCH : FO7.DISPLAYED_ON_INBOX_ENTRY, "entry_point");
            c62112rgA0A.A5q(fov, TraceFieldType.AdhocEventName);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(FbUserSession fbUserSession, EnumC134146Rn enumC134146Rn) {
        FOV fov;
        C24750yX.A0G(fbUserSession, 0);
        if (enumC134146Rn.A00()) {
            fov = FOV.A0R;
        } else if (enumC134146Rn.A01()) {
            fov = FOV.A0Y;
        } else if (enumC134146Rn != EnumC134146Rn.A03) {
            return;
        } else {
            fov = FOV.A0M;
        }
        A00(fov, this);
    }
}
