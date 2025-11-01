package p000X;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class NQX implements DialogInterface.OnClickListener {
    public final DialogInterface.OnClickListener A00;
    public final C23961BSy A01;
    public final /* synthetic */ LK0 A02;

    public NQX(DialogInterface.OnClickListener onClickListener, LK0 lk0, C23961BSy c23961BSy) {
        this.A02 = lk0;
        this.A01 = c23961BSy;
        this.A00 = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C24750yX.A0G(dialogInterface, 0);
        DialogInterface.OnClickListener onClickListener = this.A00;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        if (this.A01.A00) {
            dialogInterface.dismiss();
        }
    }
}
