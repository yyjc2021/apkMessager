package com.facebook.messaging.rtc.incall.impl.expression;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionList;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.A8F;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC1919993c;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass932;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0SN;
import p000X.C175488Hc;
import p000X.C177198Rk;
import p000X.C18N;
import p000X.C193749Cl;
import p000X.C193759Cm;
import p000X.C205419op;
import p000X.C21226ADh;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4CK;
import p000X.C8HU;
import p000X.C8I3;
import p000X.C8I5;
import p000X.C8I7;
import p000X.C8JB;
import p000X.C8JC;
import p000X.C8r3;
import p000X.C90W;
import p000X.C9AM;
import p000X.C9RG;
import p000X.C9RJ;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ExpressionList extends RecyclerView implements InterfaceC21975AdY {
    public int A00;
    public C9AM A01;
    public int A02;
    public final ViewTreeObserver.OnGlobalLayoutListener A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C0K4 A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionList(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(ExpressionList expressionList) {
        int i;
        C8JB c8jbA0h = AbstractC165627oS.A0h(expressionList.A05);
        if (c8jbA0h.A02 == C8JC.A04) {
            i = c8jbA0h.A0E() != C8I3.AVATAR_SDK_PRESETS ? 1 : 0;
        }
        if (c8jbA0h.A02 == C8JC.A02 && c8jbA0h.A0E() == C8I3.AVATAR_BACKGROUND) {
            i = 0;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) expressionList.A0K;
        if (linearLayoutManager != null) {
            linearLayoutManager.CuE(i, 0);
        }
        expressionList.getViewTreeObserver().removeOnGlobalLayoutListener(expressionList.A03);
    }

    public static final void A01(ExpressionList expressionList, int i) {
        View childAt = expressionList.getChildAt(0);
        if (childAt != null) {
            expressionList.A02 = ((expressionList.getWidth() / 2) - expressionList.getPaddingLeft()) - (childAt.getWidth() / 2);
        }
        C8JB c8jbA0h = AbstractC165627oS.A0h(expressionList.A05);
        if (c8jbA0h.A02 == C8JC.A07) {
            C273418w.A0G(c8jbA0h.A0S);
        }
        if (c8jbA0h.A0A(c8jbA0h.A0C()) == 0) {
            A00(expressionList);
        } else {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) expressionList.A0K;
            if (linearLayoutManager != null) {
                linearLayoutManager.CuE(i, expressionList.A02);
            }
        }
        expressionList.getViewTreeObserver().removeOnGlobalLayoutListener(expressionList.A03);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A0r() {
        LinearLayoutManager linearLayoutManager;
        if (this.A01 != null) {
            C0M4 c0m4 = this.A05.A00;
            C8I3 c8i3A0E = AbstractC165607oQ.A0l(c0m4).A0E();
            C8I3 c8i3 = C8I3.THIRD_PARTY;
            if ((c8i3A0E == c8i3 || AbstractC165607oQ.A0l(c0m4).A0E() == C8I3.MULTIPEER) && (linearLayoutManager = (LinearLayoutManager) this.A0K) != null) {
                int iA1t = linearLayoutManager.A1t();
                C8JB c8jbA0l = AbstractC165607oQ.A0l(c0m4);
                C9AM c9am = this.A01;
                C24750yX.A0K(c9am, "null cannot be cast to non-null type com.facebook.rtc.expression.expressionlist.RtcExpressionCircularEffectsAdapter");
                int size = c9am.A0J.size();
                if (c8jbA0l.A0E() == c8i3) {
                    int iA08 = C18N.A08(AbstractC93744aC.A0L(((C205419op) C273418w.A0D(c8jbA0l.A0i)).A00), 36595260255832737L);
                    if (c8jbA0l.A08 || size >= iA08 || iA1t + C18N.A08(C177198Rk.A01(c8jbA0l.A0h.A00), 36596711956876775L) < size) {
                        return;
                    }
                    c8jbA0l.A08 = true;
                    ((C175488Hc) C273418w.A0D(c8jbA0l.A0l)).A08(C8I5.A0D, 0);
                    return;
                }
                if (c8jbA0l.A0E() == C8I3.MULTIPEER) {
                    C0M4 c0m42 = c8jbA0l.A0h.A00;
                    int iA082 = C18N.A08(C177198Rk.A01(c0m42), 36596711956614629L);
                    if (c8jbA0l.A07 || size >= iA082 || iA1t + C18N.A08(C177198Rk.A01(c0m42), 36596711956876775L) < size) {
                        return;
                    }
                    c8jbA0l.A07 = true;
                    ((C175488Hc) C273418w.A0D(c8jbA0l.A0l)).A07(C8I5.A0D, 0);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean A1Q(int i, int i2) {
        return super.A1Q((int) (i * 0.35f), i2);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C21226ADh c21226ADh = (C21226ADh) interfaceC21880Abz;
        C24750yX.A0G(c21226ADh, 0);
        C8JC c8jcA00 = c21226ADh.A00();
        C24750yX.A0C(c8jcA00);
        if (c8jcA00 != C8JC.A08) {
            C9AM c9am = this.A01;
            if (c9am == null) {
                AbstractC272018e.A05(164130);
                Context context = getContext();
                FbUserSession fbUserSession = this.A04;
                int iA04 = AbstractC93754aD.A04(context, fbUserSession, 1);
                c9am = new C9AM();
                c9am.A01 = context;
                c9am.A03 = fbUserSession;
                c9am.A07 = C273318u.A01(context, 69391);
                c9am.A0E = C273318u.A01(context, 67106);
                c9am.A0C = C273318u.A01(context, 114839);
                c9am.A09 = C273318u.A01(context, 66872);
                c9am.A0B = C273518x.A00(66440);
                c9am.A08 = C273318u.A01(context, 16425);
                c9am.A0G = C273318u.A01(context, 16396);
                c9am.A0A = C273318u.A01(context, 67105);
                c9am.A0F = C273318u.A01(context, 67102);
                c9am.A0D = C273318u.A01(context, 164129);
                c9am.A02 = AnonymousClass001.A09();
                c9am.A0M = new C0SN(0);
                c9am.A0J = C18N.A0c();
                c9am.A00 = C18N.A0B(C177198Rk.A01(c9am.A0F.A00), 36605727091007214L);
                c9am.A0D(true);
                c9am.A06 = new C193759Cm(c9am);
                c9am.A0H = new C9RG(c9am, 5);
                c9am.A05 = new C193749Cl(c9am, 8);
                c9am.A0I = new C9RJ(c9am, iA04);
                c9am.A04 = new AnonymousClass932(c9am, iA04);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = c9am;
            }
            if (this.A0H != c9am) {
                A19(c9am);
            }
            Integer num = c21226ADh.A01;
            if (num != null) {
                A01(this, num.intValue());
            }
            setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1778923456);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A06);
        C9AM c9am = this.A01;
        if (c9am != null) {
            FbUserSession fbUserSession = c9am.A03;
            Context context = c9am.A01;
            C175488Hc c175488Hc = (C175488Hc) AbstractC29061Hl.A04(context, fbUserSession, 67691);
            c175488Hc.A0W.add(c9am);
            c175488Hc.A0V.add(c9am);
            C8HU c8hu = (C8HU) AbstractC29061Hl.A04(context, fbUserSession, 66018);
            AbstractC1919993c abstractC1919993c = c9am.A05;
            c8hu.A09(abstractC1919993c);
            ((C8I7) AbstractC29061Hl.A04(context, fbUserSession, 66475)).A0B(c9am.A0H);
            C9AM.A04(c9am);
            abstractC1919993c.A00();
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.A03);
        C0DX.A0C(-1267630556, iA06);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1554824685);
        C8r3.A0R(this.A06);
        A19(null);
        C9AM c9am = this.A01;
        if (c9am != null) {
            FbUserSession fbUserSession = c9am.A03;
            Context context = c9am.A01;
            C175488Hc c175488Hc = (C175488Hc) AbstractC29061Hl.A04(context, fbUserSession, 67691);
            c175488Hc.A0W.remove(c9am);
            c175488Hc.A0V.remove(c9am);
            ((C8HU) AbstractC29061Hl.A04(context, fbUserSession, 66018)).A0A(c9am.A05);
            ((C8I7) AbstractC29061Hl.A04(context, fbUserSession, 66475)).A0C(c9am.A0H);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.A03);
        super.onDetachedFromWindow();
        C0DX.A0C(387463164, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressionList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "ExpressionList");
        this.A04 = fbUserSessionA01;
        this.A06 = AnonymousClass016.A00(C0RG.A0C, new C90W(29, context, this));
        this.A05 = AbstractC29061Hl.A02(fbUserSessionA01, 66075);
        this.A03 = new A8F(this, 1);
        setImportantForAccessibility(1);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        linearLayoutManager.A0j();
        A1G(linearLayoutManager);
        setNestedScrollingEnabled(false);
        A1E(new C4CK() { // from class: X.9AN
            @Override // p000X.C4CK
            public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
                AbstractC93764aE.A13(rect, view, recyclerView);
                ExpressionList expressionList = this.A00;
                float f = RecyclerView.A1F;
                if (expressionList.A01 != null) {
                    if (expressionList.A00 == 0) {
                        expressionList.A00 = view.getContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190047);
                    }
                    int iA04 = RecyclerView.A04(view);
                    C9AM c9am = expressionList.A01;
                    int size = c9am != null ? c9am.A0J.size() : 0;
                    if (iA04 == 0) {
                        rect.left = expressionList.A00;
                    } else if (iA04 == size - 1) {
                        rect.right = expressionList.A00;
                    }
                }
            }
        });
        A1D(null);
        setClipChildren(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ExpressionList(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
