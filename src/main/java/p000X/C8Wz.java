package p000X;

/* renamed from: X.8Wz, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Wz extends C0JW {
    public final C177788Wy A00;
    public final C177778Wx A01;

    public C8Wz(C177788Wy c177788Wy, C177778Wx c177778Wx) {
        this.A00 = c177788Wy;
        this.A01 = c177778Wx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8Wz) {
                C8Wz c8Wz = (C8Wz) obj;
                if (!C24750yX.areEqual(this.A00, c8Wz.A00) || !C24750yX.areEqual(this.A01, c8Wz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MerlinComponentConfig(visibilityConfig=");
        sbA0k.append(this.A00);
        sbA0k.append(", lifecycleListenerConfig=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
