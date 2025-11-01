package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GRn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34432GRn {
    public static final Long A00(ThreadKey threadKey) {
        if (threadKey.A15()) {
            return null;
        }
        return AbstractC165617oR.A0j(threadKey);
    }

    public static final Long A01(ThreadKey threadKey, String str) {
        if (str == null || threadKey.A15()) {
            return null;
        }
        return C18O.A0c(str);
    }

    public static void A02(C62112rg c62112rg, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey) {
        c62112rg.A6X("thread_id", A00(threadKey));
        c62112rg.A7f("thread_type", C135296Vz.A00(fbUserSession, enumC113335Tj, threadKey));
    }

    public static void A03(C62112rg c62112rg, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey) {
        c62112rg.A7f("thread_type", C135296Vz.A00(fbUserSession, enumC113335Tj, threadKey));
        c62112rg.A6X("thread_id", A00(threadKey));
    }

    public static void A04(C62112rg c62112rg, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        c62112rg.A6X("other_user_id", A01(threadKey, str));
        c62112rg.A5N("is_other_user_mo", C135286Vy.A00(fbUserSession, threadKey, str));
    }
}
