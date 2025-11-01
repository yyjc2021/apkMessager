package com.facebook.messaging.xma.p073ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.attachments.generic.views.PlatformGenericAttachmentItemView;
import com.facebook.messaging.business.vstacked.VStackedCompactItemView;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC272018e;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C209359xQ;
import p000X.C24750yX;
import p000X.C38845Ib4;
import p000X.C38846Ib5;
import p000X.C38847Ib6;
import p000X.InterfaceC187018r0;
import p000X.InterfaceC22007Ae4;
import p000X.J7W;
import p000X.KEA;

/* loaded from: classes8.dex */
public class XMALinearLayout extends CustomLinearLayout implements InterfaceC22007Ae4 {
    public InterfaceC187018r0 A00;
    public J7W A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XMALinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A06();
    }

    private final void A06() {
        J7W j7w = (J7W) AbstractC272018e.A07(AbstractC93734aB.A0B(this), 66742);
        this.A01 = j7w;
        if (j7w == null) {
            throw AnonymousClass001.A0O();
        }
        j7w.A02 = new KEA(this, 2);
    }

    public void A0F(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0) {
        if (this instanceof C38845Ib4) {
            AbstractC36440HSv.A10(fbUserSession, interfaceC187018r0, ((C38845Ib4) this).A02);
            return;
        }
        if (this instanceof VStackedCompactItemView) {
            AbstractC36440HSv.A10(fbUserSession, interfaceC187018r0, ((VStackedCompactItemView) this).A01);
            return;
        }
        if (this instanceof C38846Ib5) {
            AbstractC36440HSv.A10(fbUserSession, interfaceC187018r0, ((C38846Ib5) this).A02);
        } else if (this instanceof C38847Ib6) {
            AbstractC36440HSv.A10(fbUserSession, interfaceC187018r0, ((C38847Ib6) this).A04);
        } else if (this instanceof PlatformGenericAttachmentItemView) {
            AbstractC36440HSv.A10(fbUserSession, interfaceC187018r0, ((PlatformGenericAttachmentItemView) this).A08);
        }
    }

    public final void A0G(C209359xQ c209359xQ) {
        InterfaceC187018r0 interfaceC187018r0 = this.A00;
        if (interfaceC187018r0 != null) {
            interfaceC187018r0.Ch1(this, c209359xQ);
        }
    }

    @Override // p000X.InterfaceC22007Ae4
    public void D6v(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0G(fbUserSession, 0);
        this.A00 = interfaceC187018r0;
        A0F(fbUserSession, interfaceC187018r0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A01;
        if (j7w != null) {
            return j7w.A00(motionEvent) || super.onInterceptTouchEvent(motionEvent);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1840911823);
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A01;
        if (j7w == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0B(-1555901936, iA05);
            throw illegalStateExceptionA0O;
        }
        if (motionEvent.getAction() == 0) {
            j7w.A03 = false;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-1005981838, iA05);
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XMALinearLayout(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A06();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XMALinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A06();
    }
}
