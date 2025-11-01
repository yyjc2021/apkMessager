package p000X;

import com.facebook.litho.ComponentsSystrace;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2JB */
/* loaded from: classes2.dex */
public abstract class C2JB {
    public static final C2JG A00(C479229a c479229a, Function0 function0) {
        C24750yX.A0G(function0, 1);
        return A01(c479229a, function0, Arrays.copyOf(C2JC.A00, 0));
    }

    public static final C2JG A01(C479229a c479229a, Function0 function0, Object[] objArr) {
        C24750yX.A0G(objArr, 1);
        C41681s6 c41681s6 = c479229a.A06;
        String strA0O = c41681s6.A0O();
        int i = c479229a.A01;
        C20F c20f = c41681s6.A0D;
        if (c20f == null) {
            throw AnonymousClass001.A0P("LithoTree is null");
        }
        boolean z = c41681s6.A0A;
        Object objA02 = A02(c479229a, function0, Arrays.copyOf(objArr, objArr.length));
        C20T c20t = c20f.A04;
        return new C2JG(c41681s6.A02, c20f.A03, c20t, objA02, strA0O, i, z, c20f.A06, c41681s6.A03.A01.A0D);
    }

    public static final Object A02(C479229a c479229a, Function0 function0, Object[] objArr) {
        Object obj;
        C2IG c2ig;
        C2JD c2jd;
        C24750yX.A0G(objArr, 1);
        C41681s6 c41681s6 = c479229a.A06;
        String strA0O = c41681s6.A0O();
        int i = c479229a.A01;
        c479229a.A01 = i + 1;
        C466623n c466623n = c479229a.A02;
        if (c466623n == null) {
            throw AnonymousClass001.A0P("ResolveContext not found in scope. Did you forget to call ComponentScope.withResolveContext?");
        }
        C20H c20h = c466623n.A00;
        boolean z = c41681s6.A0A;
        C2IG c2ig2 = (C2IG) (z ? c20h.A03 : c20h.A04).A07.get(strA0O);
        if (c2ig2 == null || ((C2JD) c2ig2.A01).A00.size() <= i) {
            try {
                String simpleName = c41681s6.A0I().A04.getSimpleName();
                C24750yX.A0C(simpleName);
                C20K c20k = (z ? c20h.A03 : c20h.A04).A00;
                synchronized (c20k) {
                    try {
                        Map map = c20k.A01;
                        obj = map.get(strA0O);
                        if (obj == null) {
                            obj = new Object();
                            map.put(strA0O, obj);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (obj) {
                    try {
                        Map map2 = c20k.A02;
                        c2ig = (C2IG) map2.get(strA0O);
                        if (c2ig != null) {
                            c2jd = (C2JD) c2ig.A01;
                            if (c2jd == null || c2jd.A00.size() <= i) {
                            }
                        } else {
                            c2jd = null;
                        }
                        boolean zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("create-initial-state:");
                            sbA0k.append(simpleName);
                            sbA0k.append('[');
                            sbA0k.append(i);
                            ComponentsSystrace.A01(C18P.A0p(sbA0k));
                        }
                        Object objInvoke = function0.invoke();
                        if (zBc3) {
                            ComponentsSystrace.A00();
                        }
                        C2JD c2jd2 = new C2JD(c2jd, objInvoke, objArr);
                        if (i >= c2jd2.A00.size()) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Unexpected useState hook sequence encountered: ");
                            sbA0k2.append(i);
                            sbA0k2.append(" (states size: ");
                            sbA0k2.append(c2jd2.A00.size());
                            sbA0k2.append("). Current initialHookStates is ");
                            sbA0k2.append(c2jd);
                            throw AnonymousClass001.A0Q(" This usually indicates that the useState hook is being called from within a conditional, loop, or after an early-exit condition. See https://fblitho.com/docs/mainconcepts/hooks-intro/#rules-for-hooks for more information on the Rules of Hooks.", sbA0k2);
                        }
                        c2ig = c2ig != null ? new C2IG(c2ig.A00, c2jd2) : new C2IG(null, c2jd2);
                        map2.put(strA0O, c2ig);
                    } finally {
                    }
                }
                c2ig2 = c2ig;
                (z ? c20h.A03 : c20h.A04).A07(c2ig, strA0O);
            } catch (Exception e) {
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append("Existing: ");
                sbA0k3.append(c2ig2 != null ? c2ig2.A01 : null);
                throw new IllegalStateException(AbstractC10760Rg.A12("KStateUnexpectedIndexException: ", AnonymousClass001.A0e(", ", sbA0k3), AbstractC10760Rg.A0i("Index: ", ", ", i), AbstractC10760Rg.A0k("Key: ", strA0O, ", "), AbstractC10760Rg.A1D("IsLayoutState: ", z)), e);
            }
        }
        C2JD c2jd3 = (C2JD) c2ig2.A01;
        if (!C2HV.A02(((C2JF) c2jd3.A00.get(i)).A01, objArr)) {
            c2ig2 = new C2IG(c2ig2.A00, new C2JD(c2jd3, function0.invoke(), objArr, i));
            (z ? c20h.A03 : c20h.A04).A07(c2ig2, strA0O);
        }
        c41681s6.A0I().A03 = c2ig2;
        if (i == 0) {
            (z ? c20h.A03 : c20h.A04).A02.add(strA0O);
        }
        return ((C2JF) ((C2JD) c2ig2.A01).A00.get(i)).A00;
    }
}
