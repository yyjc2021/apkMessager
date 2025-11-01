package p000X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.2WO */
/* loaded from: classes2.dex */
public class C2WO implements SerialDescriptor, C4B6 {
    public int A00 = -1;
    public Map A01;
    public final int A02;
    public final String A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C44E A07;
    public final String[] A08;
    public final List[] A09;
    public final boolean[] A0A;

    public C2WO(String str, C44E c44e, int i) {
        this.A03 = str;
        this.A07 = c44e;
        this.A02 = i;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.A08 = strArr;
        this.A09 = new List[i];
        this.A0A = new boolean[i];
        this.A01 = C05A.A0E();
        Integer num = C0RG.A01;
        this.A05 = AnonymousClass016.A00(num, new C63622uN(this, 5));
        this.A06 = AnonymousClass016.A00(num, new C63622uN(this, 6));
        this.A04 = AnonymousClass016.A00(num, new C63622uN(this, 7));
    }

    public final void A00(String str) {
        A02(str, false);
    }

    public final void A01(String str) {
        A02(str, true);
    }

    public final void A02(String str, boolean z) {
        C24750yX.A0G(str, 0);
        String[] strArr = this.A08;
        int i = this.A00 + 1;
        this.A00 = i;
        strArr[i] = str;
        this.A0A[i] = z;
        this.A09[i] = null;
        if (i == this.A02 - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.A01 = map;
        }
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List AlK(int i) {
        List list = this.A09[i];
        return list == null ? C17700kr.A00 : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor AlL(int i) {
        return ((C47R[]) this.A05.getValue())[i].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int AlM(String str) {
        C24750yX.A0G(str, 0);
        Number number = (Number) this.A01.get(str);
        if (number != null) {
            return number.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String AlO(int i) {
        return this.A08[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int AlP() {
        return this.A02;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public AbstractC52807Ptj AvE() {
        return C5IL.A00;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public String BD6() {
        return this.A03;
    }

    @Override // p000X.C4B6
    public Set BD7() {
        return this.A01.keySet();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean BWg(int i) {
        return this.A0A[i];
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
        if (obj instanceof C2WO) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (C24750yX.areEqual(this.A03, serialDescriptor.BD6()) && Arrays.equals((Object[]) this.A06.getValue(), (Object[]) ((C2WO) obj).A06.getValue()) && (i = this.A02) == serialDescriptor.AlP()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (C24750yX.areEqual(AlL(i2).BD6(), serialDescriptor.AlL(i2).BD6()) && C24750yX.areEqual(AlL(i2).AvE(), serialDescriptor.AlL(i2).AvE())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        return C17700kr.A00;
    }

    public int hashCode() {
        return C18P.A0A(this.A04);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isInline() {
        return this instanceof C75263ck;
    }

    public String toString() {
        return AbstractC12100Xa.A0b(", ", AbstractC10760Rg.A0M(this.A03, '('), ")", AbstractC066207a.A09(0, this.A02), new C63702uW(this, 3), -1);
    }
}
