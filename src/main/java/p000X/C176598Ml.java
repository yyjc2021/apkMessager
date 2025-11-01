package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8Ml */
/* loaded from: classes5.dex */
public final class C176598Ml {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C176598Ml(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(67644);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66717);
    }

    public void A00(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C273418w.A0G(this.A00);
        if (C59562n5.A03.contains(EnumC59572n6.A03)) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                ((C21073A1j) C273418w.A0D(this.A01)).A02((Contact) c4ggA0e.next());
            }
        }
    }
}
