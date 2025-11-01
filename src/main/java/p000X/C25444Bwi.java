package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25444Bwi extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40832JUj A01;

    public C25444Bwi() {
        super("ShimmerComponent");
    }

    public static BZ9 A05(C41681s6 c41681s6) {
        C25444Bwi c25444Bwi = new C25444Bwi();
        BZ9 bz9 = new BZ9(c25444Bwi, c41681s6, 0, 0);
        bz9.A03 = new String[]{"content", "shimmer"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bz9.A02 = bitSetA1D;
        bz9.A00 = c25444Bwi;
        bz9.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bz9;
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        ComponentTree componentTree = ((C25510Bxm) AbstractC165617oR.A0K(c41681s6)).A00;
        C18P.A1I(c49852Hm, componentTree);
        componentTree.A0Q(null, View.MeasureSpec.makeMeasureSpec(c49852Hm.A05(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(c49852Hm.A00(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0b() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25510Bxm();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        ComponentTree componentTree = ((C25510Bxm) AbstractC165617oR.A0K(c41681s6)).A00;
        C24750yX.A0G(componentTree, 5);
        componentTree.A0Q(c44301x5, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C25510Bxm c25510Bxm = (C25510Bxm) AbstractC165617oR.A0K(c41681s6);
        CEp cEp = (CEp) obj;
        C40832JUj c40832JUj = this.A01;
        C1GB c1gb = this.A00;
        ComponentTree componentTree = c25510Bxm.A00;
        AbstractC93764aE.A0k(1, cEp, c1gb, componentTree);
        LithoView lithoView = cEp.A00;
        if (lithoView.A00 == null) {
            lithoView.A12(componentTree);
        } else {
            lithoView.A10(c1gb);
        }
        cEp.A01(c40832JUj);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        CEp cEp = (CEp) obj;
        C24750yX.A0G(cEp, 1);
        ((BaseMountingView) cEp.A00).A0J.A0F();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C1GB c1gb = this.A00;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gb, C41681s6.A02(c41681s6));
        anonymousClass209A01.A01(c41681s6.A03.A01.A0O);
        ((C25510Bxm) abstractC64162vT).A00 = anonymousClass209A01.A00();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (p000X.C82753sd.A05(r1, r0, r6) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C25444Bwi c25444Bwi = (C25444Bwi) c1gb;
                C1GB c1gb2 = this.A00;
                C1GB c1gb3 = c25444Bwi.A00;
                if (c1gb2 == null) {
                    if (c1gb3 != null) {
                        return false;
                    }
                }
                C40832JUj c40832JUj = this.A01;
                C40832JUj c40832JUj2 = c25444Bwi.A01;
                if (c40832JUj != null) {
                    if (!c40832JUj.equals(c40832JUj2)) {
                        return false;
                    }
                } else if (c40832JUj2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC63432tz, p000X.C4E5
    public boolean ADZ() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25444Bwi c25444Bwi = (C25444Bwi) super.makeShallowCopy();
        c25444Bwi.A00 = AbstractC93754aD.A0R(c25444Bwi.A00);
        return c25444Bwi;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        CEp cEp = new CEp(context);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        cEp.A00 = lithoViewA0N;
        cEp.addView(lithoViewA0N);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cEp;
    }
}
