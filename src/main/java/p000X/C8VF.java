package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8VF */
/* loaded from: classes5.dex */
public final class C8VF {
    public static final void A00(FbUserSession fbUserSession, Integer num, String str) {
        String strA00;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 2);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "page_green_dot_impression");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("page_id", str);
            c62112rgA00.A7f("show_green_dot", "true");
            switch (num.intValue()) {
                case 0:
                    strA00 = "messenger_search";
                    break;
                case 1:
                    strA00 = "messenger_search_result";
                    break;
                case 2:
                    strA00 = AbstractC22351AkC.A00(72);
                    break;
                case 3:
                    strA00 = "messenger_landing_page";
                    break;
                default:
                    strA00 = "messenger_thread_context_banner";
                    break;
            }
            c62112rgA00.A7f("location", strA00);
            c62112rgA00.Beo();
        }
    }
}
