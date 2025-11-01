package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.BdP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24290BdP extends C1H4 {
    public FbUserSession A00;
    public C79793nF A01;
    public C5CZ A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC49692Gu enumC49692Gu;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C5CP c5cpA05 = C5CO.A05(c41681s6A0N);
        c5cpA05.A2P(this.A00);
        c5cpA05.A2Q(((AbstractC22658ApK) this.A02).A00);
        c5cpA05.A2R(this.A01);
        C5CO c5coA2N = c5cpA05.A2N();
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A1G, new C22439Ald(this, 46), 2);
        EnumC49692Gu[] enumC49692GuArrValues = EnumC49692Gu.values();
        int length = enumC49692GuArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC49692Gu = EnumC49692Gu.A03;
                break;
            }
            enumC49692Gu = enumC49692GuArrValues[i];
            if (enumC49692Gu.asInt == 0) {
                break;
            }
            i++;
        }
        return AbstractC165647oU.A0O(c5coA2N, c41681s6A0N, c29xA0V, AbstractC165607oQ.A0t(C0RG.A0j, Integer.valueOf(enumC49692Gu.asInt), 0));
    }
}
