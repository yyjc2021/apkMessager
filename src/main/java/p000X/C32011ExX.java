package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.user.profilepic.PicSquare;

/* renamed from: X.ExX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32011ExX extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("ProfilePicTileLayoutSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C109815Cy A01;

    public C32011ExX() {
        super("ProfilePicTileLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C109815Cy c109815Cy = this.A01;
        int i = this.A00;
        C24750yX.A0I(c41681s6, c109815Cy);
        PicSquare picSquare = c109815Cy.A01;
        if (picSquare == null) {
            throw AnonymousClass001.A0O();
        }
        String str = picSquare.A00(i).url;
        C53E c53eA06 = C53C.A06(c41681s6);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53V.A05;
        c53gA0E.A04(C01872._name_removed__res_0x7f1800de);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2T(A02);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A2L(c109815Cy.A02);
        c53eA06.A1B(c109815Cy.A00);
        c53eA06.A1J(i);
        c53eA06.A19(i);
        c53eA06.A0D();
        C53C c53c = c53eA06.A00;
        C24750yX.A0C(c53c);
        return c53c;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1a(this.A01, this.A00);
    }
}
