package p000X;

import java.util.Arrays;

/* renamed from: X.9xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209279xH {
    public final int A00;
    public final C8I3 A01;

    public C209279xH(C8I3 c8i3, int i) {
        this.A01 = c8i3;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C209279xH) {
            if (obj != this) {
                C209279xH c209279xH = (C209279xH) obj;
                if (this.A01 != c209279xH.A01 || this.A00 != c209279xH.A00) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1a(this.A01, this.A00));
    }
}
