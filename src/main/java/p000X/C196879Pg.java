package p000X;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196879Pg extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;
    public static final CallerContext A05 = CallerContext.A0B("VideoThumbnailComponentSpec");
    public static final TypedValue A04 = new TypedValue();

    public C196879Pg() {
        super("VideoThumbnailComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        Uri uri = this.A02;
        String strA0O = c41681s6.A0O();
        int i = this.A00;
        int i2 = this.A01;
        C113465Tw c113465Tw = ((C9QM) AbstractC165617oR.A0K(c41681s6)).A00;
        C201539hM c201539hM = new C201539hM();
        c201539hM.A03 = strA0O;
        c201539hM.A00 = i;
        c201539hM.A01 = i2;
        c201539hM.A02 = c113465Tw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53F c53f = (C53F) c41681s6.A0N(c201539hM, strA0O, 1);
        if (c53f == null) {
            int i3 = this.A00;
            int i4 = this.A01;
            C113465Tw c113465Tw2 = ((C9QM) AbstractC165617oR.A0K(c41681s6)).A00;
            C24750yX.A0G(c113465Tw2, 3);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A07(new ColorDrawable(i3));
            C1729785w c1729785w = new C1729785w(C41681s6.A00(c41681s6), c113465Tw2);
            ((C8t5) c1729785w).A01 = false;
            ((C8t5) c1729785w).A00 = i4;
            c1729785w.invalidateSelf();
            c53gA0E.A0C = c1729785w;
            c53gA0E.A01(InterfaceC84623wX.A01);
            c53f = new C53F(c53gA0E);
            c41681s6.A0U(c201539hM, c53f, strA0O, 1);
        }
        String strA0O2 = c41681s6.A0O();
        FbUserSession fbUserSession = this.A03;
        C9h4 c9h4 = new C9h4();
        c9h4.A01 = strA0O2;
        c9h4.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawableA02 = (Drawable) c41681s6.A0N(c9h4, strA0O2, 0);
        if (drawableA02 == null) {
            drawableA02 = ((C45801zo) C272118f.A01(67699)).A02(C01892.__static_fb_ic_play_filled_24, -1);
            c41681s6.A0U(c9h4, drawableA02, strA0O2, 0);
        }
        C18O.A1L(uri, 1, drawableA02);
        C26u c26uA00 = C26D.A00(c41681s6);
        C28u c28u = C28u.CENTER;
        c26uA00.A2R(c28u);
        C53E c53eA06 = C53C.A06(c41681s6);
        TypedValue typedValue = A04;
        if (typedValue.data == 0) {
            AbstractC165607oQ.A09(c41681s6).getValue(C01882._name_removed__res_0x7f19010e, typedValue, true);
        }
        c53eA06.A0U(typedValue.getFloat());
        c53eA06.A2T(A05);
        c53eA06.A2O(1.0f);
        c53eA06.A2R(c53f);
        c53eA06.A1E(C01882._name_removed__res_0x7f19011c);
        c53eA06.A2P(uri);
        c53eA06.A0D();
        c26uA00.A2P(c53eA06.A00);
        C26u c26uA002 = C26D.A00(c41681s6);
        c26uA002.A2Q(c28u);
        c26uA002.A16(C01903.video_item_background);
        c26uA002.A2P(AbstractC165607oQ.A0g(drawableA02, c41681s6, 0).A2N());
        c26uA002.A2V();
        c26uA002.A1K(C01882._name_removed__res_0x7f190027);
        c26uA002.A1A(C01882._name_removed__res_0x7f190027);
        c26uA002.A0R();
        c26uA00.A2P(c26uA002.A00);
        c26uA00.A2V();
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QM();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QM) abstractC64162vT).A00 = (C113465Tw) AbstractC272018e.A05(49282);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02};
    }
}
