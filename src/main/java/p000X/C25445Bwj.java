package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25445Bwj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C27506CwL A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C27176Cq7 A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;
    public static final AnonymousClass065 A08 = new AnonymousClass065(2);
    public static final Drawable A07 = AbstractC50172Iv.A03(0.0f, -1, 520093696);

    public C25445Bwj() {
        super("SwipeableListItemComponent");
        this.A00 = A07;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new DJC();
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        C187058r7 c187058r7 = new C187058r7();
        C187058r7 c187058r72 = new C187058r7();
        C187058r7 c187058r73 = new C187058r7();
        C187058r7 c187058r74 = new C187058r7();
        C187058r7 c187058r75 = new C187058r7();
        C187058r7 c187058r76 = new C187058r7();
        DJC djc = (DJC) interfaceC49842Hl;
        ComponentTree componentTree = djc.A02;
        ComponentTree componentTree2 = djc.A03;
        Integer num = djc.A08;
        Integer num2 = djc.A07;
        Integer num3 = djc.A09;
        Integer num4 = djc.A0A;
        int iIntValue = djc.A0B.intValue();
        C1GB c1gb = this.A01;
        C1GB c1gb2 = this.A02;
        C1GB c1gb3 = this.A03;
        Drawable drawable = this.A00;
        C24750yX.A0I(c41681s6, c49852Hm);
        C24750yX.A0G(c1gb, 9);
        if (componentTree == null || componentTree2 == null || num == null || num2 == null || num3 == null || num4 == null) {
            Cf1.A00(drawable, c1gb, c1gb2, c1gb3, c41681s6, c187058r7, c187058r72, c187058r73, c187058r74, c187058r75, c187058r76, null, iIntValue);
        } else {
            componentTree.A0Q(null, View.MeasureSpec.makeMeasureSpec(num.intValue(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(num2.intValue(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            c187058r7.A00 = componentTree;
            c187058r72.A00 = componentTree2;
            c187058r73.A00 = num;
            c187058r74.A00 = num2;
            c187058r75.A00 = num3;
            c187058r76.A00 = num4;
        }
        djc.A00 = (ComponentTree) c187058r7.A00;
        djc.A01 = (ComponentTree) c187058r72.A00;
        djc.A05 = (Integer) c187058r73.A00;
        djc.A04 = (Integer) c187058r74.A00;
        djc.A06 = (Integer) c187058r75.A00;
        djc.A0C = (Integer) c187058r76.A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        DJC djc = (DJC) interfaceC49842Hl;
        DJC djc2 = (DJC) interfaceC49842Hl2;
        djc.A04 = djc2.A04;
        djc.A00 = djc2.A00;
        djc.A01 = djc2.A01;
        djc.A05 = djc2.A05;
        djc.A06 = djc2.A06;
        djc.A07 = djc2.A07;
        djc.A02 = djc2.A02;
        djc.A03 = djc2.A03;
        djc.A08 = djc2.A08;
        djc.A09 = djc2.A09;
        djc.A0A = djc2.A0A;
        djc.A0B = djc2.A0B;
        djc.A0C = djc2.A0C;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0b() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        UBW ubw;
        C27506CwL c27506CwL;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            C27176Cq7 c27176Cq7 = ((C25445Bwj) c4aq).A05;
            C24750yX.A0G(view, 1);
            if (c27176Cq7 != null && (ubw = c27176Cq7.A00.A01) != null) {
                ubw.onClick(view);
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 71235917) {
                C4AQ c4aq2 = c89744Gn.A00.A01;
                View view2 = ((C208549vb) obj).A00;
                C27176Cq7 c27176Cq72 = ((C25445Bwj) c4aq2).A05;
                boolean z = true;
                C24750yX.A0G(view2, 1);
                if (c27176Cq72 != null) {
                    AnonymousClass577 anonymousClass577 = c27176Cq72.A00;
                    if (anonymousClass577.A06 == C0RG.A01 && (c27506CwL = anonymousClass577.A02) != null) {
                        String str = c27176Cq72.A01;
                        Iterator it = c27506CwL.A01.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C23056AwC c23056AwC = (C23056AwC) it.next();
                            if (C24750yX.areEqual(c23056AwC.A0C, str)) {
                                C23056AwC.A00(c23056AwC);
                                C23056AwC.A03(c23056AwC, C0RG.A0N, C0RG.A0C, c23056AwC.A04 - c23056AwC.A06, true);
                                C23056AwC.A01(c23056AwC);
                                break;
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C187058r7 c187058r7 = new C187058r7();
        C187058r7 c187058r72 = new C187058r7();
        C187058r7 c187058r73 = new C187058r7();
        C187058r7 c187058r74 = new C187058r7();
        C187058r7 c187058r75 = new C187058r7();
        C187058r7 c187058r76 = new C187058r7();
        C187058r7 c187058r77 = new C187058r7();
        C1GB c1gb = this.A01;
        C1GB c1gb2 = this.A02;
        C1GB c1gb3 = this.A03;
        Drawable drawable = this.A00;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22361AkM.A0y(1, c49852Hm, c44301x5, c1gb);
        AbstractC22353AkE.A1M(c187058r77, i);
        Cf1.A00(drawable, c1gb, c1gb2, c1gb3, c41681s6, c187058r7, c187058r72, c187058r73, c187058r74, c187058r75, c187058r76, c44301x5, i);
        DJC djc = (DJC) interfaceC49842Hl;
        djc.A02 = (ComponentTree) c187058r7.A00;
        djc.A03 = (ComponentTree) c187058r72.A00;
        djc.A08 = (Integer) c187058r73.A00;
        djc.A07 = (Integer) c187058r74.A00;
        djc.A09 = (Integer) c187058r75.A00;
        djc.A0A = (Integer) c187058r76.A00;
        djc.A0B = (Integer) c187058r77.A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C23056AwC c23056AwC = (C23056AwC) obj;
        DJC djc = (DJC) interfaceC49842Hl;
        ComponentTree componentTree = djc.A00;
        ComponentTree componentTree2 = djc.A01;
        int iIntValue = djc.A05.intValue();
        int iIntValue2 = djc.A04.intValue();
        int iIntValue3 = djc.A06.intValue();
        int iIntValue4 = djc.A0C.intValue();
        C27506CwL c27506CwL = this.A04;
        String str = this.A06;
        AbstractC93764aE.A0j(1, c23056AwC, componentTree, componentTree2);
        c23056AwC.A07 = componentTree2;
        c23056AwC.A03 = iIntValue;
        c23056AwC.A02 = iIntValue2;
        c23056AwC.A05 = iIntValue3;
        c23056AwC.A06 = iIntValue4;
        c23056AwC.A09 = c27506CwL;
        c23056AwC.A0C = str;
        c23056AwC.A0D = true;
        c23056AwC.A0E = true;
        if (c27506CwL != null) {
            c27506CwL.A01.add(c23056AwC);
        }
        c23056AwC.A08.A12(componentTree);
        C23056AwC.A02(c23056AwC);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C23056AwC c23056AwC = (C23056AwC) obj;
        C24750yX.A0G(c23056AwC, 1);
        C27506CwL c27506CwL = c23056AwC.A09;
        if (c27506CwL != null) {
            c27506CwL.A01.remove(c23056AwC);
        }
        c23056AwC.A03 = 0;
        c23056AwC.A02 = 0;
        c23056AwC.A05 = 0;
        c23056AwC.A06 = 0;
        c23056AwC.A09 = null;
        c23056AwC.A0D = true;
        c23056AwC.A0E = true;
        LithoView lithoView = c23056AwC.A08;
        lithoView.A0m();
        lithoView.A12(null);
        C23056AwC.A02(c23056AwC);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C25445Bwj c25445Bwj = (C25445Bwj) c1gb;
                Drawable drawable = this.A00;
                Drawable drawable2 = c25445Bwj.A00;
                if (drawable == null) {
                    if (drawable2 != null) {
                        return false;
                    }
                }
                C1GB c1gb2 = this.A01;
                C1GB c1gb3 = c25445Bwj.A01;
                if (c1gb2 != null) {
                    if (!C82753sd.A05(c1gb2, c1gb3, z)) {
                        return false;
                    }
                } else if (c1gb3 != null) {
                    return false;
                }
                C1GB c1gb4 = this.A02;
                C1GB c1gb5 = c25445Bwj.A02;
                if (c1gb4 != null) {
                    if (!C82753sd.A05(c1gb4, c1gb5, z)) {
                        return false;
                    }
                } else if (c1gb5 != null) {
                    return false;
                }
                C27176Cq7 c27176Cq7 = this.A05;
                C27176Cq7 c27176Cq72 = c25445Bwj.A05;
                if (c27176Cq7 != null) {
                    if (!c27176Cq7.equals(c27176Cq72)) {
                        return false;
                    }
                } else if (c27176Cq72 != null) {
                    return false;
                }
                C1GB c1gb6 = this.A03;
                C1GB c1gb7 = c25445Bwj.A03;
                if (c1gb6 != null) {
                    if (!C82753sd.A05(c1gb6, c1gb7, z)) {
                        return false;
                    }
                } else if (c1gb7 != null) {
                    return false;
                }
                String str = this.A06;
                String str2 = c25445Bwj.A06;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                C27506CwL c27506CwL = this.A04;
                C27506CwL c27506CwL2 = c25445Bwj.A04;
                if (c27506CwL != null) {
                    if (!c27506CwL.equals(c27506CwL2)) {
                        return false;
                    }
                } else if (c27506CwL2 != null) {
                    return false;
                }
            }
            return false;
        }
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
        C25445Bwj c25445Bwj = (C25445Bwj) super.makeShallowCopy();
        c25445Bwj.A01 = AbstractC22356AkH.A0L(c25445Bwj.A01);
        c25445Bwj.A02 = AbstractC22356AkH.A0L(c25445Bwj.A02);
        C1GB c1gb = c25445Bwj.A03;
        c25445Bwj.A03 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25445Bwj;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C23056AwC c23056AwC = new C23056AwC(context);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        c23056AwC.A08 = lithoViewA0N;
        c23056AwC.A0B = C0RG.A0C;
        c23056AwC.addView(lithoViewA0N);
        c23056AwC.A01 = ViewConfiguration.get(context).getScaledTouchSlop();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23056AwC;
    }
}
