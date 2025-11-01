package p000X;

import android.os.Handler;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.7Z1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7Z1 {
    public int A00;
    public Handler A01;
    public C116225dK A02;
    public Runnable A03;
    public List A04;

    public static final void A00(C7Z1 c7z1) {
        int i = c7z1.A00;
        if (i > 0) {
            c7z1.A01.postDelayed(c7z1.A03, TimeUnit.SECONDS.toMillis(i));
        }
    }
}
