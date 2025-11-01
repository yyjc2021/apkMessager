package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pt */
/* loaded from: classes5.dex */
public final class C186378pt extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f417$t;
    public final int A00;
    public final String A01;

    @NeverInline
    public C186378pt(String str, int i, int i2) {
        this.f417$t = i2;
        this.A01 = str;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f417$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C186378pt)) {
            return false;
        }
        C186378pt c186378pt = (C186378pt) obj;
        return c186378pt.f417$t == i && C24750yX.areEqual(this.A01, c186378pt.A01) && this.A00 == c186378pt.A00;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + this.A00;
    }

    public String toString() {
        int i = this.f417$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i != 0 ? "MultiPhotoGroupMetadata(groupId=" : "GroupedMessageSendMetadata(groupId=");
        sbA0k.append(this.A01);
        sbA0k.append(", groupSize=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
