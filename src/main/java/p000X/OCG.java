package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class OCG implements Runnable {
    public static final String __redex_internal_original_name = "ScreencastController$startRecordingWithMaxTime$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ NOJ A01;

    public OCG(Context context, NOJ noj) {
        this.A01 = noj;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        NOJ noj = this.A01;
        NOJ.A03(noj);
        noj.A04(this.A00);
    }
}
