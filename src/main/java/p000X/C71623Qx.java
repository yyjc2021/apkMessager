package p000X;

import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71623Qx implements InterfaceC88784By {
    public InterfaceC90384Js A00;
    public C4KP A01;
    public C2DU A02;
    public C2EG A03;
    public InterfaceC88784By A04;

    public static void A00(InterfaceC90034Hy interfaceC90034Hy, C2CF c2cf, InterfaceC877346o interfaceC877346o, C71623Qx c71623Qx, C4Hb c4Hb) {
        InterfaceC90384Js interfaceC90384Js = c71623Qx.A00;
        C2EG c2eg = c71623Qx.A03;
        C2DU c2du = c71623Qx.A02;
        C2CD c2cd = ((C46J) c4Hb).A07;
        boolean zA1O = AnonymousClass001.A1O(c2cd.A00 & 32);
        C32V c32v = new C32V(interfaceC877346o);
        c32v.A01 = interfaceC90384Js;
        c32v.A00 = interfaceC90034Hy;
        c32v.A04 = c2eg;
        c32v.A03 = c2du;
        c32v.A02 = c2cf;
        c32v.A06 = zA1O;
        c32v.A05 = c2cd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c71623Qx.A04.CjS(c32v, c4Hb);
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        C2CD c2cd = c46j.A07;
        int i = c2cd.A00;
        boolean zA1O = AnonymousClass001.A1O(i & 16);
        boolean zA1O2 = AnonymousClass001.A1O(i & 32);
        if (!zA1O && !zA1O2) {
            this.A04.CjS(interfaceC877346o, c4Hb);
            return;
        }
        final InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        interfaceC90394Jt.CMi(c4Hb, "PartialDiskCacheProducer");
        final InterfaceC90034Hy interfaceC90034HyAm1 = this.A01.Am1(c2cd.A05.buildUpon().appendQueryParameter("fresco_partial", "true").build(), c2cd, c46j.A08);
        if (!zA1O) {
            interfaceC90394Jt.CMg(c4Hb, "PartialDiskCacheProducer", !interfaceC90394Jt.Crj(c4Hb, "PartialDiskCacheProducer") ? null : C52792Wy.A00("cached_value_found", String.valueOf(false)));
            A00(interfaceC90034HyAm1, null, interfaceC877346o, this, c4Hb);
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C4K8 c4k8 = (C4K8) this.A00.get();
        C52292Tj c52292TjA00 = AbstractC53002Ya.A00(c4k8.BEQ(), c4k8.Axj(), c2cd, c4k8.Akw());
        if (c52292TjA00 == null) {
            interfaceC90394Jt.CMe(c4Hb, "PartialDiskCacheProducer", C62182ro.A00(c2cd), null);
            A00(interfaceC90034HyAm1, null, interfaceC877346o, this, c4Hb);
        } else {
            c52292TjA00.A05(interfaceC90034HyAm1, atomicBoolean).A05(new InterfaceC75533dD() { // from class: X.3NT
                @Override // p000X.InterfaceC75533dD
                public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
                    Map mapUnmodifiableMap;
                    C2CD c2cdA04;
                    if (c53032Yd.A08() || (c53032Yd.A09() && (c53032Yd.A06() instanceof CancellationException))) {
                        interfaceC90394Jt.CMc(c4Hb, "PartialDiskCacheProducer");
                        interfaceC877346o.BtI();
                        return null;
                    }
                    if (c53032Yd.A09()) {
                        InterfaceC90394Jt interfaceC90394Jt2 = interfaceC90394Jt;
                        C4Hb c4Hb2 = c4Hb;
                        interfaceC90394Jt2.CMe(c4Hb2, "PartialDiskCacheProducer", c53032Yd.A06(), null);
                        C71623Qx.A00(interfaceC90034HyAm1, null, interfaceC877346o, this, c4Hb2);
                        return null;
                    }
                    C2CF c2cf = (C2CF) c53032Yd.A07();
                    InterfaceC90394Jt interfaceC90394Jt3 = interfaceC90394Jt;
                    C4Hb c4Hb3 = c4Hb;
                    if (c2cf == null) {
                        interfaceC90394Jt3.CMg(c4Hb3, "PartialDiskCacheProducer", !interfaceC90394Jt3.Crj(c4Hb3, "PartialDiskCacheProducer") ? null : C52792Wy.A00("cached_value_found", String.valueOf(false)));
                        C71623Qx.A00(interfaceC90034HyAm1, c2cf, interfaceC877346o, this, c4Hb3);
                        return null;
                    }
                    int iA05 = c2cf.A05();
                    if (interfaceC90394Jt3.Crj(c4Hb3, "PartialDiskCacheProducer")) {
                        String strValueOf = String.valueOf(true);
                        String strValueOf2 = String.valueOf(iA05);
                        HashMap map = new HashMap(2);
                        map.put("cached_value_found", strValueOf);
                        map.put("encodedImageSize", strValueOf2);
                        mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    } else {
                        mapUnmodifiableMap = null;
                    }
                    interfaceC90394Jt3.CMg(c4Hb3, "PartialDiskCacheProducer", mapUnmodifiableMap);
                    int iA052 = c2cf.A05() - 1;
                    C18N.A1T(C18O.A1T(iA052));
                    C3La c3La = new C3La();
                    c3La.A00 = 0;
                    c3La.A01 = iA052;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2cf.A08 = c3La;
                    int iA053 = c2cf.A05();
                    C2CD c2cd2 = ((C46J) c4Hb3).A07;
                    C3La c3La2 = c2cd2.A06;
                    if (c3La2 != null && 0 <= c3La2.A00 && c3La2.A01 <= c3La.A01) {
                        c4Hb3.CkD("disk", E2eeLoggingConstants.PARTIAL_FAIL);
                        interfaceC90394Jt3.Cbu(c4Hb3, "PartialDiskCacheProducer", true);
                        interfaceC877346o.CHQ(c2cf, 9);
                        return null;
                    }
                    InterfaceC877346o interfaceC877346o2 = interfaceC877346o;
                    interfaceC877346o2.CHQ(c2cf, 8);
                    C2F8 c2f8A02 = C2F8.A02(c2cd2);
                    int i2 = iA053 - 1;
                    C18N.A1T(C18O.A1S(i2));
                    C3La c3La3 = new C3La();
                    c3La3.A00 = i2;
                    c3La3.A01 = Integer.MAX_VALUE;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2f8A02.A03 = c3La3;
                    if (c2cd2 instanceof C2L1) {
                        C2L1 c2l1 = (C2L1) c2cd2;
                        c2cdA04 = new C2L1(c2l1.A00, c2l1.A02, c2l1.A01, EnumC49252Fb.DYNAMIC, c2f8A02, c2l1.A03, c2l1.A04, c2l1.A05);
                    } else {
                        c2cdA04 = c2f8A02.A04();
                    }
                    C71623Qx.A00(interfaceC90034HyAm1, c2cf, interfaceC877346o2, this, new C50602Ku(c4Hb3, c2cdA04));
                    return null;
                }
            });
            c4Hb.A5V(new C64472w1(this, atomicBoolean, 3));
        }
    }
}
