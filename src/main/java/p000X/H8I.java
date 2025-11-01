package p000X;

import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;

/* loaded from: classes7.dex */
public final class H8I implements C4LW {
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ InterfaceC36417HRx A02;
    public final /* synthetic */ C34967GiK A03;

    public H8I(InterfaceC36417HRx interfaceC36417HRx, C34967GiK c34967GiK, double d, double d2) {
        this.A03 = c34967GiK;
        this.A00 = d;
        this.A01 = d2;
        this.A02 = interfaceC36417HRx;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        this.A02.onError(th);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a1  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String strA0t;
        Object obj2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
            strA0t = "";
        } else {
            C31649EqC c31649EqC = (C31649EqC) obj2;
            if (c31649EqC.A0w() != null && c31649EqC.A0w().A0w() != null) {
                C24750yX.A0C(c31649EqC.A0w().A0w().A0a(-1215657508, C31065EgU.class));
                if (!AbstractC22353AkE.A0p(c31649EqC.A0w().A0w(), C31065EgU.class, -1215657508).isEmpty() && AbstractC22353AkE.A0p(c31649EqC.A0w().A0w(), C31065EgU.class, -1215657508).get(0) != 0 && AbstractC165607oQ.A0G(AbstractC22353AkE.A0p(c31649EqC.A0w().A0w(), C31065EgU.class, -1215657508), 0).A0t(-2048602096) != null) {
                    strA0t = AbstractC165607oQ.A0G(AbstractC22353AkE.A0p(c31649EqC.A0w().A0w(), C31065EgU.class, -1215657508), 0).A0t(-2048602096);
                }
            }
        }
        C2N6.A07(strA0t, "localizedAddress");
        this.A02.onSuccess(new Address(new Location(AnonymousClass001.A0x(), this.A00, this.A01, -1, -1L), strA0t, false));
    }
}
