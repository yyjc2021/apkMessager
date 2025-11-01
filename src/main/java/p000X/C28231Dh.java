package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.AbstractMap;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Dh */
/* loaded from: classes2.dex */
public final class C28231Dh {
    public static final AnonymousClass468 A02 = new C62642sY(1);
    public static final WeakHashMap A03 = new WeakHashMap();
    public final C18W A00 = new C18W(new AnonymousClass468() { // from class: X.1Di
        public C28241Di() {
        }

        @Override // p000X.AnonymousClass468
        public /* bridge */ /* synthetic */ Object Bdr(Object obj) {
            return new C271718a((Context) obj, this.A00.A01);
        }
    });
    public final FbInjector A01;

    public C28231Dh(FbInjector fbInjector) {
        this.A01 = fbInjector;
    }

    public static C27801Bb A00(Context context, int i) {
        return new C27801Bb(context, i);
    }

    public static Object A01(Context context, int i) {
        Object objB80;
        Object objA03;
        C272318h c272318hAtA;
        C272318h c272318hARv;
        Object objB802;
        InterfaceC058803j interfaceC058803j = (InterfaceC058803j) AnonymousClass039.A00(context, InterfaceC058803j.class);
        if (interfaceC058803j != null) {
            Integer numValueOf = Integer.valueOf(i);
            Integer numA00 = AbstractC272618k.A00(numValueOf);
            objB80 = interfaceC058803j.B80(numA00);
            if (objB80 == null) {
                synchronized (numA00) {
                    objB802 = interfaceC058803j.B80(numA00);
                    if (objB802 == null) {
                        InterfaceC76673fl interfaceC76673fl = (InterfaceC76673fl) FbInjector.get(context);
                        C18X c18xBC1 = interfaceC76673fl.BC1();
                        C28231Dh c28231Dh = (C28231Dh) c18xBC1.A00(A02, C28231Dh.class, c18xBC1);
                        c272318hAtA = interfaceC76673fl.AtA();
                        c272318hAtA.A00.add((C45U) c28231Dh.A00.A00(context));
                        InterfaceC76673fl interfaceC76673flA00 = c272318hAtA.A00();
                        AbstractC272018e.A0F(interfaceC76673flA00);
                        c272318hARv = interfaceC76673fl.ARv();
                        try {
                            objB802 = C17L.A03(i, interfaceC76673flA00.BC1(), context);
                            if (objB802 != null) {
                                synchronized (interfaceC058803j) {
                                    interfaceC058803j.D3i(numA00, objB802);
                                }
                            } else {
                                C1BR.A00.add(numValueOf);
                            }
                        } finally {
                        }
                    }
                }
                return objB802;
            }
        } else {
            Integer numA002 = AbstractC272618k.A00(Integer.valueOf(context.hashCode()));
            WeakHashMap weakHashMap = A03;
            AbstractMap concurrentHashMap = (AbstractMap) weakHashMap.get(numA002);
            if (concurrentHashMap == null) {
                synchronized (weakHashMap) {
                    concurrentHashMap = (ConcurrentHashMap) weakHashMap.get(numA002);
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                        weakHashMap.put(numA002, concurrentHashMap);
                    }
                }
            }
            Integer numValueOf2 = Integer.valueOf(i);
            objB80 = concurrentHashMap.get(numValueOf2);
            if (objB80 == null) {
                Integer numA003 = AbstractC272618k.A00(numValueOf2);
                synchronized (numA003) {
                    objA03 = concurrentHashMap.get(numA003);
                    if (objA03 == null) {
                        InterfaceC76673fl interfaceC76673fl2 = (InterfaceC76673fl) FbInjector.get(context);
                        C18X c18xBC12 = interfaceC76673fl2.BC1();
                        C28231Dh c28231Dh2 = (C28231Dh) c18xBC12.A00(A02, C28231Dh.class, c18xBC12);
                        c272318hAtA = interfaceC76673fl2.AtA();
                        c272318hAtA.A00.add((C45U) c28231Dh2.A00.A00(context));
                        InterfaceC76673fl interfaceC76673flA002 = c272318hAtA.A00();
                        AbstractC272018e.A0F(interfaceC76673flA002);
                        c272318hARv = interfaceC76673fl2.ARv();
                        try {
                            objA03 = C17L.A03(i, interfaceC76673flA002.BC1(), context);
                            if (objA03 != null) {
                                concurrentHashMap.put(numA003, objA03);
                            }
                        } finally {
                        }
                    }
                }
                return objA03;
            }
        }
        return objB80;
    }

    public static Set A02(Context context, int i) {
        boolean z;
        Set set = (Set) AbstractC272018e.A08(context, null, i);
        if (set instanceof C27611Ah) {
            C27611Ah c27611Ah = (C27611Ah) set;
            synchronized (c27611Ah) {
                z = c27611Ah.A06;
            }
            if (z) {
                c27611Ah.A05 = new C4IS(context) { // from class: X.6WY
                    public final Context A00;

                    public C6WY(Context context2) {
                        this.A00 = context2;
                    }

                    @Override // p000X.C4IS
                    public Object get(int i2) {
                        return C28231Dh.A01(this.A00, i2);
                    }
                };
                c27611Ah.A06 = false;
            }
        }
        return set;
    }
}
