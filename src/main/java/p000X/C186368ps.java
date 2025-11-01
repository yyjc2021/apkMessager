package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186368ps extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f416$t;
    public final String A00;

    @NeverInline
    public C186368ps(String str, int i) {
        this.f416$t = i;
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f416$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
        }
        if (!(obj instanceof C186368ps)) {
            return false;
        }
        C186368ps c186368ps = (C186368ps) obj;
        return c186368ps.f416$t == i && C24750yX.areEqual(this.A00, c186368ps.A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 1 - this.f416$t != 0 ? super.toString() : AbstractC93764aE.A0b("OpenOfflineThreadingIdMessageMetadata(offlineThreadingId=", this.A00);
    }
}
