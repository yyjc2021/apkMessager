package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class G9M {
    public final C273418w A00 = AbstractC22354AkF.A0J();
    public final C273418w A01 = C273518x.A00(82554);

    /* JADX WARN: Removed duplicated region for block: B:102:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x008d A[LOOP:0: B:82:0x0087->B:84:0x008d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, FbUserSession fbUserSession, CLR clr, C35454GsY c35454GsY, String str, String str2, List list, List list2, List list3, Map map, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxCallback gxE;
        List listSubList;
        Iterator it;
        C24750yX.A0G(map, 5);
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 65699);
        if (str == null || str2 == null || c35454GsY == null) {
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A00).A00("353464328990974");
            interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            gxE = new GxE(1, j, mailboxFeature, list, privacyContextA00, mailboxFutureImplA04);
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            int iA00 = C1Vd.A00(AbstractC33505Fqk.A00, C273418w.A09(this.A01), -1);
            if (iA00 <= 0 || list2.size() + list3.size() <= iA00) {
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                for (Object obj : list2) {
                    if (!map.containsKey(((User) obj).A17)) {
                        arrayListA0t3.add(obj);
                    }
                }
                arrayListA0t.addAll(arrayListA0t3);
                listSubList = list3;
            } else if (list3.size() > iA00) {
                listSubList = list3.subList(0, iA00);
            } else {
                arrayListA0t2.addAll(list3);
                int size = iA00 - list3.size();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    User userA0Z = C18N.A0Z(it2);
                    if (size > 0 && !map.containsKey(userA0Z.A17)) {
                        arrayListA0t.add(userA0Z);
                        size--;
                    }
                }
                C34366GKc c34366GKc = (C34366GKc) AbstractC272018e.A05(82549);
                c34366GKc.A02(context, fbUserSession, c35454GsY, str, str2, arrayListA0t, j, false);
                c34366GKc.A01(context, fbUserSession, null, c35454GsY, str, str2, arrayListA0t2, j, false, false, false);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                it = list3.iterator();
                while (it.hasNext()) {
                    C18N.A1R(arrayListA1R, ECF.A0m(it).A0w());
                }
                int iOrdinal = clr.ordinal();
                String str3 = iOrdinal == 13 ? iOrdinal != 14 ? iOrdinal != 11 ? "" : "messenger_community_messaging:community_settings" : "messenger_community_messaging:admin_onboarding_suggested_actions" : "messenger_community_messaging:community_header_invite_button";
                interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                gxE = new GxU(mailboxFutureImplA04, arrayListA1R, mailboxFeature, list, str3, 2, j);
            }
            arrayListA0t2.addAll(listSubList);
            C34366GKc c34366GKc2 = (C34366GKc) AbstractC272018e.A05(82549);
            c34366GKc2.A02(context, fbUserSession, c35454GsY, str, str2, arrayListA0t, j, false);
            c34366GKc2.A01(context, fbUserSession, null, c35454GsY, str, str2, arrayListA0t2, j, false, false, false);
            ArrayList arrayListA1R2 = AnonymousClass177.A1R(list3);
            it = list3.iterator();
            while (it.hasNext()) {
            }
            int iOrdinal2 = clr.ordinal();
            if (iOrdinal2 == 13) {
            }
            interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            gxE = new GxU(mailboxFutureImplA04, arrayListA1R2, mailboxFeature, list, str3, 2, j);
        }
        if (interfaceExecutorC879147rA0P.CtE(gxE)) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
