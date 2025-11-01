package p000X;

import com.facebook.inspiration.model.InspirationEffect;
import com.facebook.inspiration.model.InspirationEffectWithSource;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QaH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53750QaH {
    public EnumC52254Piz A00;
    public InspirationEffect A01;
    public String A02;
    public Set A03;
    public boolean A04;

    public C53750QaH(InspirationEffectWithSource inspirationEffectWithSource) {
        this.A03 = AnonymousClass001.A0x();
        C2N6.A06(inspirationEffectWithSource);
        if (inspirationEffectWithSource == null) {
            throw AnonymousClass001.A0R("mCategory");
        }
        this.A02 = inspirationEffectWithSource.A02;
        this.A00 = inspirationEffectWithSource.A00;
        this.A01 = inspirationEffectWithSource.A01;
        this.A04 = inspirationEffectWithSource.A04;
        this.A03 = C18N.A0y(inspirationEffectWithSource.A03);
    }

    public C53750QaH A00(InspirationEffect inspirationEffect) {
        this.A01 = inspirationEffect;
        C2N6.A07(inspirationEffect, "inspirationEffect");
        if (!this.A03.contains("inspirationEffect")) {
            HashSet hashSetA0y = C18N.A0y(this.A03);
            this.A03 = hashSetA0y;
            hashSetA0y.add("inspirationEffect");
        }
        return this;
    }

    public void A01(EnumC52254Piz enumC52254Piz) {
        this.A00 = enumC52254Piz;
        C2N6.A07(enumC52254Piz, "effectSurface");
        if (this.A03.contains("effectSurface")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add("effectSurface");
    }

    public /* bridge */ /* synthetic */ void A02(String str) {
        this.A02 = str;
        C2N6.A07(str, "category");
    }

    public C53750QaH() {
        this.A03 = AnonymousClass001.A0x();
        this.A02 = "alpha_top";
    }
}
