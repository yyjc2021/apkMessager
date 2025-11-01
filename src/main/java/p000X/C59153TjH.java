package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.TjH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59153TjH implements C13Q {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public AnonymousClass132 A05;
    public Integer A06;
    public String A07;
    public String A08;
    public AtomicInteger A09;
    public byte[] A0A;
    public volatile C12N A0B;

    @Override // p000X.C13Q
    public int B3N() {
        return this.A00;
    }

    @Override // p000X.C13Q
    public void DLI(long j) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            this.A0B.get(j, TimeUnit.MILLISECONDS);
            throw new TimeoutException();
        } catch (CancellationException unused) {
        }
    }
}
