package p000X;

import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: X.0bz */
/* loaded from: classes.dex */
public final class C13530bz implements InterfaceC13520by {
    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) throws IOException {
        String line;
        if (C13000b8.A00 == null) {
            C13000b8.A00 = new C13000b8();
        }
        try {
            BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(AnonymousClass001.A0G("/proc/self/cpuset"));
            try {
                line = bufferedReaderA0E.readLine();
                if (line == null) {
                    line = "";
                }
            } finally {
                bufferedReaderA0E.close();
            }
        } catch (IOException unused) {
            line = "error";
        }
        abstractC13570c4.A0A = line;
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "CgroupMonitor";
    }
}
