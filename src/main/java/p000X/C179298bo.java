package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.8bo */
/* loaded from: classes5.dex */
public final class C179298bo extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53612aB A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53562a6 A05;
    public static final EnumC53562a6 A07 = EnumC53562a6.ONE_LETTER;
    public static final C53612aB A06 = C53612aB.A0C;

    public C179298bo() {
        super("ThreadTileComponent");
        this.A04 = A06;
        this.A05 = A07;
    }

    public static C195299Jc A05(C41681s6 c41681s6, int i) {
        C179298bo c179298bo = new C179298bo();
        C195299Jc c195299Jc = new C195299Jc(c179298bo, c41681s6, 0, i);
        c195299Jc.A03 = new String[]{"fbUserSession", "threadTileViewData"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c195299Jc.A02 = bitSetA1D;
        c195299Jc.A01 = c179298bo;
        c195299Jc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195299Jc;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(881081412356415L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A02;
        InterfaceC78183kB interfaceC78183kB = this.A03;
        int i = this.A01;
        C53612aB c53612aB = this.A04;
        C272118f.A01(49258);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        c26uA01.A2Q(C28u.FLEX_START);
        c26uA01.A1J(i);
        c26uA01.A19(i);
        int iB2h = interfaceC78183kB.B2h();
        AnonymousClass334 anonymousClass334A05 = C2KA.A05(c41681s6);
        anonymousClass334A05.A2O(fbUserSession);
        anonymousClass334A05.A2P(interfaceC78183kB);
        if (iB2h != 0) {
            C2KA c2ka = anonymousClass334A05.A01;
            c2ka.A04 = true;
            c2ka.A01 = interfaceC78183kB.BJu();
            c2ka.A00 = 255;
        }
        anonymousClass334A05.A0L();
        anonymousClass334A05.A19(i);
        anonymousClass334A05.A1J(i);
        anonymousClass334A05.A0R();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        anonymousClass334A05.A22(anonymousClass277, 0);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.LEFT;
        anonymousClass334A05.A22(anonymousClass2772, 0);
        c26uA01.A2P(anonymousClass334A05.A2N());
        C5GM c5gm = new C5GM(c41681s6, new C5GL());
        C5GL c5gl = c5gm.A01;
        c5gl.A01 = c53612aB;
        c5gm.A02.set(0);
        c5gl.A00 = interfaceC78183kB.BJY();
        c5gm.A0L();
        c5gm.A19(i);
        c5gm.A1J(i);
        c5gm.A0R();
        c5gm.A22(anonymousClass277, 0);
        c5gm.A22(anonymousClass2772, 0);
        c26uA01.A2P(c5gm.A2N());
        return c26uA01.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A07);
        Context context = c41681s6.A0C;
        C53612aB c53612aB = new C53612aB(AbstractC121705oC.A00(context, typedArrayA03));
        typedArrayA03.recycle();
        TypedArray typedArrayA032 = c41681s6.A03(0, AbstractC43441vY.A2U);
        int dimensionPixelSize = typedArrayA032.getDimensionPixelSize(5, C0CS.A00(context, 40.0f));
        Integer numValueOf = Integer.valueOf(dimensionPixelSize);
        int dimensionPixelSize2 = typedArrayA032.getDimensionPixelSize(4, C0CS.A05(context.getResources(), C01882._name_removed__res_0x7f1900c6));
        Integer numValueOf2 = Integer.valueOf(dimensionPixelSize2);
        typedArrayA032.recycle();
        TypedArray typedArrayA033 = c41681s6.A03(0, AbstractC43441vY.A2Y);
        EnumC53562a6 enumC53562a6 = EnumC53562a6.values()[typedArrayA033.getInt(2, 0)];
        typedArrayA033.recycle();
        this.A04 = c53612aB;
        if (numValueOf != null) {
            this.A01 = dimensionPixelSize;
        }
        if (numValueOf2 != null) {
            this.A00 = dimensionPixelSize2;
        }
        if (enumC53562a6 != null) {
            this.A05 = enumC53562a6;
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, null, C18N.A0g(), AnonymousClass001.A0K(), this.A02, this.A05, Integer.valueOf(this.A00), null, this.A03, 255, Integer.valueOf(this.A01)};
    }
}
