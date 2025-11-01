package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.9Vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197969Vs extends CustomFrameLayout implements InterfaceC21975AdY {
    public View A00;
    public View A01;
    public ViewGroup A02;
    public GlyphView A03;
    public C273418w A04;
    public C273418w A05;
    public C0K4 A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        String str;
        C21222ADd c21222ADd = (C21222ADd) interfaceC21880Abz;
        C24750yX.A0G(c21222ADd, 0);
        View view = this.A01;
        if (view == null) {
            str = "selectedParticipantOverlay";
        } else {
            view.setVisibility(AbstractC165627oS.A01(c21222ADd.A01 ? 1 : 0));
            GlyphView glyphView = this.A03;
            if (glyphView == null) {
                str = "screenSharingIcon";
            } else {
                glyphView.setVisibility(AbstractC165627oS.A01(c21222ADd.A03 ? 1 : 0));
                View view2 = this.A00;
                if (view2 == null) {
                    str = "lockIcon";
                } else {
                    view2.setVisibility(c21222ADd.A02 ? 0 : 8);
                    C201099gO c201099gO = (C201099gO) C273418w.A0D(this.A05);
                    String str2 = c21222ADd.A00;
                    C24750yX.A0C(str2);
                    View view3 = (View) c201099gO.A00(AbstractC93734aB.A0B(this), str2, 3);
                    ViewParent parent = view3.getParent();
                    ViewGroup viewGroup = this.A02;
                    if (viewGroup != null) {
                        if (parent == viewGroup) {
                            return;
                        }
                        AbstractC165647oU.A0w(view3);
                        ViewGroup viewGroup2 = this.A02;
                        if (viewGroup2 != null) {
                            viewGroup2.removeAllViews();
                            ViewGroup viewGroup3 = this.A02;
                            if (viewGroup3 != null) {
                                viewGroup3.addView(view3);
                                return;
                            }
                        }
                    }
                    str = "participantViewHolder";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(950442375);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A06);
        C0DX.A0C(-1665233354, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1215645196);
        C8r3.A0R(this.A06);
        super.onDetachedFromWindow();
        C0DX.A0C(-1732890362, iA06);
    }
}
