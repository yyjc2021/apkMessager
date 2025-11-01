package com.facebook.bloks.messenger.hosting.screens;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.HashMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC84903x6;
import p000X.AnonymousClass001;
import p000X.AnonymousClass497;
import p000X.C0RG;
import p000X.C1279360w;
import p000X.C1281561t;
import p000X.C139956go;
import p000X.C152567Br;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C36792HdM;
import p000X.C4XT;
import p000X.C53582a8;
import p000X.C58472je;
import p000X.C64352vo;
import p000X.ENY;
import p000X.EnumC680238d;
import p000X.InterfaceC164817mo;
import p000X.LDT;
import p000X.S21;

/* loaded from: classes4.dex */
public final class MSGBloksScreenDataFetch extends C4XT {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HashMap A02;
    public ENY A03;
    public C1279360w A04;

    public static MSGBloksScreenDataFetch create(C1279360w c1279360w, ENY eny) {
        MSGBloksScreenDataFetch mSGBloksScreenDataFetch = new MSGBloksScreenDataFetch();
        mSGBloksScreenDataFetch.A04 = c1279360w;
        mSGBloksScreenDataFetch.A01 = eny.A01;
        mSGBloksScreenDataFetch.A00 = eny.A00;
        mSGBloksScreenDataFetch.A02 = eny.A03;
        mSGBloksScreenDataFetch.A03 = eny;
        return mSGBloksScreenDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A04;
        String str = this.A01;
        HashMap map = this.A02;
        long j = this.A00;
        C24750yX.A0G(c1279360w, 0);
        if (str == null || str.length() == 0) {
            throw AnonymousClass001.A0L("AppId cannot be unavailable");
        }
        boolean zBRa = ((AnonymousClass497) C272118f.A01(65648)).BRa();
        C58472je c58472je = new C58472je(8);
        c58472je.A0A("app_id", str);
        c58472je.A0A("bloks_versioning_id", "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093");
        if (map != null) {
            c58472je.A0A("params", LDT.A01(map));
        }
        C64352vo c64352vo = new C64352vo(5);
        c64352vo.A02(c58472je, "params");
        c64352vo.A02(AbstractC84903x6.A00(), "nt_context");
        C152567Br c152567Br = new C152567Br(c64352vo, null);
        c152567Br.A01(j);
        c152567Br.A00 = j;
        c152567Br.A0B = false;
        if (!zBRa) {
            c152567Br.A08 = C0RG.A01;
        }
        c152567Br.A05 = new C53582a8(453586272481763L);
        c152567Br.A09 = AbstractC10760Rg.A0b(c64352vo.A08, str, '-');
        return S21.A01(C1281561t.A02(c1279360w, C139956go.A01(c1279360w, c152567Br), "screen_query"), c1279360w, new C36792HdM(c1279360w));
    }
}
