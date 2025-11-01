package p000X;

import android.text.TextUtils;
import com.facebook.common.util.TriState;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Executors;

/* renamed from: X.19Y */
/* loaded from: classes2.dex */
public final class C19Y {
    public String A00;
    public boolean A01;
    public String A02;
    public final C1A2 A03;
    public final C1A2 A04;
    public final C1A6 A05;
    public final C45H A06;
    public final File A07;

    public C19Y(C45H c45h, File file) {
        C1A2 c1a2 = new C1A2(new C275119u(), file, "gk_state");
        C1A2 c1a22 = new C1A2(new C1A3(), file, "gk_names");
        this.A06 = c45h;
        this.A04 = c1a2;
        this.A03 = c1a22;
        this.A07 = file;
        this.A05 = new C1A6(new File(file, "file_lock"));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.19Y) */
    public static synchronized String A00(C19Y c19y) {
        String strAq8;
        synchronized (c19y) {
            strAq8 = c19y.A02;
            if (strAq8 == null) {
                strAq8 = c19y.A06.Aq8();
                c19y.A02 = strAq8;
            }
        }
        return strAq8;
    }

    public static void A01(C1AD c1ad, byte b, int i) {
        if ((b & 3) != 0) {
            boolean z = (b & 2) != 0;
            synchronized (c1ad) {
                c1ad.A02[i] = TriState.valueOf(z);
                C1AD.A00(c1ad, i);
            }
        } else {
            c1ad.A03(i);
        }
        if ((b & 12) == 0) {
            c1ad.A02(i);
            return;
        }
        boolean zA1N = AnonymousClass001.A1N(b & 8);
        synchronized (c1ad) {
            c1ad.A01[i] = TriState.valueOf(zA1N);
            C1AD.A00(c1ad, i);
        }
    }

    public synchronized void A02(final C1AD c1ad) {
        String str;
        Object[] objArr;
        Integer numValueOf;
        String str2;
        if (!this.A01) {
            this.A01 = true;
            File file = this.A07;
            if (file.exists() || file.mkdirs()) {
                C1A6 c1a6 = this.A05;
                if (c1a6.A02()) {
                    try {
                        C27581Ac c27581Ac = (C27581Ac) this.A04.A00();
                        if (c27581Ac != null) {
                            String strA00 = A00(this);
                            String str3 = c27581Ac.A00;
                            if (TextUtils.equals(str3, strA00)) {
                                byte[] bArr = c27581Ac.A01;
                                int length = bArr.length;
                                int iB2l = this.A06.B2l();
                                if (length != iB2l) {
                                    str = "GatekeeperRepository";
                                    objArr = new Object[2];
                                    objArr[0] = Integer.valueOf(length);
                                    numValueOf = Integer.valueOf(iB2l);
                                    objArr[1] = numValueOf;
                                    str2 = "The number of gatekeepers in files doesn't match: %s and %s";
                                    C18960nH.A0N(str, str2, objArr);
                                } else {
                                    for (int i = 0; i < iB2l; i++) {
                                        A01(c1ad, bArr[i], i);
                                    }
                                    this.A00 = str3;
                                }
                            } else {
                                C3H9 c3h9 = (C3H9) this.A03.A00();
                                if (c3h9 != null) {
                                    String str4 = c3h9.A00;
                                    if (str3.equals(str4)) {
                                        byte[] bArr2 = c27581Ac.A01;
                                        int length2 = bArr2.length;
                                        ArrayList arrayList = c3h9.A01;
                                        int size = arrayList.size();
                                        if (length2 != size) {
                                            str = "GatekeeperRepository";
                                            objArr = new Object[2];
                                            objArr[0] = Integer.valueOf(length2);
                                            numValueOf = Integer.valueOf(size);
                                            objArr[1] = numValueOf;
                                            str2 = "The number of gatekeepers in files doesn't match: %s and %s";
                                            C18960nH.A0N(str, str2, objArr);
                                        } else {
                                            C3GK c3gk = new C3GK(this.A06);
                                            int size2 = arrayList.size();
                                            for (int i2 = 0; i2 < size2; i2++) {
                                                Integer num = (Integer) c3gk.A00.get((String) arrayList.get(i2));
                                                if (num != null) {
                                                    A01(c1ad, bArr2[i2], num.intValue());
                                                }
                                            }
                                            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: X.3Xj
                                                public static final String __redex_internal_original_name = "GatekeeperRepository$$ExternalSyntheticLambda0";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C19Y c19y = this;
                                                    C1AD c1ad2 = c1ad;
                                                    synchronized (c19y) {
                                                        if (!TextUtils.equals(C19Y.A00(c19y), c19y.A00)) {
                                                            c19y.A03(c1ad2);
                                                        }
                                                    }
                                                }
                                            });
                                            this.A00 = str3;
                                        }
                                    } else {
                                        str = "GatekeeperRepository";
                                        objArr = new Object[]{str3, str4};
                                        str2 = "The hash of gatekeeper names in files doesn't match: %s and %s";
                                        C18960nH.A0N(str, str2, objArr);
                                    }
                                }
                            }
                        }
                        c1a6.A01();
                    } catch (Throwable th) {
                        c1a6.A01();
                        throw th;
                    }
                }
            } else {
                C18960nH.A0O("GatekeeperRepository", "Cannot create working directory: %s", file.getAbsoluteFile());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0076 A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #3 {all -> 0x00cc, blocks: (B:94:0x002d, B:96:0x0031, B:98:0x003b, B:101:0x004d, B:103:0x0064, B:104:0x006a, B:106:0x0076, B:108:0x0079, B:109:0x007a, B:111:0x007f, B:112:0x0080, B:119:0x0091, B:126:0x00a1, B:127:0x00a8, B:139:0x00cb, B:138:0x00c6, B:134:0x00b4), top: B:153:0x002d, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A03(C1AD c1ad) {
        int length;
        int i;
        TriState triState;
        TriState triState2;
        int i2;
        int i3;
        C27581Ac c27581Ac;
        File file = this.A07;
        if (file.exists() || file.mkdirs()) {
            A00(this);
            C1A6 c1a6 = this.A05;
            if (c1a6.A02()) {
                try {
                    if (!this.A01 && (c27581Ac = (C27581Ac) this.A04.A00()) != null) {
                        this.A00 = c27581Ac.A00;
                    }
                    try {
                        if (!TextUtils.equals(A00(this), this.A00)) {
                            C45H c45h = this.A06;
                            if (this.A03.A01(new C3H9(c45h.Aq8(), c45h.Aq7()))) {
                                this.A00 = A00(this);
                                String strA00 = A00(this);
                                TriState[] triStateArr = c1ad.A02;
                                length = triStateArr.length;
                                byte[] bArr = new byte[length];
                                for (i = 0; i < length; i++) {
                                    synchronized (c1ad) {
                                        try {
                                            triState = triStateArr[i];
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    synchronized (c1ad) {
                                        try {
                                            triState2 = c1ad.A01[i];
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    int iOrdinal = triState.ordinal();
                                    if (iOrdinal == 0) {
                                        i2 = 2;
                                    } else if (iOrdinal == 1) {
                                        i2 = 1;
                                    } else {
                                        if (iOrdinal != 2) {
                                            throw new IllegalArgumentException();
                                        }
                                        i2 = 0;
                                    }
                                    int iOrdinal2 = triState2.ordinal();
                                    if (iOrdinal2 == 0) {
                                        i3 = 8;
                                    } else if (iOrdinal2 == 1) {
                                        i3 = 4;
                                    } else {
                                        if (iOrdinal2 != 2) {
                                            throw new IllegalArgumentException();
                                        }
                                        i3 = 0;
                                    }
                                    bArr[i] = (byte) (i2 | i3);
                                }
                                this.A04.A01(new C27581Ac(strA00, bArr));
                                this.A01 = true;
                            }
                            c1a6.A01();
                        } else {
                            String strA002 = A00(this);
                            TriState[] triStateArr2 = c1ad.A02;
                            length = triStateArr2.length;
                            byte[] bArr2 = new byte[length];
                            while (i < length) {
                            }
                            this.A04.A01(new C27581Ac(strA002, bArr2));
                            this.A01 = true;
                            c1a6.A01();
                        }
                    } catch (Throwable th3) {
                    }
                } catch (Throwable th4) {
                    c1a6.A01();
                    throw th4;
                }
            }
        } else {
            C18960nH.A0O("GatekeeperRepository", "Cannot create working directory: %s", file.getAbsoluteFile());
        }
    }
}
