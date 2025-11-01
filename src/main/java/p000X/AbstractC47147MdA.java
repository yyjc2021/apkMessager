package p000X;

import java.util.Locale;

/* renamed from: X.MdA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47147MdA {
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (p000X.C24750yX.A0W("com.facebook.fds.core.debug.adoptionplayground", 1, r2) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        if (p000X.C24750yX.A0W("MIG", 1, r3) != false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC46594MHc A00(Class cls, String str) {
        String name;
        C24750yX.A0G(cls, 0);
        Package r0 = cls.getPackage();
        if (r0 != null && (name = r0.getName()) != null) {
            if (C24750yX.A0W("com.facebook.fds", 1, name)) {
                if (!C24750yX.A0W("com.facebook.fds.core.theme.", 1, name)) {
                }
                return EnumC46594MHc.A02;
            }
            if (!C24750yX.A0W("com.facebook.fig", 1, name)) {
                if (C24750yX.A0W("com.facebook.fbui", 1, name)) {
                    return EnumC46594MHc.A03;
                }
                if (!C24750yX.A0W("com.facebook.geodesic", 1, name)) {
                    if (!C24750yX.A0W("com.instagram.igds", 1, name)) {
                        if (!C24750yX.A0W("com.facebook.mig", 1, name)) {
                        }
                        return EnumC46594MHc.A08;
                    }
                    return EnumC46594MHc.A07;
                }
                return EnumC46594MHc.A06;
            }
            return EnumC46594MHc.A05;
        }
        String simpleName = cls.getSimpleName();
        C24750yX.A0C(simpleName);
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        String strA0u = AbstractC44810L6p.A0u(locale, simpleName);
        if (!C24750yX.A0W("FDS", 1, strA0u) && (str == null || !C24750yX.A0W("FDS", 1, str))) {
            if (!C24750yX.A0W("FIG", 1, strA0u)) {
                if (!C24750yX.A0W("GEO", 1, strA0u)) {
                    if (!C24750yX.A0W("IGDS", 1, strA0u)) {
                    }
                    return EnumC46594MHc.A07;
                }
                return EnumC46594MHc.A06;
            }
            return EnumC46594MHc.A05;
        }
        return EnumC46594MHc.A04;
    }
}
