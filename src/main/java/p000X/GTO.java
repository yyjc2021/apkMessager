package p000X;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class GTO implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1751$t;

    public GTO(int i) {
        this.f1751$t = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f1751$t) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                AbstractC22357AkI.A18(dialogInterface);
                break;
        }
    }
}
