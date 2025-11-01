package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class KS8 implements Runnable {
    public static final String __redex_internal_original_name = "SwipeableSavedRepliesTrayCreationView$7$1";
    public final /* synthetic */ KDN A00;

    public KS8(KDN kdn) {
        this.A00 = kdn;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00.A00;
        C40852JVe c40852JVe = swipeableSavedRepliesTrayCreationView.A08;
        if (c40852JVe != null) {
            if (swipeableSavedRepliesTrayCreationView.A0E) {
                Context context = swipeableSavedRepliesTrayCreationView.getContext();
                C39189IiE c39189IiE = c40852JVe.A00;
                Integer num = C0RG.A00;
                c39189IiE.A0V(num);
                c39189IiE.A0E = false;
                EBB ebb = c39189IiE.A06;
                if (ebb != null) {
                    ((C136726b0) ebb).A00.A0A.A07("saved_reply_v2");
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c39189IiE.A01);
                    C28051Cd c28051Cd = C1DM.A3u;
                    if (fbSharedPreferencesA0Q.Ac7(c28051Cd, false)) {
                        c39189IiE.A02.get();
                        FbUserSession fbUserSession = c39189IiE.A00;
                        Preconditions.checkNotNull(fbUserSession);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_save_reply_bar_button_tooltip_impression");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("event_location", ECE.A00(56));
                            C34419GQl.A01(new C37713HvQ(), c62112rgA0A, fbUserSession);
                        }
                    }
                    EBB ebb2 = c39189IiE.A06;
                    Integer num2 = C0RG.A0j;
                    C2N6.A07(num2, AbstractC93724aA.A00(431));
                    String strA0u = ECH.A0u(context, 2132032573);
                    C2N6.A07(num, AbstractC165597oP.A00(227));
                    C92454Ub c92454Ub = new C92454Ub(new JNT(c40852JVe), num2, num, "saved_reply_v2", strA0u, 0);
                    OneLineComposerView oneLineComposerView = (OneLineComposerView) ((C136726b0) ebb2).A00.A0B;
                    AnonymousClass423 anonymousClass423 = oneLineComposerView.A0j;
                    FbUserSession fbUserSession2 = oneLineComposerView.A0B;
                    Preconditions.checkNotNull(fbUserSession2);
                    C24750yX.A0G(fbUserSession2, 0);
                    if (c28051Cd != null) {
                        C29071Hm c29071Hm = (C29071Hm) C1C7.A05(fbUserSession2, 131496);
                        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(anonymousClass423.A03);
                        String strA01 = c28051Cd.A01();
                        C24750yX.A0C(strA01);
                        if (!fbSharedPreferencesA0B.Ac7(c29071Hm.A00(strA01), false)) {
                            if (anonymousClass423.A01(c92454Ub) && c28051Cd != null) {
                                C29071Hm c29071Hm2 = (C29071Hm) C1C7.A05(fbUserSession2, 131496);
                                C48c c48cA0A = C273418w.A0A(anonymousClass423.A03);
                                String strA012 = c28051Cd.A01();
                                C24750yX.A0C(strA012);
                                C18N.A1I(c48cA0A, c29071Hm2.A00(strA012), true);
                            }
                        }
                    }
                }
            } else {
                c40852JVe.A00(null, C0RG.A00);
            }
        }
        swipeableSavedRepliesTrayCreationView.A0U();
    }
}
