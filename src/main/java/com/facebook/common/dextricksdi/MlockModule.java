package com.facebook.common.dextricksdi;

import com.facebook.common.dextricksdi.MlockModule;
import java.util.HashMap;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.AnonymousClass456;
import p000X.C272118f;
import p000X.C4EC;
import p000X.C4K0;
import p000X.EnumC16640il;

/* loaded from: classes3.dex */
public final class MlockModule {
    public static final Map A00;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        mapA0w.put(C4K0.A03, EnumC16640il.OnCloseToDalvikHeapLimit);
        mapA0w.put(C4K0.A08, EnumC16640il.OnSystemMemoryCriticallyLowWhileAppInForeground);
        mapA0w.put(C4K0.A07, EnumC16640il.OnSystemLowMemoryWhileAppInForeground);
        mapA0w.put(C4K0.A06, EnumC16640il.OnSystemLowMemoryWhileAppInBackgroundLowSeverity);
        mapA0w.put(C4K0.A0B, EnumC16640il.OnSystemModerateMemory);
        mapA0w.put(C4K0.A04, EnumC16640il.OnJavaMemoryRed);
        mapA0w.put(C4K0.A05, EnumC16640il.OnJavaMemoryYellow);
        mapA0w.put(C4K0.A09, EnumC16640il.OnSystemMemoryRed);
        mapA0w.put(C4K0.A0A, EnumC16640il.OnSystemMemoryYellow);
        mapA0w.put(C4K0.A01, EnumC16640il.OnAddressSpaceMemoryRed);
        ((AnonymousClass456) C272118f.A01(65878)).CmS(new C4EC() { // from class: X.4W5
            @Override // p000X.C4EC
            public void DG0(C4K0 c4k0) {
                Map map = MlockModule.A00;
                int iOrdinal = (map.containsKey(c4k0) ? (EnumC16640il) map.get(c4k0) : EnumC16640il.UnsupportedType).ordinal();
                if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 7 || iOrdinal == 9) {
                    synchronized (AbstractC16650im.A01) {
                        C0HG c0hg = AbstractC16650im.A00;
                        if (c0hg != null) {
                            c0hg.A04(EnumC16780iz.LOW_MEMORY).size();
                        }
                    }
                }
            }
        });
    }
}
