package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190888yl extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A01;

    public C190888yl() {
        super("AttachmentRepliedToComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        int i = this.A00;
        final String strA0O = c41681s6.A0O();
        final Integer num = this.A01;
        final int i2 = this.A00;
        Object obj = new Object(num, strA0O, i2) { // from class: X.8yn
            public final int A00;
            public final Integer A01;
            public final String A02;

            {
                this.A02 = strA0O;
                this.A01 = num;
                this.A00 = i2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
            
                if (r1.equals(r0) == false) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C190908yn)) {
                        C190908yn c190908yn = (C190908yn) obj2;
                        if (C24750yX.areEqual(this.A02, c190908yn.A02)) {
                            Integer num2 = this.A01;
                            Integer num3 = c190908yn.A01;
                            if (num2 == null) {
                                if (num3 != null) {
                                    return false;
                                }
                            }
                            if (this.A00 != c190908yn.A00) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return AbstractC165637oT.A07(this, this.A02, this.A01, Integer.valueOf(this.A00));
            }
        };
        CharSequence charSequenceA0K = (CharSequence) c41681s6.A0N(obj, strA0O, 0);
        if (charSequenceA0K == null) {
            Integer num2 = this.A01;
            int i3 = this.A00;
            if (num2 != null) {
                String strA0P = c41681s6.A0P(2132018760);
                int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                Drawable drawableA02 = ((C45801zo) C272118f.A01(67699)).A02(num2.intValue(), i3);
                drawableA02.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                charSequenceA0K = AbstractC204099mU.A00(drawableA02, strA0P, "#");
                if (charSequenceA0K == null) {
                    charSequenceA0K = c41681s6.A0K(2132030564);
                }
                c41681s6.A0U(obj, charSequenceA0K, strA0O, 0);
            }
        }
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A2l(3);
        c2imA05.A1r(AnonymousClass277.HORIZONTAL);
        c2imA05.A1O(2132344837);
        c2imA05.A39(false);
        c2imA05.A34(charSequenceA0K);
        c2imA05.A2o(i);
        c2imA05.A2t(C01882._name_removed__res_0x7f190031);
        c2imA05.A2u(2);
        return c2imA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1a(this.A01, this.A00);
    }
}
