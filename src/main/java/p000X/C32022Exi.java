package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Exi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32022Exi extends AbstractC63432tz {
    public static final CallerContext A01 = CallerContext.A06(C34642Gct.class);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C109275Aw A00;

    public C32022Exi() {
        super("MigUriGlyphButtonAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487 && i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C109275Aw c109275Aw = this.A00;
        Uri uri = c109275Aw.A01;
        Drawable drawable = c109275Aw.A00;
        int iApplyDimension = (int) TypedValue.applyDimension(1, 48.0f, C18O.A08(c41681s6.A0C));
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(uri);
        c53eA06.A1J(iApplyDimension);
        c53eA06.A19(iApplyDimension);
        c53eA06.A2L(c109275Aw.A02);
        c53eA06.A1B(0);
        c53eA06.A2T(A01);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        c53gA0E.A08(drawable, interfaceC84623wX);
        c53gA0E.A05(drawable);
        c53gA0E.A0D = interfaceC84623wX;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A0D();
        return c53eA06.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
