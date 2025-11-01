package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IPu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38553IPu extends C1H4 {
    public final ContactEntryModel A00;
    public final NG9 A01;
    public final CardDetails A02;
    public final Function0 A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C38553IPu(ContactEntryModel contactEntryModel, NG9 ng9, CardDetails cardDetails, Function0 function0, boolean z, boolean z2, boolean z3) {
        C18P.A1I(ng9, cardDetails);
        C24750yX.A0G(function0, 5);
        this.A01 = ng9;
        this.A02 = cardDetails;
        this.A00 = contactEntryModel;
        this.A04 = z;
        this.A03 = function0;
        this.A05 = z2;
        this.A06 = z3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        NG9 ng9 = this.A01;
        String strA0v = C18N.A0v(ng9.A0D.A00, 36874677963588010L);
        C24750yX.A0F(strA0v);
        return new C38515IOi(ng9, null, new C43376KeO(c479229a, this, strA0v, 4));
    }
}
