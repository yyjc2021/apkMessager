package p000X;

/* renamed from: X.5nx */
/* loaded from: classes4.dex */
public final class C121555nx implements InterfaceC163827l7 {
    @Override // p000X.InterfaceC163827l7
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        C24750yX.A0G(c121415nj, 1);
        C157147Yn c157147Yn = c121415nj.A06;
        if (c157147Yn != null && !c121415nj.A0L) {
            InterfaceC161527hG interfaceC161527hG = c157147Yn.A01;
            long j = c157147Yn.A00;
            if (j > 0) {
                C124835uD c124835uD = (C124835uD) C273418w.A0D(c157147Yn.A02.A00);
                EnumC61062pl enumC61062pl = (EnumC61062pl) interfaceC161527hG;
                if (c121415nj.A00 < C18N.A0Q(c124835uD.A00).AxM(C124835uD.A01(c124835uD, "qp_sdk_clash", enumC61062pl.locationName), 0L) + j) {
                    return AbstractC124735u2.A03(AbstractC10760Rg.A0Z("In location cooldown for location ", enumC61062pl.locationName));
                }
            }
        }
        return AbstractC124735u2.A00();
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_clash_management";
    }
}
