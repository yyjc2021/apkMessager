package p000X;

/* renamed from: X.Psz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52764Psz {
    public int A00;
    public int A01;
    public long A02;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BleScanOperationParams{scanDurationMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", maxBeaconsPerScan=");
        sbA0k.append(this.A00);
        sbA0k.append(", scanMode=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}
