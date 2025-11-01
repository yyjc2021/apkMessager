package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qzg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54286Qzg implements InterfaceC165217nY, InterfaceC56111RwB {
    public InterfaceC55603RlQ A00;
    public InterfaceC56111RwB A01;
    public InterfaceC55948Rt3 A02;
    public ArrayList A03;
    public HashMap A04;
    public IdentityHashMap A05;
    public InterfaceC165217nY[] A06;
    public InterfaceC165217nY[] A07;
    public C6M2 A08;

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean AIC(C6OA c6oa) {
        ArrayList arrayList = this.A03;
        if (arrayList.isEmpty()) {
            return this.A02.AIC(c6oa);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC165217nY) arrayList.get(i)).AIC(c6oa);
        }
        return false;
    }

    @Override // p000X.InterfaceC165217nY
    public void AOY(long j, boolean z) {
        for (InterfaceC165217nY interfaceC165217nY : this.A06) {
            interfaceC165217nY.AOY(j, z);
        }
    }

    @Override // p000X.InterfaceC165217nY
    public long AY9(C116795eF c116795eF, long j) {
        InterfaceC165217nY[] interfaceC165217nYArr = this.A06;
        if (interfaceC165217nYArr.length <= 0) {
            interfaceC165217nYArr = this.A07;
        }
        return interfaceC165217nYArr[0].AY9(c116795eF, j);
    }

    @Override // p000X.InterfaceC55948Rt3
    public long Acc(long j) {
        return this.A02.Acc(j);
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long Acf() {
        return this.A02.Acf();
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public long B20() {
        return this.A02.B20();
    }

    @Override // p000X.InterfaceC165217nY
    public C6M2 BKe() {
        C6M2 c6m2 = this.A08;
        AbstractC116205dI.A01(c6m2);
        return c6m2;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A02.BYo();
    }

    @Override // p000X.InterfaceC165217nY
    public void Bjj() {
        for (InterfaceC165217nY interfaceC165217nY : this.A07) {
            interfaceC165217nY.Bjj();
        }
    }

    @Override // p000X.InterfaceC55605RlS
    public /* bridge */ /* synthetic */ void ByI(InterfaceC55948Rt3 interfaceC55948Rt3) {
        InterfaceC56111RwB interfaceC56111RwB = this.A01;
        AbstractC116205dI.A01(interfaceC56111RwB);
        interfaceC56111RwB.ByI(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC56111RwB
    public void CM0(InterfaceC165217nY interfaceC165217nY) {
        ArrayList arrayList = this.A03;
        arrayList.remove(interfaceC165217nY);
        if (arrayList.isEmpty()) {
            InterfaceC165217nY[] interfaceC165217nYArr = this.A07;
            int length = interfaceC165217nYArr.length;
            int i = 0;
            for (InterfaceC165217nY interfaceC165217nY2 : interfaceC165217nYArr) {
                i += interfaceC165217nY2.BKe().A01;
            }
            C6M3[] c6m3Arr = new C6M3[i];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                C6M2 c6m2BKe = interfaceC165217nYArr[i3].BKe();
                int i4 = c6m2BKe.A01;
                int i5 = 0;
                while (i5 < i4) {
                    C6M3 c6m3 = (C6M3) c6m2BKe.A02.get(i5);
                    C6M3 c6m32 = new C6M3(AbstractC10760Rg.A0E(i3, ":", c6m3.A03), c6m3.A04);
                    this.A04.put(c6m32, c6m3);
                    c6m3Arr[i2] = c6m32;
                    i5++;
                    i2++;
                }
            }
            this.A08 = new C6M2(c6m3Arr);
            InterfaceC56111RwB interfaceC56111RwB = this.A01;
            AbstractC116205dI.A01(interfaceC56111RwB);
            interfaceC56111RwB.CM0(this);
        }
    }

    @Override // p000X.InterfaceC165217nY
    public void CiS(InterfaceC56111RwB interfaceC56111RwB, long j) {
        this.A01 = interfaceC56111RwB;
        ArrayList arrayList = this.A03;
        InterfaceC165217nY[] interfaceC165217nYArr = this.A07;
        Collections.addAll(arrayList, interfaceC165217nYArr);
        for (InterfaceC165217nY interfaceC165217nY : interfaceC165217nYArr) {
            interfaceC165217nY.CiS(this, j);
        }
    }

    @Override // p000X.InterfaceC165217nY
    public long Cku() {
        long j = -9223372036854775807L;
        for (InterfaceC165217nY interfaceC165217nY : this.A06) {
            long jCku = interfaceC165217nY.Cku();
            if (jCku == -9223372036854775807L) {
                if (j != -9223372036854775807L && interfaceC165217nY.Cuf(j) != j) {
                    throw AnonymousClass001.A0P("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (InterfaceC165217nY interfaceC165217nY2 : this.A06) {
                    if (interfaceC165217nY2 == interfaceC165217nY) {
                        break;
                    }
                    if (interfaceC165217nY2.Cuf(jCku) != jCku) {
                        throw AnonymousClass001.A0P("Unexpected child seekToUs result.");
                    }
                }
                j = jCku;
            } else if (jCku != j) {
                throw AnonymousClass001.A0P("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // p000X.InterfaceC165217nY, p000X.InterfaceC55948Rt3
    public void Cln(long j) {
        this.A02.Cln(j);
    }

    @Override // p000X.InterfaceC165217nY
    public long Cuf(long j) {
        long jCuf = this.A06[0].Cuf(j);
        int i = 1;
        while (true) {
            InterfaceC165217nY[] interfaceC165217nYArr = this.A06;
            if (i >= interfaceC165217nYArr.length) {
                return jCuf;
            }
            if (interfaceC165217nYArr[i].Cuf(jCuf) != jCuf) {
                throw AnonymousClass001.A0P("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC165217nY
    public long Cul(InterfaceC133076Ni[] interfaceC133076NiArr, InterfaceC132646Lr[] interfaceC132646LrArr, boolean[] zArr, boolean[] zArr2, long j) throws NumberFormatException {
        long j2 = j;
        int length = interfaceC132646LrArr.length;
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            InterfaceC133076Ni interfaceC133076Ni = interfaceC133076NiArr[i2];
            Number number = interfaceC133076Ni != null ? (Number) this.A05.get(interfaceC133076Ni) : null;
            int i3 = -1;
            iArr[i2] = AbstractC165647oU.A09(number);
            InterfaceC132646Lr interfaceC132646Lr = interfaceC132646LrArr[i2];
            if (interfaceC132646Lr != null) {
                String str = interfaceC132646Lr.BKd().A03;
                i3 = Integer.parseInt(str.substring(0, str.indexOf(":")));
            }
            iArr2[i2] = i3;
            i2++;
        }
        IdentityHashMap identityHashMap = this.A05;
        identityHashMap.clear();
        InterfaceC133076Ni[] interfaceC133076NiArr2 = new InterfaceC133076Ni[length];
        InterfaceC133076Ni[] interfaceC133076NiArr3 = new InterfaceC133076Ni[length];
        InterfaceC132646Lr[] interfaceC132646LrArr2 = new InterfaceC132646Lr[length];
        InterfaceC165217nY[] interfaceC165217nYArr = this.A07;
        int length2 = interfaceC165217nYArr.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length2);
        while (i < length2) {
            for (int i4 = 0; i4 < length; i4++) {
                interfaceC133076NiArr3[i4] = iArr[i4] == i ? interfaceC133076NiArr[i4] : null;
                if (iArr2[i4] == i) {
                    InterfaceC132646Lr interfaceC132646Lr2 = interfaceC132646LrArr[i4];
                    AbstractC116205dI.A01(interfaceC132646Lr2);
                    Object obj = this.A04.get(interfaceC132646Lr2.BKd());
                    AbstractC116205dI.A01(obj);
                    C51464Otl c51464Otl = new C51464Otl();
                    ((R06) c51464Otl).A00 = interfaceC132646Lr2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51464Otl.A00 = (C6M3) obj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC132646LrArr2[i4] = c51464Otl;
                } else {
                    interfaceC132646LrArr2[i4] = null;
                }
            }
            long jCul = interfaceC165217nYArr[i].Cul(interfaceC133076NiArr3, interfaceC132646LrArr2, zArr, zArr2, j2);
            if (i == 0) {
                j2 = jCul;
            } else if (jCul != j2) {
                throw AnonymousClass001.A0P("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i5 = 0; i5 < length; i5++) {
                if (iArr2[i5] == i) {
                    InterfaceC133076Ni interfaceC133076Ni2 = interfaceC133076NiArr3[i5];
                    AbstractC116205dI.A01(interfaceC133076Ni2);
                    interfaceC133076NiArr2[i5] = interfaceC133076NiArr3[i5];
                    AnonymousClass001.A1E(interfaceC133076Ni2, identityHashMap, i);
                    z = true;
                } else if (iArr[i5] == i) {
                    AbstractC116205dI.A06(interfaceC133076NiArr3[i5] == null);
                }
            }
            if (z) {
                arrayListA0u.add(interfaceC165217nYArr[i]);
            }
            i++;
        }
        System.arraycopy(interfaceC133076NiArr2, 0, interfaceC133076NiArr, 0, length);
        this.A06 = (InterfaceC165217nY[]) arrayListA0u.toArray(new InterfaceC165217nY[0]);
        boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A0X);
        InterfaceC55603RlQ interfaceC55603RlQ = this.A00;
        if (zA02) {
            new C54299Qzt(arrayListA0u, AbstractC29301Ir.A04(new C51154Ol6(1), arrayListA0u));
            return j2;
        }
        this.A02 = interfaceC55603RlQ.AJl(this.A06);
        return j2;
    }
}
