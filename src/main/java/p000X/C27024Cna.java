package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Cna */
/* loaded from: classes6.dex */
public final class C27024Cna {
    public FbUserSession A00;

    public static final void A00(CNb cNb, CNS cns, EnumC26009CNj enumC26009CNj) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "msgr_odnc_user_consent_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(cNb, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(enumC26009CNj, "entry_point");
            c62112rgA0A.A5q(cns, AbstractC93724aA.A00(1132));
            c62112rgA0A.Beo();
        }
    }
}
