package com.facebook.bloks.facebook.data;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.HashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.C104284ub;
import p000X.C1279360w;
import p000X.C1281561t;
import p000X.C139956go;
import p000X.C152567Br;
import p000X.C42680KGy;
import p000X.C4XT;
import p000X.C53582a8;
import p000X.C58472je;
import p000X.C64352vo;
import p000X.EnumC680238d;
import p000X.FEd;
import p000X.InterfaceC164817mo;
import p000X.LDT;
import p000X.S21;

/* loaded from: classes7.dex */
public final class BloksActionDataFetch extends C4XT {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HashMap A04;
    public FEd A05;
    public C1279360w A06;

    public static BloksActionDataFetch create(C1279360w c1279360w, FEd fEd) {
        BloksActionDataFetch bloksActionDataFetch = new BloksActionDataFetch();
        bloksActionDataFetch.A06 = c1279360w;
        bloksActionDataFetch.A02 = fEd.A02;
        bloksActionDataFetch.A04 = fEd.A04;
        bloksActionDataFetch.A00 = fEd.A00;
        bloksActionDataFetch.A01 = fEd.A01;
        bloksActionDataFetch.A03 = fEd.A03;
        bloksActionDataFetch.A05 = fEd;
        return bloksActionDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A06;
        String str = this.A03;
        String str2 = this.A02;
        HashMap map = this.A04;
        long j = this.A00;
        long j2 = this.A01;
        C104284ub c104284ub = (C104284ub) AbstractC272018e.A05(49419);
        C64352vo c64352voA00 = C64352vo.A00(4);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(8);
        c58472jeA0H.A0A("app_id", str2);
        c58472jeA0H.A0A("bloks_versioning_id", str);
        if (map != null) {
            c58472jeA0H.A0A("params", LDT.A01(map));
        }
        c64352voA00.A02(c58472jeA0H, "params");
        C152567Br c152567Br = new C152567Br(c64352voA00, null);
        c152567Br.A01(j);
        c152567Br.A00 = j2;
        c152567Br.A05 = new C53582a8(305674757130471L);
        c152567Br.A09 = AbstractC10760Rg.A0k(c64352voA00.A08, "-", str2);
        return S21.A01(C1281561t.A01(c1279360w, C139956go.A01(c1279360w, c152567Br)), c1279360w, new C42680KGy(c104284ub, c1279360w));
    }
}
