package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.QjG */
/* loaded from: classes10.dex */
public final class C53936QjG {
    public final long A00;
    public final PfR A01;
    public final String A02;
    public final LinkedHashMap A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;

    public C53936QjG(PfR pfR, long j) {
        this(pfR, "", j);
    }

    public static final void A00(C53936QjG c53936QjG, C53906QiN c53906QiN, String str) {
        LinkedHashMap linkedHashMap = c53936QjG.A03;
        if (linkedHashMap.containsKey(str)) {
            throw C18O.A0S("Effect id ", str, " already exists");
        }
        linkedHashMap.put(str, c53906QiN);
        c53936QjG.A05.add(c53906QiN);
        c53906QiN.A01.A03(c53906QiN.A00);
    }

    public final void A01(float f) {
        List list = this.A07;
        C51764P1g c51764P1g = new C51764P1g(TimeUnit.SECONDS, -1L, -1L);
        C52850PuV c52850PuV = new C52850PuV();
        c52850PuV.A01 = c51764P1g;
        c52850PuV.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c52850PuV);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(C51764P1g c51764P1g, float f) {
        boolean z;
        C24750yX.A0G(c51764P1g, 0);
        if (f > 0.0f) {
            z = true;
        } else {
            if (f < 0.0f) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (c51764P1g.A02(timeUnit) > 0 || c51764P1g.A01(timeUnit) >= 0) {
                }
            }
            z = false;
        }
        AbstractC54086QoK.A09(z, AnonymousClass000.A00(101));
        List list = this.A07;
        C52850PuV c52850PuV = new C52850PuV();
        c52850PuV.A01 = c51764P1g;
        c52850PuV.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c52850PuV);
    }

    public final void A03(C52891PvD c52891PvD) {
        C24750yX.A0G(c52891PvD, 0);
        this.A04.add(c52891PvD);
    }

    public final void A04(C53906QiN c53906QiN) {
        C24750yX.A0G(c53906QiN, 0);
        A00(this, c53906QiN, C18P.A0i());
    }

    public final void A05(C53906QiN c53906QiN) {
        this.A05.remove(c53906QiN);
        LinkedHashMap linkedHashMap = this.A03;
        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            if (C24750yX.areEqual(entryA13.getValue(), c53906QiN)) {
                linkedHashMap.remove(key);
                return;
            }
        }
    }

    public C53936QjG(PfR pfR, String str, long j) {
        this.A01 = pfR;
        this.A04 = AnonymousClass001.A0t();
        this.A06 = AnonymousClass001.A0t();
        this.A07 = AnonymousClass001.A0t();
        this.A00 = j;
        this.A02 = (str == null || str.length() == 0) ? C18P.A0i() : str;
        this.A05 = AnonymousClass001.A0t();
        this.A03 = C18N.A10();
    }
}
