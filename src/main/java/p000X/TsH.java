package p000X;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TsH implements Closeable {
    public volatile boolean A00 = false;
    public final /* synthetic */ TAK A01;
    public final /* synthetic */ C58829TdN A02;
    public final /* synthetic */ String A03;

    public TsH(TAK tak, C58829TdN c58829TdN, String str) {
        this.A02 = c58829TdN;
        this.A03 = str;
        this.A01 = tak;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00 = true;
        TAO tao = this.A02.A00;
        String str = this.A03;
        TAK tak = this.A01;
        synchronized (tao) {
            HashMap map = tao.A00;
            Set set = (Set) map.get(str);
            if (set != null) {
                set.remove(tak);
                if (set.isEmpty()) {
                    map.remove(str);
                }
            }
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1475001757);
        if (!this.A00) {
            close();
        }
        C0DX.A09(882677059, iA03);
    }
}
