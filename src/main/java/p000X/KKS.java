package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKS implements InterfaceC44386Kvp {
    public Integer A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 28;
            case 2:
                return 32;
            case 3:
                return 40;
            case 4:
                return 48;
            case 5:
                return 60;
            case 6:
                return 100;
            case 7:
                return 160;
            case 8:
                return 180;
            case 9:
                return 260;
            default:
                return 24;
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "DP28";
            case 2:
                return "DP32";
            case 3:
                return "DP40";
            case 4:
                return "DP48";
            case 5:
                return "DP60";
            case 6:
                return "DP100";
            case 7:
                return "DP160";
            case 8:
                return "DP180";
            case 9:
                return "DP260";
            default:
                return "DP24";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        float f;
        float fAIi;
        AbstractC40095J0j abstractC40095J0j;
        C39400IoQ c39400IoQ;
        C39405IoV c39405IoV;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        Integer num = this.A01;
        Integer num2 = C0RG.A00;
        boolean zA1W = C18O.A1W(num, num2);
        int iA00 = A00(this.A00);
        if (iA00 <= 60) {
            f = 2.0f;
        } else {
            f = 6.0f;
            if (iA00 <= 100) {
                f = 4.0f;
            }
        }
        boolean z = this.A02;
        int iA002 = A00(this.A00);
        if (z) {
            iA002 += (int) f;
        }
        if (zA1W) {
            fAIi = AbstractC36435HSq.A01(iA002);
        } else {
            Integer num3 = C0RG.A03;
            Integer num4 = C0RG.A1G;
            if (AbstractC41928Jrt.A02(interfaceC44222Kt4, num4, zA0Q ? 1 : 0).AUt(num4)) {
                switch (this.A00.intValue()) {
                    case 0:
                    case 1:
                        num3 = C0RG.A0O;
                        break;
                    case 2:
                    case 3:
                        num3 = C0RG.A0M;
                        break;
                    case 4:
                    case 5:
                        num3 = C0RG.A0L;
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        num3 = C0RG.A0P;
                        break;
                    default:
                        throw C18N.A16();
                }
            }
            C24750yX.A0I(interfaceC44222Kt4, num3);
            fAIi = S27.A00(AbstractC41928Jrt.A03(interfaceC44222Kt4)).AIi(num3);
        }
        if (num == num2) {
            abstractC40095J0j = C39402IoS.A00;
        } else {
            C39401IoR c39401IoR = new C39401IoR();
            c39401IoR.A00 = fAIi;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC40095J0j = c39401IoR;
        }
        int iA01 = AbstractC41928Jrt.A01(S2E.A0V, interfaceC44222Kt4);
        if (z) {
            C39399IoP c39399IoP = new C39399IoP();
            c39399IoP.A01 = iA01;
            c39399IoP.A00 = f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c39400IoQ = c39399IoP;
        } else {
            c39400IoQ = C39400IoQ.A00;
        }
        if (this.A03) {
            float fA05 = AbstractC36436HSr.A05(fAIi, AbstractC36438HSt.A05(context));
            int iA012 = AbstractC41928Jrt.A01(S2E.A0f, interfaceC44222Kt4);
            Drawable c37088HiL = !zA1W ? new C37088HiL(fA05, 16.0f, 0.0f, 0.0f, iA012, iA01, zA0Q, zA0Q) : new C37081HiE(iA012, iA01, 16.0f);
            C39404IoU c39404IoU = new C39404IoU();
            c39404IoU.A01 = c37088HiL;
            c39404IoU.A00 = 16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c39405IoV = c39404IoU;
        } else {
            c39405IoV = C39405IoV.A00;
        }
        String strA0Z = AbstractC10760Rg.A0Z("CdsProfilePhotoVariant - ", num == num2 ? "Actor" : "Non Actor");
        int iA05 = ((int) (((f + 0.5f) * AbstractC36438HSt.A05(context)) + 0.5f)) - 1;
        int iA052 = (int) ((AbstractC36438HSt.A05(context) * 0.5f) + 0.5f);
        if (!this.A02) {
            iA05 = iA052;
        }
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            gradientDrawableA0c.setShape(zA0Q ? 1 : 0);
        } else {
            if (iIntValue != zA0Q) {
                throw C18N.A16();
            }
            gradientDrawableA0c.setShape(0);
            gradientDrawableA0c.setCornerRadius((int) ((fAIi * AbstractC36438HSt.A05(context)) + 0.5f));
        }
        gradientDrawableA0c.setStroke(iA05, AbstractC41928Jrt.A01(S2E.A1W, interfaceC44222Kt4));
        Integer num5 = C0RG.A01;
        KKZ kkz = new KKZ(num5, C0RG.A0C, num5);
        C24750yX.A0G(strA0Z, 7);
        C40336JAf c40336JAf = new C40336JAf();
        c40336JAf.A04 = abstractC40095J0j;
        c40336JAf.A03 = c39400IoQ;
        c40336JAf.A05 = c39405IoV;
        c40336JAf.A00 = iA002;
        c40336JAf.A01 = gradientDrawableA0c;
        c40336JAf.A06 = strA0Z;
        c40336JAf.A02 = kkz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40336JAf;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKS) {
                KKS kks = (KKS) obj;
                if (this.A01 != kks.A01 || this.A00 != kks.A00 || this.A02 != kks.A02 || this.A03 != kks.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A01.intValue();
        int iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "ACTOR" : "NON_ACTOR", iIntValue) * 31 * 31;
        Integer num = this.A00;
        return AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC36440HSv.A0A(num, A01(num), iA04), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsProfilePhotoVariant(photoStyle=");
        Integer num = this.A01;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "ACTOR" : "NON_ACTOR" : StrictModeDI.empty);
        sbA0k.append(", backgroundColor=");
        sbA0k.append((Object) null);
        sbA0k.append(", photoSize=");
        Integer num2 = this.A00;
        sbA0k.append(num2 != null ? A01(num2) : StrictModeDI.empty);
        sbA0k.append(", hasBorder=");
        sbA0k.append(this.A02);
        sbA0k.append(", hasShadow=");
        sbA0k.append(this.A03);
        sbA0k.append(", badgeAddOn=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
