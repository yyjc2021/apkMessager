package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.46J */
/* loaded from: classes3.dex */
public class C46J implements C4Hb {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public EnumC49262Fc A03;
    public final C44S A04;
    public final InterfaceC90394Jt A05;
    public final EnumC49242Fa A06;
    public final C2CD A07;
    public final Object A08;
    public final String A09;
    public final String A0A;
    public final List A0B;
    public final Map A0C;
    public static final Set A0E = C50612Kw.A00("id", "uri_source");
    public static final Object A0D = new Object();

    public C46J(EnumC49262Fc enumC49262Fc, C44S c44s, InterfaceC90394Jt interfaceC90394Jt, EnumC49242Fa enumC49242Fa, C2CD c2cd, Object obj, String str, String str2, boolean z, boolean z2) {
        this.A07 = c2cd;
        this.A09 = str;
        HashMap map = new HashMap();
        this.A0C = map;
        map.put("id", str);
        map.put("uri_source", c2cd == null ? "null-request" : c2cd.A05);
        this.A0A = str2;
        this.A05 = interfaceC90394Jt;
        this.A08 = obj == null ? A0D : obj;
        this.A06 = enumC49242Fa;
        this.A02 = z;
        this.A03 = enumC49262Fc;
        this.A01 = z2;
        this.A00 = false;
        this.A0B = new ArrayList();
        this.A04 = c44s;
    }

    public static void A00(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC88564Au) it.next()).A01();
            }
        }
    }

    public static void A01(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC88564Au abstractC88564Au = (AbstractC88564Au) it.next();
                if (abstractC88564Au instanceof C4MZ) {
                    A01(C2LG.A02(((C4MZ) abstractC88564Au).A01));
                }
            }
        }
    }

    public static void A02(List list) {
        String str;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC88564Au abstractC88564Au = (AbstractC88564Au) it.next();
                if (abstractC88564Au instanceof AnonymousClass437) {
                    AnonymousClass437 anonymousClass437 = (AnonymousClass437) abstractC88564Au;
                    RequestPriority requestPriorityA00 = AnonymousClass435.A00(anonymousClass437.A03.B7Z());
                    C2F3 c2f3 = anonymousClass437.A02;
                    if (((MobileConfigUnsafeContext) C2F3.A00(c2f3)).Ac4(36316289245260790L) && (str = anonymousClass437.A04) != null) {
                        int iOrdinal = requestPriorityA00.ordinal();
                        int i = 1;
                        if (iOrdinal == 0) {
                            i = 0;
                        } else if (iOrdinal != 1) {
                            i = 2;
                        }
                        C2F3.A02(c2f3, str, i);
                    }
                    anonymousClass437.A00.hashCode();
                } else if (abstractC88564Au instanceof C4MZ) {
                    A02(C2LG.A03(((C4MZ) abstractC88564Au).A01));
                }
            }
        }
    }

    public synchronized ArrayList A03(EnumC49262Fc enumC49262Fc) {
        if (enumC49262Fc == this.A03) {
            return null;
        }
        this.A03 = enumC49262Fc;
        return new ArrayList(this.A0B);
    }

    public void A04() {
        synchronized (this) {
            if (this.A00) {
                return;
            }
            this.A00 = true;
            Iterator it = new ArrayList(this.A0B).iterator();
            while (it.hasNext()) {
                ((AbstractC88564Au) it.next()).A00();
            }
        }
    }

    @Override // p000X.C4Hb
    public void A5V(AbstractC88564Au abstractC88564Au) {
        boolean z;
        synchronized (this) {
            this.A0B.add(abstractC88564Au);
            z = this.A00;
        }
        if (z) {
            abstractC88564Au.A00();
        }
    }

    @Override // p000X.InterfaceC875545r
    public Object AnW(Object obj, String str) {
        Object obj2 = this.A0C.get(str);
        return obj2 == null ? obj : obj2;
    }

    @Override // p000X.InterfaceC875545r
    public Object AnX() {
        return this.A0C.get("cached_value_found");
    }

    @Override // p000X.InterfaceC875545r
    public Map Anh() {
        return this.A0C;
    }

    @Override // p000X.C4Hb
    public synchronized EnumC49262Fc B7Z() {
        return this.A03;
    }

    @Override // p000X.C4Hb
    public synchronized boolean BYd() {
        return this.A01;
    }

    @Override // p000X.C4Hb
    public synchronized boolean BaC() {
        return this.A02;
    }

    @Override // p000X.InterfaceC875545r
    public void Ck4(String str, Object obj) {
        if (A0E.contains(str)) {
            return;
        }
        this.A0C.put(str, obj);
    }

    @Override // p000X.InterfaceC875545r
    public void Ck5(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Ck4((String) entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // p000X.C4Hb
    public void CkD(String str, String str2) {
        Map map = this.A0C;
        map.put("origin", str);
        map.put("origin_sub", str2);
    }
}
