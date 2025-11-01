package com.facebook.widget.accessibility;

import android.content.Context;
import android.os.Bundle;
import android.text.Layout;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.base.Preconditions;
import p000X.AbstractC879047q;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C37420HqL;
import p000X.C37909Hzz;
import p000X.C39252IkW;
import p000X.C40814JTp;
import p000X.InterfaceC89924Hk;
import p000X.MenuC37281HmM;
import p000X.MenuItemC42184Jz3;
import p000X.MenuItemOnMenuItemClickListenerC42178Jyx;
import p000X.MenuItemOnMenuItemClickListenerC42179Jyy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class AccessibleTextView extends FbTextView implements InterfaceC89924Hk {
    public Context A00;
    public final C39252IkW A01;

    public AccessibleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C39252IkW c39252IkW = new C39252IkW(this);
        ((C37420HqL) c39252IkW).A02 = true;
        ((C37420HqL) c39252IkW).A00 = this;
        ((C37420HqL) c39252IkW).A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39252IkW.A00 = this;
        this.A01 = c39252IkW;
        C0AH.A0B(this, c39252IkW);
        this.A00 = context;
    }

    private void A00() {
        C40814JTp c40814JTpA0p;
        ClickableSpan[] clickableSpanArrA0q;
        C39252IkW c39252IkW = this.A01;
        if (c39252IkW.A0q().length != 0) {
            if (c39252IkW.A0q().length == 1 && (clickableSpanArrA0q = c39252IkW.A0q()) != null && clickableSpanArrA0q.length > 0 && clickableSpanArrA0q[0] != null) {
                ClickableSpan[] clickableSpanArrA0q2 = c39252IkW.A0q();
                ((clickableSpanArrA0q2 == null || clickableSpanArrA0q2.length <= 0) ? null : clickableSpanArrA0q2[0]).onClick(this);
                return;
            }
            Context context = getContext();
            C24750yX.A0G(context, 1);
            C37909Hzz c37909Hzz = new C37909Hzz(context);
            MenuC37281HmM menuC37281HmMA0J = c37909Hzz.A0J();
            ClickableSpan[] clickableSpanArrA0q3 = c39252IkW.A0q();
            for (int i = 0; i < clickableSpanArrA0q3.length; i++) {
                int i2 = i + 1;
                C37420HqL.A00(c39252IkW);
                String str = null;
                if (i2 < AnonymousClass001.A0v(((C37420HqL) c39252IkW).A01).size() && (c40814JTpA0p = c39252IkW.A0p(i2)) != null) {
                    str = c40814JTpA0p.A04;
                }
                Preconditions.checkNotNull(str);
                C24750yX.A0G(str, 0);
                MenuItemC42184Jz3 menuItemC42184Jz3 = new MenuItemC42184Jz3(menuC37281HmMA0J, str, 0, 0);
                menuC37281HmMA0J.A01(menuItemC42184Jz3);
                menuItemC42184Jz3.A04 = new MenuItemOnMenuItemClickListenerC42179Jyy(this, clickableSpanArrA0q3, i);
            }
            MenuItemC42184Jz3 menuItemC42184Jz32 = new MenuItemC42184Jz3(menuC37281HmMA0J, 0, 0, 2132021593);
            menuC37281HmMA0J.A01(menuItemC42184Jz32);
            menuItemC42184Jz32.A04 = new MenuItemOnMenuItemClickListenerC42178Jyx(c37909Hzz, this, 5);
            c37909Hzz.A0A(this);
            c37909Hzz.A08();
        }
    }

    @Override // android.widget.TextView, p000X.InterfaceC89924Hk
    public float getTextSize() {
        Layout layout = getLayout();
        if (layout == null) {
            return 0.0f;
        }
        float textSize = layout.getPaint().getTextSize();
        Preconditions.checkArgument(C18O.A1T((textSize > 0.0f ? 1 : (textSize == 0.0f ? 0 : -1))));
        return textSize;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int iA05 = C0DX.A05(-959409302);
        if (getLayout() == null) {
            C0DX.A0B(414144076, iA05);
            return false;
        }
        Context context = this.A00;
        if (AbstractC879047q.A00(context)) {
            zOnTouchEvent = true;
            if (motionEvent.getAction() != 1) {
                AbstractC93744aC.A17(context);
                A00();
            }
            i = -1080719715;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 930936789;
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(i, bundle);
        }
        AbstractC93744aC.A17(this.A00);
        A00();
        return true;
    }

    public AccessibleTextView(Context context) {
        this(context, null);
    }

    public AccessibleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
