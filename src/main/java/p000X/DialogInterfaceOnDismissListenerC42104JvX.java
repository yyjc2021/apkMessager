package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* renamed from: X.JvX */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42104JvX implements DialogInterface.OnDismissListener {
    public final /* synthetic */ AbstractC41993JtO A00;
    public final /* synthetic */ DialogC37890Hzg A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ WeakReference A03;
    public final /* synthetic */ boolean A04;

    public DialogInterfaceOnDismissListenerC42104JvX(AbstractC41993JtO abstractC41993JtO, DialogC37890Hzg dialogC37890Hzg, Integer num, WeakReference weakReference, boolean z) {
        this.A03 = weakReference;
        this.A04 = z;
        this.A02 = num;
        this.A00 = abstractC41993JtO;
        this.A01 = dialogC37890Hzg;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Activity activity;
        Integer num;
        WeakReference weakReference = this.A03;
        if (weakReference != null && this.A04 && (activity = (Activity) weakReference.get()) != null && (num = this.A02) != null) {
            activity.setRequestedOrientation(num.intValue());
        }
        AbstractC41993JtO abstractC41993JtO = this.A00;
        if (abstractC41993JtO != null) {
            abstractC41993JtO.A06();
        }
        C24750yX.A0K(dialogInterface, "null cannot be cast to non-null type android.app.Dialog");
        AbstractC41942Js9.A02((Dialog) dialogInterface);
        DialogC37890Hzg dialogC37890Hzg = this.A01;
        int i = DialogC37890Hzg.A08;
        DialogInterface.OnDismissListener onDismissListener = dialogC37890Hzg.A00;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
