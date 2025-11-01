package p000X;

import android.os.Build;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1MC */
/* loaded from: classes2.dex */
public final class C1MC {
    public static final boolean A07;
    public static final boolean A08;
    public Class A01;
    public List A02;
    public List A05;
    public final String A06;
    public C058002x A00 = C058002x.A00;
    public int A04 = -1;
    public boolean A03 = true;

    static {
        int i = Build.VERSION.SDK_INT;
        A07 = i <= 28;
        A08 = i <= 31;
    }

    public C1MC(String str) {
        this.A06 = str;
    }

    public static C55292da A00(C1MC c1mc, Class[] clsArr, boolean z) {
        List arrayList = c1mc.A05;
        if (arrayList == null) {
            arrayList = new ArrayList();
            c1mc.A05 = arrayList;
        }
        C55292da c55292da = new C55292da(c1mc, clsArr, z);
        arrayList.add(c55292da);
        return c55292da;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0077 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x004b A[Catch: all -> 0x007a, TryCatch #2 {all -> 0x007a, blocks: (B:69:0x0004, B:73:0x0015, B:75:0x0019, B:77:0x001d, B:78:0x0021, B:80:0x0027, B:84:0x003f, B:85:0x0042, B:88:0x0047, B:90:0x004b, B:91:0x004f, B:93:0x0055, B:97:0x006f, B:98:0x0072, B:72:0x000d, B:95:0x0061, B:82:0x0033), top: B:109:0x0001, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01(ClassLoader classLoader) {
        Class clsA01;
        List<C1MD> list;
        boolean z;
        Method methodA04;
        boolean z2;
        Constructor constructorA02;
        try {
            if (classLoader == null) {
                clsA01 = this.A00.A01(this.A06);
            } else {
                try {
                    clsA01 = classLoader.loadClass(this.A06);
                } catch (Throwable unused) {
                    clsA01 = null;
                }
            }
            this.A01 = clsA01;
            if (clsA01 != null) {
                List<C55292da> list2 = this.A05;
                if (list2 != null) {
                    for (C55292da c55292da : list2) {
                        C1MC c1mc = c55292da.A03;
                        Class cls = c1mc.A01;
                        if (cls == null) {
                            break;
                        }
                        try {
                            constructorA02 = c1mc.A00.A02(cls, c55292da.A02);
                            c55292da.A00 = constructorA02;
                        } catch (Throwable unused2) {
                            z2 = c55292da.A01;
                        }
                        if (constructorA02 == null) {
                            z2 = c55292da.A01;
                            if (!z2) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                    }
                    list = this.A02;
                    if (list != null) {
                        return true;
                    }
                    for (C1MD c1md : list) {
                        C1MC c1mc2 = c1md.A04;
                        Class cls2 = c1mc2.A01;
                        if (cls2 != null) {
                            try {
                                methodA04 = c1mc2.A00.A04(cls2, c1md.A01, c1md.A03);
                                c1md.A00 = methodA04;
                            } catch (Throwable unused3) {
                                z = c1md.A02;
                            }
                            if (methodA04 == null) {
                                z = c1md.A02;
                                if (!z) {
                                    return false;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return true;
                }
                list = this.A02;
                if (list != null) {
                }
            }
            return false;
        } catch (Throwable unused4) {
            return false;
        }
    }

    public C1MD A02(String str, Class... clsArr) {
        List arrayList = this.A02;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A02 = arrayList;
        }
        C1MD c1md = new C1MD(this, str, clsArr, false);
        arrayList.add(c1md);
        return c1md;
    }

    public C1MD A03(String str, Class... clsArr) {
        List arrayList = this.A02;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A02 = arrayList;
        }
        C1MD c1md = new C1MD(this, str, clsArr, true);
        arrayList.add(c1md);
        return c1md;
    }

    public String A04() {
        int i = this.A04;
        return i == 0 ? "direct" : i == 1 ? "meta" : XplatRemoteAsset.UNKNOWN;
    }

    public boolean A05(ClassLoader classLoader) {
        if (A07 || C03E.A00) {
            this.A00 = C058002x.A00;
            if (A01(classLoader)) {
                this.A04 = 0;
                this.A03 = true;
                return true;
            }
        }
        if (A08) {
            C0E4 c0e4 = C0E4.A05;
            if (c0e4 == null) {
                c0e4 = new C0E4();
                C0E4.A05 = c0e4;
            }
            this.A00 = c0e4;
            if (A01(classLoader)) {
                this.A04 = 1;
                this.A03 = false;
                return true;
            }
        }
        return false;
    }
}
