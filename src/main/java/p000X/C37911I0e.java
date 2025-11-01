package p000X;

import android.util.LruCache;

/* renamed from: X.I0e */
/* loaded from: classes8.dex */
public final class C37911I0e extends AbstractC42040JuP {
    public int A00;
    public JTH A01;
    public EnumC39736Iu5 A02;
    public EnumC39897Iwg A03;
    public Integer A04;
    public String A05;
    public float[] A06 = {0.0f, 0.0f, 0.0f, 0.0f};
    public final C41681s6 A07;

    public C37911I0e(EnumC39897Iwg enumC39897Iwg, C41681s6 c41681s6) {
        this.A07 = c41681s6;
        this.A03 = enumC39897Iwg;
        this.A04 = JCU.A00(C41681s6.A00(c41681s6), C41611rx.A00) ? C0RG.A01 : C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C62O A0Q() {
        EnumC39897Iwg enumC39897Iwg;
        int i;
        Integer num;
        int i2;
        C62O c62oA01;
        C41681s6 c41681s6;
        Integer num2;
        C62O c62oA012;
        EnumC41571rt enumC41571rt;
        int iA03;
        EnumC39736Iu5 enumC39736Iu5 = this.A02;
        if (enumC39736Iu5 == null) {
            throw AnonymousClass001.A0O();
        }
        int iOrdinal = enumC39736Iu5.ordinal();
        if (iOrdinal == 1) {
            enumC39897Iwg = this.A03;
            switch (enumC39897Iwg.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                    c41681s6 = this.A07;
                    float[] fArr = this.A06;
                    num2 = this.A04;
                    LruCache lruCache = AbstractC41830JpL.A00;
                    i2 = 0;
                    AbstractC22360AkL.A0x(0, 1, c41681s6, fArr, num2);
                    c62oA012 = AbstractC41830JpL.A01(c41681s6, fArr);
                    c62oA012.setAlpha(i2);
                    enumC41571rt = enumC39897Iwg.overlayColor;
                    if (enumC41571rt != null) {
                    }
                    c62oA012.setColor(iA03);
                    return c62oA012;
                case 4:
                    C41681s6 c41681s62 = this.A07;
                    float[] fArr2 = this.A06;
                    i = this.A00;
                    num = this.A04;
                    LruCache lruCache2 = AbstractC41830JpL.A00;
                    i2 = 0;
                    AbstractC22360AkL.A0x(0, 1, c41681s62, fArr2, num);
                    c62oA01 = AbstractC41830JpL.A01(c41681s62, fArr2);
                    c62oA01.setColor(AbstractC41830JpL.A00(AbstractC41813Jo6.A00(num), AbstractC41813Jo6.A02(num), AbstractC41813Jo6.A01(num), i));
                    c62oA01.setAlpha(i2);
                    return c62oA01;
                default:
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AbstractC93744aC.A1N(this, "Unknown OverlayType: ", ".overlayType", sbA0k);
                    throw C18O.A0R(sbA0k);
            }
        }
        i2 = 0;
        if (iOrdinal != 0) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            if (iOrdinal != 2) {
                throw AnonymousClass002.A05(enumC39736Iu5, "Unknown OverlayShape: ", sbA0k2);
            }
            AbstractC93744aC.A1N(this, "Custom Drawable is not yet supported: ", ".overlayType", sbA0k2);
            throw AnonymousClass001.A0q(sbA0k2.toString());
        }
        enumC39897Iwg = this.A03;
        switch (enumC39897Iwg.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
                c41681s6 = this.A07;
                num2 = this.A04;
                LruCache lruCache3 = AbstractC41830JpL.A00;
                C24750yX.A0H(c41681s6, 0, num2);
                c62oA012 = AbstractC36438HSt.A0j();
                c62oA012.setShape(1);
                c62oA012.setAlpha(i2);
                enumC41571rt = enumC39897Iwg.overlayColor;
                if (enumC41571rt != null) {
                    int iIntValue = num2.intValue();
                    if (iIntValue == i2) {
                        iA03 = -12171189;
                    } else {
                        if (iIntValue != 1) {
                            throw AbstractC10760Rg.A04("Unknown overlay style: ", "LIGHT_MODE");
                        }
                        iA03 = -1;
                    }
                } else {
                    iA03 = AbstractC22353AkE.A03(c41681s6.A0C, enumC41571rt);
                }
                c62oA012.setColor(iA03);
                return c62oA012;
            case 4:
                i = this.A00;
                num = this.A04;
                LruCache lruCache4 = AbstractC41830JpL.A00;
                C24750yX.A0G(num, 1);
                c62oA01 = AbstractC36438HSt.A0j();
                c62oA01.setShape(1);
                c62oA01.setColor(AbstractC41830JpL.A00(AbstractC41813Jo6.A00(num), AbstractC41813Jo6.A02(num), AbstractC41813Jo6.A01(num), i));
                c62oA01.setAlpha(i2);
                return c62oA01;
            default:
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                AbstractC93744aC.A1N(this, "Unknown OverlayType: ", ".overlayType", sbA0k3);
                throw C18O.A0R(sbA0k3);
        }
    }

    public final C62O A0R() {
        String str = this.A05;
        if (str == null) {
            return A0Q();
        }
        LruCache lruCache = AbstractC41830JpL.A00;
        C62O c62o = (C62O) lruCache.get(str);
        if (c62o != null) {
            return c62o;
        }
        C62O c62oA0Q = A0Q();
        String str2 = this.A05;
        AbstractC93754aD.A1J(str2);
        lruCache.put(str2, c62oA0Q);
        return c62oA0Q;
    }

    public void A0S(float f) {
        float[] fArrA1a = AbstractC36436HSr.A1a(f, 4);
        AbstractC22360AkL.A1U(fArrA1a, f);
        this.A06 = fArrA1a;
    }

    public final void A0T(Integer num) {
        if (num != null) {
            this.A04 = num;
        }
    }
}
