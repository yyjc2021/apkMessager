package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RKF implements Comparable {
    public long A00 = -9223372036854775807L;
    public final List A01 = AnonymousClass001.A0t();

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return (this.A00 > ((RKF) obj).A00 ? 1 : (this.A00 == ((RKF) obj).A00 ? 0 : -1));
    }
}
