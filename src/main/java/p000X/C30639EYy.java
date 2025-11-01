package p000X;

import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.EYy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30639EYy extends AbstractC45222La6 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C134876Uj A01;

    public C30639EYy(C134876Uj c134876Uj, long j) {
        this.A01 = c134876Uj;
        this.A00 = j;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C24750yX.A0G(obj, 0);
        C134876Uj c134876Uj = this.A01;
        AbstractC93744aC.A0O(c134876Uj.A04).flowEndSuccess(this.A00);
        HPV hpv = c134876Uj.A00;
        if (hpv != null) {
            hpv.CYT();
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        C24750yX.A0G(serviceException, 0);
        C134876Uj c134876Uj = this.A01;
        AbstractC93744aC.A0O(c134876Uj.A04).flowEndFail(this.A00, AbstractC22351AkC.A00(8), serviceException.toString());
        HPV hpv = c134876Uj.A00;
        if (hpv != null) {
            hpv.CTa(serviceException);
        }
    }
}
