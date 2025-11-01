package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Okn */
/* loaded from: classes10.dex */
public final class C51139Okn implements SerialDescriptor, C4B6 {
    public final int A00;
    public final String A01;
    public final C0K4 A02;
    public final String[] A03;
    public final SerialDescriptor[] A04;
    public final SerialDescriptor[] A05;
    public final List A06;
    public final Map A07;
    public final Set A08;
    public final AbstractC52807Ptj A09;
    public final List[] A0A;
    public final boolean[] A0B;

    public C51139Okn(String str, List list, C51137Okl c51137Okl, AbstractC52807Ptj abstractC52807Ptj, int i) {
        this.A01 = str;
        this.A09 = abstractC52807Ptj;
        this.A00 = i;
        this.A06 = c51137Okl.A00;
        List list2 = c51137Okl.A03;
        this.A08 = AbstractC12100Xa.A0h(list2);
        String[] strArrA1b = C18N.A1b(list2, 0);
        this.A03 = strArrA1b;
        this.A04 = AbstractC51140Oko.A01(c51137Okl.A02);
        this.A0A = (List[]) c51137Okl.A01.toArray(new List[0]);
        this.A0B = AbstractC12100Xa.A1A(c51137Okl.A04);
        C24750yX.A0G(strArrA1b, 0);
        C0QV c0qv = new C0QV(new C10K(strArrA1b, 2));
        ArrayList arrayListA0u = AnonymousClass001.A0u(10);
        Iterator it = c0qv.iterator();
        while (it.hasNext()) {
            C0BU c0bu = (C0BU) it.next();
            arrayListA0u.add(new C03R(c0bu.A01, Integer.valueOf(c0bu.A00)));
        }
        this.A07 = C05A.A08(arrayListA0u);
        this.A05 = AbstractC51140Oko.A01(list);
        this.A02 = C55043RYg.A00(this, 26);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        return this.A0A[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        return this.A04[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        Number numberA0m = C18N.A0m(str, this.A07);
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return this.A03[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlP() {
        return this.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return this.A09;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return this.A01;
    }

    @Override // p000X.C4B6
    public Set BD7() {
        return this.A08;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        return this.A0B[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BZd() {
        return false;
    }

    public boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C51139Okn) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (C24750yX.areEqual(this.A01, serialDescriptor.BD6()) && Arrays.equals(this.A05, ((C51139Okn) obj).A05) && (i = this.A00) == serialDescriptor.AlP()) {
                for (int i2 = 0; i2 < i; i2++) {
                    SerialDescriptor[] serialDescriptorArr = this.A04;
                    if (C24750yX.areEqual(serialDescriptorArr[i2].BD6(), serialDescriptor.AlL(i2).BD6()) && C24750yX.areEqual(serialDescriptorArr[i2].AvE(), serialDescriptor.AlL(i2).AvE())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        return this.A06;
    }

    public int hashCode() {
        return AnonymousClass001.A01(this.A02.getValue());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return false;
    }

    public String toString() {
        return AbstractC12100Xa.A0b(", ", AbstractC10760Rg.A0M(this.A01, '('), ")", AbstractC066207a.A09(0, this.A00), new C55046RYj(this, 27), -1);
    }
}
