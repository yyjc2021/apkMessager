package com.facebook.messaging.rtc.incall.impl.coplay.views;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.webviewprocess.QuicksilverMainProcessWebView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C09670Ly;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C176248Ks;
import p000X.C194739Gn;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C8J7;
import p000X.C8QA;
import p000X.EnumC41571rt;
import p000X.M16;
import p000X.NR6;
import p000X.NzB;
import p000X.RunnableC28759DgK;

/* loaded from: classes6.dex */
public final class CoplayPlayerView extends RelativeLayout {
    public Handler A00;
    public LithoView A01;
    public LithoView A02;
    public C176248Ks A03;
    public CoplayProgressView A04;
    public QuicksilverMainProcessWebView A05;
    public NzB A06;
    public String A07;
    public boolean A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final AtomicBoolean A0C;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayPlayerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(FbUserSession fbUserSession, C194739Gn c194739Gn, CoplayPlayerView coplayPlayerView) {
        if (c194739Gn != null) {
            Handler handlerA09 = coplayPlayerView.A00;
            if (handlerA09 == null) {
                handlerA09 = AnonymousClass001.A09();
                coplayPlayerView.A00 = handlerA09;
            }
            handlerA09.postDelayed(new RunnableC28759DgK(fbUserSession, coplayPlayerView), C09670Ly.A02(1000.0d * c194739Gn.getDoubleValue(109390)));
        }
    }

    public final void A01() {
        QuicksilverMainProcessWebView quicksilverMainProcessWebView = this.A05;
        if (quicksilverMainProcessWebView != null) {
            ((M16) quicksilverMainProcessWebView).A06 = true;
            AbstractC165617oR.A11(quicksilverMainProcessWebView, AbstractC22353AkE.A03(getContext(), EnumC41571rt.A06));
            C176248Ks c176248Ks = this.A03;
            if (c176248Ks != null) {
                ((M16) quicksilverMainProcessWebView).A01 = c176248Ks;
            }
            quicksilverMainProcessWebView.setBackgroundColor(0);
        }
    }

    public final synchronized void A02() {
        ((C8QA) AbstractC29061Hl.A06(AbstractC175878It.A01(this, "CoplayPlayerView"), 67469)).A08 = false;
        A03();
    }

    public final synchronized void A03() {
        C176248Ks c176248Ks = this.A03;
        if (c176248Ks != null) {
            c176248Ks.A0T = false;
        }
        QuicksilverMainProcessWebView quicksilverMainProcessWebView = this.A05;
        if (quicksilverMainProcessWebView != null) {
            quicksilverMainProcessWebView.loadData("", null, null);
        }
        this.A07 = null;
        NzB nzB = this.A06;
        NR6 nr6 = nzB != null ? nzB.A02 : null;
        AtomicBoolean atomicBoolean = this.A0C;
        if (atomicBoolean.get() && nr6 != null) {
            getContext().unbindService(nr6);
            atomicBoolean.set(false);
            this.A06 = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C176248Ks c176248Ks;
        C24750yX.A0G(motionEvent, 0);
        AbstractC29061Hl.A06(AbstractC165637oT.A0G(getContext()), 67894);
        if (motionEvent.getActionMasked() == 1 && (c176248Ks = this.A03) != null) {
            ((C8J7) C273418w.A0D(c176248Ks.A05)).A0A(C0RG.A01);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(637412664);
        super.onAttachedToWindow();
        this.A08 = false;
        C0DX.A0C(-1457320134, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C176248Ks c176248Ks;
        int iA06 = C0DX.A06(1507066717);
        if (this.A08 || ((c176248Ks = this.A03) != null && c176248Ks.A0T)) {
            A02();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(419317058, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoplayPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A09 = C27791Ba.A00(context, 115101);
        this.A0A = C273318u.A00(83310);
        this.A0B = C273318u.A00(83311);
        this.A0C = AbstractC93744aC.A10();
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e015c, this);
        this.A05 = (QuicksilverMainProcessWebView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1282);
        this.A04 = (CoplayProgressView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05c2);
        this.A01 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05c4);
        this.A02 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05c3);
        A01();
    }

    public /* synthetic */ CoplayPlayerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
