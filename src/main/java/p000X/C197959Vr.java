package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewParent;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.9Vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197959Vr extends CustomFrameLayout implements InterfaceC21975AdY {
    public C0M4 A00;
    public C0M4 A01;
    public FbFrameLayout A02;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        String str;
        ADZ adz = (ADZ) interfaceC21880Abz;
        C24750yX.A0G(adz, 0);
        C0M4 c0m4 = this.A01;
        if (c0m4 == null) {
            str = "thumbnailViewProvider";
        } else {
            C201099gO c201099gO = (C201099gO) c0m4.get();
            String str2 = adz.A00;
            C24750yX.A0C(str2);
            View view = (View) c201099gO.A00(AbstractC93734aB.A0B(this), str2, 4);
            ViewParent parent = view.getParent();
            FbFrameLayout fbFrameLayout = this.A02;
            str = "participantViewHolder";
            if (fbFrameLayout != null) {
                if (parent == fbFrameLayout) {
                    return;
                }
                AbstractC165647oU.A0w(view);
                FbFrameLayout fbFrameLayout2 = this.A02;
                if (fbFrameLayout2 != null) {
                    fbFrameLayout2.removeAllViews();
                    FbFrameLayout fbFrameLayout3 = this.A02;
                    if (fbFrameLayout3 != null) {
                        fbFrameLayout3.addView(view);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1088576563);
        super.onAttachedToWindow();
        C0M4 c0m4 = this.A00;
        if (c0m4 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        ((C8r3) c0m4.get()).A0Z(this);
        C0DX.A0C(1472689628, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2057976609);
        C0M4 c0m4 = this.A00;
        if (c0m4 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        ((C8r3) c0m4.get()).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-2039212784, iA06);
    }
}
