package p000X;

import android.net.Uri;

/* loaded from: classes9.dex */
public final class N2L {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;
    public final /* synthetic */ InterfaceC44543KyP A04;

    public N2L(C273418w c273418w, C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A04 = interfaceC44543KyP;
        this.A01 = c118825ig;
        this.A02 = c36624HaZ;
        this.A00 = c273418w;
        this.A03 = interfaceC44543KyP2;
    }

    public void A00(Uri uri) {
        C24750yX.A0G(uri, 0);
        InterfaceC44543KyP interfaceC44543KyP = this.A04;
        if (interfaceC44543KyP != null) {
            C273418w.A0G(this.A00);
            C118825ig c118825ig = this.A01;
            C44899LBa c44899LBa = C44899LBa.A01;
            C44871L9k c44871L9kA0U = AbstractC44813L6s.A0U(c118825ig, AbstractC44900LBb.A00(uri).toString());
            C36624HaZ c36624HaZ = this.A02;
            C18P.A1I(c44871L9kA0U, c36624HaZ);
            AbstractC36680HbT.A00(c36624HaZ, c44871L9kA0U, interfaceC44543KyP);
        }
    }

    public void A01(Integer num) {
        String str;
        C24750yX.A0G(num, 0);
        InterfaceC44543KyP interfaceC44543KyP = this.A03;
        if (interfaceC44543KyP != null) {
            C273418w.A0G(this.A00);
            C118825ig c118825ig = this.A01;
            switch (num.intValue()) {
                case 0:
                    str = "file_not_found";
                    break;
                case 1:
                    str = "invalid_parameter";
                    break;
                default:
                    str = "internal_error";
                    break;
            }
            C44871L9k c44871L9kA0U = AbstractC44813L6s.A0U(c118825ig, str);
            C36624HaZ c36624HaZ = this.A02;
            C18P.A1I(c44871L9kA0U, c36624HaZ);
            AbstractC36680HbT.A00(c36624HaZ, c44871L9kA0U, interfaceC44543KyP);
        }
    }
}
