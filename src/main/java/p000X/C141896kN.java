package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.followup.plugins.metadataloader.followup.InboxFollowupsMetadataLoader;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;
import java.util.Map;

/* renamed from: X.6kN */
/* loaded from: classes4.dex */
public final class C141896kN {
    public C3GR A00;
    public final C273418w A04 = C273518x.A00(68545);
    public final C273418w A03 = C273518x.A00(65663);
    public final C273418w A02 = C273518x.A00(131160);
    public final C273418w A01 = C273518x.A00(16422);

    public static final C28051Cd A00(FbUserSession fbUserSession, String str, boolean z) {
        C4JC c4jcA06 = ((C29071Hm) C1C7.A02(null, fbUserSession, 131496)).A00("inbox_follow_up_tag/").A06(z ? "sender/" : "receiver/").A06(str);
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    private final C03R A01(FbUserSession fbUserSession, String str, boolean z) {
        String strBGH = ((FbSharedPreferences) this.A03.A00.get()).BGH(A00(fbUserSession, str, z));
        if (strBGH == null) {
            strBGH = "";
        }
        List listA0N = AbstractC18130li.A0N(strBGH, new String[]{"_"}, 0);
        if (listA0N.size() == 2) {
            return new C03R(listA0N.get(0), Integer.valueOf(Integer.parseInt((String) listA0N.get(1))));
        }
        return null;
    }

    private final void A02(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        C03R c03rA01 = A01(fbUserSession, strA0z, z);
        if (c03rA01 != null) {
            String str = (String) c03rA01.first;
            C48c c48cEdit = ((FbSharedPreferences) this.A03.A00.get()).edit();
            String strA0z2 = threadKey.A0z();
            C24750yX.A0C(strA0z2);
            c48cEdit.CkF(A00(fbUserSession, strA0z2, z), AbstractC10760Rg.A0Z(str, "_100"));
            c48cEdit.commit();
            C0M4 c0m4 = this.A04.A00;
            c0m4.get();
            if (C1Tk.A01(fbUserSession)) {
                long jA0w = threadKey.A15() ? threadKey.A01 : threadKey.A0w();
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                C32248F7z c32248F7z = new C32248F7z((C4KV) C1C7.A05(fbUserSession, 16585));
                ((InterfaceC17960lN) C273418w.A0D(this.A02)).now();
                c32248F7z.A00(str, 100, C18N.A08(C1CO.A04(c0m4), 72624147469436490L), ((C1Tk) c0m4.get()).A02(), jA0w).addResultCallback(C273418w.A0E(this.A01), new C187358rd(this, 34));
            }
        }
    }

    public final void A03(FbUserSession fbUserSession, ThreadKey threadKey) {
        Map mapA12;
        Map mapA122;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        A02(fbUserSession, threadKey, true);
        A02(fbUserSession, threadKey, false);
        C3GR c3gr = this.A00;
        if (c3gr != null) {
            InboxFollowupsMetadataLoader inboxFollowupsMetadataLoader = c3gr.A00;
            AnonymousClass289 anonymousClass289 = InboxFollowupsMetadataLoader.A07;
            Map map = inboxFollowupsMetadataLoader.A06;
            C2AV c2av = C2AV.A03;
            Map mapA123 = C18N.A12(c2av, map);
            if (mapA123 != null && mapA123.containsKey(threadKey.A0z()) && (mapA122 = C18N.A12(c2av, map)) != null) {
                mapA122.remove(threadKey.A0z());
            }
            C2AV c2av2 = C2AV.A02;
            Map mapA124 = C18N.A12(c2av2, map);
            if (mapA124 != null && mapA124.containsKey(threadKey.A0z()) && (mapA12 = C18N.A12(c2av2, map)) != null) {
                mapA12.remove(threadKey.A0z());
            }
            inboxFollowupsMetadataLoader.A05.CFT(C18M.A00(759), C24750yX.A07(threadKey));
        }
    }

    public final boolean A04(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        if (threadKey.A12() || ThreadKey.A0q(threadKey) || threadKey.A1L()) {
            int iA02 = ((C1Tk) this.A04.A00.get()).A02();
            String strA0z = threadKey.A0z();
            C24750yX.A0C(strA0z);
            C03R c03rA01 = A01(fbUserSession, strA0z, true);
            if ((c03rA01 != null ? ((Number) c03rA01.second).intValue() : 100) > iA02) {
                String strA0z2 = threadKey.A0z();
                C24750yX.A0C(strA0z2);
                C03R c03rA012 = A01(fbUserSession, strA0z2, false);
                if ((c03rA012 != null ? ((Number) c03rA012.second).intValue() : 100) <= iA02) {
                }
            }
            return true;
        }
        return false;
    }
}
