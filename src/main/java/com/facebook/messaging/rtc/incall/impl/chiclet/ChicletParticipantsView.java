package com.facebook.messaging.rtc.incall.impl.chiclet;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC1732086v;
import p000X.AbstractC175878It;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C187138rF;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2QF;
import p000X.C2QH;
import p000X.C37481HrZ;
import p000X.C38808IaN;
import p000X.C38813IaS;
import p000X.C38814IaT;
import p000X.C38816IaV;
import p000X.C38818IaX;
import p000X.C41573Jjp;
import p000X.C42589KDj;
import p000X.C42590KDk;
import p000X.C42593KDn;
import p000X.C42594KDo;
import p000X.C8J1;
import p000X.C9AL;
import p000X.C9RC;
import p000X.C9RE;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import p000X.InterfaceC44304KuP;
import p000X.JYG;
import p000X.K09;
import p000X.K0K;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ChicletParticipantsView extends CustomLinearLayout implements InterfaceC21975AdY {
    public ViewStub A00;
    public RecyclerView A01;
    public C9AL A02;
    public C38816IaV A03;
    public FbLinearLayout A04;
    public boolean A05;
    public final C0K4 A06;
    public final View.OnLayoutChangeListener A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChicletParticipantsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A06 = AnonymousClass016.A01(new C187138rF(this, 5));
        this.A07 = new K0K(this, 7);
        A00();
    }

    private final void A00() {
        AbstractC272018e.A05(68182);
        String strA01 = C8J1.A01(this);
        Context context = getContext();
        FbUserSession fbUserSession = (FbUserSession) this.A06.getValue();
        C24750yX.A0J(context, fbUserSession);
        C38816IaV c38816IaV = new C38816IaV("ChicletParticipantsPresenter");
        c38816IaV.A0B = strA01;
        c38816IaV.A00 = context;
        c38816IaV.A01 = fbUserSession;
        c38816IaV.A0A = ImmutableList.m410of();
        c38816IaV.A02 = new C42589KDj(c38816IaV, 0);
        c38816IaV.A07 = new C38814IaT(c38816IaV, 0);
        c38816IaV.A03 = new C9RC(c38816IaV, 0);
        c38816IaV.A09 = new C42594KDo(c38816IaV, 0);
        c38816IaV.A06 = new C38813IaS(c38816IaV, 0);
        c38816IaV.A04 = new C9RE(c38816IaV, 0);
        c38816IaV.A08 = new C42593KDn(c38816IaV);
        c38816IaV.A05 = new C38808IaN(c38816IaV, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c38816IaV;
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0117, this);
        setGravity(17);
        this.A04 = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0452);
        RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12dd);
        C24750yX.A0G(recyclerView, 0);
        this.A01 = recyclerView;
        recyclerView.A1D(null);
        RecyclerView recyclerView2 = this.A01;
        if (recyclerView2 != null) {
            recyclerView2.A1G(new LinearLayoutManager(context, 0, false));
            C41573Jjp c41573Jjp = new C41573Jjp(this);
            C9AL c9al = new C9AL();
            c9al.A02 = C18N.A0c();
            c9al.A00 = K09.A00(c41573Jjp, 116);
            c9al.A01 = K09.A00(c41573Jjp, 117);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c9al;
            RecyclerView recyclerView3 = this.A01;
            if (recyclerView3 != null) {
                recyclerView3.A19(c9al);
                AbstractC165617oR.A11(this, -16777216);
                setElevation(AbstractC36436HSr.A07(getResources()));
                this.A00 = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b136f);
                return;
            }
        }
        C24750yX.A0O("participantsList");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0137 A[PHI: r2
      0x0137: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:3:0x0026, B:5:0x002e, B:58:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        String str;
        ViewStub viewStub;
        C42590KDk c42590KDk = (C42590KDk) interfaceC21880Abz;
        C24750yX.A0G(c42590KDk, 0);
        Rect rectBOl = c42590KDk.BOl();
        C24750yX.A0C(rectBOl);
        Resources resources = getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190014) + rectBOl.top;
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(2132344837);
        FbLinearLayout fbLinearLayout = this.A04;
        String str2 = "combinedList";
        if (fbLinearLayout != null) {
            int paddingRight = fbLinearLayout.getPaddingRight();
            FbLinearLayout fbLinearLayout2 = this.A04;
            if (fbLinearLayout2 != null) {
                fbLinearLayout.setPadding(dimensionPixelOffset2, dimensionPixelOffset, paddingRight, fbLinearLayout2.getPaddingBottom());
                C9AL c9al = this.A02;
                if (c9al == null) {
                    str = "adapter";
                } else {
                    boolean z = c42590KDk.A05;
                    ImmutableList immutableListM410of = z ? c42590KDk.A02 : ImmutableList.m410of();
                    C24750yX.A0E(immutableListM410of);
                    ImmutableList immutableList = c9al.A02;
                    C24750yX.A0G(immutableList, 1);
                    C37481HrZ c37481HrZ = new C37481HrZ();
                    c37481HrZ.A01 = immutableList;
                    c37481HrZ.A00 = immutableListM410of;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2QH c2qhA00 = C2QF.A00(c37481HrZ, true);
                    c9al.A02 = immutableListM410of;
                    c2qhA00.A02(c9al);
                    RecyclerView recyclerView = this.A01;
                    if (recyclerView != null) {
                        recyclerView.setFocusable(z);
                        setVisibility(AbstractC36437HSs.A05(z ? 1 : 0));
                        this.A05 = c42590KDk.A04;
                        float f = c42590KDk.A00;
                        ViewGroup.LayoutParams layoutParams = getLayoutParams();
                        if (layoutParams == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        int iA00 = (int) (f * AbstractC1732086v.A00(AbstractC93734aB.A0B(this)));
                        marginLayoutParams.topMargin = iA00;
                        marginLayoutParams.topMargin = iA00;
                        setLayoutParams(marginLayoutParams);
                        if (this.A05) {
                            JYG jyg = (JYG) AbstractC29061Hl.A06(AbstractC175878It.A01(this, "ChicletParticipantsView"), 114754);
                            int dimensionPixelOffset3 = iA00 + resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190014);
                            if (jyg.A07 && jyg.A01 != dimensionPixelOffset3) {
                                jyg.A01 = dimensionPixelOffset3;
                                for (InterfaceC44304KuP interfaceC44304KuP : jyg.A06) {
                                    if (interfaceC44304KuP instanceof C38808IaN) {
                                        C38808IaN c38808IaN = (C38808IaN) interfaceC44304KuP;
                                        if (2 - c38808IaN.f2258$t == 0) {
                                            C38818IaX.A04((C38818IaX) c38808IaN.A00);
                                        }
                                    }
                                }
                            }
                        }
                        RecyclerView recyclerView2 = this.A01;
                        if (recyclerView2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = recyclerView2.getLayoutParams();
                            layoutParams2.height = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
                            RecyclerView recyclerView3 = this.A01;
                            if (recyclerView3 != null) {
                                recyclerView3.setLayoutParams(layoutParams2);
                                str = "playerViewStub";
                                if (this.A05) {
                                    ViewStub viewStub2 = this.A00;
                                    if (viewStub2 != null) {
                                        if (viewStub2.getParent() == null) {
                                            AbstractC165617oR.A11(this, 0);
                                            viewStub = this.A00;
                                            if (viewStub != null) {
                                                viewStub.setVisibility(4);
                                                return;
                                            }
                                        } else {
                                            ViewStub viewStub3 = this.A00;
                                            if (viewStub3 != null) {
                                                viewStub3.inflate();
                                                AbstractC165617oR.A11(this, 0);
                                                viewStub = this.A00;
                                                if (viewStub != null) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    AbstractC165617oR.A11(this, c42590KDk.A06 ? 0 : -16777216);
                                    ViewStub viewStub4 = this.A00;
                                    if (viewStub4 != null) {
                                        viewStub4.setVisibility(8);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    str2 = "participantsList";
                    C24750yX.A0O(str2);
                }
                C24750yX.A0O(str);
            } else {
                C24750yX.A0O(str2);
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        String str;
        int iA06 = C0DX.A06(532119725);
        super.onAttachedToWindow();
        FbLinearLayout fbLinearLayout = this.A04;
        if (fbLinearLayout == null) {
            str = "combinedList";
        } else {
            fbLinearLayout.addOnLayoutChangeListener(this.A07);
            C38816IaV c38816IaV = this.A03;
            if (c38816IaV != null) {
                c38816IaV.A0Z(this);
                C0DX.A0C(-520211218, iA06);
                return;
            }
            str = "presenter";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        String str;
        int iA06 = C0DX.A06(1923081096);
        C38816IaV c38816IaV = this.A03;
        if (c38816IaV == null) {
            str = "presenter";
        } else {
            c38816IaV.A0X();
            super.onDetachedFromWindow();
            FbLinearLayout fbLinearLayout = this.A04;
            if (fbLinearLayout != null) {
                fbLinearLayout.removeOnLayoutChangeListener(this.A07);
                C0DX.A0C(246859528, iA06);
                return;
            }
            str = "combinedList";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        if (getParent() != null) {
            if (motionEvent.getAction() == 0) {
                AbstractC36436HSr.A1D(this, true);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                AbstractC36436HSr.A1D(this, false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChicletParticipantsView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A06 = AnonymousClass016.A01(new C187138rF(this, 5));
        this.A07 = new K0K(this, 7);
        A00();
    }
}
