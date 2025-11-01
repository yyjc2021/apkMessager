package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;

/* renamed from: X.6qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145196qB extends CustomLinearLayout {
    public final C137236bs A00;

    public C145196qB(C137236bs c137236bs) {
        super(c137236bs.A00, null);
        this.A00 = c137236bs;
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        Context context = getContext();
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C137236bs c137236bs = this.A00;
        C24750yX.A0G(c137236bs, 1);
        C1512771z c1512771z = (C1512771z) c137236bs.A01.get(C1512771z.class);
        if (c1512771z != null) {
            C131596Hk c131596Hk = c1512771z.A00;
            boolean z = c131596Hk.A04;
            c131596Hk.A02(this, i2, false);
            if (z != c131596Hk.A04) {
                AbstractC167517se.A01(c137236bs);
                AbstractC167517se.A02(c137236bs, new UpdateSoftInput(c131596Hk.A04, c131596Hk.A00));
            }
        }
        super.onMeasure(i, i2);
    }
}
