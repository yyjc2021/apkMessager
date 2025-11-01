package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.widget.CustomViewPager;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hty, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37625Hty extends C0X5 {
    public C1Ae A00;
    public C273418w A01;
    public InterfaceC187048r6 A02;
    public C181488gO A03;
    public InterfaceC163777l0 A04;
    public InterfaceC187018r0 A05;
    public J8R A06;
    public C39203Ij9 A07;
    public C40736JQf A08;
    public J65 A09;
    public ImmutableList A0A;
    public Map A0B;
    public Map A0C;
    public int[] A0D;
    public boolean A0E;

    public static void A00(J65 j65, Iterator it) {
        it.next();
        C40166J3f c40166J3f = C41179JdT.A00;
        C24750yX.A0G(c40166J3f, 1);
        j65.A01.put(C39203Ij9.class, new C40737JQg(c40166J3f, j65));
    }

    @Override // p000X.C0X5
    public void A06() {
        this.A0E = true;
        super.A06();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0154 A[Catch: all -> 0x02c0, TryCatch #0 {all -> 0x02c0, blocks: (B:56:0x0108, B:58:0x0114, B:60:0x011e, B:61:0x012f, B:63:0x014d, B:133:0x02b1, B:134:0x02bf, B:69:0x0166, B:71:0x016d, B:73:0x0190, B:75:0x01a6, B:76:0x01ac, B:78:0x01b4, B:79:0x01ba, B:80:0x01bf, B:82:0x01cc, B:83:0x01d2, B:87:0x01da, B:91:0x01ec, B:93:0x01f0, B:95:0x01f9, B:97:0x0217, B:98:0x021b, B:100:0x021f, B:102:0x0223, B:105:0x0232, B:107:0x023a, B:109:0x023e, B:110:0x0244, B:111:0x0247, B:113:0x024d, B:114:0x0254, B:116:0x0258, B:130:0x02a2, B:126:0x0295, B:117:0x026d, B:119:0x027b, B:129:0x029e, B:88:0x01e2, B:90:0x01e7, B:131:0x02a7, B:132:0x02ac, B:66:0x0154, B:118:0x0275), top: B:140:0x0108, inners: #1 }] */
    @Override // p000X.C0X5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(ViewGroup viewGroup) {
        View childAt;
        ArrayListMultimap arrayListMultimap;
        View c39203Ij9;
        int i;
        int i2;
        int i3;
        int i4;
        CustomViewPager customViewPager = (CustomViewPager) viewGroup;
        C40736JQf c40736JQf = this.A08;
        List<C40797JSw> list = c40736JQf.A00;
        Preconditions.checkNotNull(list);
        if (!(list instanceof C37Z) && !(list instanceof ImmutableCollection)) {
            C37Z c37z = new C37Z();
            c37z.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list = c37z;
        }
        for (C40797JSw c40797JSw : list) {
            if (c40797JSw.A01.intValue() != 0) {
                Object obj = c40797JSw.A02;
                int childCount = customViewPager.getChildCount();
                int i5 = 0;
                while (true) {
                    if (i5 >= childCount) {
                        break;
                    }
                    View childAt2 = customViewPager.getChildAt(i5);
                    if (!A0I(childAt2, obj)) {
                        i5++;
                    } else if (childAt2 != null) {
                        if (!(childAt2 instanceof C39203Ij9)) {
                            throw C18N.A0k();
                        }
                        ViewGroup viewGroup2 = (ViewGroup) childAt2;
                        if (this.A04 != null && viewGroup2.getChildCount() > 0 && (childAt = viewGroup2.getChildAt(0)) != null) {
                            viewGroup2.removeView(childAt);
                            InterfaceC163777l0 interfaceC163777l0 = this.A04;
                            if (interfaceC163777l0 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            interfaceC163777l0.Csm(childAt);
                        }
                        Class cls = (Class) this.A0C.get(obj);
                        if (cls != null) {
                            J65 j65 = this.A09;
                            customViewPager.A0Z(childAt2);
                            if (!j65.A05) {
                                Iterator it = j65.A04.iterator();
                                while (it.hasNext()) {
                                    A00(j65, it);
                                }
                                Iterator it2 = j65.A02.iterator();
                                while (it2.hasNext()) {
                                    A00(j65, it2);
                                }
                                Iterator it3 = j65.A03.iterator();
                                while (it3.hasNext()) {
                                    A00(j65, it3);
                                }
                                j65.A05 = true;
                            }
                            Map map = j65.A01;
                            if (!map.containsKey(cls)) {
                                throw C18O.A0W(cls.getSimpleName(), " isn't configured for recycling");
                            }
                            int size = j65.A00.AWR(cls).size();
                            Object obj2 = map.get(cls);
                            C24750yX.A0F(obj2);
                            if (size < ((C40737JQg) obj2).A00) {
                                j65.A00.AWR(cls).add(childAt2);
                            } else {
                                customViewPager.A0a(childAt2);
                            }
                        }
                    }
                }
                this.A0B.remove(obj);
                this.A0C.remove(obj);
            } else {
                int i6 = c40797JSw.A00;
                C02M.A07("RecyclablePagerAdapter.add %s", C39203Ij9.class, 1719643368);
                try {
                    arrayListMultimap = this.A09.A00;
                } catch (Throwable th) {
                    C02M.A00(122881896);
                    throw th;
                }
                if (((AbstractMapBasedMultimap) arrayListMultimap).A01.containsKey(C39203Ij9.class)) {
                    List listAWR = arrayListMultimap.AWR(C39203Ij9.class);
                    if (listAWR.isEmpty()) {
                        Context context = viewGroup.getContext();
                        C24750yX.A0G(context, 0);
                        c39203Ij9 = new C39203Ij9(context);
                    } else {
                        c39203Ij9 = (View) listAWR.remove(AnonymousClass001.A05(listAWR));
                        C24750yX.A0F(c39203Ij9);
                        c39203Ij9.setVisibility(0);
                    }
                    Object obj3 = c40797JSw.A02;
                    c39203Ij9.setTag(R.id._name_removed__res_0x7f0b0851, obj3);
                    Integer num = (Integer) this.A0B.put(obj3, Integer.valueOf(i6));
                    Class cls2 = (Class) this.A0C.put(obj3, C39203Ij9.class);
                    if (num != null && num.intValue() != i6 && cls2 != null) {
                        throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("Object is being added to pager twice: %s", obj3));
                    }
                    if (!(c39203Ij9 instanceof C39203Ij9)) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    InterfaceC22305AjS interfaceC22305AjS = (InterfaceC22305AjS) AbstractC93744aC.A0g(this.A0A, i6);
                    C39203Ij9 c39203Ij92 = (C39203Ij9) c39203Ij9;
                    c39203Ij92.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                    int iA0D = A0D();
                    int[] iArr = this.A0D;
                    C24750yX.A0G(iArr, 2);
                    C37113Hik c37113Hik = c39203Ij92.A00;
                    if (c37113Hik == null) {
                        c37113Hik = new C37113Hik();
                        c39203Ij92.getContext().getResources();
                        Paint paint = c37113Hik.A00;
                        if (335544320 != paint.getColor()) {
                            paint.setColor(335544320);
                            c37113Hik.invalidateSelf();
                        }
                        Paint paint2 = c37113Hik.A02;
                        if (0 != paint2.getColor()) {
                            paint2.setColor(0);
                            c37113Hik.invalidateSelf();
                        }
                        c39203Ij92.setForeground(c37113Hik);
                        c39203Ij92.A00 = c37113Hik;
                    }
                    Paint paint3 = c37113Hik.A00;
                    if (0.0f != paint3.getStrokeWidth()) {
                        paint3.setStrokeWidth(0.0f);
                        c37113Hik.invalidateSelf();
                    }
                    if (iArr.length != 4) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    if (i6 == 0) {
                        i = iArr[0];
                        i2 = c39203Ij92.A03;
                        i4 = iArr[3];
                        i3 = i2;
                    } else {
                        int i7 = iA0D - 1;
                        i = c39203Ij92.A03;
                        if (i6 == i7) {
                            i2 = iArr[1];
                            i3 = iArr[2];
                            i4 = i;
                        } else {
                            i2 = i;
                            i3 = i;
                            i4 = i;
                        }
                    }
                    C37113Hik c37113Hik2 = c39203Ij92.A00;
                    if (c37113Hik2 == null) {
                        C24750yX.A0O("bubbleOverlay");
                        throw C0RU.createAndThrow();
                    }
                    float f = i;
                    float f2 = i2;
                    float f3 = i3;
                    float f4 = i4;
                    c37113Hik2.A02(f, f2, f3, f4);
                    float[] fArr = {f, f, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f};
                    AbstractC36439HSu.A1Y(fArr, f3, f4);
                    c39203Ij92.A02 = fArr;
                    View childAt3 = c39203Ij92.getChildCount() > 0 ? c39203Ij92.getChildAt(0) : null;
                    InterfaceC163777l0 interfaceC163777l02 = this.A04;
                    if (interfaceC163777l02 != null) {
                        if (!(interfaceC163777l02 instanceof InterfaceC163787l1)) {
                            throw AnonymousClass001.A0P("Check failed.");
                        }
                        InterfaceC163787l1 interfaceC163787l1 = (InterfaceC163787l1) interfaceC163777l02;
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA04 = C273418w.A04(this.A01);
                        View view = childAt3;
                        if (childAt3 == null) {
                            View viewBGc = interfaceC163787l1.BGc(c39203Ij92);
                            InterfaceC187018r0 interfaceC187018r0 = this.A05;
                            if (interfaceC187018r0 != null && (viewBGc instanceof InterfaceC22007Ae4)) {
                                ((InterfaceC22007Ae4) viewBGc).D6v(fbUserSessionA04, interfaceC187018r0);
                            }
                            c39203Ij92.addView(viewBGc);
                            view = viewBGc;
                        }
                        InterfaceC187048r6 interfaceC187048r6 = this.A02;
                        if (interfaceC187048r6 != null) {
                            AbstractC165617oR.A11(view, interfaceC187048r6.BPT());
                        }
                        C181488gO c181488gO = this.A03;
                        if (c181488gO == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        interfaceC163787l1.ABx(view, fbUserSessionA04, this.A02, interfaceC22305AjS, c181488gO, this.A05);
                    }
                    C02M.A05("RecyclablePagerAdapter.ViewPager.addView", -231118691);
                    try {
                        customViewPager.addView(c39203Ij9);
                        C02M.A00(-1260367404);
                        C02M.A00(-817972654);
                    } catch (Throwable th2) {
                        C02M.A00(1780650563);
                        throw th2;
                    }
                    C02M.A00(122881896);
                    throw th;
                }
            }
        }
        c40736JQf.A00.clear();
        this.A0E = false;
    }

    @Override // p000X.C0X5
    public int A0D() {
        if (this.A04 != null) {
            return this.A0A.size();
        }
        return 0;
    }

    @Override // p000X.C0X5
    public int A0E(Object obj) {
        return (this.A0E || !this.A0C.containsKey(obj)) ? -2 : -1;
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        Object objA0g = AbstractC93744aC.A0g(this.A0A, i);
        C40736JQf c40736JQf = this.A08;
        c40736JQf.A00.add(new C40797JSw(c40736JQf.A01, C0RG.A00, objA0g, i));
        return objA0g;
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        C40736JQf c40736JQf = this.A08;
        c40736JQf.A00.add(new C40797JSw(c40736JQf.A01, C0RG.A01, obj, i));
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        return view.getTag(R.id._name_removed__res_0x7f0b0851) == obj;
    }
}
