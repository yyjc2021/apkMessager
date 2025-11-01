package p000X;

import android.text.TextUtils;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.47D, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C47D {
    public static long A01(InterfaceC75953eE interfaceC75953eE, C47D c47d) {
        long jA03;
        Iterator itA12 = AnonymousClass001.A12(c47d.A05());
        long j = 0;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            C37591jn c37591jn = (C37591jn) entryA13.getValue();
            C32471a2 c32471a2 = c37591jn.A01;
            String strA00 = C18M.A00(148);
            String str = strA00;
            String str2 = c32471a2.A01;
            if (str2 != null) {
                str = str2;
            }
            String str3 = strA00;
            String str4 = c32471a2.A00;
            if (str4 != null) {
                str3 = str4;
            }
            if ("__scope__".equals(str) || "__out_of_scope__".equals(str) || "__scope__".equals(str3) || "__out_of_scope__".equals(str3) || (strA00.equals(str) && strA00.equals(str3))) {
                c47d.A06(strA0j);
                jA03 = 1;
                j += jA03;
            } else if (!((C1S3) ((C63422tx) c37591jn).A00).A04) {
                jA03 = c47d.A03(interfaceC75953eE, c37591jn, strA0j);
                j += jA03;
            }
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0033, code lost:
    
        if (r0 != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C32471a2 A02(C32471a2 c32471a2, C1S3 c1s3) {
        String str;
        if (!c1s3.A02) {
            return C32471a2.A02;
        }
        boolean z = c1s3.A01;
        String str2 = "__out_of_scope__";
        String str3 = null;
        boolean z2 = c1s3.A00;
        if (z) {
            str = c32471a2.A00;
            if (z2) {
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                return new C32471a2(str2, str);
            }
            return new C32471a2(str3, str);
        }
        if (z2) {
            str3 = c32471a2.A01;
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            str = c32471a2.A00;
        } else {
            str = c32471a2.A01;
        }
        return new C32471a2(str3, str);
    }

    public long A03(InterfaceC75953eE interfaceC75953eE, C37591jn c37591jn, String str) {
        return interfaceC75953eE.Cgz(c37591jn, str);
    }

    public long A04(final C32471a2 c32471a2) {
        return A01(c32471a2 == null ? new O0P(this) : new InterfaceC75953eE() { // from class: X.5gn
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
            
                if ((java.lang.System.currentTimeMillis() - r1) < 1209600000) goto L17;
             */
            @Override // p000X.InterfaceC75953eE
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public long Cgz(C37591jn c37591jn, String str) {
                C32471a2 c32471a22 = c37591jn.A01;
                String strA00 = C18M.A00(148);
                String str2 = c32471a22.A00;
                if (str2 != null) {
                    strA00 = str2;
                }
                if (!C18M.A00(MapboxConstants.ANIMATION_DURATION_SHORT).equals(strA00)) {
                    C32471a2 c32471a23 = c32471a2;
                    if (!strA00.equals(c32471a23.A01) && !strA00.equals(c32471a23.A00)) {
                        if (((C1S3) ((C63422tx) c37591jn).A00).A03) {
                            long j = c37591jn.A00;
                            if (j >= 0) {
                            }
                        }
                        this.A00.A06(str);
                        return 1L;
                    }
                }
                return 0L;
            }
        }, this);
    }

    public abstract Map A05();

    public abstract void A06(String str);
}
