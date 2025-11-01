package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.Place;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.DJk */
/* loaded from: classes6.dex */
public final class C28039DJk implements InterfaceC44516Kxy {
    public FbUserSession A00;
    public C273418w A01;
    public C23883BPk A02;
    public String A03;
    public String A04;
    public AbstractC63382tr A05;
    public AbstractC63382tr A06;

    @Override // p000X.InterfaceC44516Kxy
    public void AXt(InterfaceC36417HRx interfaceC36417HRx, double d, double d2) {
        C119555kK c119555kK = (C119555kK) C273418w.A0D(this.A01);
        String str = this.A03;
        C28273DSt c28273DSt = new C28273DSt(interfaceC36417HRx, this, d, d2);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c119555kK.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28273DSt);
        if (interfaceExecutorC879147rARm.CtE(new C59004Tgb(c119555kK, mailboxFutureImplA06, str, d, d2))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC44516Kxy
    public void D7D(InterfaceC36416HRw interfaceC36416HRw, Address address, String str) {
        boolean zA0Q = C24750yX.A0Q(0, str, address);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A01);
        long jA00 = C8A2.A00(str);
        Location location = address.A00;
        Double dValueOf = Double.valueOf(location.A00);
        Double dValueOf2 = Double.valueOf(location.A01);
        Boolean boolValueOf = Boolean.valueOf(address.A02);
        C22463Am3 c22463Am3A00 = C22463Am3.A00(interfaceC36416HRw, this, 51);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A00);
        if (interfaceExecutorC879147rA0P.CtE(new C59069Thi(zA0Q ? 1 : 0, jA00, mailboxFeatureA0Z, dValueOf, null, boolValueOf, mailboxFutureImplA06, dValueOf2))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC44516Kxy
    public void D7F(InterfaceC36416HRw interfaceC36416HRw, Place place, String str) {
        C24750yX.A0G(str, 0);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A01);
        long jA00 = C8A2.A00(str);
        Location location = place.A00;
        Double dValueOf = Double.valueOf(location.A00);
        Double dValueOf2 = Double.valueOf(location.A01);
        String str2 = place.A01;
        C24750yX.A0C(str2);
        Long lA0c = C18O.A0c(str2);
        C22463Am3 c22463Am3A00 = C22463Am3.A00(interfaceC36416HRw, this, 52);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A00);
        if (interfaceExecutorC879147rA0P.CtE(new C59069Thi(1, jA00, mailboxFeatureA0Z, dValueOf, lA0c, false, mailboxFutureImplA06, dValueOf2))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
