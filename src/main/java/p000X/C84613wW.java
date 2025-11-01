package p000X;

import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84613wW implements InterfaceC22259Aif {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public final EnumC84603wV A05;
    public final ThreadViewColorScheme A06;
    public final ThreadThemeInfo A07;
    public final C273418w A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C84613wW(EnumC84603wV enumC84603wV, ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo) {
        boolean z;
        boolean z2;
        Number number;
        C24750yX.A0G(threadThemeInfo, 2);
        C24750yX.A0G(threadViewColorScheme, 3);
        this.A05 = enumC84603wV;
        this.A07 = threadThemeInfo;
        this.A08 = C273318u.A00(67372);
        this.A06 = threadViewColorScheme;
        A00(this);
        ThreadThemeInfo threadThemeInfo2 = this.A07;
        MigColorScheme migColorScheme = this.A06.A0E;
        int iBHB = migColorScheme.BHB();
        ImmutableList immutableList = threadThemeInfo2.A0a;
        C24750yX.A0C(immutableList);
        if (AbstractC12100Xa.A0V(immutableList) == null || ((number = (Number) immutableList.get(0)) != null && number.intValue() == 0)) {
            int i = threadThemeInfo2.A0O;
            if (i != 0) {
                iBHB = i;
            }
        } else {
            E e = immutableList.get(0);
            C24750yX.A0C(e);
            iBHB = ((Number) e).intValue();
        }
        this.A02 = iBHB;
        Integer num = C0RG.A00;
        EnumC84603wV enumC84603wV2 = EnumC84603wV.A02;
        int iAcU = AcU(enumC84603wV2, num);
        if (iAcU != 0) {
            z = C0BV.A01(iAcU);
        }
        int iAcU2 = AcU(enumC84603wV2, C0RG.A01);
        if (iAcU2 != 0) {
            z2 = C0BV.A01(iAcU2);
        }
        int i2 = threadThemeInfo2.A0J;
        this.A00 = i2 == 0 ? z ? migColorScheme.BOd() : migColorScheme.Abh() : i2;
        int i3 = threadThemeInfo2.A0E;
        this.A01 = i3 == 0 ? z2 ? migColorScheme.BOd() : migColorScheme.Abh() : i3;
        this.A03 = B7U();
        A00(this);
        int iBCT = migColorScheme.BCT();
        int i4 = threadThemeInfo2.A0M;
        this.A04 = i4 != 0 ? i4 : iBCT;
    }

    public static final C84583wT A00(C84613wW c84613wW) {
        return (C84583wT) c84613wW.A08.A00.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22259Aif
    public int AcT(EnumC84603wV enumC84603wV, Integer num, Integer num2) {
        int iIntValue;
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 2);
        Integer num3 = C0RG.A01;
        if (num != num3 && num2 != num3) {
            ImmutableList immutableListAqQ = AqQ();
            int size = immutableListAqQ.size();
            if (size > 0) {
                E e = immutableListAqQ.get(size - 1);
                C24750yX.A0C(e);
                iIntValue = ((Number) e).intValue();
            } else {
                iIntValue = this.A07.A08;
            }
            return iIntValue == 0 ? this.A06.A0E.AjM() : iIntValue;
        }
        A00(this);
        ThreadThemeInfo threadThemeInfo = this.A07;
        int i = this.A06.A05;
        ImmutableList immutableList = threadThemeInfo.A0d;
        C24750yX.A0C(immutableList);
        if (AbstractC12100Xa.A0V(immutableList) == null) {
            return i;
        }
        Number number = (Number) immutableList.get(0);
        if (number != null && number.intValue() == 0) {
            return i;
        }
        E e2 = immutableList.get(0);
        C24750yX.A0F(e2);
        return ((Number) e2).intValue();
    }

    @Override // p000X.InterfaceC22259Aif
    public int AcU(EnumC84603wV enumC84603wV, Integer num) {
        C24750yX.A0G(num, 1);
        return AcT(enumC84603wV, num, C0RG.A00);
    }

    @Override // p000X.InterfaceC22259Aif
    public ThreadViewColorScheme Af5() {
        return this.A06;
    }

    @Override // p000X.InterfaceC22259Aif
    public int AfR() {
        A00(this);
        ThreadThemeInfo threadThemeInfo = this.A07;
        MigColorScheme migColorScheme = this.A06.A0E;
        C24750yX.A0C(migColorScheme);
        int i = threadThemeInfo.A00;
        return i == 0 ? migColorScheme.BHB() : i;
    }

    @Override // p000X.InterfaceC22259Aif
    public int AfW() {
        A00(this);
        ThreadThemeInfo threadThemeInfo = this.A07;
        ThreadViewColorScheme threadViewColorScheme = this.A06;
        int i = threadThemeInfo.A01;
        if (i == 0) {
            i = threadViewColorScheme.A00;
        }
        return C0DG.A01(i, threadViewColorScheme.A0E.BHB());
    }

    @Override // p000X.InterfaceC22259Aif
    public C169397vs AfX() {
        int i;
        A00(this);
        ThreadThemeInfo threadThemeInfo = this.A07;
        int i2 = threadThemeInfo.A03;
        if (i2 == 0 || (i = threadThemeInfo.A02) == 0) {
            return null;
        }
        return new C169397vs(i2, i);
    }

    @Override // p000X.InterfaceC22259Aif
    public int AfY() {
        A00(this);
        ThreadThemeInfo threadThemeInfo = this.A07;
        MigColorScheme migColorScheme = this.A06.A0E;
        C24750yX.A0C(migColorScheme);
        int i = threadThemeInfo.A04;
        return i == 0 ? migColorScheme.B5o() : i;
    }

    @Override // p000X.InterfaceC22259Aif
    public ImmutableList AqQ() {
        C84583wT c84583wTA00 = A00(this);
        ThreadThemeInfo threadThemeInfo = this.A07;
        MigColorScheme migColorScheme = this.A06.A0E;
        C24750yX.A0C(migColorScheme);
        return c84583wTA00.A06(migColorScheme, threadThemeInfo);
    }

    @Override // p000X.InterfaceC22259Aif
    @NeverInline
    public int Art(EnumC84603wV enumC84603wV) {
        int iAcU = AcU(enumC84603wV, C0RG.A00);
        A00(this);
        int i = this.A07.A09;
        return i != 0 ? i : iAcU;
    }

    @Override // p000X.InterfaceC22259Aif
    public int Aru() {
        int iB6y = B6y(C0RG.A00);
        A00(this);
        int i = this.A07.A09;
        return i != 0 ? i : iB6y;
    }

    @Override // p000X.InterfaceC22259Aif
    public int B2I(Integer num) {
        C24750yX.A0G(num, 0);
        return B2J(num, C0RG.A00);
    }

    @Override // p000X.InterfaceC22259Aif
    public int B2J(Integer num, Integer num2) {
        C24750yX.A0G(num, 0);
        C24750yX.A0G(num2, 1);
        switch (num2.intValue()) {
            case 1:
            case 2:
            case 4:
            case 5:
                return this.A04;
            case 3:
            default:
                return num == C0RG.A00 ? this.A00 : this.A01;
        }
    }

    @Override // p000X.InterfaceC22259Aif
    public int B6y(Integer num) {
        C24750yX.A0G(num, 0);
        return AcU(this.A05, num);
    }

    @Override // p000X.InterfaceC22259Aif
    public int B7U() {
        int i = this.A07.A08;
        return i == 0 ? this.A06.A0E.AjM() : i;
    }

    @Override // p000X.InterfaceC22259Aif
    public ThreadThemeInfo BIk() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BJE() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BOV() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BOW() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22259Aif
    public int BPT() {
        return this.A06.A0D;
    }

    @Override // p000X.InterfaceC22259Aif
    public boolean BRR() {
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C84613wW) {
                C84613wW c84613wW = (C84613wW) obj;
                if (!C24750yX.areEqual(this.A07, c84613wW.A07) || !C24750yX.areEqual(this.A06, c84613wW.A06) || this.A05 != c84613wW.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A01(this.A07, this.A06, this.A05);
    }
}
