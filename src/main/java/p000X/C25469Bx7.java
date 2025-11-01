package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25469Bx7 extends AbstractC63432tz {
    public static final int A02 = AbstractC22353AkE.A00();

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C25469Bx7() {
        super("P2mBottomSheetComponent");
    }

    public static BYP A05(C41681s6 c41681s6) {
        C25469Bx7 c25469Bx7 = new C25469Bx7();
        BYP byp = new BYP(c25469Bx7, c41681s6, 0, 0);
        byp.A03 = new String[]{"children", "colorScheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        byp.A02 = bitSetA1D;
        byp.A01 = c25469Bx7;
        byp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byp;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(ConstantsKt.CAMERA_ID_FRONT));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A01;
        C1GB c1gb = this.A00;
        C18O.A1K(c41681s6, 0, migColorScheme);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c41681s6);
        c26uA0W.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 18.0f, migColorScheme.AlR()));
        c26uA0W.A1s(AnonymousClass277.ALL, A02);
        c26uA0W.A0T();
        AbstractC22352AkD.A1H(c26uA0W, anonymousClass273A01);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25469Bx7 c25469Bx7 = (C25469Bx7) super.makeShallowCopy();
        c25469Bx7.A00 = AbstractC93754aD.A0R(c25469Bx7.A00);
        return c25469Bx7;
    }
}
