package p000X;

/* renamed from: X.1Bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C27901Bl {
    public static C27901Bl A02;
    public final boolean A00;
    public final boolean A01;

    public C27901Bl(boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
    }

    public static synchronized C27901Bl A00(C02P c02p) {
        C27901Bl c27901Bl;
        c27901Bl = A02;
        if (c27901Bl == null) {
            c27901Bl = c02p == C02P.A0D ? new C27901Bl(true, true) : new C27901Bl(false, false);
            A02 = c27901Bl;
        }
        return c27901Bl;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LightweightAppChoreographerConfig{enabled=");
        sbA0k.append(this.A00);
        sbA0k.append(", tasks=");
        sbA0k.append(-1);
        sbA0k.append(", fixInitialLoadComplete=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}
