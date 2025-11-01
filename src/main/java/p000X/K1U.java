package p000X;

import android.widget.PopupMenu;

/* loaded from: classes8.dex */
public final class K1U implements PopupMenu.OnDismissListener {
    public final /* synthetic */ C146906tL A00;

    public K1U(C146906tL c146906tL) {
        this.A00 = c146906tL;
    }

    @Override // android.widget.PopupMenu.OnDismissListener
    public final void onDismiss(PopupMenu popupMenu) {
        this.A00.A00 = C18N.A0g();
    }
}
