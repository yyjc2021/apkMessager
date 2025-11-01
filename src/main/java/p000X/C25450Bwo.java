package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.lang.reflect.InvocationTargetException;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bwo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25450Bwo extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("MigRemoteImageSpec");

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    public C25450Bwo() {
        super("MigRemoteImage");
        this.A02 = 0;
    }

    public static BYE A05(C41681s6 c41681s6) {
        C25450Bwo c25450Bwo = new C25450Bwo();
        BYE bye = new BYE(c25450Bwo, c41681s6, 0, 0);
        bye.A03 = new String[]{"fbUserSession", "remoteImageRes"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bye.A02 = bitSetA1D;
        bye.A01 = c25450Bwo;
        bye.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bye;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A01;
        float f = this.A00;
        C24750yX.A0G(c41681s6, 0);
        String strA03 = ((C480929v) C272118f.A01(65758)).A03(AbstractC165607oQ.A09(c41681s6), i);
        if (strA03 == null) {
            throw AnonymousClass001.A0O();
        }
        Uri uriA0F = AbstractC93734aB.A0F(strA03);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(interfaceC84623wX);
        c53gA0E.A04(i2);
        c53gA0E.A0E = interfaceC84623wX;
        c53gA0E.A02(i3);
        c53gA0E.A0D = interfaceC84623wX;
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        C53E c53eA06 = AbstractC22354AkF.A06(uriA0F, c41681s6);
        c53eA06.A2R(c53fA0G);
        c53eA06.A2T(A05);
        c53eA06.A2O(f);
        return AbstractC165617oR.A0E(c53eA06);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A01), this.A04, Float.valueOf(this.A00), Integer.valueOf(this.A02), Integer.valueOf(this.A03)};
    }
}
