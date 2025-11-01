package p000X;

/* renamed from: X.Ptf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52804Ptf {
    public void A01(Throwable th) {
        if (!(this instanceof OsY)) {
            ((C51402OsZ) this).A00.A00.A04(th);
            return;
        }
        OsY osY = (OsY) this;
        try {
            osY.A00.A01(th);
        } finally {
            osY.A02.shutdown();
        }
    }

    public void A02(C52573Ppg c52573Ppg) {
        OsY osY = (OsY) this;
        try {
            osY.A00.A02(c52573Ppg);
        } finally {
            osY.A02.shutdown();
        }
    }
}
