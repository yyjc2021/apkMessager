package com.facebook.messaging.sync.connection;

import com.facebook.common.callercontext.CallerContextable;
import com.facebook.user.model.User;
import java.util.ArrayList;
import p000X.AbstractC272018e;
import p000X.AbstractC62122ri;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass497;
import p000X.C0M4;
import p000X.C117605fu;
import p000X.C117645fy;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C35291fi;
import p000X.C43M;
import p000X.C48c;
import p000X.C9Ae;
import p000X.QFE;

/* loaded from: classes4.dex */
public final class MessagesSyncLoggedInUserFetcher implements CallerContextable {
    public final C43M A01;
    public final C117605fu A04;
    public final C0M4 A02 = C271818c.A00(65648);
    public final C0M4 A00 = AbstractC93744aC.A0F();
    public final C0M4 A03 = C271918d.A00(148185);

    public MessagesSyncLoggedInUserFetcher() {
        C117605fu c117605fu = (C117605fu) AbstractC272018e.A05(49700);
        C43M c43m = (C43M) C272118f.A01(32921);
        this.A04 = c117605fu;
        this.A01 = c43m;
    }

    public static void A00(MessagesSyncLoggedInUserFetcher messagesSyncLoggedInUserFetcher, boolean z) {
        C0M4 c0m4 = messagesSyncLoggedInUserFetcher.A00;
        C48c c48cA0V = C18P.A0V(c0m4);
        C28061Ce c28061Ce = C117645fy.A00;
        C18N.A1I(c48cA0V, c28061Ce, true);
        C0M4 c0m42 = messagesSyncLoggedInUserFetcher.A03;
        AbstractC62122ri abstractC62122riA3q = C9Ae.A00((C35291fi) C273418w.A0D(((QFE) c0m42.get()).A00)).A00.A3q("android_messenger_refetch_login_user_request");
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A0A("is_on_init", z);
            abstractC62122riA3q.A03();
        }
        try {
            C0M4 c0m43 = messagesSyncLoggedInUserFetcher.A02;
            User userAwz = ((AnonymousClass497) c0m43.get()).Awz();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(messagesSyncLoggedInUserFetcher.A04);
            messagesSyncLoggedInUserFetcher.A01.A00(AbstractC93744aC.A0C(messagesSyncLoggedInUserFetcher), null, arrayListA0t, "syncRefetchLoggedInUser");
            C18N.A1I(C18P.A0V(c0m4), c28061Ce, false);
            User userAwz2 = ((AnonymousClass497) c0m43.get()).Awz();
            AbstractC62122ri abstractC62122riA3q2 = C9Ae.A00((C35291fi) C273418w.A0D(((QFE) c0m42.get()).A00)).A00.A3q("android_messenger_refetch_login_user_success");
            if (abstractC62122riA3q2.A0C()) {
                if (userAwz != null) {
                    abstractC62122riA3q2.A09("local_id", userAwz.A17);
                    abstractC62122riA3q2.A09("local_type", userAwz.A0h.name());
                    abstractC62122riA3q2.A09("local_account_status", userAwz.A18);
                    abstractC62122riA3q2.A09("local_data_source", userAwz.A1F);
                    abstractC62122riA3q2.A09("is_local_partial", String.valueOf(userAwz.A2E));
                    abstractC62122riA3q2.A09("is_local_mo_deactivated", String.valueOf(userAwz.A2A));
                    abstractC62122riA3q2.A09("is_local_mo_user_has_password", String.valueOf(userAwz.A2I));
                    abstractC62122riA3q2.A09("is_local_deactivated_allowed_on_messenger", String.valueOf(userAwz.A1z));
                }
                if (userAwz2 != null) {
                    abstractC62122riA3q2.A09("remote_id", userAwz2.A17);
                    abstractC62122riA3q2.A09("remote_type", userAwz2.A0h.name());
                    abstractC62122riA3q2.A09("remote_account_status", userAwz2.A18);
                    abstractC62122riA3q2.A09("remote_data_source", userAwz2.A1F);
                    abstractC62122riA3q2.A09("is_remote_partial", String.valueOf(userAwz2.A2E));
                    abstractC62122riA3q2.A09("is_remote_mo_deactivated", String.valueOf(userAwz2.A2A));
                    abstractC62122riA3q2.A09("is_remote_mo_user_has_password", String.valueOf(userAwz2.A2I));
                    abstractC62122riA3q2.A09("is_remote_deactivated_allowed_on_messenger", String.valueOf(userAwz2.A1z));
                }
                abstractC62122riA3q2.A0A("is_on_init", z);
                abstractC62122riA3q2.A03();
            }
        } catch (Exception e) {
            C18960nH.A0K("MessagesSyncLoggedInUserFetcher", "failed to fetch user details, onInit=%s", e, AbstractC93744aC.A1a(z));
            AbstractC62122ri abstractC62122riA3q3 = C9Ae.A00((C35291fi) C273418w.A0D(((QFE) c0m42.get()).A00)).A00.A3q("android_messenger_refetch_login_user_failure");
            if (abstractC62122riA3q3.A0C()) {
                abstractC62122riA3q3.A0A("is_on_init", z);
                abstractC62122riA3q3.A09("exception", AnonymousClass001.A0X(e));
                abstractC62122riA3q3.A09("exception_message", e.getMessage());
                abstractC62122riA3q3.A03();
            }
            throw e;
        }
    }
}
