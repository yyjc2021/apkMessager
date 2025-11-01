package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.BitSet;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q7 extends AbstractC63432tz {
    public static final InterfaceC84623wX A0H = InterfaceC84623wX.A05;
    public static final C6BA A0I = C6BA.A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C127185yz A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Photo A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22151Agb A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JX1 A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    public C9Q7() {
        super("PhotoMessageComponent");
        this.A0E = true;
        this.A01 = -1;
        this.A02 = -1;
        this.A05 = A0H;
        this.A07 = A0I;
    }

    public static C9JQ A05(C41681s6 c41681s6) {
        C9Q7 c9q7 = new C9Q7();
        C9JQ c9jq = new C9JQ(c9q7, c41681s6, 0, 0);
        c9jq.A03 = new String[]{"fbUserSession", "photo"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9jq.A02 = bitSetA1D;
        c9jq.A01 = c9q7;
        c9jq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jq;
    }

    private C196579Oa A06(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        FbUserSession fbUserSession = this.A04;
        Photo photo = this.A09;
        InterfaceC164647mX interfaceC164647mX = this.A08;
        JX1 jx1 = this.A0C;
        InterfaceC21908AcS interfaceC21908AcS = this.A0A;
        C201589hR c201589hR = new C201589hR();
        c201589hR.A05 = strA0O;
        c201589hR.A00 = fbUserSession;
        c201589hR.A02 = photo;
        c201589hR.A01 = interfaceC164647mX;
        c201589hR.A04 = jx1;
        c201589hR.A03 = interfaceC21908AcS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C196579Oa c196579Oa = (C196579Oa) c41681s6.A0N(c201589hR, strA0O, 2);
        if (c196579Oa != null) {
            return c196579Oa;
        }
        FbUserSession fbUserSession2 = this.A04;
        Photo photo2 = this.A09;
        InterfaceC164647mX interfaceC164647mX2 = this.A08;
        JX1 jx12 = this.A0C;
        InterfaceC21908AcS interfaceC21908AcS2 = this.A0A;
        C24750yX.A0G(fbUserSession2, 1);
        C24750yX.A0G(photo2, 2);
        Context contextA00 = C41681s6.A00(c41681s6);
        C1932599u c1932599u = new C1932599u(fbUserSession2, c41681s6, interfaceC164647mX2, photo2, interfaceC21908AcS2, jx12);
        C196579Oa c196579Oa2 = new C196579Oa(contextA00, c1932599u);
        c196579Oa2.A00 = c1932599u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c41681s6.A0U(c201589hR, c196579Oa2, strA0O, 2);
        return c196579Oa2;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1755229903:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                View view = ((C4b5) obj).A00;
                C9Q7 c9q7 = (C9Q7) c4aq;
                FbUserSession fbUserSession = c9q7.A04;
                Photo photo = c9q7.A09;
                InterfaceC164647mX interfaceC164647mX = c9q7.A08;
                JX1 jx1 = c9q7.A0C;
                AbstractC93764aE.A13(c41681s6, fbUserSession, photo);
                C24750yX.A0G(view, 7);
                if (jx1 != null) {
                    AbstractC165607oQ.A1O(c41681s6);
                    jx1.A00(interfaceC164647mX, photo);
                    return null;
                }
                return null;
            case -1336101728:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                MotionEvent motionEvent = c112665Pu.A00;
                View view2 = c112665Pu.A01;
                C196579Oa c196579OaA06 = ((C9Q7) c4aq2).A06(c41681s62);
                C18P.A1I(motionEvent, view2);
                c196579OaA06.A00.A00 = view2;
                return Boolean.valueOf(c196579OaA06.onTouchEvent(motionEvent));
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                String str = (String) c89744Gn.A03[0];
                View view3 = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                AbstractC93764aE.A0k(2, view3, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view3, accessibilityNodeInfoCompat);
                AbstractC165627oS.A1D(accessibilityNodeInfoCompat, str);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C64X c64x;
        C9QY c9qy = (C9QY) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A04;
        Photo photo = this.A09;
        InterfaceC164647mX interfaceC164647mX = this.A08;
        C127185yz c127185yz = this.A06;
        JX1 jx1 = this.A0C;
        InterfaceC84623wX interfaceC84623wX = this.A05;
        InterfaceC22151Agb interfaceC22151Agb = this.A0B;
        C6BA c6ba = this.A07;
        boolean z = this.A0G;
        Map map = this.A0D;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        int i = c9qy.A00;
        Map map2 = c9qy.A02;
        String strA0O = c41681s6.A0O();
        Photo photo2 = this.A09;
        boolean z2 = this.A0F;
        C201439hC c201439hC = new C201439hC();
        c201439hC.A01 = strA0O;
        c201439hC.A00 = photo2;
        c201439hC.A02 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Number numberValueOf = (Number) c41681s6.A0N(c201439hC, strA0O, 3);
        if (numberValueOf == null) {
            Photo photo3 = this.A09;
            boolean z3 = this.A0F;
            C24750yX.A0G(photo3, 0);
            int i2 = photo3.A01;
            float fMax = i2 == 0 ? 1.0f : photo3.A02 / i2;
            if (z3) {
                fMax = Math.max(fMax, 1.0f);
            }
            numberValueOf = Float.valueOf(fMax);
            c41681s6.A0U(c201439hC, numberValueOf, strA0O, 3);
        }
        float fFloatValue = numberValueOf.floatValue();
        String strA0O2 = c41681s6.A0O();
        boolean z4 = this.A0E;
        C127185yz c127185yz2 = this.A06;
        int i3 = this.A00;
        int i4 = this.A02;
        C201559hO c201559hO = new C201559hO();
        c201559hO.A03 = strA0O2;
        c201559hO.A04 = z4;
        c201559hO.A02 = c127185yz2;
        c201559hO.A00 = i3;
        c201559hO.A01 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawable = (Drawable) c41681s6.A0N(c201559hO, strA0O2, 0);
        Drawable drawable2 = drawable;
        if (drawable == null) {
            boolean z5 = this.A0E;
            C127185yz c127185yz3 = this.A06;
            int i5 = this.A00;
            int color = this.A02;
            float[] fArr = c127185yz3 != null ? c127185yz3.A07 : null;
            if (fArr != null) {
                if (color == -1) {
                    color = c41681s6.A0C.getColor(C01872._name_removed__res_0x7f1800de);
                }
                c64x = new C64X(fArr, color);
            } else {
                if (color == -1) {
                    color = c41681s6.A0C.getColor(C01872._name_removed__res_0x7f1800de);
                }
                c64x = new C64X(0.0f, color);
            }
            if (z5) {
                c64x.Cwh(i5, AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19002f));
            }
            c41681s6.A0U(c201559hO, c64x, strA0O2, 0);
            drawable2 = c64x;
        }
        String strA0O3 = c41681s6.A0O();
        int i6 = this.A03;
        C113465Tw c113465Tw = ((C9QY) AbstractC165617oR.A0K(c41681s6)).A01;
        C201449hD c201449hD = new C201449hD();
        c201449hD.A02 = strA0O3;
        c201449hD.A00 = i6;
        c201449hD.A01 = c113465Tw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawable3 = (Drawable) c41681s6.A0N(c201449hD, strA0O3, 1);
        Drawable drawable4 = drawable3;
        if (drawable3 == null) {
            int i7 = this.A03;
            C113465Tw c113465Tw2 = ((C9QY) AbstractC165617oR.A0K(c41681s6)).A01;
            C24750yX.A0G(c113465Tw2, 2);
            C1729785w c1729785w = new C1729785w(C41681s6.A00(c41681s6), c113465Tw2);
            ((C8t5) c1729785w).A01 = false;
            if (i7 == 0) {
                i7 = -1;
            }
            ((C8t5) c1729785w).A00 = i7;
            c1729785w.invalidateSelf();
            c41681s6.A0U(c201449hD, c1729785w, strA0O3, 1);
            drawable4 = c1729785w;
        }
        C196579Oa c196579OaA06 = A06(c41681s6);
        boolean z6 = c9qy.A03;
        C24750yX.A0H(fbUserSession, 1, photo);
        AbstractC93744aC.A1L(interfaceC84623wX, 7, c6ba);
        C24750yX.A0G(map2, 16);
        return (C1GB) AbstractC165627oS.A13(new C21284AFn(drawable2, drawable4, fbUserSession, CallerContext.A05(contextChain, "PhotoMessageComponentSpec"), interfaceC84623wX, c127185yz, c41681s6, c6ba, interfaceC164647mX, photo, interfaceC22151Agb, c196579OaA06, jx1, map2, map, fFloatValue, i, z6, z), ZonePolicy.A0F);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QY();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QY c9qy = (C9QY) abstractC64162vT;
        Photo photo = this.A09;
        FbUserSession fbUserSession = this.A04;
        int i = this.A00;
        boolean z = this.A0E;
        C127185yz c127185yz = this.A06;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93754aD.A1M(photo, fbUserSession);
        if (c127185yz != null) {
            if (z) {
                c127185yz.A02(AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), i);
            }
            if (photo.A0K) {
                c127185yz.A03 = i2;
                c127185yz.A04 = C0RG.A00;
            }
        }
        Object objA05 = AbstractC272018e.A05(49282);
        Integer numValueOf = Integer.valueOf(photo.A0K ? C18N.A08(C1CO.A08(), 36597308955037473L) : Integer.MAX_VALUE);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        c9qy.A03 = false;
        c9qy.A01 = (C113465Tw) objA05;
        c9qy.A00 = numValueOf.intValue();
        c9qy.A02 = linkedHashMapA10;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A04, Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), this.A0D, null, this.A08, null, Integer.valueOf(this.A01), null, this.A09, null, this.A0C, Integer.valueOf(this.A02), this.A0B, Integer.valueOf(this.A03), this.A0A, this.A06, this.A05, Boolean.valueOf(this.A0G), this.A07};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
