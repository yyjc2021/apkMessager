package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25418BwI extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25418BwI() {
        super("P2mContentSectionComponent");
        this.A05 = false;
        this.A06 = false;
    }

    public static BYQ A05(C41681s6 c41681s6) {
        C25418BwI c25418BwI = new C25418BwI();
        BYQ byq = new BYQ(c25418BwI, c41681s6, 0, 0);
        byq.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        byq.A02 = bitSetA1D;
        byq.A01 = c25418BwI;
        byq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byq;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(ConstantsKt.CAMERA_ID_FRONT));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Drawable[] drawableArr;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        CharSequence charSequence = this.A04;
        CharSequence charSequence2 = this.A03;
        boolean z = this.A05;
        boolean z2 = this.A06;
        EnumC34131dQ enumC34131dQ = this.A01;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, migColorScheme);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        if (z && enumC34131dQ != null) {
            Drawable drawableA09 = AbstractC22356AkH.A09(enumC34131dQ, AbstractC22355AkG.A0F(), migColorScheme);
            int iA02 = AbstractC81593qX.A02(48.0f);
            if (z2) {
                ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
                shapeDrawableA0G.setIntrinsicWidth(iA02);
                shapeDrawableA0G.setIntrinsicHeight(iA02);
                shapeDrawableA0G.getPaint().setColor(migColorScheme.AbE());
                drawableArr = new Drawable[]{shapeDrawableA0G, drawableA09};
            } else {
                drawableArr = new Drawable[]{drawableA09};
            }
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            int minimumWidth = (iA02 - drawableA09.getMinimumWidth()) / 2;
            int minimumHeight = (iA02 - drawableA09.getMinimumHeight()) / 2;
            layerDrawable.setLayerInset(zA1a ? 1 : 0, minimumWidth, minimumHeight, minimumWidth, minimumHeight);
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(layerDrawable, c41681s6, 0);
            AbstractC165617oR.A1E(c49312FhA0g, EnumC45451zD.A04);
            AbstractC93744aC.A1E(c49312FhA0g, EnumC45451zD.A07);
            AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA0g);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (charSequence != null) {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A2d();
            c2heA0o.A2U();
            c2heA0o.A2q(charSequence);
            c2heA0o.A2p(migColorScheme);
            AbstractC165607oQ.A1L(c26uA01, c2heA0o);
        }
        if (charSequence2 != null) {
            C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o2.A2c();
            c2heA0o2.A2V();
            c2heA0o2.A2q(charSequence2);
            c2heA0o2.A2p(migColorScheme);
            AbstractC165607oQ.A1L(c26uA01, c2heA0o2);
        }
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        anonymousClass273A01.A2R(C28u.FLEX_START);
        AbstractC165617oR.A1F(anonymousClass273A01, EnumC45451zD.A05);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A00, null, null, this.A01, Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), this.A04};
    }
}
