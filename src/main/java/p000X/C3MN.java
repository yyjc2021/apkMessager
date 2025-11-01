package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.3MN */
/* loaded from: classes2.dex */
public final class C3MN {
    public final C273418w A00 = C273518x.A00(16661);

    public static void A00(C3MN c3mn, EnumC36231hP enumC36231hP, String str) {
        c3mn.A01(AbstractC10760Rg.A0m("android_messenger_ranking_sync_counter", str, enumC36231hP.loggingName, ':'));
    }

    private final void A01(String str) {
        ((C35261ff) C273418w.A0D(this.A00)).A01(str);
    }

    public final void A02(FbUserSession fbUserSession, ImmutableSet immutableSet) {
        C24750yX.A0G(fbUserSession, 0);
        C4GG c4ggA0e = C18N.A0e(immutableSet);
        while (c4ggA0e.hasNext()) {
            A01(AbstractC10760Rg.A0k("android_messenger_ranking_sync_counter", ":start:", ((EnumC36231hP) c4ggA0e.next()).loggingName));
        }
    }

    public final void A03(FbUserSession fbUserSession, ImmutableSet immutableSet) {
        C24750yX.A0G(fbUserSession, 0);
        C4GG c4ggA0e = C18N.A0e(immutableSet);
        while (c4ggA0e.hasNext()) {
            A01(AbstractC10760Rg.A0k("android_messenger_ranking_sync_counter", ":startGraphQL:", ((EnumC36231hP) c4ggA0e.next()).loggingName));
        }
    }

    public final void A04(FbUserSession fbUserSession, ImmutableSet immutableSet) {
        C24750yX.A0G(fbUserSession, 0);
        C4GG c4ggA0e = C18N.A0e(immutableSet);
        while (c4ggA0e.hasNext()) {
            A01(AbstractC10760Rg.A0k("android_messenger_ranking_sync_counter", ":startParse:", ((EnumC36231hP) c4ggA0e.next()).loggingName));
        }
    }

    public final void A05(FbUserSession fbUserSession, ImmutableSet immutableSet) {
        C24750yX.A0G(fbUserSession, 0);
        C4GG c4ggA0e = C18N.A0e(immutableSet);
        while (c4ggA0e.hasNext()) {
            A01(AbstractC10760Rg.A0k("android_messenger_ranking_sync_counter", ":startStore:", ((EnumC36231hP) c4ggA0e.next()).loggingName));
        }
    }
}
