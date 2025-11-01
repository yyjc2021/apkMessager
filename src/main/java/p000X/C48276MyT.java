package p000X;

import java.util.HashMap;

/* renamed from: X.MyT, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48276MyT {
    public final HashMap A00 = AnonymousClass001.A0w();

    public final String A00(String str, String str2) {
        String strA17;
        C24750yX.A0G(str, 0);
        String strA0b = AbstractC10760Rg.A0b(str, str2, '.');
        HashMap map = this.A00;
        return (!map.containsKey(strA0b) || (strA17 = AbstractC93734aB.A17(strA0b, map)) == null) ? "" : strA17;
    }
}
