package com.facebook.bloks.facebook.data;

import p000X.AbstractC22352AkD;
import p000X.AbstractC84903x6;
import p000X.AnonymousClass001;
import p000X.C1279360w;
import p000X.C152567Br;
import p000X.C4XT;
import p000X.C58472je;
import p000X.C64352vo;
import p000X.FEQ;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class BloksDataFetch extends C4XT {
    public static BloksDataFetch create(C1279360w c1279360w, FEQ feq) {
        throw AnonymousClass001.A0R("appId");
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(8);
        c58472jeA0H.A0A("app_id", null);
        c58472jeA0H.A0A("bloks_versioning_id", null);
        C64352vo c64352voA00 = C64352vo.A00(5);
        c64352voA00.A02(c58472jeA0H, "params");
        c64352voA00.A02(AbstractC84903x6.A00(), "nt_context");
        new C152567Br(c64352voA00, null);
        throw AnonymousClass001.A0R("mDataFetchProps");
    }
}
