package p000X;

/* renamed from: X.11Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11Q {
    public final int A00;
    public final C11L A01;
    public final Integer A02;
    public final boolean A03;

    public String toString() {
        C11L c11l = this.A01;
        String localizedMessage = c11l.A04() ? ((Throwable) c11l.A03()).getLocalizedMessage() : "None";
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NetworkState{mConnected=");
        sbA0k.append(this.A03);
        sbA0k.append(", mConnectionType=");
        sbA0k.append(C11P.A00(this.A02));
        sbA0k.append(", mNetworkType=");
        sbA0k.append(this.A00);
        sbA0k.append(", mThrowable=");
        sbA0k.append(localizedMessage);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C11Q(Integer num, Throwable th, int i, boolean z) {
        this.A03 = z;
        this.A02 = num;
        this.A00 = i;
        this.A01 = C11L.A00(th);
    }
}
