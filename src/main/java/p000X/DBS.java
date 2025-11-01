package p000X;

import android.content.Context;
import android.content.DialogInterface;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DBS implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C27330Cso A01;

    @NeverInline
    public DBS(Context context, C27330Cso c27330Cso) {
        this.A01 = c27330Cso;
        this.A00 = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.A01.A04.A03().A0B(this.A00, AnonymousClass001.A08("android.settings.INTERNAL_STORAGE_SETTINGS"));
    }
}
