package p000X;

import java.util.UUID;

/* renamed from: X.J9c */
/* loaded from: classes8.dex */
public final class C40307J9c {
    public AbstractC57230SjH A00;
    public UUID A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40307J9c) {
                C40307J9c c40307J9c = (C40307J9c) obj;
                if (!C24750yX.areEqual(this.A01, c40307J9c.A01) || !C24750yX.areEqual(this.A00, c40307J9c.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LinkedDeviceConnectionStatus(uuid=");
        sbA0k.append(this.A01);
        sbA0k.append(", connectionStatus=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
