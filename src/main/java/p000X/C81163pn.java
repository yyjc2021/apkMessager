package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.3pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81163pn {
    public long A00;
    public String A01;
    public boolean A02;
    public String A03;
    public final C0GD A04;
    public final C0M4 A05 = new C271818c(16424);
    public final Map A06 = new HashMap();
    public final List A07;

    public C81163pn(C0GD c0gd) {
        AbstractC066106z.A00().toString();
        this.A07 = new ArrayList();
        this.A02 = false;
        this.A00 = -1L;
        this.A04 = c0gd;
    }

    @NeverInline
    public void A00(long j) {
        C0GD c0gd = this.A04;
        C0GC c0gc = (C0GC) c0gd.A03.A03.get(c0gd.A01);
        if (c0gc != null) {
            c0gc.A01 += j * 1000000;
        }
    }

    public void A01(Object obj, String str) {
        ((C1CI) this.A05.get()).A01();
        this.A06.put(str, obj);
    }

    public void A02(String str) {
        ((C1CI) this.A05.get()).A01();
        this.A07.add(str);
    }

    public void A03(String str) {
        String str2 = this.A01;
        if (str2 != null && str2 != str) {
            A02(AbstractC10760Rg.A0Z("prev_dest:", str));
        }
        this.A01 = str;
    }

    public void A04(String str) {
        String str2 = this.A03;
        if (str2 != null && str2 != str) {
            A02(AbstractC10760Rg.A0Z("prev_source:", str));
        }
        this.A03 = str;
    }
}
