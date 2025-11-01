package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class Qy9 implements InterfaceC164057lV {
    public List A00;

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ void Chk(C132536Lg c132536Lg) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((Qy9) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SlowMotion: segments=");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
