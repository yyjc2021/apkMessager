package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TdF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58821TdF implements C48Y {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C22K A01;
    public final /* synthetic */ Integer A02;

    public C58821TdF(C22K c22k, Integer num, long j) {
        this.A01 = c22k;
        this.A00 = j;
        this.A02 = num;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        boolean zAreEqual = C24750yX.areEqual(obj, C11260To.A00);
        C22K c22k = this.A01;
        if (!zAreEqual) {
            C22K.A00(c22k).A06("DISABLE_MESSAGE_EXPIRATION_FAIL");
            return;
        }
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c22k.A01);
        Long lValueOf = Long.valueOf(this.A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImpl, interfaceExecutorC879147rA0I, new C56253Rz5(0, mailboxFeatureA0Z, mailboxFutureImpl, lValueOf));
        mailboxFutureImpl.addResultCallback(new C56232Ryg(this.A02, c22k, 20));
    }
}
