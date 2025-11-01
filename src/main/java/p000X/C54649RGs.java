package p000X;

import java.util.ArrayList;

/* renamed from: X.RGs */
/* loaded from: classes10.dex */
public final class C54649RGs implements InterfaceC55822eV {
    public final C56152f2 A00;
    public final String A01;
    public final ArrayList A02;

    public C54649RGs(C56152f2 c56152f2) {
        C24750yX.A0G(c56152f2, 1);
        this.A00 = c56152f2;
        this.A02 = AnonymousClass001.A0t();
        this.A01 = AbstractC10760Rg.A0k(BEv(), " to ", Ajg());
    }

    public final boolean A00(QIX qix) {
        QIX qix2;
        ArrayList arrayList = this.A02;
        if (!arrayList.isEmpty() && (qix == (qix2 = (QIX) AbstractC12100Xa.A0W(arrayList)) || (qix2 != null && C24750yX.areEqual(qix.A01, qix2.A01) && C24750yX.areEqual(qix.A00, qix2.A00) && C24750yX.areEqual(qix.A02, qix2.A02)))) {
            return false;
        }
        arrayList.add(qix);
        return true;
    }

    @Override // p000X.InterfaceC55812eU
    public Long Agx() {
        return null;
    }

    @Override // p000X.InterfaceC873144l
    public String Aif() {
        return "GnvNavData";
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajf() {
        ArrayList arrayList = this.A02;
        return arrayList.size() > 1 ? ((QIX) AbstractC12100Xa.A0W(arrayList)).A00 : "";
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajg() {
        ArrayList arrayList = this.A02;
        return arrayList.size() > 1 ? ((QIX) AbstractC12100Xa.A0W(arrayList)).A01 : "";
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajh() {
        String str;
        ArrayList arrayList = this.A02;
        return (arrayList.size() <= 1 || (str = ((QIX) AbstractC12100Xa.A0W(arrayList)).A02) == null) ? "" : str;
    }

    @Override // p000X.InterfaceC55812eU
    public String Amv() {
        return null;
    }

    @Override // p000X.InterfaceC55812eU
    public String An0() {
        return null;
    }

    @Override // p000X.InterfaceC873144l
    public String Aug() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55812eU
    public String Axo() {
        return null;
    }

    @Override // p000X.InterfaceC55812eU
    public String BEu() {
        ArrayList arrayList = this.A02;
        return !arrayList.isEmpty() ? ((QIX) AbstractC12100Xa.A0U(arrayList)).A00 : "";
    }

    @Override // p000X.InterfaceC55812eU
    public String BEv() {
        ArrayList arrayList = this.A02;
        return !arrayList.isEmpty() ? ((QIX) AbstractC12100Xa.A0U(arrayList)).A01 : "";
    }
}
