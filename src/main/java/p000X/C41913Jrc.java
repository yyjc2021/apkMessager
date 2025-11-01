package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Jrc */
/* loaded from: classes8.dex */
public final class C41913Jrc {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final String A00(EnumC113145Sj enumC113145Sj) {
        AbstractC57691StR abstractC57691StR = AbstractC57691StR.$redex_init_class;
        int iOrdinal = enumC113145Sj.ordinal();
        return iOrdinal != 9 ? iOrdinal != 10 ? iOrdinal != 11 ? iOrdinal != 12 ? "unknown_avatar_power_up" : "cry_avatar_power_up" : "laugh_avatar_power_up" : "angry_avatar_power_up" : "love_avatar_power_up";
    }

    public static void A01(C62112rg c62112rg, EnumC113145Sj enumC113145Sj, String str) {
        c62112rg.A7f("creation_session_id", str);
        c62112rg.A7f("item_id", A00(enumC113145Sj));
        c62112rg.A5q(CO5.A0P, "send_source");
    }

    public final void A02(ThreadKey threadKey) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1840));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(CO5.A0P, "send_source");
            AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }

    public final void A03(ThreadKey threadKey, EnumC113145Sj enumC113145Sj) {
        if (enumC113145Sj.isAvatarType) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1839));
            if (c62112rgA0A.isSampled()) {
                A01(c62112rgA0A, enumC113145Sj, "");
                AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
                c62112rgA0A.Beo();
            }
        }
    }

    public final void A04(ThreadKey threadKey, EnumC113145Sj enumC113145Sj, String str) {
        C18P.A1I(str, enumC113145Sj);
        if (enumC113145Sj.isAvatarType) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1841));
            if (c62112rgA0A.isSampled()) {
                A01(c62112rgA0A, enumC113145Sj, str);
                AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
                c62112rgA0A.Beo();
            }
        }
    }

    public final void A05(ThreadKey threadKey, EnumC113145Sj enumC113145Sj, String str, int i) {
        C24750yX.A0G(str, 1);
        if (enumC113145Sj.isAvatarType) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1843));
            if (c62112rgA0A.isSampled()) {
                A01(c62112rgA0A, enumC113145Sj, str);
                c62112rgA0A.A6X("absolute_position", C18N.A0l(i));
                AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
                c62112rgA0A.Beo();
            }
        }
    }
}
