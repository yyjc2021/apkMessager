package p000X;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2s2 */
/* loaded from: classes2.dex */
public final class C62322s2 implements C4LU {

    /* renamed from: $t */
    public final int f152$t;
    public final Object A00;
    public final Object A01;

    public C62322s2(Object obj, Object obj2, int i) {
        this.f152$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4LU
    public Object get() {
        if (this.f152$t != 0) {
            C49Z c49z = (C49Z) this.A00;
            C32541aD c32541aD = (C32541aD) this.A01;
            return c32541aD.A02.AJE(new C49Z(c49z, c32541aD) { // from class: X.1bH
                public final C49Z A00;
                public final Set A01;
                public final Set A02;
                public final Set A03;
                public final Set A04;
                public final Set A05;
                public final Set A06;

                public C33081bH(C49Z c49z2, C32541aD c32541aD2) {
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    HashSet hashSet3 = new HashSet();
                    HashSet hashSet4 = new HashSet();
                    HashSet hashSet5 = new HashSet();
                    for (C32631aO c32631aO : c32541aD2.A03) {
                        if (c32631aO.A00 == 0) {
                            boolean z = c32631aO.A01 == 2;
                            Class cls = c32631aO.A02;
                            if (z) {
                                hashSet4.add(cls);
                            } else {
                                hashSet.add(cls);
                            }
                        } else {
                            boolean zA1P = AnonymousClass001.A1P(c32631aO.A01, 2);
                            Class cls2 = c32631aO.A02;
                            if (zA1P) {
                                hashSet5.add(cls2);
                            } else {
                                hashSet2.add(cls2);
                            }
                        }
                    }
                    Set set = c32541aD2.A05;
                    if (!set.isEmpty()) {
                        hashSet.add(C46S.class);
                    }
                    this.A02 = Collections.unmodifiableSet(hashSet);
                    this.A03 = Collections.unmodifiableSet(hashSet2);
                    this.A01 = Collections.unmodifiableSet(hashSet3);
                    this.A05 = Collections.unmodifiableSet(hashSet4);
                    this.A06 = Collections.unmodifiableSet(hashSet5);
                    this.A04 = set;
                    this.A00 = c49z2;
                }

                @Override // p000X.C49Z
                public Object A02(Class cls) {
                    if (!this.A02.contains(cls)) {
                        throw new C74463bC(String.format("Attempting to request an undeclared dependency %s.", cls));
                    }
                    Object objA02 = this.A00.A02(cls);
                    if (!cls.equals(C46S.class)) {
                        return objA02;
                    }
                    return new C46S((C46S) objA02, this.A04) { // from class: X.3VP
                        public final C46S A00;
                        public final Set A01;

                        {
                            this.A01 = set;
                            this.A00 = c46s;
                        }
                    };
                }

                @Override // p000X.C49Z
                public Set A03(Class cls) {
                    if (this.A05.contains(cls)) {
                        return this.A00.A03(cls);
                    }
                    throw new C74463bC(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
                }

                @Override // p000X.C49Z
                public C4LU A04(Class cls) {
                    if (this.A03.contains(cls)) {
                        return this.A00.A04(cls);
                    }
                    throw new C74463bC(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
                }

                @Override // p000X.C49Z
                public C4LU A05(Class cls) {
                    if (this.A06.contains(cls)) {
                        return this.A00.A05(cls);
                    }
                    throw new C74463bC(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
                }
            });
        }
        C32301Zf c32301Zf = (C32301Zf) this.A00;
        Context context = (Context) this.A01;
        C32301Zf.A01(c32301Zf);
        String strA00 = AbstractC37481ja.A00(c32301Zf.A04.getBytes(Charset.defaultCharset()));
        C32301Zf.A01(c32301Zf);
        return new C37491jb(context, (C46S) c32301Zf.A02.A02(C46S.class), AbstractC10760Rg.A0k(strA00, "+", AbstractC37481ja.A00(c32301Zf.A01.A00.getBytes(Charset.defaultCharset()))));
    }
}
