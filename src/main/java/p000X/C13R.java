package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.13R, reason: invalid class name */
/* loaded from: classes.dex */
public class C13R implements C13Q {
    public Throwable A00 = null;
    public final int A01;
    public final long A02;
    public final C14F A03;
    public final EnumC262814n A04;
    public final String A05;
    public volatile C12N A06;
    public volatile AnonymousClass130 A07;

    public void A01() {
        synchronized (this) {
            this.A00 = new TimeoutException();
        }
        if (this.A07 != null) {
            this.A07.CNA(this.A01);
        }
        if (this.A06 != null) {
            this.A06.cancel(false);
        }
    }

    public void A03(C14W c14w) {
        synchronized (this) {
            this.A00 = c14w;
        }
        if (this.A07 != null) {
            this.A07.C4S(this.A01, c14w.mError.name());
        }
        if (this.A06 != null) {
            this.A06.cancel(false);
        }
    }

    public void A00() {
        if (this.A07 != null) {
            this.A07.onSuccess(this.A01);
        }
        if (this.A06 != null) {
            this.A06.cancel(false);
        }
    }

    @Override // p000X.C13Q
    public int B3N() {
        return this.A01;
    }

    @Override // p000X.C13Q
    public void DLI(long j) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.A06 != null) {
            try {
                this.A06.get(j, TimeUnit.MILLISECONDS);
            } catch (CancellationException unused) {
            }
            synchronized (this) {
                Throwable th = this.A00;
                if (th != null) {
                    throw new ExecutionException(th);
                }
            }
        }
    }

    public C13R(C14F c14f, EnumC262814n enumC262814n, String str, int i, long j) {
        this.A03 = c14f;
        this.A05 = str;
        this.A04 = enumC262814n;
        this.A01 = i;
        this.A02 = j;
    }

    public void A02(C12N c12n) {
        C11M.A01(c12n);
        C11M.A02(AnonymousClass001.A1T(this.A06));
        this.A06 = c12n;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MqttOperation{mResponseType=");
        sbA0k.append(this.A04);
        sbA0k.append(", mOperationId=");
        sbA0k.append(this.A01);
        sbA0k.append(", mCreationTime=");
        return AnonymousClass002.A09(sbA0k, this.A02);
    }
}
