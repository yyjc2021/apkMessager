package p000X;

import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class KLF implements InterfaceC89164Ds {
    public static final InterfaceC44392Kvv A08 = new KLW(0);
    public final InterfaceC44392Kvv A00;
    public final Integer A01;
    public final Pattern A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final InterfaceC89164Ds A07;

    public KLF(InterfaceC89164Ds interfaceC89164Ds, InterfaceC44392Kvv interfaceC44392Kvv, Integer num, Pattern pattern, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A02 = pattern;
        this.A07 = interfaceC89164Ds;
        this.A05 = z;
        this.A06 = z2;
        this.A00 = interfaceC44392Kvv;
        this.A04 = z3;
        this.A03 = z4;
    }

    @Override // p000X.InterfaceC89164Ds
    public List ALt(JTX jtx) {
        C24750yX.A0G(jtx, 0);
        return this.A07.ALt(jtx);
    }
}
