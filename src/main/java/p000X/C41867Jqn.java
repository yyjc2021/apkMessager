package p000X;

import android.content.Context;
import java.util.Map;

/* renamed from: X.Jqn */
/* loaded from: classes8.dex */
public final class C41867Jqn {
    public static final Map A00() {
        Float fA0o = AbstractC22355AkG.A0o();
        return AbstractC165637oT.A10("right", fA0o, C18N.A17("top", fA0o), C18N.A17("left", fA0o), C18N.A17("bottom", fA0o));
    }

    private final Map A01(Context context, C0PO c0po) {
        return AbstractC165637oT.A10("right", Float.valueOf(AbstractC41124JcZ.A01(context, c0po.A02)), C18N.A17("top", Float.valueOf(AbstractC41124JcZ.A01(context, c0po.A03))), C18N.A17("left", Float.valueOf(AbstractC41124JcZ.A01(context, c0po.A01))), C18N.A17("bottom", Float.valueOf(AbstractC41124JcZ.A01(context, c0po.A00))));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x006a A[PHI: r4
      0x006a: PHI (r4v1 java.util.Map) = (r4v0 java.util.Map), (r4v10 java.util.Map) binds: [B:54:0x0067, B:40:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0071 A[PHI: r3 r4
      0x0071: PHI (r3v1 java.util.Map) = (r3v0 java.util.Map), (r3v8 java.util.Map) binds: [B:57:0x006e, B:43:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r4v2 java.util.Map) = (r4v1 java.util.Map), (r4v9 java.util.Map) binds: [B:57:0x006e, B:43:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0078 A[PHI: r2 r3 r4
      0x0078: PHI (r2v1 java.util.Map) = (r2v0 java.util.Map), (r2v6 java.util.Map) binds: [B:60:0x0075, B:46:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r3v2 java.util.Map) = (r3v1 java.util.Map), (r3v7 java.util.Map) binds: [B:60:0x0075, B:46:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r4v3 java.util.Map) = (r4v2 java.util.Map), (r4v8 java.util.Map) binds: [B:60:0x0075, B:46:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007f A[PHI: r1 r2 r3 r4
      0x007f: PHI (r1v1 java.util.Map) = (r1v0 java.util.Map), (r1v4 java.util.Map) binds: [B:63:0x007c, B:49:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r2v2 java.util.Map) = (r2v1 java.util.Map), (r2v5 java.util.Map) binds: [B:63:0x007c, B:49:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r3v3 java.util.Map) = (r3v2 java.util.Map), (r3v6 java.util.Map) binds: [B:63:0x007c, B:49:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r4v4 java.util.Map) = (r4v3 java.util.Map), (r4v7 java.util.Map) binds: [B:63:0x007c, B:49:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map A02(Context context, C0A1 c0a1) {
        Map mapA00;
        Map mapA002;
        Map mapA003;
        Map mapA004;
        Map mapA01;
        C0PO c0poA0o;
        C0PO c0poA0o2;
        C0PO c0poA0o3;
        if (c0a1 == null || (c0poA0o3 = AbstractC36435HSq.A0o(c0a1, 1)) == null) {
            mapA00 = A00();
            if (c0a1 == null) {
                mapA002 = A00();
                if (c0a1 != null) {
                    c0poA0o2 = AbstractC36435HSq.A0o(c0a1, 16);
                    if (c0poA0o2 == null) {
                        mapA003 = A01(context, c0poA0o2);
                    } else {
                        mapA003 = A00();
                        if (c0a1 == null) {
                            mapA004 = A00();
                            if (c0a1 != null) {
                                C0PO c0poA0o4 = AbstractC36435HSq.A0o(c0a1, 128);
                                mapA01 = c0poA0o4 != null ? A01(context, c0poA0o4) : A00();
                            }
                        }
                    }
                    c0poA0o = AbstractC36435HSq.A0o(c0a1, 8);
                    if (c0poA0o == null) {
                        mapA004 = A01(context, c0poA0o);
                    }
                    C0PO c0poA0o42 = AbstractC36435HSq.A0o(c0a1, 128);
                    if (c0poA0o42 != null) {
                    }
                }
            }
            return C05A.A0D(C18N.A17("status_bar", mapA00), C18N.A17("nav_bar", mapA002), C18N.A17("system_gesture", mapA003), C18N.A17("ime", mapA004), C18N.A17("display_cutout", mapA01));
        }
        mapA00 = A01(context, c0poA0o3);
        C0PO c0poA0o5 = AbstractC36435HSq.A0o(c0a1, 2);
        if (c0poA0o5 != null) {
            mapA002 = A01(context, c0poA0o5);
        }
        c0poA0o2 = AbstractC36435HSq.A0o(c0a1, 16);
        if (c0poA0o2 == null) {
        }
        c0poA0o = AbstractC36435HSq.A0o(c0a1, 8);
        if (c0poA0o == null) {
        }
        C0PO c0poA0o422 = AbstractC36435HSq.A0o(c0a1, 128);
        if (c0poA0o422 != null) {
        }
        return C05A.A0D(C18N.A17("status_bar", mapA00), C18N.A17("nav_bar", mapA002), C18N.A17("system_gesture", mapA003), C18N.A17("ime", mapA004), C18N.A17("display_cutout", mapA01));
    }
}
