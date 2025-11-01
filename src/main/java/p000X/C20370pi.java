package p000X;

/* renamed from: X.0pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20370pi {
    public final String A00;
    public final boolean A01;

    public String toString() {
        String str = this.A01 ? "Succeeded" : "Failed";
        String str2 = this.A00;
        if (str2 == null) {
            str2 = "<none>";
        }
        return AbstractC10760Rg.A12("[Success State: ", str, " Err Msg If Present: ", str2, "]");
    }

    public C20370pi(boolean z, String str) {
        this.A01 = z;
        this.A00 = str;
    }
}
