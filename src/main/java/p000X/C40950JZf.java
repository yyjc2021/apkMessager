package p000X;

import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40950JZf {
    public final EnumC39759IuS A00;
    public final C40951JZg A01;
    public final Object A02;
    public final String A03;
    public final List A04;
    public final List A05 = AnonymousClass001.A0t();
    public final Set A06;

    public C40950JZf(EnumC39759IuS enumC39759IuS) {
        this.A00 = enumC39759IuS;
        int iOrdinal = enumC39759IuS.ordinal();
        this.A03 = iOrdinal != 0 ? "fx_linkage_cache_switcher" : "fx_linkage_cache";
        this.A04 = iOrdinal != 0 ? AbstractC16250gj.A1H(EnumC39759IuS.A02, EnumC39759IuS.A03) : C24750yX.A07(EnumC39759IuS.A02);
        this.A02 = iOrdinal != 0 ? OQQ.A00 : C44047Kpj.A00;
        this.A06 = ECG.A18(iOrdinal != 0 ? new String[]{"FACEBOOK", "INSTAGRAM"} : new String[]{"FACEBOOK", "INSTAGRAM", "META_AI", "THREADS"});
        C40951JZg c40951JZg = new C40951JZg();
        c40951JZg.A00 = "";
        c40951JZg.A03 = "";
        c40951JZg.A02 = "";
        c40951JZg.A04 = "";
        c40951JZg.A06 = "";
        c40951JZg.A05 = "";
        c40951JZg.A01 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c40951JZg;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C40950JZf) && this.A00 == ((C40950JZf) obj).A00);
    }

    public int hashCode() {
        return ((((C18N.A06(this.A00) + 144) * 31) + 1231) * 31) + 1231;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxClientCacheBaseConfig(useCase=");
        sbA0k.append(this.A00);
        sbA0k.append(", cacheTtlInHours=");
        sbA0k.append(144);
        sbA0k.append(", cacheToDisk=");
        sbA0k.append(true);
        sbA0k.append(", runOnAppStart=");
        return AbstractC36440HSv.A0i(sbA0k, true);
    }
}
