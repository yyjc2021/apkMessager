package com.facebook.dogfoodingassistant.bottomsheet;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import p000X.C1279360w;
import p000X.C1281561t;
import p000X.C139956go;
import p000X.C152567Br;
import p000X.C24750yX;
import p000X.C34869Ggk;
import p000X.C4XT;
import p000X.EnumC680238d;
import p000X.FEX;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class DogfoodingAssistantSessionDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A00;
    public FEX A01;
    public C1279360w A02;

    public static DogfoodingAssistantSessionDataFetch create(C1279360w c1279360w, FEX fex) {
        DogfoodingAssistantSessionDataFetch dogfoodingAssistantSessionDataFetch = new DogfoodingAssistantSessionDataFetch();
        dogfoodingAssistantSessionDataFetch.A02 = c1279360w;
        dogfoodingAssistantSessionDataFetch.A00 = fex.A00;
        dogfoodingAssistantSessionDataFetch.A01 = fex;
        return dogfoodingAssistantSessionDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A02;
        String str = this.A00;
        C24750yX.A0G(str, 1);
        C34869Ggk c34869Ggk = new C34869Ggk();
        c34869Ggk.A01.A06("id", str);
        C152567Br c152567Br = new C152567Br(null, c34869Ggk);
        c152567Br.A01(60L);
        return C1281561t.A01(c1279360w, C139956go.A01(c1279360w, c152567Br));
    }
}
