package p000X;

import android.content.Context;
import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKV implements L6Z {
    public EnumC40080Izu A00;
    public C40928JYi A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        Integer num;
        S2E s2e;
        S2E s2e2;
        EnumC40078Izs enumC40078Izs;
        Integer num2;
        S2E s2e3;
        Integer num3;
        AbstractC40092J0g abstractC40092J0g;
        int iA01;
        Integer num4;
        AbstractC40090J0e abstractC40090J0e;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        Integer num5 = C0RG.A0j;
        if (AbstractC41928Jrt.A02(interfaceC44222Kt4, num5, zA0Q ? 1 : 0).AUt(num5)) {
            num = C0RG.A15;
        } else {
            int iIntValue = this.A02.intValue();
            if (iIntValue != 0) {
                if (iIntValue != zA0Q) {
                    throw C18N.A16();
                }
                num = C0RG.A15;
            } else {
                num = C0RG.A1G;
            }
        }
        int iIntValue2 = this.A03.intValue();
        if (iIntValue2 == 0) {
            s2e = S2E.A21;
        } else {
            if (iIntValue2 != zA0Q) {
                throw C18N.A16();
            }
            s2e = S2E.A2Z;
        }
        C40928JYi c40928JYi = this.A01;
        if (c40928JYi == null || (s2e2 = c40928JYi.A00) == null) {
            s2e2 = s2e;
        }
        C42756KKd c42756KKd = new C42756KKd(s2e2, num);
        int iIntValue3 = this.A02.intValue();
        if (iIntValue3 == 0) {
            enumC40078Izs = EnumC40078Izs.SIZE_16;
        } else {
            if (iIntValue3 != zA0Q) {
                throw C18N.A16();
            }
            enumC40078Izs = EnumC40078Izs.SIZE_24;
        }
        float fA00 = AbstractC41928Jrt.A00(interfaceC44222Kt4, C0RG.A02);
        int iIntValue4 = this.A02.intValue();
        if (iIntValue4 == 0) {
            num2 = C0RG.A0N;
        } else {
            if (iIntValue4 != zA0Q) {
                throw C18N.A16();
            }
            num2 = C0RG.A0C;
        }
        float fDAz = AbstractC41928Jrt.A02(interfaceC44222Kt4, num2, zA0Q ? 1 : 0).DAz(num2);
        int iIntValue5 = this.A03.intValue();
        if (iIntValue5 == 0) {
            s2e3 = S2E.A1u;
        } else {
            if (iIntValue5 != zA0Q) {
                throw C18N.A16();
            }
            s2e3 = S2E.A2P;
        }
        int iA012 = AbstractC41928Jrt.A01(s2e3, interfaceC44222Kt4);
        int iIntValue6 = this.A02.intValue();
        if (iIntValue6 != 0) {
            if (iIntValue6 != zA0Q) {
                throw C18N.A16();
            }
            num5 = C0RG.A0Y;
        }
        C24750yX.A0I(interfaceC44222Kt4, num5);
        int iAIi = S27.A00(AbstractC41928Jrt.A03(interfaceC44222Kt4)).AIi(num5);
        int iIntValue7 = this.A03.intValue();
        if (iIntValue7 == 0) {
            num3 = C0RG.A00;
        } else {
            if (iIntValue7 != zA0Q) {
                throw C18N.A16();
            }
            num3 = C0RG.A0Y;
        }
        C36995Hgk c36995HgkACB = AbstractC41928Jrt.A02(interfaceC44222Kt4, num3, zA0Q ? 1 : 0).ACB(num3);
        int iIntValue8 = this.A04.intValue();
        if (iIntValue8 == 0) {
            abstractC40092J0g = C39394IoK.A00;
        } else {
            if (iIntValue8 != zA0Q) {
                throw C18N.A16();
            }
            abstractC40092J0g = C39393IoJ.A00;
        }
        Integer num6 = this.A02;
        Integer num7 = C0RG.A01;
        float fA002 = AbstractC41928Jrt.A00(interfaceC44222Kt4, num6 == num7 ? C0RG.A05 : C0RG.A08);
        float fA003 = AbstractC41928Jrt.A00(interfaceC44222Kt4, this.A02 == num7 ? C0RG.A05 : C0RG.A08);
        Integer numA0n = AbstractC36436HSr.A0n();
        Integer numValueOf = Integer.valueOf(enumC40078Izs.mSizeDp);
        Integer numValueOf2 = Integer.valueOf((int) fA00);
        Integer num8 = C0RG.A00;
        int i = (int) fDAz;
        Integer numValueOf3 = Integer.valueOf(iA012);
        int i2 = (int) c36995HgkACB.A00;
        if (c40928JYi == null || (abstractC40090J0e = c40928JYi.A01) == null) {
            iA01 = AbstractC41928Jrt.A01((S2E) c36995HgkACB.A01, interfaceC44222Kt4);
        } else {
            if (!(abstractC40090J0e instanceof C39388IoE)) {
                throw C18N.A16();
            }
            C39388IoE c39388IoE = (C39388IoE) abstractC40090J0e;
            iA01 = interfaceC44222Kt4.BWM() ? c39388IoE.A00 : c39388IoE.A01;
        }
        Integer numValueOf4 = Integer.valueOf(iA01);
        int i3 = (int) fA002;
        int i4 = (int) fA003;
        KKZ kkz = new KKZ(num7, num8, num7);
        int iIntValue9 = this.A02.intValue();
        if (iIntValue9 == 0) {
            num4 = num8;
        } else {
            if (iIntValue9 != zA0Q) {
                throw C18N.A16();
            }
            num4 = C0RG.A0C;
        }
        C24750yX.A0G(num4, 2);
        KKR kkr = new KKR();
        kkr.A00 = s2e;
        kkr.A01 = num4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C40967JZw(kkr, abstractC40092J0g, kkz, c42756KKd, numA0n, numA0n, numValueOf, numValueOf2, num8, numValueOf3, numValueOf4, 0.7f, i, iAIi, i2, i3, i4, 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKV) {
                KKV kkv = (KKV) obj;
                if (this.A02 != kkv.A02 || this.A03 != kkv.A03 || this.A04 != kkv.A04 || this.A00 != kkv.A00 || !C24750yX.areEqual(this.A01, kkv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A02.intValue();
        int iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "MEDIUM" : "LARGE", iIntValue) * 31;
        int iIntValue2 = this.A03.intValue();
        int iA05 = AbstractC93754aD.A05(1 != iIntValue2 ? "PRIMARY" : "SECONDARY", iIntValue2, iA04);
        int iIntValue3 = this.A04.intValue();
        return AnonymousClass002.A03(this.A00, AbstractC93754aD.A05(1 != iIntValue3 ? "FLEXIBLE" : "CONSTRAINED", iIntValue3, iA05) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsButtonVariant(buttonSize=");
        Integer num = this.A02;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "MEDIUM" : "LARGE" : StrictModeDI.empty);
        sbA0k.append(", buttonType=");
        Integer num2 = this.A03;
        sbA0k.append(num2 != null ? 1 - num2.intValue() != 0 ? "PRIMARY" : "SECONDARY" : StrictModeDI.empty);
        sbA0k.append(", buttonWidthMode=");
        Integer num3 = this.A04;
        sbA0k.append(num3 != null ? 1 - num3.intValue() != 0 ? "FLEXIBLE" : "CONSTRAINED" : StrictModeDI.empty);
        AbstractC36440HSv.A1R(sbA0k, ", startIconName=");
        sbA0k.append(", startIconVariant=");
        sbA0k.append(this.A00);
        sbA0k.append(", overrides=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
