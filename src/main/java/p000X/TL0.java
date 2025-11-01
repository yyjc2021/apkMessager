package p000X;

import android.content.SharedPreferences;

/* loaded from: classes11.dex */
public final class TL0 {
    public final long A00;
    public final /* synthetic */ C56678SRh A01;

    public TL0(C56678SRh c56678SRh, long j) {
        this.A01 = c56678SRh;
        C1ZW.A04("monitoring");
        C1ZW.A07(C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1))));
        this.A00 = j;
    }

    public static final void A00(TL0 tl0) {
        C56678SRh c56678SRh = tl0.A01;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = c56678SRh.A01.edit();
        editorEdit.remove(String.valueOf("monitoring").concat(":count"));
        editorEdit.remove(String.valueOf("monitoring").concat(":value"));
        editorEdit.putLong(String.valueOf("monitoring").concat(":start"), jCurrentTimeMillis);
        editorEdit.commit();
    }
}
