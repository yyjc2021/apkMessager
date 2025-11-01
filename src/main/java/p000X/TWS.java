package p000X;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class TWS implements DialogInterface.OnClickListener {
    public WeakReference A00;

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        WeakReference weakReference = this.A00;
        if (weakReference.get() != null) {
            ((S8P) weakReference.get()).A03(true);
        }
    }
}
