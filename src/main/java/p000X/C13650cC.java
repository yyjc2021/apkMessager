package p000X;

import java.io.BufferedReader;
import java.io.File;

/* renamed from: X.0cC */
/* loaded from: classes.dex */
public final class C13650cC implements InterfaceC13520by {
    public boolean A00;

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        if (this.A00 && (abstractC13570c4 instanceof C13620c9)) {
            C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
            try {
                BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(AnonymousClass001.A0G("/proc/pressure/memory"));
                try {
                    String[] strArr = {bufferedReaderA0E.readLine(), bufferedReaderA0E.readLine(), bufferedReaderA0E.readLine()};
                    bufferedReaderA0E.close();
                    c13620c9.A0F = strArr;
                } catch (Throwable th) {
                    bufferedReaderA0E.close();
                    throw th;
                }
            } catch (Throwable unused) {
                this.A00 = false;
            }
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "memory_pressure";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C13650cC() {
        boolean z;
        File fileA0G = AnonymousClass001.A0G("/proc/pressure/memory");
        if (fileA0G.exists()) {
            z = fileA0G.canRead();
        }
        this.A00 = z;
    }
}
