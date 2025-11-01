package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Fl3 */
/* loaded from: classes7.dex */
public abstract class AbstractC33166Fl3 {
    /* JADX WARN: Removed duplicated region for block: B:46:0x0018 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x000a, B:47:0x001c, B:48:0x0020, B:50:0x0026, B:52:0x0039, B:54:0x004a, B:56:0x0056, B:46:0x0018), top: B:69:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C58462jc A00(EJN ejn) {
        ImmutableList immutableListA0c;
        C58462jc c58462jcA0S;
        C02M.A05("FbStoryCardUtil.getValidMediaAttachment", -1307253042);
        if (ejn != null) {
            try {
                immutableListA0c = ejn.A0c(-738997328, C58462jc.class, 906223158);
                if (immutableListA0c == null) {
                    immutableListA0c = ImmutableList.m410of();
                }
            } catch (Throwable th) {
                C02M.A00(-168802577);
                throw th;
            }
        }
        C4GG c4ggA0e = C18N.A0e(immutableListA0c);
        while (c4ggA0e.hasNext()) {
            c58462jcA0S = ECF.A0S(c4ggA0e);
            C24750yX.A0F(c58462jcA0S);
            if ((C18N.A0K(c58462jcA0S, 103772132, 1616276231) == null || c58462jcA0S.A0e(C6GL.A1K, 139866732).contains(C6GL.A1D)) && (C18N.A0K(c58462jcA0S, -880905839, 37170545) == null || !c58462jcA0S.A0e(C6GL.A1K, 139866732).contains(C6GL.A05))) {
            }
            C02M.A00(-1754031141);
        }
        C02M.A00(1958243647);
        c58462jcA0S = null;
        if (!C58462jc.A07(906223158, c58462jcA0S) || c58462jcA0S == null) {
            return null;
        }
        return C18N.A0K(c58462jcA0S, 103772132, 1616276231);
    }
}
