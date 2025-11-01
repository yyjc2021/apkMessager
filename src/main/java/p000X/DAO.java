package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DAO {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final EnumC77263iL A00(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 == null) {
            return null;
        }
        int iOrdinal = c2m9.ordinal();
        if (iOrdinal == 13) {
            return EnumC77263iL.A02;
        }
        if (iOrdinal == 12) {
            return EnumC77263iL.A03;
        }
        if (iOrdinal == 0) {
            return EnumC77263iL.A0G;
        }
        if (iOrdinal == 1) {
            return EnumC77263iL.A0C;
        }
        if (iOrdinal == 21) {
            return EnumC77263iL.A01;
        }
        return null;
    }

    public static C62112rg A01(DAO dao) {
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) dao.A00.A00.get();
        return C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, C18M.A00(212));
    }

    public static final String A02(ThreadKey threadKey, String str) {
        if (threadKey != null) {
            return !threadKey.A15() ? C18O.A0g(threadKey) : str;
        }
        return null;
    }

    public static void A03(AnonymousClass088 anonymousClass088, C62112rg c62112rg, ThreadKey threadKey, String str) {
        c62112rg.A5q(anonymousClass088, "thread_type");
        c62112rg.A7f("thread_id", A02(threadKey, str));
    }

    public final void A04(ThreadKey threadKey, String str) {
        C62112rg c62112rgA01 = A01(this);
        if (c62112rgA01.isSampled()) {
            C62112rg.A07(c62112rgA01, "view_name", 8);
            c62112rgA01.A0F("action_type");
            A03(AbstractC22361AkM.A0A(c62112rgA01, threadKey, "MESSAGE_PERMISSIONS_ADMIN_TEXT_W_CTA"), c62112rgA01, threadKey, str);
            AbstractC22360AkL.A16(c62112rgA01, threadKey != null ? AbstractC165627oS.A1V(threadKey.A15() ? 1 : 0) : false);
        }
    }

    public final void A05(ThreadKey threadKey, String str, boolean z) {
        C62112rg c62112rgA01 = A01(this);
        if (c62112rgA01.isSampled()) {
            C62112rg.A07(c62112rgA01, "view_name", 8);
            c62112rgA01.A0H("action_type");
            c62112rgA01.A7f("selected_item", z ? "MESSAGE_PERMISSIONS_ADMIN_TEXT_W_CTA" : "MESSAGE_PERMISSIONS_ADMIN_TEXT_WO_CTA");
            A03(A00(threadKey), c62112rgA01, threadKey, str);
            AbstractC22360AkL.A16(c62112rgA01, threadKey.A15());
        }
    }
}
