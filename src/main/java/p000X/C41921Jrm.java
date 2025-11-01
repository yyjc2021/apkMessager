package p000X;

import android.text.TextUtils;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jrm */
/* loaded from: classes8.dex */
public final class C41921Jrm {
    public float A00;
    public int A03;
    public InterfaceC90634Ku A05;
    public C41673JlX A06;
    public InterfaceC44335Kuv A09;
    public CharSequence A0A;
    public Integer A0B;
    public Integer A0C;
    public Integer A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public EnumC49722Gy A08 = EnumC49722Gy.A04;
    public TextUtils.TruncateAt A04 = TextUtils.TruncateAt.END;
    public int A01 = Integer.MAX_VALUE;
    public int A02 = Integer.MIN_VALUE;
    public C29W A07 = C29W.A04;

    public C41921Jrm() {
        Integer num = C0RG.A00;
        this.A0C = num;
        this.A0B = num;
        this.A0D = num;
        this.A0E = true;
    }

    public static C41921Jrm A00() {
        return new C41921Jrm();
    }

    public static void A01(C41921Jrm c41921Jrm, C41921Jrm c41921Jrm2) {
        c41921Jrm2.A08(c41921Jrm.A02());
    }

    public final C40831JUi A02() {
        boolean z = this.A0F;
        boolean z2 = this.A0G;
        EnumC49722Gy enumC49722Gy = this.A08;
        TextUtils.TruncateAt truncateAt = this.A04;
        CharSequence charSequence = this.A0A;
        int i = this.A01;
        int i2 = this.A02;
        float f = this.A00;
        C41673JlX c41673JlX = this.A06;
        C29W c29w = this.A07;
        InterfaceC90634Ku interfaceC90634Ku = this.A05;
        Integer num = this.A0C;
        Integer num2 = this.A0B;
        Integer num3 = this.A0D;
        InterfaceC44335Kuv interfaceC44335Kuv = this.A09;
        boolean z3 = this.A0H;
        int i3 = this.A03;
        boolean z4 = this.A0E;
        C40831JUi c40831JUi = new C40831JUi();
        c40831JUi.A0F = z;
        c40831JUi.A0G = z2;
        c40831JUi.A08 = enumC49722Gy;
        c40831JUi.A04 = truncateAt;
        c40831JUi.A0A = charSequence;
        c40831JUi.A01 = i;
        c40831JUi.A02 = i2;
        c40831JUi.A00 = f;
        c40831JUi.A06 = c41673JlX;
        c40831JUi.A07 = c29w;
        c40831JUi.A05 = interfaceC90634Ku;
        c40831JUi.A0C = num;
        c40831JUi.A0B = num2;
        c40831JUi.A0D = num3;
        c40831JUi.A09 = interfaceC44335Kuv;
        c40831JUi.A0H = z3;
        c40831JUi.A03 = i3;
        c40831JUi.A0E = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40831JUi;
    }

    public final void A03() {
        A07(EnumC39877IwM.A02);
    }

    public final void A04(int i) {
        this.A06 = new C41673JlX(i, i);
    }

    public final void A05(TextUtils.TruncateAt truncateAt) {
        C24750yX.A0G(truncateAt, 0);
        this.A04 = truncateAt;
    }

    public final void A06(EnumC41571rt enumC41571rt) {
        if (enumC41571rt != null) {
            this.A06 = new C41673JlX(enumC41571rt);
        }
    }

    public final void A07(EnumC39877IwM enumC39877IwM) {
        C24750yX.A0G(enumC39877IwM, 0);
        this.A07 = enumC39877IwM.textAlignment;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A08(C40831JUi c40831JUi) {
        boolean z;
        int i = this.A01;
        if (i == Integer.MAX_VALUE) {
            i = c40831JUi.A01;
        }
        this.A01 = i;
        int i2 = this.A02;
        if (i2 == Integer.MIN_VALUE) {
            i2 = c40831JUi.A02;
        }
        this.A02 = i2;
        boolean z2 = this.A0F;
        if (!z2) {
            z2 = c40831JUi.A0F;
        }
        this.A0F = z2;
        C29W c29w = c40831JUi.A07;
        if (c29w == null) {
            c29w = this.A07;
        }
        this.A07 = c29w;
        C41673JlX c41673JlX = c40831JUi.A06;
        if (c41673JlX == null) {
            c41673JlX = this.A06;
        }
        this.A06 = c41673JlX;
        boolean z3 = c40831JUi.A0G;
        if (!z3) {
            z3 = this.A0G;
        }
        this.A0G = z3;
        EnumC49722Gy enumC49722Gy = c40831JUi.A08;
        if (enumC49722Gy == EnumC49722Gy.A04) {
            enumC49722Gy = this.A08;
        }
        this.A08 = enumC49722Gy;
        TextUtils.TruncateAt truncateAt = c40831JUi.A04;
        if (truncateAt == TextUtils.TruncateAt.END) {
            truncateAt = this.A04;
        }
        this.A04 = truncateAt;
        CharSequence charSequence = c40831JUi.A0A;
        if (charSequence == null) {
            charSequence = this.A0A;
        }
        this.A0A = charSequence;
        float f = c40831JUi.A00;
        if (f == 0.0f) {
            f = this.A00;
        }
        this.A00 = f;
        Integer num = c40831JUi.A0C;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            num = this.A0C;
        }
        this.A0C = num;
        Integer num3 = c40831JUi.A0B;
        if (num3 == num2) {
            num3 = this.A0B;
        }
        this.A0B = num3;
        Integer num4 = c40831JUi.A0D;
        if (num4 == num2) {
            num4 = this.A0D;
        }
        this.A0D = num4;
        if (!c40831JUi.A0H) {
            z = this.A0H;
        }
        this.A0H = z;
        int i3 = c40831JUi.A03;
        if (i3 != 0) {
            i3 = this.A03;
        }
        this.A03 = i3;
        InterfaceC90634Ku interfaceC90634Ku = c40831JUi.A05;
        if (interfaceC90634Ku == null) {
            interfaceC90634Ku = this.A05;
        }
        this.A05 = interfaceC90634Ku;
        InterfaceC44335Kuv interfaceC44335Kuv = c40831JUi.A09;
        if (interfaceC44335Kuv == null) {
            interfaceC44335Kuv = this.A09;
        }
        this.A09 = interfaceC44335Kuv;
        this.A0E = c40831JUi.A0E;
    }

    public final void A09(EnumC49722Gy enumC49722Gy) {
        C24750yX.A0G(enumC49722Gy, 0);
        this.A08 = enumC49722Gy;
    }
}
