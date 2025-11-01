package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKX implements InterfaceC44796L6a {
    public EnumC40077Izr A00;
    public EnumC40077Izr A01;
    public EnumC40078Izs A02;
    public EnumC40080Izu A03;
    public S2E A04;

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        boolean zA0V = C24750yX.A0V(context, interfaceC44222Kt4);
        int iA01 = AbstractC41928Jrt.A01(this.A04, interfaceC44222Kt4);
        boolean zA1T = AbstractC93754aD.A1T(AbstractC165617oR.A0A(context).getLayoutDirection(), zA0V ? 1 : 0);
        EnumC40077Izr enumC40077Izr = this.A01;
        if (enumC40077Izr == null || !zA1T) {
            enumC40077Izr = this.A00;
        }
        C24750yX.A0K(enumC40077Izr, "null cannot be cast to non-null type com.facebook.fbui.fbicon.model.IconSet.Name<com.facebook.fbui.fbicon.model.IconSet.Type>");
        EnumC40080Izu enumC40080Izu = this.A03;
        C24750yX.A0K(enumC40080Izu, "null cannot be cast to non-null type com.facebook.fbui.fbicon.model.IconSet.Variant<com.facebook.fbui.fbicon.model.IconSet.Type>");
        EnumC40078Izs enumC40078Izs = this.A02;
        C24750yX.A0K(enumC40078Izs, "null cannot be cast to non-null type com.facebook.fbui.fbicon.model.IconSet.Size<com.facebook.fbui.fbicon.model.IconSet.Type>");
        Drawable drawableA03 = C45801zo.A03.A03(C18N.A0F(context), AbstractC36438HSt.A0b().A05(context, enumC40077Izr, enumC40078Izs, enumC40080Izu), iA01);
        int i = this.A02.mSizeDp;
        J9C j9c = new J9C();
        j9c.A01 = drawableA03;
        j9c.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j9c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKX) {
                KKX kkx = (KKX) obj;
                if (this.A00 != kkx.A00 || this.A03 != kkx.A03 || this.A02 != kkx.A02 || this.A04 != kkx.A04 || this.A01 != kkx.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A03, C18N.A06(this.A00)))) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsIconVariant(iconName=");
        sbA0k.append(this.A00);
        sbA0k.append(", iconVariant=");
        sbA0k.append(this.A03);
        sbA0k.append(", iconSize=");
        sbA0k.append(this.A02);
        sbA0k.append(", iconColor=");
        sbA0k.append(this.A04);
        sbA0k.append(", rtlIconName=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
