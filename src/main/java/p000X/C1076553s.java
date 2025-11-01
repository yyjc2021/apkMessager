package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Looper;
import com.facebook.common.callercontext.ContextChain;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.53s */
/* loaded from: classes4.dex */
public final class C1076553s {
    public final HTa A00;
    public final C2DT A01;
    public final C1076453r A02;

    public C1076553s(HTa hTa, C1076453r c1076453r, C2DT c2dt) {
        C24750yX.A0G(c2dt, 1);
        C24750yX.A0G(c1076453r, 2);
        C24750yX.A0G(hTa, 3);
        this.A01 = c2dt;
        this.A02 = c1076453r;
        this.A00 = hTa;
    }

    public C2D2 A00(C1075753k c1075753k) {
        if (C2B6.A00().Bc3()) {
            C2B6.A03("VitoImagePipeline#getCachedImage");
            try {
                C2D2 c2d2A06 = this.A01.A06(c1075753k.A01);
                c2d2 = C2D2.A06(c2d2A06) ? c2d2A06 : null;
            } finally {
                C2B6.A02();
            }
        } else {
            C2D2 c2d2A062 = this.A01.A06(c1075753k.A01);
            if (C2D2.A06(c2d2A062)) {
                return c2d2A062;
            }
        }
        return c2d2;
    }

    public C4AG A01(AnonymousClass431 anonymousClass431, C1075753k c1075753k, InterfaceC90054Ia interfaceC90054Ia, Object obj, long j) {
        Object obj2 = AbstractC1077053x.A00(anonymousClass431, this.A02, c1075753k.A03, c1075753k.A04, this.A01, interfaceC90054Ia, obj, AbstractC111705Ln.A00(j), c1075753k.A06).get();
        C24750yX.A0C(obj2);
        return (C4AG) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC161407h4 A02(ContextChain contextChain, C1075753k c1075753k, Object obj) {
        Boolean boolValueOf;
        InterfaceC161407h4 interfaceC161407h4;
        HTa hTa = this.A00;
        boolean zA0E = hTa.A0E();
        if (c1075753k == null) {
            interfaceC161407h4 = !zA0E ? C1076853v.A00 : EnumC1076653t.A02;
        } else if (zA0E) {
            C2CD c2cd = c1075753k.A05;
            if (hTa.A0V(c2cd != null ? c2cd.A05 : null)) {
                if (C18O.A1Y(!hTa.A0A() ? null : Boolean.valueOf(hTa.A0X(contextChain, obj)), false)) {
                    interfaceC161407h4 = EnumC1076753u.A08;
                } else {
                    boolean zA0F = hTa.A0F();
                    if (zA0F) {
                        if (!hTa.A0W(contextChain, obj)) {
                            interfaceC161407h4 = EnumC1076653t.A04;
                        } else if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                            interfaceC161407h4 = hTa.A0C() ? EnumC1076653t.A05 : EnumC1076753u.A07;
                        }
                    } else if (hTa.A0B() && hTa.A0N()) {
                        interfaceC161407h4 = EnumC1076753u.A03;
                    } else if (zA0F && (!hTa.A09() || !hTa.A0Y(obj))) {
                        long jA01 = hTa.A01();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        if (jA01 <= 0) {
                            boolValueOf = Boolean.valueOf(c2cd != null ? this.A01.A0K(c2cd) : false);
                        } else {
                            boolValueOf = null;
                            if (c2cd != null) {
                                try {
                                    boolValueOf = (Boolean) AbstractC40378JBv.A00(this.A01.A0E(c2cd), timeUnit, jA01);
                                } catch (Throwable unused) {
                                }
                            }
                            interfaceC161407h4 = !hTa.A0D() ? EnumC1076653t.A03 : EnumC1076753u.A06;
                        }
                        if (boolValueOf != null) {
                            if (boolValueOf.booleanValue()) {
                                interfaceC161407h4 = EnumC1076753u.A05;
                            }
                        } else if (!hTa.A0D()) {
                        }
                    }
                }
            } else {
                interfaceC161407h4 = EnumC1076753u.A09;
            }
        } else {
            interfaceC161407h4 = EnumC1076753u.A02;
        }
        return interfaceC161407h4;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1075753k A03(Resources resources, Rect rect, ContextChain contextChain, InterfaceC161407h4 interfaceC161407h4, C53F c53f, InterfaceC162197iL interfaceC162197iL, Object obj, boolean z) {
        InterfaceC162197iL interfaceC162197iLA01;
        String strA0Z;
        Map mapAnh;
        C2CD c2cdA02;
        InterfaceC90034Hy interfaceC90034HyB6k;
        C53F c53f2 = c53f;
        C24750yX.A0G(resources, 0);
        C24750yX.A0G(interfaceC162197iL, 1);
        if (c53f == null) {
            c53f2 = C53F.A0P;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC161407h4 instanceof EnumC1076653t) {
            if (interfaceC162197iL instanceof InterfaceC165267ne) {
                InterfaceC165267ne interfaceC165267ne = (InterfaceC165267ne) interfaceC162197iL;
                C4IM c4imBkV = C2CW.A00.BkV(contextChain, ((HTG) c53f2).A01, rect != null ? new AnonymousClass431(rect.width(), rect.height()) : null, interfaceC165267ne, obj);
                strA0Z = c4imBkV.toString();
                if (c4imBkV instanceof AnonymousClass434) {
                    boolean z2 = interfaceC162197iL instanceof C111735Lq;
                    Uri uri = ((AnonymousClass434) c4imBkV).A00;
                    if (z2) {
                        C111735Lq c111735Lq = (C111735Lq) interfaceC162197iL;
                        interfaceC162197iLA01 = new C111735Lq(uri, c111735Lq.A01, c111735Lq.A02);
                    } else {
                        interfaceC162197iLA01 = C5LL.A01(uri, null);
                    }
                    linkedHashMap.put("smart_original_url", interfaceC165267ne.AsZ());
                }
                if (interfaceC161407h4 != null) {
                    linkedHashMap.put("smart_fetch_strategy", interfaceC161407h4);
                }
                if (strA0Z != null) {
                    linkedHashMap.put("smart_mod_result", strA0Z);
                }
                if (interfaceC162197iL instanceof C1076953w) {
                    Map map = ((C1076953w) interfaceC162197iL).A02;
                    if (map != null) {
                        linkedHashMap.put("image_source_extras", map);
                    }
                } else if ((interfaceC162197iL instanceof InterfaceC165267ne) && (mapAnh = ((InterfaceC165267ne) interfaceC162197iL).Anh()) != null) {
                    linkedHashMap.put("image_source_extras", mapAnh);
                }
                c2cdA02 = AbstractC1077053x.A02(this.A02, c53f2, interfaceC162197iLA01);
                if (c2cdA02 != null) {
                    C2DT c2dt = this.A01;
                    if (C2B6.A00().Bc3()) {
                        C2B6.A03("ImagePipeline#getCacheKey");
                        try {
                            interfaceC90034HyB6k = c2cdA02.A0F != null ? c2dt.A02.B6k(c2cdA02, null) : c2dt.A02.AbV(c2cdA02, null);
                        } finally {
                            C2B6.A02();
                        }
                    } else {
                        C4ZN c4zn = c2cdA02.A0F;
                        C4KP c4kp = c2dt.A02;
                        interfaceC90034HyB6k = c4zn != null ? c4kp.B6k(c2cdA02, null) : c4kp.AbV(c2cdA02, null);
                    }
                } else {
                    interfaceC90034HyB6k = null;
                }
                return new C1075753k(resources, interfaceC90034HyB6k, rect != null ? new AnonymousClass431(rect.width(), rect.height()) : null, c53f2, interfaceC162197iLA01, c2cdA02, linkedHashMap, z);
            }
            strA0Z = AbstractC10760Rg.A0Z("NotSupportedImageSource: ", interfaceC162197iL.Aei());
        } else if (interfaceC161407h4 instanceof EnumC1076753u) {
            strA0Z = "classic";
        } else {
            if (!(interfaceC161407h4 instanceof C1076853v)) {
                if (interfaceC161407h4 != null) {
                    throw C18N.A16();
                }
                interfaceC162197iLA01 = interfaceC162197iL;
                if (interfaceC162197iL instanceof C1076953w) {
                }
                c2cdA02 = AbstractC1077053x.A02(this.A02, c53f2, interfaceC162197iLA01);
                if (c2cdA02 != null) {
                }
                return new C1075753k(resources, interfaceC90034HyB6k, rect != null ? new AnonymousClass431(rect.width(), rect.height()) : null, c53f2, interfaceC162197iLA01, c2cdA02, linkedHashMap, z);
            }
            strA0Z = "noprefetch";
        }
        interfaceC162197iLA01 = interfaceC162197iL;
        if (interfaceC161407h4 != null) {
        }
        if (strA0Z != null) {
        }
        if (interfaceC162197iL instanceof C1076953w) {
        }
        c2cdA02 = AbstractC1077053x.A02(this.A02, c53f2, interfaceC162197iLA01);
        if (c2cdA02 != null) {
        }
        return new C1075753k(resources, interfaceC90034HyB6k, rect != null ? new AnonymousClass431(rect.width(), rect.height()) : null, c53f2, interfaceC162197iLA01, c2cdA02, linkedHashMap, z);
    }

    public final C1075753k A04(Resources resources, C53F c53f, InterfaceC162197iL interfaceC162197iL) {
        return A03(resources, null, null, null, c53f, interfaceC162197iL, null, false);
    }

    public final C1075753k A05(Resources resources, InterfaceC162197iL interfaceC162197iL) {
        return A03(resources, null, null, null, null, interfaceC162197iL, null, false);
    }
}
