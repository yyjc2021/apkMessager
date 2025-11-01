package p000X;

import android.net.Uri;
import android.os.StrictMode;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.2DT */
/* loaded from: classes2.dex */
public final class C2DT {
    public final InterfaceC90384Js A00;
    public final InterfaceC90384Js A01;
    public final C4KP A02;
    public final InterfaceC88864Cj A03;
    public final InterfaceC88864Cj A04;
    public final C44S A05;
    public final C2F9 A06;
    public final AtomicLong A07;
    public final InterfaceC90384Js A08;
    public final InterfaceC90384Js A09;
    public final C2FC A0A;
    public final AnonymousClass446 A0B;
    public final InterfaceC90054Ia A0C;
    public final InterfaceC90594Kq A0D;
    public static final CancellationException A0G = new CancellationException("Prefetching is not enabled");
    public static final CancellationException A0F = new CancellationException("ImageRequest is null");
    public static final CancellationException A0E = new CancellationException("Modified URL is null");

    public C2DT(InterfaceC90384Js interfaceC90384Js, InterfaceC90384Js interfaceC90384Js2, InterfaceC90384Js interfaceC90384Js3, InterfaceC90384Js interfaceC90384Js4, C2FC c2fc, C4KP c4kp, InterfaceC88864Cj interfaceC88864Cj, InterfaceC88864Cj interfaceC88864Cj2, C44S c44s, C2F9 c2f9, InterfaceC90594Kq interfaceC90594Kq, Set set, Set set2) {
        C24750yX.A0G(c2f9, 1);
        C24750yX.A0G(set, 2);
        C24750yX.A0G(set2, 3);
        C24750yX.A0G(interfaceC90384Js, 4);
        C24750yX.A0G(interfaceC90384Js2, 7);
        C24750yX.A0G(c4kp, 8);
        C24750yX.A0G(interfaceC90384Js3, 10);
        this.A06 = c2f9;
        this.A08 = interfaceC90384Js;
        this.A00 = interfaceC90384Js2;
        this.A0C = new C2FD(set);
        this.A0B = new AnonymousClass446(set2) { // from class: X.2FL
            public final List A00;

            public C2FL(Set set22) {
                ArrayList arrayList = new ArrayList(set22.size());
                this.A00 = arrayList;
                AbstractC12100Xa.A13(set22, arrayList);
            }

            @NeverInline
            public static void A00(String str, Throwable th) {
                AbstractC17300kB.A08("ForwardingRequestListener2", AbstractC10760Rg.A0Z("InternalListener exception in ", str), th);
            }

            @Override // p000X.InterfaceC90394Jt
            public void CMa(C4Hb c4Hb) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC90394Jt) it.next()).CMa(c4Hb);
                    } catch (Exception e) {
                        A00("onIntermediateChunkStart", e);
                    }
                }
            }

            @Override // p000X.InterfaceC90394Jt
            public void CMc(C4Hb c4Hb, String str) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC90394Jt) it.next()).CMc(c4Hb, str);
                    } catch (Exception e) {
                        A00("onProducerFinishWithCancellation", e);
                    }
                }
            }

            @Override // p000X.InterfaceC90394Jt
            public void CMe(C4Hb c4Hb, String str, Throwable th, Map map) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC90394Jt) it.next()).CMe(c4Hb, str, th, map);
                    } catch (Exception e) {
                        A00("onProducerFinishWithFailure", e);
                    }
                }
            }

            @Override // p000X.InterfaceC90394Jt
            public void CMg(C4Hb c4Hb, String str, Map map) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC90394Jt) it.next()).CMg(c4Hb, str, map);
                    } catch (Exception e) {
                        A00("onProducerFinishWithSuccess", e);
                    }
                }
            }

            @Override // p000X.InterfaceC90394Jt
            public void CMi(C4Hb c4Hb, String str) {
                C24750yX.A0G(c4Hb, 0);
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC90394Jt) it.next()).CMi(c4Hb, str);
                    } catch (Exception e) {
                        A00("onProducerStart", e);
                    }
                }
            }

            @Override // p000X.AnonymousClass446
            public void CPY(C4Hb c4Hb) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((AnonymousClass446) it.next()).CPY(c4Hb);
                    } catch (Exception e) {
                        A00("onRequestCancellation", e);
                    }
                }
            }

            @Override // p000X.AnonymousClass446
            public void CPk(C4Hb c4Hb, Throwable th) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((AnonymousClass446) it.next()).CPk(c4Hb, th);
                    } catch (Exception e) {
                        A00("onRequestFailure", e);
                    }
                }
            }

            @Override // p000X.AnonymousClass446
            public void CPr(C4Hb c4Hb) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((AnonymousClass446) it.next()).CPr(c4Hb);
                    } catch (Exception e) {
                        A00("onRequestStart", e);
                    }
                }
            }

            @Override // p000X.AnonymousClass446
            public void CPt(C4Hb c4Hb) {
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((AnonymousClass446) it.next()).CPt(c4Hb);
                    } catch (Exception e) {
                        AbstractC17300kB.A08("ForwardingRequestListener2", AbstractC10760Rg.A0Z("InternalListener exception in ", "onRequestSuccess"), e);
                    }
                }
            }

            @Override // p000X.InterfaceC90394Jt
            public void Cbu(C4Hb c4Hb, String str, boolean z) {
                C24750yX.A0G(c4Hb, 0);
                Iterator it = this.A00.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC90394Jt) it.next()).Cbu(c4Hb, str, z);
                    } catch (Exception e) {
                        A00("onProducerFinishWithSuccess", e);
                    }
                }
            }

            @Override // p000X.InterfaceC90394Jt
            public boolean Crj(C4Hb c4Hb, String str) {
                C24750yX.A0G(c4Hb, 0);
                List list = this.A00;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC90394Jt) it.next()).Crj(c4Hb, str)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        };
        this.A07 = new AtomicLong();
        this.A03 = interfaceC88864Cj;
        this.A04 = interfaceC88864Cj2;
        this.A02 = c4kp;
        this.A0D = interfaceC90594Kq;
        this.A09 = interfaceC90384Js3;
        this.A01 = interfaceC90384Js4;
        this.A0A = c2fc;
        this.A05 = c44s;
    }

    private final AbstractC29761Kr A00(EnumC49262Fc enumC49262Fc, InterfaceC90054Ia interfaceC90054Ia, InterfaceC88784By interfaceC88784By, EnumC49242Fa enumC49242Fa, C2CD c2cd, Object obj) {
        C2CD c2cdA04 = c2cd;
        C50592Kt c50592Kt = new C50592Kt(this.A0B, A05(interfaceC90054Ia, c2cdA04));
        Uri uri = c2cdA04.A05;
        C24750yX.A0C(uri);
        Uri uriBkT = C2CW.A00.BkT(uri, obj);
        if (uriBkT == null) {
            return AbstractC29761Kr.A00(A0E);
        }
        if (!uri.equals(uriBkT)) {
            C2F8 c2f8A02 = C2F8.A02(c2cdA04);
            c2f8A02.A02 = uriBkT;
            c2cdA04 = c2f8A02.A04();
        }
        try {
            EnumC49242Fa enumC49242Fa2 = c2cdA04.A0E;
            if (enumC49242Fa2.mValue <= enumC49242Fa.mValue) {
                enumC49242Fa2 = enumC49242Fa;
            }
            String strValueOf = String.valueOf(this.A07.getAndIncrement());
            C44S c44s = this.A05;
            c44s.AnL();
            C50602Ku c50602Ku = new C50602Ku(enumC49262Fc, c44s, c50592Kt, enumC49242Fa2, c2cdA04, obj, strValueOf, null, true, false);
            C24750yX.A0G(interfaceC88784By, 0);
            return new C93864aP(c50592Kt, interfaceC88784By, c50602Ku);
        } catch (Exception e) {
            return AbstractC29761Kr.A00(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC29761Kr A01(C2DT c2dt, InterfaceC90054Ia interfaceC90054Ia, InterfaceC88784By interfaceC88784By, EnumC49242Fa enumC49242Fa, C2CD c2cd, Object obj, String str, Map map) {
        AbstractC29761Kr c113515Ue;
        EnumC49242Fa enumC49242Fa2;
        String strValueOf;
        if (C2B6.A00().Bc3()) {
            C2B6.A03("ImagePipeline#submitFetchRequest");
            try {
                C50592Kt c50592Kt = new C50592Kt(c2dt.A0B, c2dt.A05(interfaceC90054Ia, c2cd));
                try {
                    enumC49242Fa2 = c2cd.A0E;
                    if (enumC49242Fa2.mValue <= enumC49242Fa.mValue) {
                        enumC49242Fa2 = enumC49242Fa;
                    }
                    strValueOf = String.valueOf(c2dt.A07.getAndIncrement());
                } catch (Exception e) {
                    c113515Ue = new C113515Ue();
                    c113515Ue.A07(e);
                }
                if (!c2cd.A0L) {
                    boolean z = C0CP.A04(c2cd.A05) ? false : true;
                    C50602Ku c50602Ku = new C50602Ku(c2cd.A08, c2dt.A05, c50592Kt, enumC49242Fa2, c2cd, obj, strValueOf, str, false, z);
                    c50602Ku.Ck5(map);
                    if (C2B6.A04()) {
                        C2B6.A03("CloseableProducerToDataSourceAdapter#create");
                    }
                    c113515Ue = new C50622Kx(c50592Kt, interfaceC88784By, c50602Ku);
                    C2B6.A01();
                }
            } finally {
                C2B6.A02();
            }
        } else {
            C50592Kt c50592Kt2 = new C50592Kt(c2dt.A0B, c2dt.A05(interfaceC90054Ia, c2cd));
            try {
                EnumC49242Fa enumC49242Fa3 = c2cd.A0E;
                if (enumC49242Fa3.mValue <= enumC49242Fa.mValue) {
                    enumC49242Fa3 = enumC49242Fa;
                }
                String strValueOf2 = String.valueOf(c2dt.A07.getAndIncrement());
                if (!c2cd.A0L) {
                    boolean z2 = C0CP.A04(c2cd.A05) ? false : true;
                    C50602Ku c50602Ku2 = new C50602Ku(c2cd.A08, c2dt.A05, c50592Kt2, enumC49242Fa3, c2cd, obj, strValueOf2, str, false, z2);
                    c50602Ku2.Ck5(map);
                    if (C2B6.A00().Bc3()) {
                        C2B6.A03("CloseableProducerToDataSourceAdapter#create");
                    }
                    c113515Ue = new C50622Kx(c50592Kt2, interfaceC88784By, c50602Ku2);
                    if (C2B6.A00().Bc3()) {
                        return c113515Ue;
                    }
                }
            } catch (Exception e2) {
                return AbstractC29761Kr.A00(e2);
            }
        }
        return c113515Ue;
    }

    public static final C4AG A02(EnumC49262Fc enumC49262Fc, C2DT c2dt, InterfaceC90054Ia interfaceC90054Ia, C2CD c2cd, Object obj) {
        AbstractC29761Kr c113515Ue;
        InterfaceC88784By interfaceC88784ByA0B;
        InterfaceC88784By interfaceC88784ByA0B2;
        if (!C2B6.A00().Bc3()) {
            if (!((Boolean) c2dt.A08.get()).booleanValue()) {
                return AbstractC29761Kr.A00(A0G);
            }
            try {
                if (c2dt.A05.AnL().A0K && c2dt.A0J(c2cd)) {
                    C7AT c7at = C7AT.A00;
                    C24750yX.A0C(c7at);
                    return c7at;
                }
                if (c2cd == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Boolean bool = c2cd.A0G;
                if (bool != null) {
                    interfaceC88784ByA0B2 = !bool.booleanValue() ? c2dt.A06.A0B(c2cd) : c2dt.A06.A09(c2cd);
                } else {
                    Object obj2 = c2dt.A09.get();
                    C24750yX.A0C(obj2);
                    if (((Boolean) obj2).booleanValue()) {
                    }
                }
                return c2dt.A00(enumC49262Fc, interfaceC90054Ia, interfaceC88784ByA0B2, EnumC49242Fa.FULL_FETCH, c2cd, obj);
            } catch (Exception e) {
                return AbstractC29761Kr.A00(e);
            }
        }
        C2B6.A03("ImagePipeline#prefetchToBitmapCache");
        try {
            if (C18P.A1U(c2dt.A08)) {
                try {
                    if (c2dt.A05.AnL().A0K && c2dt.A0J(c2cd)) {
                        c113515Ue = C7AT.A00;
                        C24750yX.A0C(c113515Ue);
                    } else {
                        if (c2cd == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Boolean bool2 = c2cd.A0G;
                        if (bool2 != null) {
                            interfaceC88784ByA0B = !bool2.booleanValue() ? c2dt.A06.A0B(c2cd) : c2dt.A06.A09(c2cd);
                        } else {
                            Object obj3 = c2dt.A09.get();
                            C24750yX.A0C(obj3);
                            if (AnonymousClass001.A1U(obj3)) {
                            }
                        }
                        c113515Ue = c2dt.A00(enumC49262Fc, interfaceC90054Ia, interfaceC88784ByA0B, EnumC49242Fa.FULL_FETCH, c2cd, obj);
                    }
                } catch (Exception e2) {
                    e = e2;
                    c113515Ue = new C113515Ue();
                }
                return c113515Ue;
            }
            e = A0G;
            c113515Ue = new C113515Ue();
            c113515Ue.A07(e);
            return c113515Ue;
        } finally {
            C2B6.A02();
        }
    }

    public static final C4AG A03(EnumC49262Fc enumC49262Fc, C2DT c2dt, InterfaceC90054Ia interfaceC90054Ia, C2CD c2cd, Object obj) {
        Throwable thA0R;
        if (!((Boolean) c2dt.A08.get()).booleanValue()) {
            thA0R = A0G;
        } else {
            if (c2cd != null) {
                try {
                    return c2dt.A00(enumC49262Fc, interfaceC90054Ia, c2dt.A06.A0B(c2cd), EnumC49242Fa.FULL_FETCH, c2cd, obj);
                } catch (Exception e) {
                    return AbstractC29761Kr.A00(e);
                }
            }
            thA0R = AnonymousClass001.A0R("imageRequest is null");
        }
        return AbstractC29761Kr.A00(thA0R);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x009f A[Catch: Exception -> 0x00ac, all -> 0x00b7, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ac, blocks: (B:83:0x0071, B:85:0x007b, B:87:0x008f, B:89:0x0094, B:91:0x009b, B:92:0x009e, B:93:0x009f), top: B:103:0x0071, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4AG A04(EnumC49262Fc enumC49262Fc, C2DT c2dt, InterfaceC90054Ia interfaceC90054Ia, C2CD c2cd, Object obj) {
        AbstractC29761Kr c113515Ue;
        if (!C2B6.A04()) {
            if (!C18P.A1U(c2dt.A08)) {
                return AbstractC29761Kr.A00(A0G);
            }
            try {
                if (c2dt.A05.AnL().A0K) {
                    InterfaceC90034Hy interfaceC90034HyAm0 = c2dt.A02.Am0(c2cd, null);
                    InterfaceC88864Cj interfaceC88864Cj = c2dt.A04;
                    C24750yX.A0F(interfaceC90034HyAm0);
                    try {
                        if (C2D2.A06(interfaceC88864Cj.AW5(interfaceC90034HyAm0))) {
                            C7AT c7at = C7AT.A00;
                            C24750yX.A0C(c7at);
                            return c7at;
                        }
                    } finally {
                    }
                }
                return c2dt.A00(enumC49262Fc, interfaceC90054Ia, c2dt.A06.A0B(c2cd), EnumC49242Fa.FULL_FETCH, c2cd, obj);
            } catch (Exception e) {
                return AbstractC29761Kr.A00(e);
            }
        }
        C2B6.A03("ImagePipeline#prefetchToEncodedCache");
        try {
            if (C18P.A1U(c2dt.A08)) {
                try {
                    if (c2dt.A05.AnL().A0K) {
                        InterfaceC90034Hy interfaceC90034HyAm02 = c2dt.A02.Am0(c2cd, null);
                        InterfaceC88864Cj interfaceC88864Cj2 = c2dt.A04;
                        C24750yX.A0F(interfaceC90034HyAm02);
                        try {
                            if (C2D2.A06(interfaceC88864Cj2.AW5(interfaceC90034HyAm02))) {
                                c113515Ue = C7AT.A00;
                                C24750yX.A0C(c113515Ue);
                            } else {
                                c113515Ue = c2dt.A00(enumC49262Fc, interfaceC90054Ia, c2dt.A06.A0B(c2cd), EnumC49242Fa.FULL_FETCH, c2cd, obj);
                            }
                        } finally {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    c113515Ue = new C113515Ue();
                }
                return c113515Ue;
            }
            e = A0G;
            c113515Ue = new C113515Ue();
            c113515Ue.A07(e);
            return c113515Ue;
        } finally {
            C2B6.A02();
        }
    }

    private final InterfaceC90054Ia A05(InterfaceC90054Ia interfaceC90054Ia, C2CD c2cd) {
        InterfaceC90054Ia[] interfaceC90054IaArr;
        InterfaceC90054Ia interfaceC90054Ia2 = c2cd.A0C;
        if (interfaceC90054Ia != null) {
            InterfaceC90054Ia interfaceC90054Ia3 = this.A0C;
            interfaceC90054IaArr = interfaceC90054Ia2 == null ? new InterfaceC90054Ia[]{interfaceC90054Ia3, interfaceC90054Ia} : new InterfaceC90054Ia[]{interfaceC90054Ia3, interfaceC90054Ia, interfaceC90054Ia2};
        } else {
            if (interfaceC90054Ia2 == null) {
                return this.A0C;
            }
            interfaceC90054IaArr = new InterfaceC90054Ia[]{this.A0C, interfaceC90054Ia2};
        }
        return new C2FD(interfaceC90054IaArr);
    }

    public final C2D2 A06(InterfaceC90034Hy interfaceC90034Hy) {
        if (interfaceC90034Hy != null) {
            C2D2 c2d2AW5 = this.A03.AW5(interfaceC90034Hy);
            if (c2d2AW5 == null || ((C54572by) ((C4LQ) c2d2AW5.A09()).B8L()).A01) {
                return c2d2AW5;
            }
            c2d2AW5.close();
        }
        return null;
    }

    public final AbstractC29761Kr A07(InterfaceC90054Ia interfaceC90054Ia, EnumC49242Fa enumC49242Fa, C2CD c2cd, Object obj, String str) {
        EnumC49242Fa enumC49242Fa2 = enumC49242Fa;
        if (c2cd == null) {
            return AbstractC29761Kr.A00(new NullPointerException());
        }
        try {
            InterfaceC88784By interfaceC88784ByA0A = this.A06.A0A(c2cd);
            if (enumC49242Fa == null) {
                enumC49242Fa2 = EnumC49242Fa.FULL_FETCH;
            }
            return A01(this, interfaceC90054Ia, interfaceC88784ByA0A, enumC49242Fa2, c2cd, obj, str, null);
        } catch (Exception e) {
            return AbstractC29761Kr.A00(e);
        }
    }

    public final AbstractC29761Kr A08(InterfaceC90054Ia interfaceC90054Ia, C2CD c2cd, Object obj) {
        InterfaceC88784By interfaceC88784ByA01;
        C0K4 c0k4;
        C2CD c2cdA04 = c2cd;
        Uri uri = c2cdA04.A05;
        if (uri == null) {
            throw AnonymousClass001.A0O();
        }
        try {
            C2F9 c2f9 = this.A06;
            if (C2B6.A04()) {
                C2B6.A03("ProducerSequenceFactory#getEncodedImageProducerSequence");
                try {
                    AbstractC93854aO.A01(c2cdA04);
                    int i = c2cdA04.A04;
                    if (i == 0) {
                        interfaceC88784ByA01 = (InterfaceC88784By) c2f9.A0M.getValue();
                    } else if (i == 2 || i == 3) {
                        interfaceC88784ByA01 = (InterfaceC88784By) c2f9.A0H.getValue();
                    } else {
                        if (i != 4) {
                            Set set = c2f9.A08;
                            if (set != null) {
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    interfaceC88784ByA01 = ((C2F7) it.next()).A01(c2f9.A04, c2f9, c2f9.A06, c2cdA04);
                                    if (interfaceC88784ByA01 != null) {
                                    }
                                }
                            }
                            throw AbstractC10760Rg.A04("Unsupported uri scheme for encoded image fetch! Uri is: ", AbstractC93854aO.A00(uri));
                        }
                        interfaceC88784ByA01 = (InterfaceC88784By) c2f9.A0F.getValue();
                    }
                    C2B6.A02();
                } catch (Throwable th) {
                    C2B6.A02();
                    throw th;
                }
            } else {
                AbstractC93854aO.A01(c2cdA04);
                int i2 = c2cdA04.A04;
                if (i2 == 0) {
                    c0k4 = c2f9.A0M;
                } else if (i2 == 2 || i2 == 3) {
                    c0k4 = c2f9.A0H;
                } else {
                    if (i2 != 4) {
                        Set set2 = c2f9.A08;
                        if (set2 != null) {
                            Iterator it2 = set2.iterator();
                            while (it2.hasNext()) {
                                interfaceC88784ByA01 = ((C2F7) it2.next()).A01(c2f9.A04, c2f9, c2f9.A06, c2cdA04);
                                if (interfaceC88784ByA01 != null) {
                                }
                            }
                        }
                        throw AbstractC10760Rg.A04("Unsupported uri scheme for encoded image fetch! Uri is: ", AbstractC93854aO.A00(uri));
                    }
                    c0k4 = c2f9.A0F;
                }
                interfaceC88784ByA01 = (InterfaceC88784By) c0k4.getValue();
            }
            if (c2cdA04.A09 != null) {
                C2F8 c2f8A02 = C2F8.A02(c2cdA04);
                c2f8A02.A06 = null;
                c2cdA04 = c2f8A02.A04();
            }
            return A01(this, interfaceC90054Ia, interfaceC88784ByA01, EnumC49242Fa.FULL_FETCH, c2cdA04, obj, null, null);
        } catch (Exception e) {
            return AbstractC29761Kr.A00(e);
        }
    }

    public final C4AG A09(C2CD c2cd, Object obj) {
        return A07(null, null, c2cd, obj, null);
    }

    public final C4AG A0A(C2CD c2cd, Object obj) {
        C24750yX.A0G(c2cd, 0);
        return A08(null, c2cd, obj);
    }

    @NeverInline
    public final C4AG A0B(C2CD c2cd, Object obj) {
        return A02(EnumC49262Fc.A04, this, null, c2cd, obj);
    }

    @NeverInline
    public final C4AG A0C(C2CD c2cd, Object obj) {
        return A03(EnumC49262Fc.A04, this, null, c2cd, obj);
    }

    @NeverInline
    public final C113515Ue A0D(Uri uri) {
        C2CD c2cdA00 = C2CD.A00(uri);
        if (c2cdA00 != null) {
            return A0E(c2cdA00);
        }
        throw AnonymousClass001.A0O();
    }

    public final C113515Ue A0E(C2CD c2cd) {
        C64752wX c64752wX;
        Object obj = this.A00.get();
        C24750yX.A0C(obj);
        final C4K8 c4k8 = (C4K8) obj;
        final InterfaceC90034Hy interfaceC90034HyAm0 = this.A02.Am0(c2cd, null);
        final C113515Ue c113515Ue = new C113515Ue();
        C64742wW c64742wW = new C64742wW();
        final int i = 0;
        InterfaceC75533dD interfaceC75533dD = new InterfaceC75533dD(c113515Ue, i) { // from class: X.2wP

            /* renamed from: $t */
            public final int f278$t;
            public final Object A00;

            {
                this.f278$t = i;
                this.A00 = c113515Ue;
            }

            @Override // p000X.InterfaceC75533dD
            public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
                if (this.f278$t != 0) {
                    AbstractC29761Kr abstractC29761Kr = (AbstractC29761Kr) this.A00;
                    Boolean bool = (Boolean) abstractC29761Kr.BAr();
                    abstractC29761Kr.A08(Boolean.valueOf((bool != null && bool.booleanValue()) || !(c53032Yd.A08() || c53032Yd.A09() || !AnonymousClass001.A1U(c53032Yd.A07()))), null, false);
                    return null;
                }
                C113515Ue c113515Ue2 = (C113515Ue) this.A00;
                Boolean bool2 = (Boolean) c113515Ue2.BAr();
                boolean z = false;
                if ((bool2 != null && bool2.booleanValue()) || (!c53032Yd.A08() && !c53032Yd.A09() && AnonymousClass001.A1U(c53032Yd.A07()))) {
                    z = true;
                }
                c113515Ue2.A0A(Boolean.valueOf(z));
                return null;
            }
        };
        final int i2 = 1;
        InterfaceC75533dD interfaceC75533dD2 = new InterfaceC75533dD(c113515Ue, i2) { // from class: X.2wP

            /* renamed from: $t */
            public final int f278$t;
            public final Object A00;

            {
                this.f278$t = i2;
                this.A00 = c113515Ue;
            }

            @Override // p000X.InterfaceC75533dD
            public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
                if (this.f278$t != 0) {
                    AbstractC29761Kr abstractC29761Kr = (AbstractC29761Kr) this.A00;
                    Boolean bool = (Boolean) abstractC29761Kr.BAr();
                    abstractC29761Kr.A08(Boolean.valueOf((bool != null && bool.booleanValue()) || !(c53032Yd.A08() || c53032Yd.A09() || !AnonymousClass001.A1U(c53032Yd.A07()))), null, false);
                    return null;
                }
                C113515Ue c113515Ue2 = (C113515Ue) this.A00;
                Boolean bool2 = (Boolean) c113515Ue2.BAr();
                boolean z = false;
                if ((bool2 != null && bool2.booleanValue()) || (!c53032Yd.A08() && !c53032Yd.A09() && AnonymousClass001.A1U(c53032Yd.A07()))) {
                    z = true;
                }
                c113515Ue2.A0A(Boolean.valueOf(z));
                return null;
            }
        };
        C52292Tj c52292TjAxj = c4k8.Axj();
        if (interfaceC90034HyAm0 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C53032Yd c53032YdA04 = c52292TjAxj.A04(interfaceC90034HyAm0);
        InterfaceC75533dD interfaceC75533dD3 = new InterfaceC75533dD() { // from class: X.2wV
            @Override // p000X.InterfaceC75533dD
            public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
                return (c53032Yd.A08() || c53032Yd.A09() || !AnonymousClass001.A1U(c53032Yd.A07())) ? c4k8.BEQ().A04(interfaceC90034HyAm0) : C53032Yd.A02(AnonymousClass001.A0K());
            }
        };
        Executor executor = C53032Yd.A0A;
        C53032Yd c53032YdA00 = C53032Yd.A00(null, interfaceC75533dD3, c53032YdA04, executor);
        C64682wQ c64682wQ = new C64682wQ(1, c2cd, c64742wW, interfaceC90034HyAm0, this, interfaceC75533dD2);
        synchronized (c64742wW.A02) {
            if (c64742wW.A01) {
                throw AnonymousClass001.A0P("Object already closed");
            }
            c64752wX = new C64752wX(c64742wW);
        }
        C53032Yd.A00(c64752wX, c64682wQ, c53032YdA00, executor).A05(interfaceC75533dD);
        return c113515Ue;
    }

    public final void A0F() {
        C3OY c3oy = new InterfaceC75593dJ() { // from class: X.3OY
            @Override // p000X.InterfaceC75593dJ
            public /* bridge */ /* synthetic */ boolean apply(Object obj) {
                return true;
            }
        };
        this.A03.Co9(c3oy);
        this.A04.Co9(c3oy);
        Object obj = this.A00.get();
        C24750yX.A0C(obj);
        C4K8 c4k8 = (C4K8) obj;
        c4k8.Axj().A06();
        c4k8.BEQ().A06();
        Iterator itA12 = AnonymousClass001.A12(c4k8.Akw());
        while (itA12.hasNext()) {
            ((C52292Tj) C18P.A0g(itA12)).A06();
        }
    }

    @NeverInline
    public final void A0G(Uri uri) {
        A0H(uri);
        C2CD c2cdA00 = C2CD.A00(uri);
        if (c2cdA00 == null) {
            throw AnonymousClass001.A0O();
        }
        A0I(c2cdA00);
    }

    public final void A0H(Uri uri) {
        C3OX c3ox = new C3OX(uri);
        this.A03.Co9(c3ox);
        this.A04.Co9(c3ox);
    }

    public final void A0I(C2CD c2cd) {
        InterfaceC90034Hy interfaceC90034HyAm0 = this.A02.Am0(c2cd, null);
        Object obj = this.A00.get();
        C24750yX.A0C(obj);
        C4K8 c4k8 = (C4K8) obj;
        C52292Tj c52292TjAxj = c4k8.Axj();
        C24750yX.A0F(interfaceC90034HyAm0);
        c52292TjAxj.A07(interfaceC90034HyAm0);
        c4k8.BEQ().A07(interfaceC90034HyAm0);
        Iterator itA12 = AnonymousClass001.A12(c4k8.Akw());
        while (itA12.hasNext()) {
            ((C52292Tj) C18P.A0g(itA12)).A07(interfaceC90034HyAm0);
        }
    }

    public final boolean A0J(C2CD c2cd) {
        if (c2cd == null) {
            return false;
        }
        C2D2 c2d2AW5 = this.A03.AW5(this.A02.AbV(c2cd, null));
        try {
            return C2D2.A06(c2d2AW5);
        } finally {
            C2D2.A04(c2d2AW5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b1 A[EDGE_INSN: B:82:0x00b1->B:83:0x00b2 BREAK  A[LOOP:0: B:63:0x005f->B:92:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0K(C2CD c2cd) {
        boolean zA02;
        InterfaceC90384Js interfaceC90384Js = this.A00;
        Object obj = interfaceC90384Js.get();
        C24750yX.A0C(obj);
        C4K8 c4k8 = (C4K8) obj;
        C4KP c4kp = this.A02;
        InterfaceC90034Hy interfaceC90034HyAm0 = c4kp.Am0(c2cd, null);
        EnumC49252Fb enumC49252Fb = c2cd.A0D;
        C24750yX.A0C(enumC49252Fb);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int iOrdinal = enumC49252Fb.ordinal();
            if (iOrdinal == 1) {
                C52292Tj c52292TjAxj = c4k8.Axj();
                if (interfaceC90034HyAm0 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (!C52292Tj.A03(interfaceC90034HyAm0, c52292TjAxj)) {
                    zA02 = C52292Tj.A02(interfaceC90034HyAm0, c52292TjAxj);
                }
            } else if (iOrdinal == 0) {
                C52292Tj c52292TjBEQ = c4k8.BEQ();
                C24750yX.A0F(interfaceC90034HyAm0);
                C24750yX.A0G(interfaceC90034HyAm0, 0);
                if (!C52292Tj.A03(interfaceC90034HyAm0, c52292TjBEQ)) {
                    zA02 = C52292Tj.A02(interfaceC90034HyAm0, c52292TjBEQ);
                }
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                Object obj2 = interfaceC90384Js.get();
                C24750yX.A0C(obj2);
                C4K8 c4k82 = (C4K8) obj2;
                InterfaceC90034Hy interfaceC90034HyAm02 = c4kp.Am0(c2cd, null);
                String str = c2cd.A0J;
                zA02 = false;
                if (str != null) {
                    C52292Tj c52292Tj = (C52292Tj) c4k82.Akw().get(str);
                    if (c52292Tj != null) {
                        C24750yX.A0F(interfaceC90034HyAm02);
                        C24750yX.A0G(interfaceC90034HyAm02, 0);
                        if (C52292Tj.A03(interfaceC90034HyAm02, c52292Tj)) {
                            zA02 = true;
                            break;
                        }
                        zA02 = C52292Tj.A02(interfaceC90034HyAm02, c52292Tj);
                    }
                } else {
                    Iterator itA12 = AnonymousClass001.A12(c4k82.Akw());
                    while (itA12.hasNext()) {
                        C52292Tj c52292Tj2 = (C52292Tj) C18P.A0g(itA12);
                        C24750yX.A0F(interfaceC90034HyAm02);
                        C24750yX.A0G(interfaceC90034HyAm02, 0);
                        if (!C52292Tj.A03(interfaceC90034HyAm02, c52292Tj2) && !C52292Tj.A02(interfaceC90034HyAm02, c52292Tj2)) {
                        }
                        zA02 = true;
                    }
                }
            }
            return zA02;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
