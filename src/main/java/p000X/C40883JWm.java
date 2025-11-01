package p000X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.JWm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40883JWm {
    public EnumC46672MKy A00;
    public String A02;
    public Set A03 = AnonymousClass001.A0x();
    public String A01 = "";

    public void A00(EnumC46672MKy enumC46672MKy) {
        this.A00 = enumC46672MKy;
        C2N6.A07(enumC46672MKy, "type");
        if (this.A03.contains("type")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A03);
        this.A03 = hashSet;
        hashSet.add("type");
    }
}
