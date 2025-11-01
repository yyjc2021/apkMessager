package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.contacts.graphql.Contact;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Future;

/* loaded from: classes7.dex */
public final class EWl extends C45I {

    /* renamed from: $t */
    public final int f1709$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public EWl(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1709$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A03 = str;
        this.A01 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C48c c48cA0A;
        HT4 ht4A0P;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4;
        EnumC121675o9 enumC121675o9;
        C35316Gpy c35316Gpy;
        C30239EEm c30239EEm;
        String str;
        ImmutableList immutableListM410of;
        Object obj2;
        HT4 ht4A0F;
        HT4 ht4A0J3;
        ImmutableList immutableListA0a;
        switch (this.f1709$t) {
            case 0:
                HT4 ht42 = (HT4) obj;
                HT4 ht4A0J4 = (ht42 == null || (ht4A0P = ECF.A0P(ht42, C30811EcO.class, 1123660967)) == null || (ht4A0J = C18N.A0J(ht4A0P, C30810EcN.class, 687788958, 1265446180)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C30809EcM.class, 528648080, 1734636682)) == null) ? null : C18N.A0J(ht4A0J2, C30808EcL.class, 2138939008, 691993093);
                boolean z = true;
                if (ht4A0J4 == null) {
                    ((A2P) C273418w.A0D(((FYe) this.A02).A02)).A05(true, this.A03);
                    return;
                }
                String strA0m = ht4A0J4.A0m();
                A2P a2p = (A2P) C273418w.A0D(((FYe) this.A02).A02);
                String str2 = this.A03;
                if (strA0m != null && strA0m.length() != 0) {
                    z = false;
                }
                a2p.A05(z, str2);
                G04 g04 = (G04) this.A01;
                c48cA0A = C273418w.A0A(g04.A01);
                c48cA0A.CkF(C18O.A0K(C1DM.A0N, ((FbUserSessionImpl) g04.A00).A00), strA0m);
                break;
                break;
            case 1:
                C48c c48cA0A2 = C273418w.A0A(((C32764FbA) this.A02).A01);
                C28051Cd c28051Cd = (C28051Cd) this.A00;
                HT4 ht43 = (HT4) ECG.A0u((Future) this.A01);
                c48cA0A = c48cA0A2.putBoolean(c28051Cd, C24750yX.areEqual((ht43 == null || (ht4 = (HT4) ht43.A0V(C31433EmY.class, -509620811)) == null || (enumC121675o9 = (EnumC121675o9) ht4.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961)) == null) ? null : enumC121675o9.name(), this.A03));
                break;
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4A0F = AbstractC165607oQ.A0F((HT4) obj2, C58462jc.class, 1818686360)) == null || (ht4A0J3 = C18N.A0J(ht4A0F, C58462jc.class, 1392614399, 1575413731)) == null || (immutableListA0a = ht4A0J3.A0a(-1178308548, C58462jc.class)) == null || immutableListA0a.isEmpty()) {
                    c35316Gpy = (C35316Gpy) this.A00;
                    c30239EEm = c35316Gpy.A04;
                    str = this.A03;
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    c35316Gpy = (C35316Gpy) this.A00;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    for (int i = 0; i < immutableListA0a.size(); i++) {
                        builderA0x.add((Object) AbstractC1920093d.A01(new Contact(c35316Gpy.A02.A03(((C58462jc) immutableListA0a.get(i)).A0x()))));
                    }
                    immutableListM410of = builderA0x.build();
                    c30239EEm = c35316Gpy.A04;
                    str = this.A03;
                }
                c30239EEm.BzG(ECG.A0Z(immutableListM410of), c35316Gpy, (G65) this.A02, str);
                return;
        }
        c48cA0A.commit();
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f1709$t) {
            case 0:
                A2P a2p = (A2P) C273418w.A0D(((FYe) this.A02).A02);
                String str = this.A03;
                if (A2P.A00(a2p)) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), C18M.A00(1971));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC165617oR.A12(c62112rgA0A, str);
                        break;
                    }
                }
                break;
            case 1:
                break;
            default:
                C35316Gpy c35316Gpy = (C35316Gpy) this.A00;
                c35316Gpy.A04.BzG(ECI.A0U(), c35316Gpy, null, this.A03);
                break;
        }
    }
}
