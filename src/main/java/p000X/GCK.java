package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class GCK {
    public C0M4 A00;
    public ThreadKey A01;

    public static void A00(GCK gck, FND fnd, String str, String str2) {
        C1OD c1od;
        String str3;
        C1NF c1nf;
        String string = fnd.toString();
        if ("read_receipt".equalsIgnoreCase(string) || "message_expiration".equalsIgnoreCase(string)) {
            InterfaceC12540aG interfaceC12540aGA0J = AbstractC93734aB.A0J(gck.A00);
            c1od = C1OD.A04;
            str3 = "messenger_thread_details_item_click";
            c1nf = (C1NF) interfaceC12540aGA0J;
        } else {
            str3 = "messenger_thread_details_item_click";
            c1nf = (C1NF) AbstractC93734aB.A0J(gck.A00);
            c1od = C1OD.A02;
        }
        C56332fO c56332fOA0I = ECF.A0I(C1NF.A00(c1nf, c1od, str3), 121);
        if (C0JZ.A00(c56332fOA0I)) {
            c56332fOA0I.A0C("setting_type", string);
            ThreadKey threadKey = gck.A01;
            c56332fOA0I.A0C("thread_type", threadKey == null ? "" : threadKey.A06.name().toLowerCase(Locale.US));
            c56332fOA0I.A0C("pigeon_reserved_keyword_module", "messenger_thread_details");
            c56332fOA0I.A0C("entry_point", str);
            c56332fOA0I.A0A("is_m4", AnonymousClass001.A0K());
            c56332fOA0I.A0C("thread_key", threadKey.A0z());
            c56332fOA0I.A0C("thread_id", str2);
            c56332fOA0I.Beo();
        }
    }

    public void A01(FbUserSession fbUserSession, FND fnd, String str) {
        boolean zEqualsIgnoreCase = "message_expiration".equalsIgnoreCase(fnd.toString());
        if (!zEqualsIgnoreCase || C18N.A1X(C1CO.A08(), 36314927742854241L)) {
            ThreadKey threadKey = this.A01;
            if (threadKey.A15() && zEqualsIgnoreCase) {
                ((C112715Pz) C1C7.A04(fbUserSession, 66406)).A01(null, this.A01.A01).addResultCallback(new C35640Gwp(this, fnd, str, 10));
            } else {
                A00(this, fnd, str, C18O.A0g(threadKey));
            }
        }
    }

    public void A02(ThreadKey threadKey, String str) {
        if (C18N.A1X(C1CO.A03(), 72340744051889989L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), C18M.A00(1759));
            if (c62112rgA0A.isSampled()) {
                AbstractC165637oT.A19(c62112rgA0A, threadKey);
                AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                AbstractC93734aB.A1M(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
        }
    }
}
