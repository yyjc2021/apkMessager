package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.K3o, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42335K3o implements InterfaceC44211Kst {
    public static final Map A00;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        AnonymousClass001.A1E(EnumC39814IvL.VERBOSE, mapA0w, 2);
        AnonymousClass001.A1E(EnumC39814IvL.DEBUG, mapA0w, 3);
        AnonymousClass001.A1E(EnumC39814IvL.INFO, mapA0w, 4);
        AnonymousClass001.A1E(EnumC39814IvL.WARN, mapA0w, 5);
        AnonymousClass001.A1E(EnumC39814IvL.ERROR, mapA0w, 6);
        AnonymousClass001.A1E(EnumC39814IvL.ASSERT, mapA0w, 7);
        A00 = Collections.unmodifiableMap(mapA0w);
    }

    @Override // p000X.InterfaceC44211Kst
    public void Beq(EnumC39814IvL enumC39814IvL, String str, String str2, Throwable th) {
        AbstractC93764aE.A13(enumC39814IvL, str, str2);
        if (th == null) {
            Map map = A00;
            if (map.containsKey(enumC39814IvL)) {
                Object obj = map.get(enumC39814IvL);
                C24750yX.A0F(obj);
                C18960nH.A01(AnonymousClass001.A01(obj), str, str2);
                return;
            }
            th = AnonymousClass001.A0q("Invalid log level.");
        } else if (enumC39814IvL == EnumC39814IvL.WARN) {
            C18960nH.A0I(str, str2, th);
            return;
        }
        C18960nH.A0H(str, str2, th);
    }
}
