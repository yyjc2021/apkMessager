package p000X;

import android.content.res.Resources;
import java.util.Map;

/* renamed from: X.53k */
/* loaded from: classes4.dex */
public final class C1075753k implements InterfaceC875545r {
    public final Resources A00;
    public final InterfaceC90034Hy A01;
    public final AnonymousClass431 A02;
    public final C53F A03;
    public final InterfaceC162197iL A04;
    public final C2CD A05;
    public final Map A06;
    public final boolean A07;

    public C1075753k(Resources resources, InterfaceC90034Hy interfaceC90034Hy, AnonymousClass431 anonymousClass431, C53F c53f, InterfaceC162197iL interfaceC162197iL, C2CD c2cd, Map map, boolean z) {
        C24750yX.A0G(interfaceC162197iL, 2);
        this.A00 = resources;
        this.A04 = interfaceC162197iL;
        this.A03 = c53f;
        this.A07 = z;
        this.A05 = c2cd;
        this.A01 = interfaceC90034Hy;
        this.A06 = map;
        this.A02 = anonymousClass431;
    }

    public final boolean A00(C1075753k c1075753k, boolean z) {
        boolean zA01;
        if (this != c1075753k) {
            if (c1075753k != null && this.A00 == c1075753k.A00 && AbstractC54002ao.A01(this.A04, c1075753k.A04)) {
                C53F c53f = this.A03;
                C53F c53f2 = c1075753k.A03;
                if (!z) {
                    zA01 = AbstractC54002ao.A01(c53f, c53f2);
                } else if (c53f != c53f2) {
                    if (c53f.A02 == c53f2.A02 && AbstractC54002ao.A01(c53f.A0A, c53f2.A0A) && AbstractC54002ao.A01(c53f.A08, c53f2.A08) && AbstractC54002ao.A01(c53f.A05, c53f2.A05) && c53f.A0M == c53f2.A0M && AbstractC54002ao.A01(c53f.A0G, c53f2.A0G)) {
                        zA01 = c53f.A03(c53f2);
                    }
                }
                if (zA01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC875545r
    public Object AnW(Object obj, String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC875545r
    public Object AnX() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC875545r
    public Map Anh() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC875545r
    public void Ck4(String str, Object obj) {
        Map map = this.A06;
        if (obj == null) {
            map.remove(str);
        } else {
            map.put(str, obj);
        }
    }

    @Override // p000X.InterfaceC875545r
    public void Ck5(Map map) {
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C1075753k c1075753k = (C1075753k) obj;
                if (this.A00 != c1075753k.A00 || !AbstractC54002ao.A01(this.A04, c1075753k.A04) || !AbstractC54002ao.A01(this.A03, c1075753k.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A04, C18N.A06(this.A00)));
    }
}
