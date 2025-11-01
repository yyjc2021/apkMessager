package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.KEb */
/* loaded from: classes8.dex */
public final class C42607KEb implements InterfaceC44310KuV {
    public C104284ub A00;
    public C41158Jd8 A01;
    public AbstractC41993JtO A02;
    public JT1 A03;
    public C118825ig A04;
    public Map A05;

    public C42607KEb(C58462jc c58462jc, C118825ig c118825ig) {
        L02 l02;
        this.A04 = c118825ig;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 1244844161, 1905609166);
        if (ht4A0J == null) {
            C41935Js1.A02(c58462jc, c118825ig);
            List listA00 = C40992JaM.A00(c118825ig);
            if (listA00.size() > 1) {
                throw AnonymousClass001.A0T("An NTRootAction should contain at most one action.");
            }
            if (listA00.isEmpty() || (l02 = (L02) C18N.A0p(listA00)) == null) {
                this.A02 = null;
                return;
            } else {
                this.A02 = C36597Ha8.A04(l02, c118825ig);
                AbstractC42032JuC.A02(c118825ig).A02 = this;
                return;
            }
        }
        HT4 ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -503080909, -1712699509);
        if (ht4A0J2 != null) {
            C36958Hg8 c36958Hg8 = (C36958Hg8) ht4A0J2.A0K(-120901596, C36958Hg8.class, 2056265452);
            if (c36958Hg8.A0w() == null || AbstractC165647oU.A0K(c36958Hg8.A0w(), C36959Hg9.class, -106082957, 117198276).A0L(1054172843, C36960HgA.class, -1148311045) == null) {
                return;
            }
            this.A00 = (C104284ub) AbstractC272018e.A05(49419);
            this.A01 = (C41158Jd8) AbstractC272018e.A05(115286);
            this.A03 = AbstractC36961HgB.A00((C36959Hg9) AbstractC165607oQ.A0H(c36958Hg8.A0w(), C36959Hg9.class, -106082957, 117198276), this.A00);
            HT4 ht4A0J3 = C18N.A0J(c58462jc, C58462jc.class, 1244844161, 1905609166);
            this.A05 = AbstractC36921HfV.A04(ht4A0J3 != null ? ht4A0J3.A0c(-822903238, I8M.class, -1302680980) : null, C43803Klb.A00, C43804Klc.A00);
        }
    }

    public void A00() {
        if (this.A03 != null) {
            AbstractC36939Hfp.A00(this.A04);
            throw AnonymousClass001.A0q("Forget to import FbBloksHostProvider or another implementation of FbBloksHostFactory into your app?");
        }
        AbstractC41993JtO abstractC41993JtO = this.A02;
        if (abstractC41993JtO != null) {
            abstractC41993JtO.A06();
        } else {
            AbstractC36971HgL.A02("NativeTemplatesRootAction", "Attempting to perform a null action");
        }
    }

    @Override // p000X.InterfaceC44310KuV
    public void BkP(List list) {
        if (list.size() > 1) {
            throw AnonymousClass001.A0T("An NTRootAction should contain at most one action.");
        }
        this.A02 = list.get(0) == null ? null : C36597Ha8.A04(AbstractC36435HSq.A15(list, 0), this.A04);
    }
}
