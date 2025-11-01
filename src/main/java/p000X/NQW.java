package p000X;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class NQW implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2795$t;

    public NQW(int i) {
        this.f2795$t = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f2795$t) {
            case 0:
                if (dialogInterface == null) {
                    return;
                }
                break;
            case 1:
            case 2:
                break;
            default:
                return;
        }
        dialogInterface.dismiss();
    }
}
