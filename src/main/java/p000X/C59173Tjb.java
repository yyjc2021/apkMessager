package p000X;

import com.facebook.stash.core.FileStash;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Tjb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59173Tjb implements InterfaceC60200UDf, C4HA {
    public InterfaceC60200UDf A00;
    public TBD A01;
    public ScheduledExecutorService A02;

    @Override // p000X.C4HA
    public void AAQ(FileStash fileStash) {
        this.A01 = new TBD(fileStash);
    }

    @Override // p000X.InterfaceC873244m
    public boolean BYb(int i) {
        return true;
    }

    @Override // p000X.InterfaceC60200UDf
    public boolean Bav(String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60200UDf
    public void Bz6(String str, Integer num, String str2) {
        C24750yX.A0G(num, 1);
        this.A00.Bz6(str, num, str2);
    }

    @Override // p000X.InterfaceC873244m
    public void C7n(String str, int i) {
        InterfaceC60200UDf interfaceC60200UDf = this.A00;
        if (interfaceC60200UDf.Bav(str)) {
            TBD tbd = this.A01;
            if (i == 0 && tbd != null) {
                i = 1;
                if (tbd.A00.hasKey(str)) {
                    i = 2;
                }
            }
            interfaceC60200UDf.C7n(str, i);
        }
    }

    @Override // p000X.InterfaceC873244m
    public void C9b(String str, int i) {
        this.A00.C9b(str, i);
        TBD tbd = this.A01;
        if (tbd != null) {
            this.A02.schedule(new RunnableC59701Tvn(tbd, this, str), 30L, TimeUnit.SECONDS);
        }
    }

    @Override // p000X.InterfaceC873244m
    public void CP3(int i, int i2, String str) {
        this.A00.CP3(i, i2, str);
    }
}
