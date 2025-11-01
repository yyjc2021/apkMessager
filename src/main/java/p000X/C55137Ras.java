package p000X;

import android.util.Log;
import java.util.logging.Level;

/* renamed from: X.Ras, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55137Ras implements InterfaceC55846Rqt {
    public String A00;

    public static int A00(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // p000X.InterfaceC55846Rqt
    public void Bev(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(A00(level), this.A00, str);
        }
    }

    @Override // p000X.InterfaceC55846Rqt
    public void Bew(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(A00(level), this.A00, AbstractC10760Rg.A0k(str, "\n", Log.getStackTraceString(th)));
        }
    }
}
