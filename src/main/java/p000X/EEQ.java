package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EEQ extends AbstractC63432tz {
    public static final Drawable A08;
    public static final Drawable A09;
    public static final Drawable A0A;
    public static final InterfaceC84623wX A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A07;

    static {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-7829368);
        A08 = gradientDrawable;
        A0A = gradientDrawable;
        A09 = gradientDrawable;
        A0B = InterfaceC84623wX.A01;
    }

    public EEQ() {
        super("PhotoPreviewItemComponent");
        this.A02 = A09;
        this.A03 = A0A;
        this.A07 = A0B;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb;
        FbUserSession fbUserSession = this.A05;
        CallerContext callerContext = this.A06;
        Uri uri = this.A04;
        int i = this.A00;
        Drawable drawable = this.A03;
        Drawable drawable2 = this.A02;
        InterfaceC84623wX interfaceC84623wX = this.A07;
        String strA0O = c41681s6.A0O();
        Object eer = new EER(this.A04, this.A05, strA0O, this.A01);
        C2CD c2cdA04 = (C2CD) c41681s6.A0N(eer, strA0O, 0);
        if (c2cdA04 == null) {
            Uri uri2 = this.A04;
            FbUserSession fbUserSession2 = this.A05;
            int i2 = this.A01;
            C24750yX.A0G(fbUserSession2, 1);
            if (uri2 == null || uri2 == Uri.EMPTY) {
                c2cdA04 = null;
            } else {
                C4A5 c4a5A03 = C1CO.A03();
                C2F8 c2f8A01 = C2F8.A01(uri2);
                c2f8A01.A0I = true;
                c2f8A01.A0H = C18N.A1X(c4a5A03, 72342930190247190L);
                c2f8A01.A0C = null;
                c2f8A01.A0J = true;
                C2CA c2ca = new C2CA();
                c2ca.A0A = false;
                c2ca.A07 = false;
                c2f8A01.A04 = new C2C8(c2ca);
                c2f8A01.A06 = i2 != 0 ? new C78303kQ(i2, i2, 2048.0f, 0.6666667f) : null;
                c2cdA04 = c2f8A01.A04();
            }
            c41681s6.A0U(eer, c2cdA04, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22360AkL.A1P(drawable, drawable2);
        C4A5 c4a5A0o = AbstractC93734aB.A0o(interfaceC84623wX, 9);
        if (uri == null || uri == Uri.EMPTY) {
            C31875Eus c31875EusA05 = C32055EyF.A05(c41681s6);
            BitSet bitSet = c31875EusA05.A02;
            bitSet.set(0);
            AbstractC165617oR.A1A(c31875EusA05);
            AbstractC88894Cm.A01(bitSet, c31875EusA05.A03);
            c31875EusA05.A0D();
            c1gb = c31875EusA05.A01;
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0J = true;
            ((HTF) c53gA0E).A01 = interfaceC84623wX;
            c53gA0E.A05(drawable2);
            c53gA0E.A07(drawable);
            ((HTF) c53gA0E).A05 = null;
            ((HTF) c53gA0E).A04 = null;
            ((HTF) c53gA0E).A03 = C18N.A1X(c4a5A0o, 72342930190312727L) ? EnumC1287164q.A03 : null;
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A2T(callerContext);
            c53eA06.A2S(C53Y.A01(c2cdA04));
            c53eA06.A20(AnonymousClass277.ALL, i);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c53eA06.A0D();
            }
            c1gb = c53eA06.A00;
        }
        C24750yX.A0C(c1gb);
        return c1gb;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A02, this.A05, Integer.valueOf(this.A00), this.A04, this.A03, null, null, null, this.A07, Integer.valueOf(this.A01)};
    }
}
