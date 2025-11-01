package p000X;

import java.util.List;

/* renamed from: X.HfO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36914HfO {
    public final int A00;
    public final String A01;
    public final List A02;

    public C36914HfO(String str, List list, int i) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = i;
        this.A02 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36914HfO) {
                C36914HfO c36914HfO = (C36914HfO) obj;
                if (!C24750yX.areEqual(this.A01, c36914HfO.A01) || this.A00 != c36914HfO.A00 || !C24750yX.areEqual(this.A02, c36914HfO.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (AbstractC93734aB.A03(this.A01) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AsyncComponentContainerTargetInfo(serverId=");
        sbA0k.append(this.A01);
        sbA0k.append(", clientId=");
        sbA0k.append(this.A00);
        sbA0k.append(", keyPath=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
