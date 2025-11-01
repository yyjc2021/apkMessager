package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.1S5 */
/* loaded from: classes2.dex */
public final class C1S5 {
    public int A00 = 3;
    public C32471a2 A01;
    public List A02;
    public final String A03;
    public final Map A04;

    public C1S5(String str) {
        if (AbstractC18130li.A0Q(str)) {
            throw AnonymousClass001.A0L("feature should not be blank");
        }
        this.A03 = str;
        this.A04 = new HashMap();
    }

    @NeverInline
    public static final C1S8 A00(long j) {
        String strValueOf = String.valueOf(j);
        C1S8 c1s8 = new C1S8();
        c1s8.A00 = strValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1s8;
    }

    public final void A01(C4KT c4kt) {
        if (c4kt != null) {
            this.A04.put(c4kt.getIdentifier(), c4kt);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1S5(C2OR c2or, int i) {
        C1S6 c1s6A00;
        C1S7 c1s7A01;
        C4KT c878147b;
        C4KT c4ktA00;
        C32471a2 c32471a2;
        String str;
        long j;
        String strA03 = C1S2.A03(i);
        C1S3 c1s3A02 = C1S2.A02(i);
        if (strA03 != null && c1s3A02 != null) {
            this.A03 = strA03;
            HashMap map = new HashMap();
            this.A04 = map;
            HashMap map2 = new HashMap(c2or == null ? C05A.A0E() : c2or.A03);
            C1S3 c1s3 = (C1S3) map2.remove("user_scope");
            if (c1s3 != null) {
                if (c1s3.A00 != c1s3A02.A00) {
                    throw AbstractC10760Rg.A03("UserScope override isn't compatible: ", i);
                }
            } else {
                if (!c1s3A02.A02) {
                }
                c1s6A00 = (C1S6) map2.remove("max_size");
                if (c1s6A00 == null && ((c1s6A00 = C1S2.A00(i)) == null || (!c1s6A00.A04 && !c1s6A00.A03))) {
                    c1s6A00 = null;
                }
                c1s7A01 = (C1S7) map2.remove("stale_removal");
                if (c1s7A01 == null && ((c1s7A01 = C1S2.A01(i)) == null || !c1s7A01.A01)) {
                    c1s7A01 = null;
                }
                if (c1s6A00 != null || !c1s6A00.A04) {
                    if (c1s7A01 == null && c1s7A01.A01) {
                        if (c1s6A00 != null) {
                            C1S6 c1s6 = c1s6A00.A04 ? c1s6A00 : null;
                            if (c1s7A01 != null) {
                                C1S7 c1s7 = c1s7A01.A01 ? c1s7A01 : null;
                                c878147b = new C878147b(c1s6, c1s7, "file", null);
                                if (c1s6A00 != null && c1s6A00.A04) {
                                    c1s6A00 = null;
                                }
                                if (c1s7A01 != null && c1s7A01.A01) {
                                    c1s7A01 = null;
                                }
                            }
                        }
                    } else {
                        c878147b = null;
                    }
                }
                c4ktA00 = (C1S8) map2.remove(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
                if (c4ktA00 == null) {
                    if (i != 1852206675) {
                        j = i == 1855827962 ? 1L : 2L;
                    }
                    c4ktA00 = A00(j);
                }
                if (c2or != null && (c32471a2 = c2or.A00) != null && (str = c32471a2.A00) != null && !AbstractC18130li.A0Q(str)) {
                    this.A01 = c32471a2;
                }
                A01(c1s3A02);
                A01(c878147b);
                A01(c1s6A00);
                A01(c1s7A01);
                A01(c4ktA00);
                map.putAll(map2);
                return;
            }
            c1s3A02 = c1s3;
            c1s6A00 = (C1S6) map2.remove("max_size");
            if (c1s6A00 == null) {
                c1s6A00 = null;
            }
            c1s7A01 = (C1S7) map2.remove("stale_removal");
            if (c1s7A01 == null) {
                c1s7A01 = null;
            }
            if (c1s6A00 != null) {
                if (c1s7A01 == null) {
                }
                c878147b = null;
            }
            c4ktA00 = (C1S8) map2.remove(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
            if (c4ktA00 == null) {
            }
            if (c2or != null) {
                this.A01 = c32471a2;
            }
            A01(c1s3A02);
            A01(c878147b);
            A01(c1s6A00);
            A01(c1s7A01);
            A01(c4ktA00);
            map.putAll(map2);
            return;
        }
        throw AbstractC10760Rg.A03("Unknown storage config: ", i);
    }
}
