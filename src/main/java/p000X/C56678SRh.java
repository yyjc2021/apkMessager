package p000X;

import android.content.SharedPreferences;

/* renamed from: X.SRh */
/* loaded from: classes11.dex */
public final class C56678SRh extends AbstractC56687SRq {
    public long A00;
    public SharedPreferences A01;
    public TL0 A02;
    public long A03;

    public final long A0O() {
        C58400TDc.A00();
        A0N();
        long j = this.A03;
        if (j != 0) {
            return j;
        }
        long jCurrentTimeMillis = this.A01.getLong("first_run", 0L);
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = this.A01.edit();
            editorEdit.putLong("first_run", jCurrentTimeMillis);
            if (!editorEdit.commit()) {
                TVA.A0F(this, "Failed to commit first run time", 5);
            }
        }
        this.A03 = jCurrentTimeMillis;
        return jCurrentTimeMillis;
    }

    public final long A0P() {
        C58400TDc.A00();
        A0N();
        long j = this.A00;
        if (j != -1) {
            return j;
        }
        long j2 = this.A01.getLong("last_dispatch", 0L);
        this.A00 = j2;
        return j2;
    }
}
