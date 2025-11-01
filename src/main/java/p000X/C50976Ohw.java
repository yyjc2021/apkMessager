package p000X;

import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.Ohw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50976Ohw {
    public String A00;
    public String A01;
    public final C51009OiT A02;
    public final HashSet A04 = AnonymousClass001.A0x();
    public final HashMap A03 = AnonymousClass001.A0w();

    public C50976Ohw(C51009OiT c51009OiT) {
        this.A02 = c51009OiT;
    }

    public final int A00(String str) {
        Number numberA0j;
        if (this.A01 == null || !this.A04.contains(str)) {
            return -1;
        }
        HashMap map = this.A03;
        if (map.get(str) == null || (numberA0j = AbstractC50863Ofy.A0j(str, map)) == null) {
            return -1;
        }
        return numberA0j.intValue();
    }

    public final void A01(String str) {
        if (this.A04.contains(str)) {
            HashMap map = this.A03;
            if (map.containsKey(str)) {
                return;
            }
            AnonymousClass001.A1E(str, map, map.size());
        }
    }

    public final void A02(String str) {
        String hexString = Integer.toHexString(AbstractC17160jp.A00());
        C24750yX.A0C(hexString);
        HashSet hashSet = this.A04;
        hashSet.clear();
        this.A03.clear();
        this.A01 = hexString;
        this.A00 = str;
        AbstractC22359AkK.A1T(str, hashSet);
        A01(str);
    }
}
