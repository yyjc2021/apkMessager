package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.3r8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81953r8 implements C4EY {
    public static final C81953r8 A00 = new C81953r8();

    @Override // p000X.C4EY
    public C22576Anv A8N(Integer num) {
        C24750yX.A0G(num, 0);
        return C41091qt.A00.A8N(num);
    }

    @Override // p000X.C4EY
    public int A8O(Integer num) {
        C24750yX.A0G(num, 0);
        return C41091qt.A00.A8O(num);
    }

    @Override // p000X.C4EY
    public ColorData AGq(EnumC41031qn enumC41031qn) {
        return C41091qt.A00.AGq(enumC41031qn);
    }

    @Override // p000X.C4EY
    public int AIj(Integer num) {
        C24750yX.A0G(num, 0);
        return C41091qt.A00.AIj(num);
    }

    @Override // p000X.C4EY
    public float DBY(Integer num) {
        C24750yX.A0G(num, 0);
        return C41091qt.A00.DBY(num);
    }

    @Override // p000X.C4EY
    public C2I2 DGF(Integer num) {
        EnumC49872Ho enumC49872Ho;
        Integer num2;
        C49932Hw c49932Hw;
        float f;
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            enumC49872Ho = EnumC49872Ho.A02;
            num2 = C0RG.A0N;
            c49932Hw = new C49932Hw(18.0f);
            f = 14.0f;
        } else if (iIntValue == 3) {
            enumC49872Ho = EnumC49872Ho.A02;
            num2 = C0RG.A0N;
            c49932Hw = new C49932Hw(16.0f);
            f = 12.0f;
        } else {
            if (iIntValue != 11) {
                return C41091qt.A00.DGF(num);
            }
            enumC49872Ho = EnumC49872Ho.A02;
            num2 = C0RG.A0N;
            c49932Hw = new C49932Hw(20.0f);
            f = 16.0f;
        }
        return new C2I2(c49932Hw, num2, enumC49872Ho, f, 0.0f);
    }
}
