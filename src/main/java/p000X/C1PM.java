package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.1PM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1PM implements InterfaceC90244Iz {
    public int A00;
    public int A01;
    public final C1PL A02;
    public final InterfaceC12750aj A03;

    public C1PM(C1PL c1pl, InterfaceC12750aj interfaceC12750aj) {
        this.A03 = interfaceC12750aj;
        this.A02 = c1pl;
    }

    @Override // p000X.InterfaceC90244Iz
    public String Agm() {
        int i = this.A00 + 1;
        this.A00 = i;
        if (i > this.A02.A00) {
            this.A01++;
            this.A00 = 0;
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d&%s&%d", 1, this.A03.get(), Integer.valueOf(this.A01));
        if (!C24750yX.areEqual(strLocaleSafe, C3A7.A00)) {
            C3A7.A00 = strLocaleSafe;
        }
        C24750yX.A0F(strLocaleSafe);
        return strLocaleSafe;
    }
}
