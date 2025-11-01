package p000X;

import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import com.facebook.widget.checkedimagebutton.CheckedImageButton;

/* renamed from: X.92Z */
/* loaded from: classes5.dex */
public final /* synthetic */ class C92Z implements InterfaceC09210Jk, InterfaceC44347KvA {
    public final /* synthetic */ MsgrCallControlsView A00;

    public C92Z(MsgrCallControlsView msgrCallControlsView) {
        this.A00 = msgrCallControlsView;
    }

    @Override // p000X.InterfaceC44347KvA
    public /* bridge */ /* synthetic */ void BuF(CheckedImageButton checkedImageButton, boolean z) {
        MsgrCallControlsView msgrCallControlsView = this.A00;
        int iIndexOfChild = msgrCallControlsView.indexOfChild(checkedImageButton);
        if (iIndexOfChild >= 0) {
            AGS ags = (AGS) ((BTS) msgrCallControlsView.A00.A02.get(iIndexOfChild)).A00;
            if (ags instanceof S1N) {
                msgrCallControlsView.A05((S1N) ags, z);
            }
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC44347KvA) && (obj instanceof InterfaceC09210Jk)) {
            return C24750yX.areEqual(getFunctionDelegate(), ((InterfaceC09210Jk) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return new C0L1(2, this.A00, MsgrCallControlsView.class, "onButtonCheckedInternal", "onButtonCheckedInternal(Landroid/view/View;Z)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
