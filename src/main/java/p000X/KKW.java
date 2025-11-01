package p000X;

import android.content.Context;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class KKW implements L6Z {
    public EnumC40033Iyx A00;
    public EnumC40033Iyx A01;
    public EnumC40033Iyx A02;
    public EnumC40024Iyo A03;
    public EnumC40028Iys A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ConsentSecondary";
            case 2:
                return "Text";
            case 3:
                return "PrimaryDeemphasized";
            case 4:
                return "ConsentPrimary";
            default:
                return AbstractC22351AkC.A00(44);
        }
    }

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        EnumC40029Iyt enumC40029Iyt;
        EnumC40029Iyt enumC40029Iyt2;
        AbstractC40092J0g abstractC40092J0g;
        EnumC40030Iyu enumC40030Iyu;
        EnumC40030Iyu enumC40030Iyu2;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4);
        EnumC40028Iys enumC40028Iys = this.A04;
        if (enumC40028Iys == null) {
            int iIntValue = this.A06.intValue();
            if (iIntValue != 0 && iIntValue != zA0Q && iIntValue != 2 && iIntValue != 3 && iIntValue != 4) {
                throw C18N.A16();
            }
            enumC40028Iys = EnumC40028Iys.A07;
        }
        EnumC40033Iyx enumC40033Iyx = this.A02;
        if (enumC40033Iyx == null) {
            int iIntValue2 = this.A06.intValue();
            if (iIntValue2 == 0) {
                enumC40033Iyx = EnumC40033Iyx.A2J;
            } else if (iIntValue2 == zA0Q || iIntValue2 == 2) {
                enumC40033Iyx = EnumC40033Iyx.A2G;
            } else if (iIntValue2 == 3) {
                enumC40033Iyx = EnumC40033Iyx.A2N;
            } else {
                if (iIntValue2 != 4) {
                    throw C18N.A16();
                }
                enumC40033Iyx = EnumC40033Iyx.A0d;
            }
        }
        int iIntValue3 = this.A06.intValue();
        if (iIntValue3 == 0) {
            enumC40029Iyt = EnumC40029Iyt.A07;
        } else if (iIntValue3 != zA0Q) {
            if (iIntValue3 != 2 && iIntValue3 != 3 && iIntValue3 != 4) {
                throw C18N.A16();
            }
            enumC40029Iyt = EnumC40029Iyt.A07;
        } else {
            enumC40029Iyt = EnumC40029Iyt.A0D;
        }
        int iDAv = (int) interfaceC44803L6iA00.DAv(enumC40029Iyt);
        EnumC40033Iyx enumC40033Iyx2 = this.A00;
        if (enumC40033Iyx2 == null) {
            int iIntValue4 = this.A06.intValue();
            if (iIntValue4 == 0) {
                enumC40033Iyx2 = null;
            } else if (iIntValue4 != zA0Q) {
                if (iIntValue4 != 2 && iIntValue4 != 3 && iIntValue4 != 4) {
                    throw C18N.A16();
                }
                enumC40033Iyx2 = null;
            } else {
                enumC40033Iyx2 = EnumC40033Iyx.A2G;
            }
        }
        Integer numValueOf = enumC40033Iyx2 != null ? Integer.valueOf(InterfaceC44637Kzw.A00(interfaceC44222Kt4, interfaceC44803L6iA00, enumC40033Iyx2)) : null;
        C42755KKc c42755KKc = new C42755KKc(enumC40033Iyx, enumC40028Iys, null);
        int iIntValue5 = this.A05.intValue();
        if (iIntValue5 == 0) {
            enumC40029Iyt2 = EnumC40029Iyt.A06;
        } else {
            if (iIntValue5 != zA0Q) {
                throw C18N.A16();
            }
            enumC40029Iyt2 = EnumC40029Iyt.A05;
        }
        int iDAv2 = (int) interfaceC44803L6iA00.DAv(enumC40029Iyt2);
        EnumC40033Iyx enumC40033Iyx3 = this.A01;
        if (enumC40033Iyx3 == null) {
            int iIntValue6 = this.A06.intValue();
            if (iIntValue6 == 0) {
                enumC40033Iyx3 = EnumC40033Iyx.A2G;
            } else if (iIntValue6 == zA0Q || iIntValue6 == 2) {
                enumC40033Iyx3 = EnumC40033Iyx.A3f;
            } else if (iIntValue6 == 3) {
                enumC40033Iyx3 = EnumC40033Iyx.A2M;
            } else {
                if (iIntValue6 != 4) {
                    throw C18N.A16();
                }
                enumC40033Iyx3 = EnumC40033Iyx.A0c;
            }
        }
        int iA00 = InterfaceC44637Kzw.A00(interfaceC44222Kt4, interfaceC44803L6iA00, enumC40033Iyx3);
        EnumC40024Iyo enumC40024Iyo = this.A03;
        if (enumC40024Iyo == null) {
            int iIntValue7 = this.A05.intValue();
            if (iIntValue7 == 0) {
                enumC40024Iyo = EnumC40024Iyo.A03;
            } else {
                if (iIntValue7 != zA0Q) {
                    throw C18N.A16();
                }
                enumC40024Iyo = EnumC40024Iyo.A02;
            }
        }
        int iAIg = (int) interfaceC44803L6iA00.AIg(enumC40024Iyo);
        int iIntValue8 = this.A07.intValue();
        if (iIntValue8 == 0) {
            abstractC40092J0g = C39394IoK.A00;
        } else {
            if (iIntValue8 != zA0Q) {
                throw C18N.A16();
            }
            abstractC40092J0g = C39393IoJ.A00;
        }
        int iIntValue9 = this.A05.intValue();
        if (iIntValue9 == 0) {
            enumC40030Iyu = EnumC40030Iyu.A06;
        } else {
            if (iIntValue9 != zA0Q) {
                throw C18N.A16();
            }
            enumC40030Iyu = EnumC40030Iyu.A04;
        }
        int iDBW = (int) interfaceC44803L6iA00.DBW(enumC40030Iyu);
        int iIntValue10 = this.A05.intValue();
        if (iIntValue10 == 0) {
            enumC40030Iyu2 = EnumC40030Iyu.A06;
        } else {
            if (iIntValue10 != zA0Q) {
                throw C18N.A16();
            }
            enumC40030Iyu2 = EnumC40030Iyu.A04;
        }
        return new C40967JZw(null, abstractC40092J0g, new KKY(C0RG.A0C, null, 0.8f, 0.97f, false), c42755KKc, this.A09, this.A08, Integer.valueOf((int) interfaceC44803L6iA00.DAv(EnumC40029Iyt.A04)), Integer.valueOf((int) interfaceC44803L6iA00.DBW(EnumC40030Iyu.A0A)), C0RG.A00, Integer.valueOf(iA00), numValueOf, 0.7f, iDAv2, iAIg, iDAv, iDBW, (int) interfaceC44803L6iA00.DBW(enumC40030Iyu2), 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKW) {
                KKW kkw = (KKW) obj;
                if (this.A05 != kkw.A05 || this.A06 != kkw.A06 || this.A07 != kkw.A07 || this.A01 != kkw.A01 || this.A02 != kkw.A02 || this.A04 != kkw.A04 || this.A00 != kkw.A00 || this.A03 != kkw.A03 || !C24750yX.areEqual(this.A09, kkw.A09) || !C24750yX.areEqual(this.A08, kkw.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A05.intValue();
        int iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "Medium" : "Large", iIntValue) * 31;
        Integer num = this.A06;
        int iA0A = AbstractC36440HSv.A0A(num, A00(num), iA04);
        int iIntValue2 = this.A07.intValue();
        return (((AbstractC36435HSq.A0C((((((((((AbstractC93754aD.A05(1 != iIntValue2 ? "Flexible" : "Constrained", iIntValue2, iA0A) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A03)) * 31, AnonymousClass001.A00(null)) * 31 * 31) + AnonymousClass001.A00(this.A09)) * 31) + AbstractC93734aB.A02(this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIButtonVariant(buttonSize=");
        Integer num = this.A05;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "Medium" : "Large" : StrictModeDI.empty);
        sbA0k.append(", buttonType=");
        Integer num2 = this.A06;
        sbA0k.append(num2 != null ? A00(num2) : StrictModeDI.empty);
        sbA0k.append(", buttonWidthMode=");
        Integer num3 = this.A07;
        sbA0k.append(num3 != null ? 1 - num3.intValue() != 0 ? "Flexible" : "Constrained" : StrictModeDI.empty);
        sbA0k.append(", buttonBackgroundColorOverride=");
        sbA0k.append(this.A01);
        sbA0k.append(", buttonTextColorOverride=");
        sbA0k.append(this.A02);
        sbA0k.append(", buttonTextTypeOverride=");
        sbA0k.append(this.A04);
        sbA0k.append(", borderColorOverride=");
        sbA0k.append(this.A00);
        sbA0k.append(", buttonCornerRadiusOverride=");
        sbA0k.append(this.A03);
        sbA0k.append(", startIcon=");
        sbA0k.append((Object) null);
        sbA0k.append(", startIconSizeOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", startIconMarginOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", startIconColorOverride=");
        sbA0k.append((Object) null);
        sbA0k.append(", textCapSpacingDp=");
        sbA0k.append(this.A09);
        sbA0k.append(", textBaselineSpacingDp=");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }
}
