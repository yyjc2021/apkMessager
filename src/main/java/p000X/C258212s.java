package p000X;

import android.util.Pair;

/* renamed from: X.12s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C258212s extends Pair implements InterfaceC258112r {
    public static C258212s A01 = new C258212s("", "", Long.MAX_VALUE);
    public final long A00;

    public C258212s(String str, String str2, long j) {
        super(str == null ? "" : str, str2 == null ? "" : str2);
        this.A00 = j;
    }

    @Override // android.util.Pair
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MqttDeviceIdAndSecret{id=");
        sbA0k.append((String) ((Pair) this).first);
        sbA0k.append("secret=");
        sbA0k.append((String) ((Pair) this).second);
        sbA0k.append("mTimestamp=");
        return AnonymousClass002.A09(sbA0k, this.A00);
    }
}
