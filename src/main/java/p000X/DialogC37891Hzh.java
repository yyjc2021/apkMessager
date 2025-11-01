package p000X;

import android.content.Context;

/* renamed from: X.Hzh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37891Hzh extends DialogC37892Hzi {
    public final /* synthetic */ JXN A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC37891Hzh(Context context, JXN jxn) {
        super(context, 0);
        this.A00 = jxn;
    }

    @Override // p000X.AbstractDialogC37018HhD, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C6IC c6ic = this.A00.A04;
        if (c6ic != null) {
            c6ic.A0A(new C39132Ih4());
        }
    }
}
