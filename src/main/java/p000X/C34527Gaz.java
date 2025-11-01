package p000X;

import android.widget.PopupWindow;

/* renamed from: X.Gaz */
/* loaded from: classes7.dex */
public final class C34527Gaz implements PopupWindow.OnDismissListener {

    /* renamed from: $t */
    public final int f1800$t;
    public final Object A00;

    public C34527Gaz(Object obj, int i) {
        this.f1800$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        switch (this.f1800$t) {
            case 0:
                ((C40981JaB) this.A00).A02();
                break;
            case 1:
                HMJ hmj = ((JY9) this.A00).A00;
                if (hmj != null) {
                    hmj.C14();
                    break;
                }
                break;
            case 2:
                AbstractC165617oR.A1Z(((C38495INo) this.A00).A08, false);
                break;
            case 3:
                AbstractC22352AkD.A1Q(this.A00);
                break;
            case 4:
                C34107G5o c34107G5o = ((C35028GjL) this.A00).A0B;
                c34107G5o.A05 = false;
                C34107G5o.A00(c34107G5o);
                break;
            case 5:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(new C52122Sr(C18N.A1Z(), 1), "updateState:SurveyDropdownQuestionComponent.toggleCollapsed");
                    break;
                }
                break;
            default:
                AbstractC22352AkD.A1R(this.A00);
                break;
        }
    }
}
