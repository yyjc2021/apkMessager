package p000X;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes5.dex */
public final class A6c implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C111455Kn A01;
    public final /* synthetic */ boolean A02;

    public A6c(Context context, C111455Kn c111455Kn, boolean z) {
        this.A02 = z;
        this.A01 = c111455Kn;
        this.A00 = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.A02) {
            this.A01.A06(this.A00, "com.facebook.orca");
        }
    }
}
