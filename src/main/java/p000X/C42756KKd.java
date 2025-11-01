package p000X;

import android.content.Context;

/* renamed from: X.KKd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42756KKd implements InterfaceC44798L6c {
    public final S2E A00;
    public final Integer A01;

    public C42756KKd(S2E s2e, Integer num) {
        C18P.A1I(num, s2e);
        this.A01 = num;
        this.A00 = s2e;
    }

    @Override // p000X.InterfaceC44386Kvp
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public JAQ CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        Integer num;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        EnumC36988Hgc enumC36988HgcA03 = AbstractC41928Jrt.A03(interfaceC44222Kt4);
        switch (this.A01.intValue()) {
            case 0:
                num = C0RG.A00;
                break;
            case 1:
                num = C0RG.A01;
                break;
            case 2:
                num = C0RG.A0N;
                break;
            case 3:
                num = C0RG.A0Y;
                break;
            case 4:
                num = C0RG.A0j;
                break;
            case 5:
                num = C0RG.A0u;
                break;
            case 6:
                num = C0RG.A15;
                break;
            case 7:
                num = C0RG.A1O;
                break;
            case 8:
                num = C0RG.A03;
                break;
            case 9:
                num = C0RG.A05;
                break;
            default:
                throw C18N.A16();
        }
        C24750yX.A0G(num, zA0Q ? 1 : 0);
        C2I2 c2i2DGG = S27.A00(enumC36988HgcA03).DGG(num);
        return AbstractC41133Jci.A01(c2i2DGG, ((EnumC36999Hgo) c2i2DGG.A04).value, JC1.A00(c2i2DGG.A03), AbstractC41928Jrt.A01(this.A00, interfaceC44222Kt4));
    }
}
