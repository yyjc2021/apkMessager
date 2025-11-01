package p000X;

import android.os.AsyncTask;
import android.util.Log;

/* loaded from: classes8.dex */
public final class HZQ extends AsyncTask {
    public final /* synthetic */ HZR A00;
    public final /* synthetic */ InterfaceC44206Kso A01;

    public HZQ(HZR hzr, InterfaceC44206Kso interfaceC44206Kso) {
        this.A00 = hzr;
        this.A01 = interfaceC44206Kso;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            return this.A00.A00();
        } catch (Exception e) {
            Log.e("Palette", "Exception thrown during async generate", e);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        this.A01.C7a((HZS) obj);
    }
}
