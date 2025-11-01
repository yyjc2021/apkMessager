package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.KEh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42612KEh implements InterfaceC44589Kz9 {
    public C118825ig A00;
    public Integer A01;
    public String A02;
    public List A03;
    public int A04;
    public L02 A05;

    @Override // p000X.InterfaceC44589Kz9
    public L02 A8p(L02 l02) throws JSONException {
        int i;
        List listA01;
        List listAeZ;
        ArrayList arrayListA0u;
        int iIndexOf;
        int i2;
        C0CO.A02(this.A05);
        C42033JuD.A08(AnonymousClass001.A1N(this.A04));
        int iIntValue = this.A01.intValue();
        if (iIntValue != 2) {
            C118825ig c118825ig = this.A00;
            List list = this.A03;
            L02 l022 = this.A05;
            i = this.A04;
            if (iIntValue != 3) {
                AbstractC41936Js2.A02(l022, c118825ig);
                List listA012 = AbstractC41936Js2.A01(c118825ig, list);
                listAeZ = l02.AeZ(i);
                int iIndexOf2 = listAeZ.indexOf(l022);
                C42033JuD.A08(C18O.A1S(iIndexOf2));
                arrayListA0u = C18O.A0r(listAeZ);
                arrayListA0u.addAll(listAeZ.subList(0, iIndexOf2));
                arrayListA0u.addAll(listA012);
                iIndexOf = iIndexOf2 + 1;
                arrayListA0u.addAll(listAeZ.subList(iIndexOf, listAeZ.size()));
                return AbstractC41105JcE.A00(l02, arrayListA0u, i);
            }
            listA01 = AbstractC41936Js2.A01(c118825ig, list);
            listAeZ = l02.AeZ(i);
            iIndexOf = listAeZ.indexOf(l022);
            i2 = 0;
            C42033JuD.A08(C18O.A1S(iIndexOf));
            arrayListA0u = AnonymousClass001.A0u(listAeZ.size() + listA01.size());
        } else {
            C118825ig c118825ig2 = this.A00;
            AbstractC36939Hfp.A00(c118825ig2);
            List list2 = this.A03;
            L02 l023 = this.A05;
            i = this.A04;
            listA01 = AbstractC41936Js2.A01(c118825ig2, list2);
            listAeZ = l02.AeZ(i);
            int iIndexOf3 = listAeZ.indexOf(l023);
            if (iIndexOf3 < 0) {
                C36600HaB.A00(c118825ig2).BQM(AnonymousClass001.A0T(StringFormatUtil.formatStrLocaleSafe("Insertion index of not found. id:%s parentStyle:%d attribute:%d", l023.getId(), Integer.valueOf(l02.BGX()), Integer.valueOf(i))), AbstractC42032JuC.A08(c118825ig2));
                return l02;
            }
            arrayListA0u = AnonymousClass001.A0u(listAeZ.size() + listA01.size());
            iIndexOf = iIndexOf3 + 1;
            i2 = 0;
        }
        arrayListA0u.addAll(listAeZ.subList(i2, iIndexOf));
        arrayListA0u.addAll(listA01);
        arrayListA0u.addAll(listAeZ.subList(iIndexOf, listAeZ.size()));
        return AbstractC41105JcE.A00(l02, arrayListA0u, i);
    }

    @Override // p000X.InterfaceC44589Kz9
    public int BHt() {
        return 0;
    }

    @Override // p000X.InterfaceC44589Kz9
    public String BHv() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44589Kz9
    public Integer BI0() {
        return C0RG.A0C;
    }

    @Override // p000X.InterfaceC44589Kz9
    public void CxI(L02 l02) {
        this.A05 = l02;
    }

    @Override // p000X.InterfaceC44589Kz9
    public void D2X(int i) {
        this.A04 = i;
    }
}
