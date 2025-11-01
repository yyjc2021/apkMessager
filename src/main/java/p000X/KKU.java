package p000X;

import android.content.Context;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class KKU implements L6Z {
    public EnumC40033Iyx A00;
    public Integer A01;

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        AbstractC40092J0g abstractC40092J0g;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0P;
        EnumC40033Iyx enumC40033Iyx = this.A00;
        if (enumC40033Iyx == null) {
            enumC40033Iyx = EnumC40033Iyx.A2G;
        }
        C42755KKc c42755KKc = new C42755KKc(enumC40033Iyx, enumC40028Iys, null);
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            abstractC40092J0g = C39394IoK.A00;
        } else {
            if (iIntValue != zA0Q) {
                throw C18N.A16();
            }
            abstractC40092J0g = C39393IoJ.A00;
        }
        int iDBW = (int) interfaceC44803L6iA00.DBW(EnumC40030Iyu.A06);
        Integer numA0n = AbstractC36436HSr.A0n();
        Integer num = C0RG.A00;
        int iDAv = (int) interfaceC44803L6iA00.DAv(EnumC40029Iyt.A06);
        return new C40967JZw(null, abstractC40092J0g, new KKY(C0RG.A0C, null, 0.8f, 0.97f, false), c42755KKc, numA0n, numA0n, null, null, num, Integer.valueOf(InterfaceC44637Kzw.A00(interfaceC44222Kt4, interfaceC44803L6iA00, EnumC40033Iyx.A3f)), null, 0.7f, iDAv, 0, 0, iDBW, iDBW, 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKU) {
                KKU kku = (KKU) obj;
                if (this.A01 != kku.A01 || this.A00 != kku.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A01.intValue();
        return (AbstractC22353AkE.A04(1 != iIntValue ? "Flexible" : "Constrained", iIntValue) * 31) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIActionButtonVariant(buttonWidthMode=");
        Integer num = this.A01;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "Flexible" : "Constrained" : StrictModeDI.empty);
        sbA0k.append(", buttonTextColorOverride=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
