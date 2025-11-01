package p000X;

import android.os.AsyncTask;
import com.facebook.fury.context.ReqContext;

/* loaded from: classes9.dex */
public final class LAV extends AsyncTask {
    public final /* synthetic */ LAU A00;

    public LAV(LAU lau) {
        this.A00 = lau;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object... objArr) {
        LAU lau = this.A00;
        LAU lau2 = LAU.$redex_init_class;
        ReqContext reqContext = lau.A01;
        if (reqContext != null) {
            lau.A01 = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
        }
        return lau.A02(objArr);
    }

    @Override // android.os.AsyncTask
    public void onCancelled(Object obj) {
        LAU lau = this.A00;
        LAU lau2 = LAU.$redex_init_class;
        ReqContext reqContext = lau.A01;
        if (reqContext != null) {
            lau.A01 = null;
            reqContext.close();
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        LAU lau = this.A00;
        LAU lau2 = LAU.$redex_init_class;
        ReqContext reqContext = lau.A01;
        if (reqContext != null) {
            lau.A01 = null;
            reqContext.close();
        }
        lau.A04(obj);
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        this.A00.A03();
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Object... objArr) {
    }
}
