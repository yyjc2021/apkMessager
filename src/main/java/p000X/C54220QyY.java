package p000X;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;

/* renamed from: X.QyY */
/* loaded from: classes10.dex */
public final class C54220QyY implements InterfaceC56100Rvq {

    /* renamed from: $t */
    public final int f3154$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C54220QyY(int i, Object obj, Object obj2, Object obj3) {
        this.f3154$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    @Override // p000X.InterfaceC56100Rvq
    public final void accept(Object obj) throws UnsupportedEncodingException {
        String str;
        String str2;
        C54245Qyx c54245Qyx;
        Object obj2;
        C53858QhV c53858QhV;
        C53494QKb c53494QKbA00;
        int i;
        switch (this.f3154$t) {
            case 0:
                C6O3 c6o3 = (C6O3) this.A00;
                Object obj3 = this.A01;
                Object obj4 = this.A02;
                C6K2 c6k2 = (C6K2) obj;
                C51450OtX c51450OtX = C51450OtX.$redex_init_class;
                int i2 = c6o3.A00;
                if (i2 == 4 && (c54245Qyx = c6k2.A05) != null) {
                    if (obj3 instanceof C6NL) {
                        C6NL c6nl = (C6NL) obj3;
                        long[] jArrA04 = C6N8.A04(c6nl);
                        C54245Qyx c54245Qyx2 = c6k2.A05;
                        long j = jArrA04[0];
                        long j2 = jArrA04[1];
                        long j3 = jArrA04[2];
                        boolean z = c6nl.A0U;
                        boolean z2 = c6nl.A0Q;
                        boolean z3 = c6nl.A0T;
                        boolean z4 = c6nl.A0V;
                        C139576g7 c139576g7 = c54245Qyx2.A01;
                        c139576g7.A0F = j;
                        c139576g7.A0G = j2;
                        c139576g7.A0H = j3;
                        c139576g7.A0j = z;
                        c139576g7.A0m = z2;
                        c139576g7.A0q = z3;
                        c139576g7.A0k = z4;
                        c139576g7.A06(c54245Qyx2.A00);
                        R4E r4e = c6k2.A0B;
                        if (r4e != null) {
                            r4e.A02(c6k2.A04.A0R.A0K, c6nl.A0N, c6nl.A00);
                        }
                    } else {
                        c54245Qyx.A01.A06(c54245Qyx.A00);
                    }
                }
                if (c6k2.A0D && i2 == 4 && (obj3 instanceof C6NL) && (obj4 instanceof C6NL)) {
                    C6NL c6nl2 = (C6NL) obj3;
                    C6NL c6nl3 = (C6NL) obj4;
                    if (c6k2.A04.A01()) {
                        ArrayList arrayListA03 = C6N8.A03(c6nl3);
                        if (arrayListA03 == null || arrayListA03.isEmpty() || (str = ((AbstractC54000QlN) C18N.A0p(arrayListA03)).A03.A0a) == null) {
                            str = null;
                        }
                        if (!c6nl3.A0W || str == null) {
                            return;
                        }
                        ArrayList arrayListA032 = C6N8.A03(c6nl2);
                        if (arrayListA032 == null || arrayListA032.isEmpty() || (str2 = ((AbstractC54000QlN) C18N.A0p(arrayListA032)).A03.A0a) == null) {
                            str2 = null;
                        }
                        if (c6nl2.A0W) {
                            if (str2 != null) {
                                if (c6k2.A0C.enableTextTrackWithKnownLanguage && "default".equals(str) && !"default".equals(str2)) {
                                    c6k2.A09.D4z(str2);
                                    return;
                                }
                                return;
                            }
                            AbstractC103564sq.A03("HeroService", "Hero2EventListener", "Encountered Manifest with usingASRCaptions=true but without a text adaptationSet");
                        }
                        c6k2.A09.AQg();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                C53858QhV c53858QhV2 = (C53858QhV) this.A00;
                obj2 = this.A01;
                C53494QKb c53494QKb = (C53494QKb) this.A02;
                C53863Qha c53863Qha = (C53863Qha) obj;
                if (C53863Qha.A01(c53863Qha, c53858QhV2.A01, c53858QhV2.A00)) {
                    c53858QhV = c53863Qha.A01;
                    c53494QKbA00 = C53863Qha.A00(c53494QKb);
                    i = 1;
                    break;
                } else {
                    return;
                }
            default:
                C53858QhV c53858QhV3 = (C53858QhV) this.A00;
                obj2 = this.A01;
                C53494QKb c53494QKb2 = (C53494QKb) this.A02;
                C53863Qha c53863Qha2 = (C53863Qha) obj;
                if (C53863Qha.A01(c53863Qha2, c53858QhV3.A01, c53858QhV3.A00)) {
                    c53858QhV = c53863Qha2.A01;
                    c53494QKbA00 = C53863Qha.A00(c53494QKb2);
                    i = 2;
                    break;
                } else {
                    return;
                }
        }
        C53858QhV.A01(new C54220QyY(i, c53858QhV, obj2, c53494QKbA00), c53858QhV);
    }
}
