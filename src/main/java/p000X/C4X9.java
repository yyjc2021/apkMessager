package p000X;

import com.google.android.gms.wearable.Channel;

/* renamed from: X.4X9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4X9 implements OYI {
    public C4VD A00;

    @Override // p000X.OYI
    public final void Bu5(Channel channel) {
        C1ZW.A03(channel, "channel must not be null");
    }

    @Override // p000X.OYI
    public final void Bu7(Channel channel) {
        C1ZW.A03(channel, "channel must not be null");
    }

    @Override // p000X.OYI
    public final void C9Z(Channel channel) {
        C1ZW.A03(channel, "channel must not be null");
    }

    @Override // p000X.OYI
    public final void CIs(Channel channel) {
        C1ZW.A03(channel, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((C4X9) obj).A00);
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
