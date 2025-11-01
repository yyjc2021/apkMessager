package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25479BxH extends AbstractC63432tz {
    public static final C53D A0A = C53C.A0A;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC60151UAv A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53D A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53F A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC162197iL A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Object A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25479BxH() {
        super("FrescoVitoTapToRetryImage");
        this.A00 = 1.0f;
        this.A01 = Integer.MAX_VALUE;
        this.A05 = A0A;
    }

    public static C23989BWo A05(C41681s6 c41681s6) {
        C25479BxH c25479BxH = new C25479BxH();
        C23989BWo c23989BWo = new C23989BWo(c25479BxH, c41681s6, 0, 0);
        c23989BWo.A03 = new String[]{"imageSource"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c23989BWo.A02 = bitSetA1D;
        c23989BWo.A00 = c25479BxH;
        c23989BWo.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23989BWo;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -221901093) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            C24750yX.A0G(c41681s6, 0);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22359AkK.A0M(), "updateState:FrescoVitoTapToRetryImage.onTapToRetry");
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA0F;
        C25561Byb c25561Byb = (C25561Byb) AbstractC165617oR.A0K(c41681s6);
        InterfaceC162197iL interfaceC162197iL = this.A07;
        Object obj = this.A08;
        float f = this.A00;
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        C53F c53f = this.A06;
        int i = this.A01;
        C53D c53d = this.A05;
        Drawable c111675Lk = this.A02;
        InterfaceC84623wX interfaceC84623wX = this.A03;
        boolean z = c25561Byb.A01;
        int i2 = c25561Byb.A00;
        if (z) {
            if (interfaceC84623wX != null && c111675Lk != null) {
                c111675Lk = new C111675Lk(c111675Lk, interfaceC84623wX);
            }
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c111675Lk, c41681s6, 0);
            c49312FhA0g.A2T(ImageView.ScaleType.FIT_XY);
            AbstractC22354AkF.A1H(c49312FhA0g, c41681s6, C25479BxH.class, "FrescoVitoTapToRetryImage", -221901093);
            c49312FhA0g.A0V(f);
            c1gbA0F = c49312FhA0g.A2N();
        } else {
            B6W b6w = new B6W(c41681s6, i2, i);
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2T(obj);
            c53eA06.A2O(f);
            B6W b6w2 = b6w;
            if (interfaceC60151UAv != null) {
                InterfaceC60151UAv[] interfaceC60151UAvArr = {b6w, interfaceC60151UAv};
                C58921Tf1 c58921Tf1 = new C58921Tf1();
                c58921Tf1.A00 = interfaceC60151UAvArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                b6w2 = c58921Tf1;
            }
            c53eA06.A2Q(b6w2);
            c53eA06.A2R(c53f);
            c53eA06.A2S(interfaceC162197iL);
            c53eA06.A00.A03 = c53d;
            c53eA06.A1a(null);
            c53eA06.A1g(null);
            c53eA06.A1i(null);
            c53eA06.A00.A06 = null;
            c1gbA0F = AbstractC22352AkD.A0F(c53eA06);
        }
        C24750yX.A0C(c1gbA0F);
        return c1gbA0F;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25561Byb();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25561Byb c25561Byb = (C25561Byb) abstractC64162vT;
        boolean z = this.A09;
        c25561Byb.A01 = z;
        c25561Byb.A00 = z ? 1 : 0;
        c25561Byb.A02 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, null, Float.valueOf(this.A00), null, this.A04, null, this.A06, this.A07, null, Boolean.valueOf(this.A09), Integer.valueOf(this.A01), null, this.A05, null, this.A02, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
