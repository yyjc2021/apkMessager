package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.18f */
/* loaded from: classes2.dex */
public final class C272118f {
    public static final AnonymousClass468 A03 = new C62642sY(0);
    public static final ConcurrentHashMap A04 = new ConcurrentHashMap();
    public static final C4IS A05 = new C4IS() { // from class: X.18i
        @Override // p000X.C4IS
        public final Object get(int i) {
            return C272118f.A01(i);
        }
    };
    public final Context A00;
    public final C272718l A01;
    public final FbInjector A02;

    public C272118f(FbInjector fbInjector) {
        this.A02 = fbInjector;
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = new AnonymousClass477(this, fbInjector) { // from class: X.18l
            public final C272118f A00;

            public C272718l(C272118f this, FbInjector fbInjector2) {
                super(fbInjector2);
                this.A00 = this;
            }

            @Override // p000X.InterfaceC90134Il
            public C272318h ARv() {
                C272118f c272118f = this.A00;
                C272318h c272318hAtA = c272118f.A02.AtA();
                c272318hAtA.A00.add(c272118f.A01);
                return c272318hAtA;
            }

            @Override // p000X.InterfaceC90134Il
            public void ASm(Object obj) {
                ((C272318h) obj).A01();
            }

            @Override // p000X.InterfaceC76673fl
            public Context At9() {
                return this.A00.A00;
            }
        };
    }

    public static C271818c A00(int i) {
        return new C271818c(i);
    }

    public static Object A01(int i) {
        Object objA03;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C0OO.A00(contextA00);
            throw C0RU.createAndThrow();
        }
        C272518j c272518jA01 = C272518j.A01();
        ConcurrentHashMap concurrentHashMap = A04;
        Integer numValueOf = Integer.valueOf(i);
        Object obj = concurrentHashMap.get(numValueOf);
        if (obj != null) {
            return obj;
        }
        Integer numA00 = AbstractC272618k.A00(numValueOf);
        synchronized (numA00) {
            objA03 = concurrentHashMap.get(numA00);
            if (objA03 == null) {
                C18X c18xBC1 = c272518jA01.BC1();
                C272118f c272118f = (C272118f) c18xBC1.A00(A03, C272118f.class, c18xBC1);
                C272318h c272318hAtA = c272118f.A02.AtA();
                c272318hAtA.A00.add(c272118f.A01);
                C45U c45uAZX = c272518jA01.AZX();
                AbstractC272018e.A0F(c45uAZX);
                try {
                    objA03 = C17L.A03(i, c45uAZX.BC1(), FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
                    if (objA03 != null) {
                        concurrentHashMap.put(numA00, objA03);
                    } else {
                        C1BR.A00.add(numValueOf);
                    }
                } finally {
                    AbstractC272018e.A0D();
                    c272318hAtA.A01();
                }
            }
        }
        return objA03;
    }

    public static Set A02(int i) {
        boolean z;
        Set set = (Set) A01(i);
        if (set instanceof C27611Ah) {
            C27611Ah c27611Ah = (C27611Ah) set;
            synchronized (c27611Ah) {
                z = c27611Ah.A06;
            }
            if (z) {
                c27611Ah.A05 = A05;
                c27611Ah.A06 = false;
            }
        }
        return set;
    }
}
