package p000X;

import android.animation.StateListAnimator;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.29G */
/* loaded from: classes2.dex */
public class C29G implements InterfaceC89304El, Cloneable {
    public static final C29K A0y = new C29K();
    public static final AtomicInteger A0z = new AtomicInteger(1);
    public float A00;
    public float A01;
    public int A03;
    public int A05;
    public long A06;
    public StateListAnimator A07;
    public Paint A08;
    public PathEffect A09;
    public Rect A0A;
    public Drawable A0B;
    public Drawable A0C;
    public C2GY A0D;
    public C27O A0E;
    public C27O A0F;
    public C89744Gn A0G;
    public C89744Gn A0H;
    public C89744Gn A0I;
    public C89744Gn A0J;
    public C89744Gn A0K;
    public C89744Gn A0L;
    public C42051so A0M;
    public EnumC51922Rv A0N;
    public C2GT A0O;
    public C2GQ A0P;
    public C2GX A0Q;
    public C2G2 A0R;
    public C28u A0S;
    public C28u A0T;
    public C29M A0U;
    public EnumC681138n A0V;
    public EnumC49622Gn A0W;
    public InterfaceC90834Lu A0X;
    public EnumC25949CKv A0Y;
    public Integer A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public List A0d;
    public List A0e;
    public List A0f;
    public List A0g;
    public Map A0i;
    public Map A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean[] A0t;
    public int A02 = A0z.getAndIncrement();
    public List A0h = new ArrayList(4);
    public final int[] A0x = new int[4];
    public final int[] A0w = new int[4];
    public final float[] A0v = new float[4];
    public int A04 = -1;
    public final List A0u = new ArrayList(2);

    public static final C42051so A00(C29G c29g) {
        C42051so c42051so;
        if (c29g.A0r) {
            c42051so = c29g.A0M;
            if (c42051so == null) {
                c42051so = new C42051so();
            }
        } else {
            c29g.A0r = true;
            c42051so = new C42051so();
            C42051so c42051so2 = c29g.A0M;
            if (c42051so2 != null) {
                c42051so2.A01(c42051so);
            }
        }
        c29g.A0M = c42051so;
        return c42051so;
    }

    public static final boolean A01(C29G c29g) {
        C42051so c42051so;
        return (c29g.A0F == null || (c42051so = c29g.A0M) == null || !c42051so.A02()) ? false : true;
    }

    public final int A02() {
        C2GQ c2gq = this.A0P;
        if (c2gq != null) {
            return c2gq.A00;
        }
        throw AnonymousClass001.A0O();
    }

    public final C1GB A03() {
        return ((AnonymousClass260) this.A0u.get(r1.size() - 1)).A04;
    }

    public final C1GB A04() {
        return ((AnonymousClass260) this.A0u.get(0)).A04;
    }

    public final C41681s6 A05() {
        return ((AnonymousClass260) this.A0u.get(r1.size() - 1)).A05;
    }

    public final C41681s6 A06() {
        return ((AnonymousClass260) this.A0u.get(0)).A05;
    }

    public C2H3 A07(C2H2 c2h2) {
        return new C2H3(A06(), this, c2h2);
    }

    @Override // p000X.InterfaceC89304El
    /* renamed from: A08 */
    public C2H3 ADA(C49632Go c49632Go, long j) {
        int iA02;
        float size;
        int iA03;
        float size2;
        C49602Gl c49602Gl = (C49602Gl) c49632Go.A05;
        if (c49602Gl == null) {
            throw AnonymousClass001.A0P("Cannot calculate a layout without RenderContext.");
        }
        if (c49602Gl.A06) {
            throw AnonymousClass001.A0P("Cannot calculate a layout with a released LayoutStateContext.");
        }
        C49642Gp c49642Gp = C49642Gp.A00;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            C18P.A15(A03(), "buildYogaTree:");
        }
        C2H3 c2h3A02 = C49642Gp.A02(this, c49642Gp, c49632Go, null);
        C24750yX.A0G(c2h3A02, 0);
        C2H2 c2h2 = c2h3A02.A02;
        C49R c49r = c2h2.A0M;
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        int iA032 = AbstractC49512Gc.A03(j);
        int iA022 = AbstractC49512Gc.A02(j);
        if (A02() == 1) {
            YogaNative.jni_YGNodeStyleSetDirectionJNI(((YogaNodeJNIBase) c49r).mNativePointer, C2H0.RTL.mIntValue);
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) c49r;
        if (AbstractC478528r.A00(YogaNodeJNIBase.valueFromLong(YogaNative.jni_YGNodeStyleGetWidthJNI(yogaNodeJNIBase.mNativePointer)).A00)) {
            int mode = View.MeasureSpec.getMode(iA032);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 0) {
                    size2 = mode == 1073741824 ? View.MeasureSpec.getSize(iA032) : Float.NaN;
                }
                YogaNative.jni_YGNodeStyleSetWidthJNI(yogaNodeJNIBase.mNativePointer, size2);
            } else {
                YogaNative.jni_YGNodeStyleSetMaxWidthJNI(yogaNodeJNIBase.mNativePointer, View.MeasureSpec.getSize(iA032));
            }
            if (!C49502Gb.A08(j) && (iA03 = C49502Gb.A03(j)) != 0 && iA03 != Integer.MAX_VALUE) {
                YogaNative.jni_YGNodeStyleSetMinWidthJNI(yogaNodeJNIBase.mNativePointer, iA03);
            }
        }
        if (AbstractC478528r.A00(YogaNodeJNIBase.valueFromLong(YogaNative.jni_YGNodeStyleGetHeightJNI(yogaNodeJNIBase.mNativePointer)).A00)) {
            int mode2 = View.MeasureSpec.getMode(iA022);
            if (mode2 != Integer.MIN_VALUE) {
                if (mode2 != 0) {
                    size = mode2 == 1073741824 ? View.MeasureSpec.getSize(iA022) : Float.NaN;
                }
                YogaNative.jni_YGNodeStyleSetHeightJNI(yogaNodeJNIBase.mNativePointer, size);
            } else {
                YogaNative.jni_YGNodeStyleSetMaxHeightJNI(yogaNodeJNIBase.mNativePointer, View.MeasureSpec.getSize(iA022));
            }
            if (!C49502Gb.A07(j) && (iA02 = C49502Gb.A02(j)) != 0 && iA02 != Integer.MAX_VALUE) {
                YogaNative.jni_YGNodeStyleSetMinHeightJNI(yogaNodeJNIBase.mNativePointer, iA02);
            }
        }
        float size3 = View.MeasureSpec.getMode(iA032) == 0 ? Float.NaN : View.MeasureSpec.getSize(iA032);
        float size4 = View.MeasureSpec.getMode(iA022) == 0 ? Float.NaN : View.MeasureSpec.getSize(iA022);
        if (zBc3) {
            C18P.A15(A03(), "yogaCalculateLayout:");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(yogaNodeJNIBase);
        for (int i = 0; i < arrayList.size(); i++) {
            List list = ((YogaNodeJNIBase) arrayList.get(i)).mChildren;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        int length = yogaNodeJNIBaseArr.length;
        long[] jArr = new long[length];
        for (int i2 = 0; i2 < length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].mNativePointer;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(yogaNodeJNIBase.mNativePointer, size3, size4, jArr, yogaNodeJNIBaseArr);
        c2h2.A01 = iA032;
        c2h2.A00 = iA022;
        float[] fArr = yogaNodeJNIBase.arr;
        c49602Gl.A00 = new Point((int) (fArr != null ? fArr[3] : 0.0f), (int) (fArr != null ? fArr[4] : 0.0f));
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        return c2h3A02;
    }

    /* renamed from: A09 */
    public C29G clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            if (objClone == null) {
                C24750yX.A0K(objClone, "null cannot be cast to non-null type com.facebook.litho.LithoNode");
                throw C0RU.createAndThrow();
            }
            C29G c29g = (C29G) objClone;
            c29g.A02 = this.A02;
            return c29g;
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public final String A0A() {
        return ((AnonymousClass260) this.A0u.get(0)).A05.A0O();
    }

    public void A0B(PathEffect pathEffect, float[] fArr, int[] iArr, int[] iArr2) {
        if (!(this instanceof C2GY)) {
            C24750yX.A0G(iArr2, 1);
            C24750yX.A0G(fArr, 2);
            this.A06 |= 268435456;
            System.arraycopy(iArr, 0, this.A0x, 0, 4);
            System.arraycopy(iArr2, 0, this.A0w, 0, 4);
            System.arraycopy(fArr, 0, this.A0v, 0, 4);
            this.A09 = pathEffect;
            return;
        }
        C2GY c2gy = (C2GY) this;
        C24750yX.A0G(iArr2, 1);
        C24750yX.A0G(fArr, 2);
        int[] iArr3 = new int[4];
        System.arraycopy(iArr, 0, iArr3, 0, 4);
        System.arraycopy(iArr2, 0, c2gy.A0w, 0, 4);
        System.arraycopy(fArr, 0, c2gy.A0v, 0, 4);
        c2gy.A09 = pathEffect;
        c2gy.A02 = iArr3;
    }

    public final void A0C(C4D3 c4d3, int i, int i2, int i3, boolean z) {
        C49462Fx c49462Fx;
        int i4;
        if (this.A0l) {
            return;
        }
        boolean z2 = true;
        if (c4d3.BBE() != A03().mId) {
            z2 = false;
            if (i2 == 8) {
                this.A06 |= 128;
                this.A03 = 4;
            }
            if (i3 == 2) {
                A00(this).A0B = 2;
            }
        }
        this.A0p = this.A0n;
        C2GQ c2gq = this.A0P;
        if (c2gq != null && (i4 = c2gq.A00) != 2) {
            i = i4;
        }
        this.A0P = new C2GQ(i);
        boolean zA03 = A0y.A03(this);
        this.A0k = zA03;
        this.A0n = zA03 || z2 || (z && this.A0n);
        this.A0O = C2GS.A03(this);
        int size = this.A0h.size();
        for (int i5 = 0; i5 < size; i5++) {
            C29G c29g = (C29G) this.A0h.get(i5);
            C2GQ c2gq2 = this.A0P;
            int iA02 = c2gq2 != null ? c2gq2.A00 : A02();
            int i6 = this.A03;
            C42051so c42051so = this.A0M;
            c29g.A0C(c4d3, iA02, i6, c42051so != null ? c42051so.A0B : 0, this.A0n);
        }
        C41681s6 c41681s6A05 = A05();
        C2G2 c2g2 = this.A0R;
        if (c2g2 != null && this.A0s) {
            C2Hc c2HcA04 = C2GS.A04(A04(), c41681s6A05, this, this.A03);
            AnonymousClass050 anonymousClass050 = c41681s6A05.A03.A01;
            C49462Fx c49462Fx2 = c2g2.A01.A02;
            c49462Fx2.A0I(new C49452Fw(C49832Hk.A00, new C49812Hi(c2HcA04, c49462Fx2, false, anonymousClass050.A0C)));
        }
        int i7 = this.A0n ? 1 : 0;
        C42051so c42051so2 = this.A0M;
        if (c42051so2 != null && c42051so2.A02()) {
            i7 |= 32;
        }
        C2G2 c2g22 = this.A0R;
        if (c2g22 != null && (c49462Fx = c2g22.A01.A02) != null) {
            c49462Fx.A0H(new C49452Fw(C2GU.A00, Integer.valueOf(i7)));
        }
        this.A0l = true;
    }

    public final void A0D(C1GB c1gb, C41681s6 c41681s6, C466623n c466623n) {
        C29G c29gA02;
        C24750yX.A0G(c41681s6, 1);
        if (c1gb == null || (c29gA02 = C472525w.A02(c1gb, c41681s6, c466623n)) == null) {
            return;
        }
        this.A0h.add(this.A0h.size(), c29gA02);
    }

    public final void A0E(AnonymousClass260 anonymousClass260) {
        C179588cI c179588cI = new InterfaceC76363f9(anonymousClass260) { // from class: X.8cI
            public final AnonymousClass260 A00;
            public final C179598cJ A01;

            public C179588cI(AnonymousClass260 anonymousClass2602) {
                this.A00 = anonymousClass2602;
                this.A01 = new C179598cJ(anonymousClass2602.A05.A0O(), 0);
            }

            @Override // p000X.InterfaceC76363f9
            public AbstractC51872Rq AM7(InterfaceC75353cu interfaceC75353cu) {
                AnonymousClass260 anonymousClass2602 = this.A00;
                C41681s6 c41681s6 = anonymousClass2602.A05;
                C1GB c1gb = anonymousClass2602.A04;
                if (c1gb instanceof AbstractC63432tz) {
                    AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                    if (abstractC63432tz.A0g()) {
                        abstractC63432tz.A0S(interfaceC75353cu);
                        AbstractC51872Rq abstractC51872RqA0P = abstractC63432tz.A0P(c41681s6);
                        if (abstractC51872RqA0P != null) {
                            C2S2.A01(abstractC51872RqA0P, c41681s6.A0O());
                        }
                        return abstractC51872RqA0P;
                    }
                }
                throw AnonymousClass001.A0L("Trying to apply previous render data to component that doesn't support it");
            }

            @Override // p000X.InterfaceC76363f9
            public C179598cJ AsG() {
                return this.A01;
            }

            @Override // p000X.InterfaceC76363f9
            public boolean BHA() {
                return false;
            }

            @Override // p000X.InterfaceC76363f9
            public InterfaceC75353cu ClY() {
                C1GB c1gb = this.A00.A04;
                if (c1gb instanceof AbstractC63432tz) {
                    AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                    if (abstractC63432tz.A0g()) {
                        InterfaceC75353cu interfaceC75353cuA0K = abstractC63432tz.A0K();
                        if (interfaceC75353cuA0K != null) {
                            return interfaceC75353cuA0K;
                        }
                        throw C18N.A0j();
                    }
                }
                throw AnonymousClass001.A0L("Trying to record previous render data to component that doesn't support it");
            }
        };
        C2GX c2gx = this.A0Q;
        if (c2gx == null) {
            c2gx = new C2GX();
            this.A0Q = c2gx;
        }
        c2gx.A00(null, c179588cI);
    }

    public final void A0F(AnonymousClass260 anonymousClass260) {
        C49462Fx c49462Fx;
        List list = this.A0u;
        list.add(anonymousClass260);
        if (list.size() == 1) {
            C2G2 c2g2 = this.A0R;
            boolean z = true;
            if (((c2g2 == null || (c49462Fx = c2g2.A01.A02) == null) ? null : c49462Fx.A04) != C0RG.A01 && A04().getMountType() != EnumC472725y.VIEW) {
                z = false;
            }
            this.A0s = z;
        }
    }

    public final void A0G(AbstractC51872Rq abstractC51872Rq) {
        C2GX c2gx = this.A0Q;
        if (c2gx == null) {
            c2gx = new C2GX();
            this.A0Q = c2gx;
        }
        List arrayList = c2gx.A02;
        if (arrayList == null) {
            arrayList = new ArrayList();
            c2gx.A02 = arrayList;
        }
        C2S2.A02(abstractC51872Rq, arrayList);
    }

    public final void A0H(Map map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        C2G2 c2g2 = this.A0R;
        if (c2g2 != null) {
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                c2g2.A01.A02.A0I((C49452Fw) itA0u.next());
            }
            return;
        }
        Map mapA10 = this.A0i;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            this.A0i = mapA10;
        }
        mapA10.putAll(map);
    }

    public final void A0I(Map map) {
        C2G2 c2g2;
        if (map == null || map.isEmpty()) {
            return;
        }
        this.A06 |= 17179869184L;
        if (!C29K.A02(this) && (c2g2 = this.A0R) != null) {
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                c2g2.A01.A02.A0I((C49452Fw) itA0u.next());
            }
        }
        Map mapA10 = this.A0j;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            this.A0j = mapA10;
        }
        mapA10.putAll(map);
    }

    public final boolean A0J() {
        String simpleName;
        if (this.A0l) {
            return this.A0k;
        }
        List list = this.A0u;
        if (list.isEmpty()) {
            simpleName = "<null>";
        } else {
            simpleName = ((AnonymousClass260) C18N.A0p(list)).A04.getSimpleName();
            C24750yX.A0C(simpleName);
        }
        throw C18O.A0X("LithoNode:(", simpleName, ") has not been resolved.");
    }

    @Override // p000X.InterfaceC89304El
    public /* synthetic */ InterfaceC44614KzY AD9(C49632Go c49632Go, int i, int i2) {
        throw AnonymousClass001.A0q("This API must be implemented to be invoked.");
    }
}
