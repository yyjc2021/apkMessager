package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.6Yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135816Yi extends C4Hv {
    public TimeInterpolator A00;
    public ArrayList A01;
    public ArrayList A02;
    public ArrayList A03;
    public ArrayList A04;
    public ArrayList A05;
    public ArrayList A06;
    public ArrayList A07;
    public ArrayList A08;
    public ArrayList A09;
    public ArrayList A0A;
    public ArrayList A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C134476Sv A0F;
    public final FbUserSession A0G;
    public final Map A0H;

    public C135816Yi(FbUserSession fbUserSession, C134476Sv c134476Sv) {
        this();
        this.A0G = fbUserSession;
        this.A0F = c134476Sv;
        this.A0C = C273518x.A00(65727);
        this.A0D = C273518x.A00(67624);
        this.A0E = C273318u.A00(65849);
        this.A0H = new HashMap();
        C272118f.A01(67706);
        int iAxI = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317165418983504L) ? (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36598640395489903L) : AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
        this.A00 = new LinearInterpolator();
        long j = iAxI;
        ((C4FK) this).A00 = j;
        super.A03 = j;
        super.A02 = j;
        super.A01 = j;
        ((C4Hv) this).A00 = false;
    }

    private void A00(C44C c44c, List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            C57266Sjz c57266Sjz = (C57266Sjz) list.get(size);
            if (A03(c44c, c57266Sjz) && c57266Sjz.A05 == null && c57266Sjz.A04 == null) {
                list.remove(c57266Sjz);
            }
        }
    }

    @NeverInline
    public static void A01(List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((C44C) list.get(size)).A0I.animate().cancel();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A02(C44C c44c) {
        int iA03 = c44c.A03();
        C134476Sv c134476Sv = this.A0F;
        int iA00 = C134476Sv.A00(c134476Sv);
        if (iA03 < 0 || iA03 >= iA00) {
            C273418w.A06(this.A0C).softReport("InsertFromBottomItemAnimator", AbstractC10760Rg.A0C(iA03, iA00, "Position out of boundary, position = ", " count = "), new Throwable());
        } else {
            InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c134476Sv, iA03);
            C24750yX.A0C(interfaceC22329AjqA01);
            if (interfaceC22329AjqA01 instanceof C181708gt) {
                int i = iA00 - 1;
                if (iA03 != i) {
                    Iterable c066307b = new C066307b(iA03 + 1, i);
                    if (!(c066307b instanceof Collection) || !((Collection) c066307b).isEmpty()) {
                        Iterator it = c066307b.iterator();
                        while (it.hasNext()) {
                            InterfaceC22329Ajq interfaceC22329AjqA012 = C134476Sv.A01(c134476Sv, ((AbstractC09700Me) it).A00());
                            C24750yX.A0C(interfaceC22329AjqA012);
                            if (!(interfaceC22329AjqA012 instanceof C181708gt)) {
                                if (interfaceC22329AjqA012 instanceof C181488gO) {
                                    C2A9 c2a9A00 = ((C181488gO) interfaceC22329AjqA012).A00();
                                    C24750yX.A0C(c2a9A00);
                                    if (c2a9A00 == C2A9.A0N || c2a9A00 == C2A9.A0M) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
            if (interfaceC22329AjqA01 instanceof C181488gO) {
                C2A9 c2a9A002 = ((C181488gO) interfaceC22329AjqA01).A00();
                C24750yX.A0C(c2a9A002);
                if (c2a9A002 == C2A9.A0N || c2a9A002 == C2A9.A0M) {
                }
            }
        }
        return false;
    }

    private boolean A03(C44C c44c, C57266Sjz c57266Sjz) {
        if (c57266Sjz.A04 == c44c) {
            c57266Sjz.A04 = null;
        } else {
            if (c57266Sjz.A05 != c44c) {
                return false;
            }
            c57266Sjz.A05 = null;
        }
        View view = c44c.A0I;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        A09(c44c);
        return true;
    }

    private void A0X(C44C c44c) {
        View view = c44c.A0I;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A0B.add(c44c);
        viewPropertyAnimatorAnimate.setDuration(super.A03).alpha(0.0f).setListener(new S0N(view, viewPropertyAnimatorAnimate, c44c, this, 2)).start();
    }

    private void A0Y(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        if (this.A00 == null) {
            this.A00 = new ValueAnimator().getInterpolator();
        }
        View view = c44c.A0I;
        view.animate().setInterpolator(this.A00);
        A0A(c44c);
        if (view.getTranslationY() != 0.0f) {
            view.setTranslationY(0.0f);
        }
        if (view.getTranslationX() != 0.0f) {
            view.setTranslationX(0.0f);
        }
    }

    @Override // p000X.C4FK
    public void A07() {
        ArrayList arrayList = this.A04;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C44C c44c = ((C57172Shu) arrayList.get(size)).A04;
            View view = c44c.A0I;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0P(c44c);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.A05;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            A0Q((C44C) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.A02;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            C44C c44c2 = (C44C) arrayList3.get(size3);
            c44c2.A0I.setAlpha(1.0f);
            A0O(c44c2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.A03;
        int size4 = arrayList4.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            C57266Sjz c57266Sjz = (C57266Sjz) arrayList4.get(size4);
            C44C c44c3 = c57266Sjz.A05;
            if (c44c3 != null) {
                A03(c44c3, c57266Sjz);
            }
            C44C c44c4 = c57266Sjz.A04;
            if (c44c4 != null) {
                A03(c44c4, c57266Sjz);
            }
        }
        arrayList4.clear();
        if (!A0B()) {
            return;
        }
        ArrayList arrayList5 = this.A0A;
        int size5 = arrayList5.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            AbstractList abstractList = (AbstractList) arrayList5.get(size5);
            int size6 = abstractList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    C44C c44c5 = ((C57172Shu) abstractList.get(size6)).A04;
                    View view2 = c44c5.A0I;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0P(c44c5);
                    abstractList.remove(size6);
                    if (abstractList.isEmpty()) {
                        arrayList5.remove(abstractList);
                    }
                }
            }
        }
        ArrayList arrayList6 = this.A06;
        int size7 = arrayList6.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            AbstractList abstractList2 = (AbstractList) arrayList6.get(size7);
            int size8 = abstractList2.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    C44C c44c6 = (C44C) abstractList2.get(size8);
                    c44c6.A0I.setAlpha(1.0f);
                    A0O(c44c6);
                    abstractList2.remove(size8);
                    if (abstractList2.isEmpty()) {
                        arrayList6.remove(abstractList2);
                    }
                }
            }
        }
        ArrayList arrayList7 = this.A08;
        int size9 = arrayList7.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                A01(this.A0B);
                A01(this.A09);
                A01(this.A01);
                A01(this.A07);
                A06();
                return;
            }
            AbstractList abstractList3 = (AbstractList) arrayList7.get(size9);
            int size10 = abstractList3.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    C57266Sjz c57266Sjz2 = (C57266Sjz) abstractList3.get(size10);
                    C44C c44c7 = c57266Sjz2.A05;
                    if (c44c7 != null) {
                        A03(c44c7, c57266Sjz2);
                    }
                    C44C c44c8 = c57266Sjz2.A04;
                    if (c44c8 != null) {
                        A03(c44c8, c57266Sjz2);
                    }
                    if (abstractList3.isEmpty()) {
                        arrayList7.remove(abstractList3);
                    }
                }
            }
        }
    }

    @Override // p000X.C4FK
    public void A08() {
        ArrayList arrayList = this.A02;
        C24750yX.A0B(arrayList);
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C44C c44c = (C44C) it.next();
                C24750yX.A0F(c44c);
                if (!A02(c44c)) {
                    ArrayList arrayList2 = this.A05;
                    boolean zIsEmpty = arrayList2.isEmpty();
                    ArrayList arrayList3 = this.A04;
                    boolean zIsEmpty2 = arrayList3.isEmpty();
                    ArrayList arrayList4 = this.A03;
                    boolean zIsEmpty3 = arrayList4.isEmpty();
                    boolean zIsEmpty4 = arrayList.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        return;
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        A0X((C44C) it2.next());
                    }
                    arrayList2.clear();
                    if (!zIsEmpty2) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        arrayListA0t.addAll(arrayList3);
                        this.A0A.add(arrayListA0t);
                        arrayList3.clear();
                        TvE tvE = new TvE(this, arrayListA0t);
                        if (zIsEmpty) {
                            tvE.run();
                        } else {
                            ((C57172Shu) arrayListA0t.get(0)).A04.A0I.postOnAnimationDelayed(tvE, super.A03);
                        }
                    }
                    if (!zIsEmpty3) {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        arrayListA0t2.addAll(arrayList4);
                        this.A08.add(arrayListA0t2);
                        arrayList4.clear();
                        TvF tvF = new TvF(this, arrayListA0t2);
                        if (zIsEmpty) {
                            tvF.run();
                        } else {
                            ((C57266Sjz) arrayListA0t2.get(0)).A05.A0I.postOnAnimationDelayed(tvF, super.A03);
                        }
                    }
                    if (zIsEmpty4) {
                        return;
                    }
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    arrayListA0t3.addAll(arrayList);
                    this.A06.add(arrayListA0t3);
                    arrayList.clear();
                    TvG tvG = new TvG(this, arrayListA0t3);
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
                        tvG.run();
                        return;
                    } else {
                        ((C44C) arrayListA0t3.get(0)).A0I.postOnAnimationDelayed(tvG, (!zIsEmpty ? super.A03 : 0L) + Math.max(!zIsEmpty2 ? super.A02 : 0L, zIsEmpty3 ? 0L : super.A01));
                        return;
                    }
                }
            }
        }
        ArrayList arrayList5 = this.A05;
        Iterator itA0z = C18N.A0z(arrayList5);
        while (itA0z.hasNext()) {
            A0X((C44C) itA0z.next());
        }
        arrayList5.clear();
        ArrayList arrayList6 = this.A04;
        Iterator itA0z2 = C18N.A0z(arrayList6);
        while (itA0z2.hasNext()) {
            C57172Shu c57172Shu = (C57172Shu) itA0z2.next();
            A0Z(c57172Shu.A04, c57172Shu.A00, c57172Shu.A01, c57172Shu.A02, c57172Shu.A03);
        }
        arrayList6.clear();
        ArrayList arrayList7 = this.A03;
        Iterator itA0z3 = C18N.A0z(arrayList7);
        while (itA0z3.hasNext()) {
            A0a((C57266Sjz) itA0z3.next());
        }
        arrayList7.clear();
        Iterator itA0z4 = C18N.A0z(arrayList);
        while (itA0z4.hasNext()) {
            C44C c44c2 = (C44C) itA0z4.next();
            C24750yX.A0F(c44c2);
            A0W(c44c2);
        }
        arrayList.clear();
    }

    @Override // p000X.C4FK
    public void A0A(C44C c44c) {
        View view = c44c.A0I;
        view.animate().cancel();
        ArrayList arrayList = this.A04;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C57172Shu) arrayList.get(size)).A04 == c44c) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0P(c44c);
                arrayList.remove(size);
            }
        }
        A00(c44c, this.A03);
        if (this.A05.remove(c44c)) {
            view.setAlpha(1.0f);
            A0Q(c44c);
        }
        if (this.A02.remove(c44c)) {
            view.setAlpha(1.0f);
            A0O(c44c);
        }
        ArrayList arrayList2 = this.A08;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            A00(c44c, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.A0A;
        int size3 = arrayList4.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            AbstractList abstractList = (AbstractList) arrayList4.get(size3);
            int size4 = abstractList.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (((C57172Shu) abstractList.get(size4)).A04 == c44c) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    A0P(c44c);
                    abstractList.remove(size4);
                    if (abstractList.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                }
            }
        }
        ArrayList arrayList5 = this.A06;
        int size5 = arrayList5.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                this.A0B.remove(c44c);
                this.A01.remove(c44c);
                this.A07.remove(c44c);
                this.A09.remove(c44c);
                A0V();
                return;
            }
            AbstractCollection abstractCollection = (AbstractCollection) arrayList5.get(size5);
            if (abstractCollection.remove(c44c)) {
                view.setAlpha(1.0f);
                A0O(c44c);
                if (abstractCollection.isEmpty()) {
                    arrayList5.remove(size5);
                }
            }
        }
    }

    @Override // p000X.C4FK
    public boolean A0B() {
        return (this.A02.isEmpty() && this.A03.isEmpty() && this.A04.isEmpty() && this.A05.isEmpty() && this.A09.isEmpty() && this.A0B.isEmpty() && this.A01.isEmpty() && this.A07.isEmpty() && this.A0A.isEmpty() && this.A06.isEmpty() && this.A08.isEmpty()) ? false : true;
    }

    @Override // p000X.C4FK
    public boolean A0H(C44C c44c, List list) {
        return !list.isEmpty() || A0G(c44c);
    }

    @Override // p000X.C4Hv
    public void A0I(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        if (this.A0H.remove(c44c) != null) {
            View view = c44c.A0I;
            C24750yX.A0B(view);
            view.setTranslationY(0.0f);
        }
        C273418w.A0G(this.A0E);
        if (C18N.A1X(C1CO.A0B(this.A0G, 0), 36315129603761637L)) {
            return;
        }
        this.A0F.A0N.A1T();
    }

    @Override // p000X.C4Hv
    public void A0K(C44C c44c) {
        C273418w.A0G(this.A0E);
        if (C18N.A1X(C1CO.A0B(this.A0G, 0), 36315129603761637L)) {
            return;
        }
        this.A0F.A0N.A1T();
    }

    @Override // p000X.C4Hv
    public void A0M(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        C273418w.A0G(this.A0E);
        if (C18N.A1X(C1CO.A0B(this.A0G, 0), 36315129603761637L)) {
            return;
        }
        this.A0F.A0N.A1T();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r3.A0l.A09.containsKey(r1.A1q) != false) goto L17;
     */
    @Override // p000X.C4Hv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0R(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        int iA03 = c44c.A03();
        C134476Sv c134476Sv = this.A0F;
        int iA00 = C134476Sv.A00(c134476Sv);
        if (iA03 >= 0 && iA03 < iA00) {
            if (A02(c44c)) {
                InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c134476Sv, iA03);
                C24750yX.A0C(interfaceC22329AjqA01);
                if (!(interfaceC22329AjqA01 instanceof C8ZL)) {
                    if (interfaceC22329AjqA01 instanceof C181488gO) {
                        C181488gO c181488gO = (C181488gO) interfaceC22329AjqA01;
                        Message message = c181488gO.A03;
                        if (message.A1w != null || ((C8ZM) C273418w.A0D(this.A0D)).A01(c181488gO)) {
                        }
                    }
                    A0Y(c44c);
                    View view = c44c.A0I;
                    Object parent = view.getParent();
                    if (parent == null) {
                        throw AnonymousClass001.A0O();
                    }
                    int height = ((View) parent).getHeight();
                    int top = view.getTop();
                    C57172Shu c57172Shu = new C57172Shu();
                    c57172Shu.A04 = c44c;
                    c57172Shu.A00 = 0;
                    c57172Shu.A01 = height;
                    c57172Shu.A02 = 0;
                    c57172Shu.A03 = top;
                    view.setTranslationY(height - top);
                    this.A0H.put(c44c, c57172Shu);
                }
                A09(c44c);
                A0V();
                return false;
            }
            this.A02.add(c44c);
            return true;
        }
        C273418w.A06(this.A0C).softReport("InsertFromBottomItemAnimator", AbstractC10760Rg.A0C(iA03, iA00, "Position out of boundary, position = ", " count = "), new Throwable());
        A0Y(c44c);
        c44c.A0I.setAlpha(0.0f);
        this.A02.add(c44c);
        return true;
    }

    @Override // p000X.C4Hv
    public boolean A0S(C44C c44c) {
        A0Y(c44c);
        this.A05.add(c44c);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r1 == 0) goto L8;
     */
    @Override // p000X.C4Hv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0T(C44C c44c, int i, int i2, int i3, int i4) {
        C57172Shu c57172Shu = (C57172Shu) this.A0H.get(c44c);
        if (c57172Shu == null || c57172Shu.A02 != i3 || c57172Shu.A03 != i4) {
            View view = c44c.A0I;
            int translationX = i + ((int) view.getTranslationX());
            int translationY = i2 + ((int) view.getTranslationY());
            A0Y(c44c);
            int i5 = i4 - translationY;
            if (i3 - translationX != 0) {
                view.setTranslationX(-r0);
                if (i5 != 0) {
                }
                ArrayList arrayList = this.A04;
                C57172Shu c57172Shu2 = new C57172Shu();
                c57172Shu2.A04 = c44c;
                c57172Shu2.A00 = translationX;
                c57172Shu2.A01 = translationY;
                c57172Shu2.A02 = i3;
                c57172Shu2.A03 = i4;
                arrayList.add(c57172Shu2);
                return true;
            }
            view.setTranslationY(-i5);
            ArrayList arrayList2 = this.A04;
            C57172Shu c57172Shu22 = new C57172Shu();
            c57172Shu22.A04 = c44c;
            c57172Shu22.A00 = translationX;
            c57172Shu22.A01 = translationY;
            c57172Shu22.A02 = i3;
            c57172Shu22.A03 = i4;
            arrayList2.add(c57172Shu22);
            return true;
        }
        A0P(c44c);
        return false;
    }

    @Override // p000X.C4Hv
    public boolean A0U(C44C c44c, C44C c44c2, int i, int i2, int i3, int i4) {
        if (c44c == c44c2) {
            return A0T(c44c, i, i2, i3, i4);
        }
        View view = c44c.A0I;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        A0Y(c44c);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        A0Y(c44c2);
        View view2 = c44c2.A0I;
        view2.setTranslationX(-((int) ((i3 - i) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i2) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.A03;
        C57266Sjz c57266Sjz = new C57266Sjz();
        c57266Sjz.A05 = c44c;
        c57266Sjz.A04 = c44c2;
        c57266Sjz.A00 = i;
        c57266Sjz.A01 = i2;
        c57266Sjz.A02 = i3;
        c57266Sjz.A03 = i4;
        arrayList.add(c57266Sjz);
        return true;
    }

    public void A0V() {
        if (A0B()) {
            return;
        }
        A06();
        this.A0E.A00.get();
        C24750yX.A0G(this.A0G, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315129603761637L)) {
            this.A0F.A0N.A1T();
        }
    }

    public void A0W(C44C c44c) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        int i;
        C24750yX.A0G(c44c, 0);
        boolean zA02 = A02(c44c);
        View view = c44c.A0I;
        if (zA02) {
            C24750yX.A0B(view);
            viewPropertyAnimatorAnimate = view.animate();
            this.A01.add(c44c);
            duration = viewPropertyAnimatorAnimate.translationY(0.0f).setDuration(A05());
            i = 1;
        } else {
            viewPropertyAnimatorAnimate = view.animate();
            this.A01.add(c44c);
            duration = viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(A05());
            i = 3;
        }
        duration.setListener(new S0N(view, viewPropertyAnimatorAnimate, c44c, this, i)).start();
    }

    public void A0Z(C44C c44c, int i, int i2, int i3, int i4) {
        View view = c44c.A0I;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A09.add(c44c);
        viewPropertyAnimatorAnimate.setDuration(super.A02).setListener(new S2L(view, viewPropertyAnimatorAnimate, c44c, this, i5, i6)).start();
    }

    public void A0a(C57266Sjz c57266Sjz) {
        C44C c44c = c57266Sjz.A05;
        View view = c44c == null ? null : c44c.A0I;
        C44C c44c2 = c57266Sjz.A04;
        View view2 = c44c2 != null ? c44c2.A0I : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(super.A01);
            this.A07.add(c57266Sjz.A05);
            duration.translationX(c57266Sjz.A02 - c57266Sjz.A00);
            duration.translationY(c57266Sjz.A03 - c57266Sjz.A01);
            duration.alpha(0.0f).setListener(new S0N(view, duration, this, c57266Sjz, 4)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.A07.add(c57266Sjz.A04);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(super.A01).alpha(1.0f).setListener(new S0N(view2, viewPropertyAnimatorAnimate, this, c57266Sjz, 5)).start();
        }
    }

    public C135816Yi() {
        this.A05 = new ArrayList();
        this.A02 = new ArrayList();
        this.A04 = new ArrayList();
        this.A03 = new ArrayList();
        this.A06 = new ArrayList();
        this.A0A = new ArrayList();
        this.A08 = new ArrayList();
        this.A01 = new ArrayList();
        this.A09 = new ArrayList();
        this.A0B = new ArrayList();
        this.A07 = new ArrayList();
    }
}
