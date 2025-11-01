package com.facebook.messaging.rtc.incall.impl.mediagrid.participant;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import p000X.ADA;
import p000X.ADL;
import p000X.ADW;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C187138rF;
import p000X.C18N;
import p000X.C190448xy;
import p000X.C190518y8;
import p000X.C1930498x;
import p000X.C201099gO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C38813IaS;
import p000X.C38814IaT;
import p000X.C4GG;
import p000X.C8Kt;
import p000X.C9W4;
import p000X.FDJ;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22309AjW;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class RtcMediaGridParticipantsView extends CustomLinearLayout implements InterfaceC22309AjW {
    public ImmutableList A00;
    public boolean A01;
    public boolean A02;
    public C8Kt A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C0K4 A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcMediaGridParticipantsView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = C273318u.A00(66072);
        this.A05 = C27791Ba.A00(AbstractC93734aB.A0B(this), 66911);
        this.A06 = C187138rF.A00(C0RG.A0C, this, 39);
        this.A00 = C18N.A0c();
        A00();
    }

    private final void A00() {
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A06);
        AbstractC272018e.A05(164036);
        Context context = getContext();
        int iA04 = AbstractC93754aD.A04(context, fbUserSessionA0C, 1);
        C8Kt c8Kt = new C8Kt("RtcMediaGridParticipantsPresenter");
        c8Kt.A00 = context;
        c8Kt.A01 = fbUserSessionA0C;
        C273318u.A01(context, 66272);
        c8Kt.A03 = new C38814IaT(c8Kt, iA04);
        c8Kt.A07 = new FDJ(c8Kt, 4);
        c8Kt.A05 = new C190518y8(c8Kt, 5);
        c8Kt.A04 = new ADA(c8Kt);
        c8Kt.A06 = new ADL(c8Kt, 0);
        c8Kt.A02 = new C38813IaS(c8Kt, iA04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c8Kt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0054 A[EDGE_INSN: B:36:0x0054->B:19:0x0054 BREAK  A[LOOP:0: B:9:0x0027->B:37:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[LOOP:0: B:9:0x0027->B:37:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(ADW adw) {
        setOrientation(!adw.A03 ? 1 : 0);
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            C24750yX.A0C(childAt);
            if (!(childAt instanceof C9W4) || !((C9W4) childAt).A04) {
                removeViewAt(0);
                C1930498x c1930498x = (C1930498x) C273418w.A0D(this.A04);
                Context contextA0B = AbstractC93734aB.A0B(this);
                C190448xy c190448xyA00 = c1930498x.A00(contextA0B, AbstractC165607oQ.A0C(this.A06), 5);
                AbstractC165647oU.A0w(c190448xyA00);
                C9W4 c9w4 = new C9W4(contextA0B);
                c9w4.A04 = true;
                c9w4.addView(c190448xyA00);
                if (getChildCount() > 0) {
                    addView(c9w4);
                } else {
                    addView(c9w4, 0);
                }
            }
        } else {
            C1930498x c1930498x2 = (C1930498x) C273418w.A0D(this.A04);
            Context contextA0B2 = AbstractC93734aB.A0B(this);
            C190448xy c190448xyA002 = c1930498x2.A00(contextA0B2, AbstractC165607oQ.A0C(this.A06), 5);
            AbstractC165647oU.A0w(c190448xyA002);
            C9W4 c9w42 = new C9W4(contextA0B2);
            c9w42.A04 = true;
            c9w42.addView(c190448xyA002);
            if (getChildCount() > 0) {
            }
        }
        C4GG c4ggA0e = C18N.A0e(this.A00);
        int i = 1;
        while (c4ggA0e.hasNext()) {
            String str = (String) C18N.A0o(c4ggA0e);
            if (i < getChildCount()) {
                View childAt2 = getChildAt(i);
                C24750yX.A0C(childAt2);
                if (!(childAt2 instanceof C9W4) || !C24750yX.areEqual(str, ((C9W4) childAt2).A03)) {
                    removeViewAt(i);
                    C201099gO c201099gO = (C201099gO) C273418w.A0D(this.A05);
                    Context contextA0B3 = AbstractC93734aB.A0B(this);
                    View view = (View) c201099gO.A00(contextA0B3, str, 5);
                    AbstractC165647oU.A0w(view);
                    C9W4 c9w43 = new C9W4(contextA0B3);
                    c9w43.addView(view);
                    c9w43.A03 = str;
                    if (i < getChildCount()) {
                        addView(c9w43);
                    } else {
                        addView(c9w43, i);
                    }
                }
                i++;
                if (i < 8) {
                    break;
                }
            } else {
                C201099gO c201099gO2 = (C201099gO) C273418w.A0D(this.A05);
                Context contextA0B32 = AbstractC93734aB.A0B(this);
                View view2 = (View) c201099gO2.A00(contextA0B32, str, 5);
                AbstractC165647oU.A0w(view2);
                C9W4 c9w432 = new C9W4(contextA0B32);
                c9w432.addView(view2);
                c9w432.A03 = str;
                if (i < getChildCount()) {
                }
                i++;
                if (i < 8) {
                }
            }
        }
        int childCount = getChildCount() - 1;
        if (i > childCount) {
            return;
        }
        while (true) {
            removeViewAt(childCount);
            if (childCount == i) {
                return;
            } else {
                childCount--;
            }
        }
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        ADW adw = (ADW) interfaceC21880Abz;
        C24750yX.A0G(adw, 0);
        if (adw.A05) {
            if (getVisibility() != 0) {
                removeAllViews();
                A01(adw);
                setVisibility(0);
            }
        } else if (getVisibility() != 8) {
            setVisibility(8);
            removeAllViews();
        }
        if (getLayoutParams() instanceof FrameLayout.LayoutParams) {
            AbstractC165627oS.A0J(this).gravity = adw.A04 ? 8388613 : 17;
        }
        if (getVisibility() == 0) {
            ImmutableList immutableList = this.A00;
            ImmutableList immutableList2 = adw.A00;
            if (C24750yX.areEqual(immutableList, immutableList2) && this.A01 == adw.A02 && this.A02 == adw.A03) {
                return;
            }
            this.A00 = immutableList2;
            this.A01 = adw.A02;
            this.A02 = adw.A03;
            A01(adw);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(620561403);
        super.onAttachedToWindow();
        C8Kt c8Kt = this.A03;
        if (c8Kt == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c8Kt.A0Z(this);
        C0DX.A0C(1727694724, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C8Kt c8Kt = this.A03;
        if (c8Kt == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C8Kt.A00(c8Kt);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(579521472);
        C8Kt c8Kt = this.A03;
        if (c8Kt == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c8Kt.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(1740523006, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcMediaGridParticipantsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = C273318u.A00(66072);
        this.A05 = C27791Ba.A00(AbstractC93734aB.A0B(this), 66911);
        this.A06 = C187138rF.A00(C0RG.A0C, this, 39);
        this.A00 = C18N.A0c();
        A00();
    }
}
