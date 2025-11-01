package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.7rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167207rt extends C0JW {
    public final PlayerOrigin A00;
    public final String A01;

    public C167207rt(PlayerOrigin playerOrigin, String str) {
        C24750yX.A0G(playerOrigin, 2);
        this.A01 = str;
        this.A00 = playerOrigin;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C167207rt) {
                C167207rt c167207rt = (C167207rt) obj;
                if (!C24750yX.areEqual(this.A01, c167207rt.A01) || !C24750yX.areEqual(this.A00, c167207rt.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.A01);
        sb.append('_');
        sb.append(this.A00);
        return sb.toString();
    }
}
