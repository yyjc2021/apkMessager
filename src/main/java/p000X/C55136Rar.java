package p000X;

import java.io.PrintStream;
import java.util.logging.Level;

/* renamed from: X.Rar */
/* loaded from: classes10.dex */
public final class C55136Rar implements InterfaceC55846Rqt {
    @Override // p000X.InterfaceC55846Rqt
    public void Bev(Level level, String str) {
        PrintStream printStream = System.out;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        sbA0k.append(level);
        printStream.println(C18P.A0n("] ", str, sbA0k));
    }

    @Override // p000X.InterfaceC55846Rqt
    public void Bew(Level level, String str, Throwable th) {
        PrintStream printStream = System.out;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        sbA0k.append(level);
        printStream.println(C18P.A0n("] ", str, sbA0k));
        th.printStackTrace(printStream);
    }
}
