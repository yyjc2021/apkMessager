package p000X;

import android.view.accessibility.AccessibilityManager;
import com.facebook.litho.ComponentsSystrace;
import java.util.Set;

/* renamed from: X.23g, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C23g {
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2G5 A00(C1GB c1gb, C41681s6 c41681s6, C2G5 c2g5, C4BD c4bd, C20H c20h, String str, int i, int i2) {
        Set setA04;
        Set setA042;
        C29G c29gA03;
        C2JM c2jmA05;
        C2G5 c2g52;
        C2JM c2jm;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 1);
        C24750yX.A0G(c20h, 2);
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        try {
            C20I c20i = c20h.A04;
            C20K c20k = c20i.A00;
            synchronized (c20k) {
                try {
                    c20k.A00.add(c20i);
                } catch (Throwable th) {
                    throw th;
                }
            }
            boolean zA00 = AbstractC466123i.A00(c41681s6);
            if (zA00) {
                C0GJ c0gj = new C0GJ();
                c0gj.addAll(c20i.A04(i2));
                c0gj.addAll(c20h.A03.A04(i2));
                setA04 = C0MC.A04(c0gj);
            } else {
                setA04 = C18170lm.A00;
            }
            if (zA00) {
                setA042 = new C81863qz(AbstractC81853qy.A00((c2g5 == null || (c2jm = c2g5.A06) == null) ? null : c2jm.A02, setA04, true));
                if (setA042.isEmpty() && c2g5 != null) {
                    C29G c29g = c2g5.A03;
                    if (C472525w.A0B(c1gb, c29g, c20h)) {
                        C45111yW c45111yW = c41681s6.A07;
                        C41681s6 c41681s62 = c2g5.A02;
                        if (C24750yX.areEqual(c45111yW, c41681s62.A07)) {
                            c20h.A06(c1gb, c41681s6, c29g, false);
                            if (c29g != null) {
                                C472525w.A07(c29g, c20h);
                            }
                            c2g52 = new C2G5(c2g5.A01, c41681s62, c29g, c2g5.A04, c2g5.A05, c2g5.A06, c20h, setA04, i, c2g5.A0A);
                        }
                    }
                }
                c20k.A00(c20i);
                if (zBc3) {
                    ComponentsSystrace.A00();
                    if (str != null) {
                        ComponentsSystrace.A00();
                    }
                }
                return c2g52;
            }
            setA042 = c20h.A04();
            AbstractC45231yj.A07.addAndGet(1L);
            if (zBc3) {
                if (str != null) {
                    ComponentsSystrace.A01(AbstractC10760Rg.A0Z("extra:", str));
                }
                String strA0Z = AbstractC10760Rg.A0Z("resolveTree:", c1gb.getSimpleName());
                C24750yX.A0G(strA0Z, 0);
                C4Lt c4LtABL = ComponentsSystrace.A00.ABL(strA0Z);
                c4LtABL.A9U("treeId", i2);
                c4LtABL.A9U("rootId", c1gb.mId);
                c4LtABL.flush();
            }
            C466223j c466223j = new C466223j(null);
            int i3 = c1gb.mId;
            Object systemService = c41681s6.A0C.getSystemService("accessibility");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            C466623n c466623n = new C466623n(c466223j, c2g5, c4bd, c20h, setA042, i2, i, i3, C466423l.A01((AccessibilityManager) systemService), false);
            ThreadLocal threadLocal = c41681s6.A0F;
            C4D3 c4d3 = (C4D3) threadLocal.get();
            C20F c20f = c41681s6.A0D;
            if (c20f == null) {
                throw AnonymousClass001.A0P("State provider is null in resolve");
            }
            C20T c20t = c20f.A04;
            try {
                threadLocal.set(c466623n);
                if (c20t.A03) {
                    C20U c20u = c20t.A02;
                    C20H c20h2 = (C20H) c20u.A00();
                    c20u.A01(c20h);
                    if (c20h2 != null && AnonymousClass050.defaultInstance.A0Q) {
                        AbstractC82113rT.A00(C1HA.A02, "StateProvider:recursiveScope", C75023cM.A00, c20t.A00);
                    }
                    try {
                        c29gA03 = C472525w.A03(c1gb, c41681s6, c466623n);
                        C20H c20h3 = (C20H) c20u.A00();
                        c20u.A01(c20h2);
                        if (c20h3 != c20h) {
                            throw AnonymousClass001.A0P("Check failed.");
                        }
                    } catch (Throwable th2) {
                        C20H c20h4 = (C20H) c20u.A00();
                        c20u.A01(c20h2);
                        if (c20h4 != c20h) {
                            throw AnonymousClass001.A0P("Check failed.");
                        }
                        throw th2;
                    }
                } else {
                    c29gA03 = C472525w.A03(c1gb, c41681s6, c466623n);
                }
                threadLocal.set(c4d3);
                if (c466623n.A00()) {
                    c2jmA05 = null;
                } else {
                    c2jmA05 = C472525w.A05(c29gA03);
                    c466623n.A07.A00 = true;
                }
                c2g52 = new C2G5(c1gb, c41681s6, c29gA03, c466623n.A07, c466623n.A00() ? c466623n : null, c2jmA05, c20h, setA04, i, c466623n.A00());
                c20k.A00(c20i);
                if (zBc3) {
                }
                return c2g52;
            } catch (Throwable th3) {
                threadLocal.set(c4d3);
                throw th3;
            }
        } catch (Throwable th4) {
            C20I c20i2 = c20h.A04;
            c20i2.A00.A00(c20i2);
            if (zBc3) {
                ComponentsSystrace.A00();
                if (str != null) {
                    ComponentsSystrace.A00();
                }
            }
            throw th4;
        }
    }

    public static final C2G5 A01(C2G5 c2g5, String str) {
        AbstractC45231yj.A08.addAndGet(1L);
        C41681s6 c41681s6 = c2g5.A02;
        C1GB c1gb = c2g5.A01;
        int i = c2g5.A00;
        if (!c2g5.A0A) {
            throw AnonymousClass001.A0P("Cannot resume a non-partial result");
        }
        C29G c29g = c2g5.A03;
        if (c29g == null) {
            throw AnonymousClass001.A0P("Cannot resume a partial result with a null node");
        }
        C466623n c466623n = c2g5.A05;
        if (c466623n == null) {
            throw AnonymousClass001.A0P("RenderStateContext cannot be null during resume");
        }
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            if (str != null) {
                try {
                    ComponentsSystrace.A01(AbstractC10760Rg.A0Z("extra:", str));
                } finally {
                    if (zBc3) {
                        ComponentsSystrace.A00();
                        if (str != null) {
                            ComponentsSystrace.A00();
                        }
                    }
                }
            }
            C18P.A15(c1gb, "resume:");
        }
        C20H c20h = c2g5.A07;
        C20I c20i = c20h.A04;
        C20K c20k = c20i.A00;
        synchronized (c20k) {
            try {
                c20k.A00.add(c20i);
            } catch (Throwable th) {
                throw th;
            }
        }
        ThreadLocal threadLocal = c41681s6.A0F;
        C4D3 c4d3 = (C4D3) threadLocal.get();
        C20F c20f = c41681s6.A0D;
        if (c20f == null) {
            throw AnonymousClass001.A0P("State provider is null in resolve");
        }
        C20T c20t = c20f.A04;
        try {
            threadLocal.set(c466623n);
            if (c20t.A03) {
                C20U c20u = c20t.A02;
                C20H c20h2 = (C20H) c20u.A00();
                c20u.A01(c20h);
                if (c20h2 != null && AnonymousClass050.defaultInstance.A0Q) {
                    int i2 = c20t.A00;
                    AbstractC82113rT.A00(C1HA.A02, "StateProvider:recursiveScope", C75023cM.A00, i2);
                }
                try {
                    C472525w.A06(c29g, c466623n);
                    C20H c20h3 = (C20H) c20u.A00();
                    c20u.A01(c20h2);
                    if (c20h3 != c20h) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                } catch (Throwable th2) {
                    C20H c20h4 = (C20H) c20u.A00();
                    c20u.A01(c20h2);
                    if (c20h4 != c20h) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    throw th2;
                }
            } else {
                C472525w.A06(c29g, c466623n);
            }
            threadLocal.set(c4d3);
            C2JM c2jmA05 = C472525w.A05(c29g);
            c466623n.A07.A00 = true;
            c20k.A00(c20i);
            Object andSet = c2g5.A09.getAndSet(C466223j.A04);
            C24750yX.A0C(andSet);
            C2G5 c2g52 = new C2G5(c1gb, c41681s6, c29g, (C466223j) andSet, null, c2jmA05, c20h, c2g5.A08, i, false);
            if (zBc3) {
                if (str != null) {
                    return c2g52;
                }
            }
            return c2g52;
        } catch (Throwable th3) {
            threadLocal.set(c4d3);
            throw th3;
        }
    }
}
