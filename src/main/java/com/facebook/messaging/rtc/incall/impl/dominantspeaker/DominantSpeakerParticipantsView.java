package com.facebook.messaging.rtc.incall.impl.dominantspeaker;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC175878It;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C187138rF;
import p000X.C18N;
import p000X.C18O;
import p000X.C1930498x;
import p000X.C21221ADc;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2QF;
import p000X.C2QH;
import p000X.C37481HrZ;
import p000X.C8r3;
import p000X.C9AK;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class DominantSpeakerParticipantsView extends CustomFrameLayout implements InterfaceC21975AdY {
    public View A00;
    public RecyclerView A01;
    public C9AK A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DominantSpeakerParticipantsView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = C273318u.A00(66072);
        this.A05 = C187138rF.A01(this, 11);
        this.A03 = C273518x.A00(82058);
        A00();
    }

    private final void A00() {
        String str;
        Context context = getContext();
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e01af, this);
        RecyclerView recyclerView = (RecyclerView) requireViewById(R.id._name_removed__res_0x7f0b12dd);
        C24750yX.A0G(recyclerView, 0);
        this.A01 = recyclerView;
        C1930498x c1930498x = (C1930498x) C273418w.A0D(this.A04);
        C24750yX.A0C(context);
        this.A00 = c1930498x.A00(context, AbstractC175878It.A01(this, "DominantSpeakerParticipantsView"), 3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 8388613;
        View view = this.A00;
        if (view == null) {
            str = "selfView";
        } else {
            view.setLayoutParams(layoutParams);
            RecyclerView recyclerView2 = this.A01;
            if (recyclerView2 != null) {
                recyclerView2.A1G(new LinearLayoutManager(context, 0, true));
                C9AK c9ak = new C9AK();
                this.A02 = c9ak;
                RecyclerView recyclerView3 = this.A01;
                if (recyclerView3 != null) {
                    recyclerView3.A19(c9ak);
                    return;
                }
            }
            str = "remoteParticipantsList";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        boolean z;
        String str;
        RecyclerView recyclerView;
        C21221ADc c21221ADc = (C21221ADc) interfaceC21880Abz;
        C24750yX.A0G(c21221ADc, 0);
        boolean z2 = c21221ADc.A02;
        C273418w.A0G(this.A03);
        if (z2) {
            z = c21221ADc.A01;
        }
        C9AK c9ak = this.A02;
        if (c9ak == null) {
            str = "adapter";
        } else {
            ImmutableList immutableListM410of = z2 ? c21221ADc.A00 : ImmutableList.m410of();
            C24750yX.A0E(immutableListM410of);
            ImmutableList immutableList = c9ak.A00;
            C37481HrZ c37481HrZ = new C37481HrZ();
            c37481HrZ.A01 = immutableList;
            c37481HrZ.A00 = immutableListM410of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C2QH c2qhA00 = C2QF.A00(c37481HrZ, true);
            c9ak.A00 = immutableListM410of;
            c2qhA00.A02(c9ak);
            str = "selfView";
            View view = this.A00;
            if (z) {
                if (view != null) {
                    if (view.getParent() != null) {
                        recyclerView = this.A01;
                        if (recyclerView != null) {
                            recyclerView.setFocusable(z2);
                            setImportantForAccessibility(z2 ? 1 : 4);
                            return;
                        }
                        str = "remoteParticipantsList";
                    } else {
                        View view2 = this.A00;
                        if (view2 != null) {
                            addView(view2);
                            recyclerView = this.A01;
                            if (recyclerView != null) {
                            }
                        }
                    }
                }
            } else if (view != null) {
                if (view.getParent() != null) {
                    View view3 = this.A00;
                    if (view3 != null) {
                        removeView(view3);
                        recyclerView = this.A01;
                        if (recyclerView != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1647086697);
        super.onAttachedToWindow();
        ((C8r3) C18N.A0q(this.A05)).A0Z(this);
        C0DX.A0C(1369543047, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1141232767);
        ((C8r3) C18N.A0q(this.A05)).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(1818951582, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C9AK c9ak = this.A02;
        if (c9ak != null) {
            return c9ak.A00.size() == 0;
        }
        C24750yX.A0O("adapter");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        String str;
        int width;
        super.onLayout(z, i, i2, i3, i4);
        RecyclerView recyclerView = this.A01;
        if (recyclerView == null) {
            str = "remoteParticipantsList";
        } else {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams == null) {
                throw AnonymousClass001.A0O();
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            View view = this.A00;
            str = "selfView";
            if (view != null) {
                if (view.getParent() != null || marginLayoutParams.rightMargin == 0) {
                    View view2 = this.A00;
                    if (view2 != null) {
                        if (view2.getParent() == null) {
                            return;
                        }
                        int i5 = marginLayoutParams.rightMargin;
                        View view3 = this.A00;
                        if (view3 != null) {
                            if (i5 == view3.getWidth()) {
                                return;
                            }
                            View view4 = this.A00;
                            width = view4 != null ? view4.getWidth() : 0;
                        }
                    }
                }
                marginLayoutParams.rightMargin = width;
                RecyclerView recyclerView2 = this.A01;
                if (recyclerView2 != null) {
                    recyclerView2.requestLayout();
                    return;
                }
                str = "remoteParticipantsList";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1425614229);
        C9AK c9ak = this.A02;
        if (c9ak == null) {
            C24750yX.A0O("adapter");
            throw C0RU.createAndThrow();
        }
        boolean zA1T = C18O.A1T(c9ak.A00.size());
        C0DX.A0B(-1183390746, iA05);
        return zA1T;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DominantSpeakerParticipantsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = C273318u.A00(66072);
        this.A05 = C187138rF.A01(this, 11);
        this.A03 = C273518x.A00(82058);
        A00();
    }
}
