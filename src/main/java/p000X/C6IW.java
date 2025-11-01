package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6IW */
/* loaded from: classes4.dex */
public final class C6IW {
    public static Set A04;
    public final C186198pb A00;
    public final Object A01;
    public final Set A02;
    public final Set A03;

    static {
        HashSet hashSet = new HashSet(3);
        hashSet.add(C6IX.A03);
        hashSet.add(C6IX.A08);
        hashSet.add(C6IX.A0A);
        A04 = hashSet;
    }

    @NeverInline
    public C6IW() {
        Set setA02 = C272118f.A02(240);
        C24750yX.A0C(setA02);
        this.A02 = setA02;
        this.A01 = new Object();
        this.A03 = new HashSet();
        this.A00 = new C186198pb(this, 13);
    }
}
