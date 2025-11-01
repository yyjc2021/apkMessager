package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.inject.FbInjector;
import java.io.IOException;

/* renamed from: X.8Mk */
/* loaded from: classes5.dex */
public final class C176588Mk {
    public final Context A00;
    public final FbUserSession A01;
    public final C176598Ml A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;

    public C176588Mk(FbUserSession fbUserSession) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A03 = new C271918d(contextA00, 66897);
        this.A05 = new C271818c(66356);
        this.A04 = new C271918d(16740);
        this.A07 = new C271918d(67644);
        this.A01 = fbUserSession;
        Integer num = C1C7.A00;
        this.A06 = new C29931Lm(fbUserSession, 66355);
        this.A02 = (C176598Ml) C1C7.A04(fbUserSession, 66432);
    }

    public void A00(Contact contact) {
        this.A07.get();
        C176598Ml c176598Ml = this.A02;
        C273418w.A0G(c176598Ml.A00);
        if (C59562n5.A03.contains(EnumC59572n6.A03)) {
            try {
                ((C21073A1j) C273418w.A0D(c176598Ml.A01)).A02(contact);
            } catch (C682539g e) {
                throw new IOException(e);
            }
        }
        ((C8ND) this.A06.get()).A00(contact);
    }
}
