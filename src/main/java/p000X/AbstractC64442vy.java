package p000X;

import android.os.Build;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.IOException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/* renamed from: X.2vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64442vy {
    public C1UG A00;
    public C95374dO A01;
    public AbstractC64462w0 A02;
    public final int A03;
    public final int A04;
    public final C94954cU A05;
    public final AnonymousClass067 A06;
    public final ByteBuffer A07;
    public final Queue A08;
    public final Set A09;
    public final char[] A0A;

    public AbstractC64442vy(C1MS c1ms, C94954cU c94954cU, AnonymousClass067 anonymousClass067, int i, int i2, int i3) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        this.A09 = hashSetA0x;
        this.A08 = C18N.A11();
        if (i > i2) {
            i2 = i;
            if (i <= 0) {
                i = 50;
                i2 = 50;
            }
        }
        this.A04 = i;
        this.A03 = i2;
        i3 = i3 <= 0 ? 1024 : i3;
        this.A0A = new char[i3];
        this.A07 = ByteBuffer.allocate(i3 * 2);
        this.A05 = c94954cU;
        this.A06 = anonymousClass067;
        C77963jl c77963jl = c94954cU.A00;
        if (c77963jl != null) {
            hashSetA0x.add(c77963jl);
        }
        this.A01 = new C95374dO(new C1UG(null, c1ms.A01()), anonymousClass067);
    }

    private void A00(AbstractC64462w0 abstractC64462w0) throws IOException {
        while (true) {
            Queue queue = this.A08;
            if (queue.isEmpty()) {
                return;
            }
            abstractC64462w0.A02.A01(((C1UH) queue.poll()).A07);
            abstractC64462w0.A00++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0158 A[Catch: all -> 0x0175, TryCatch #1 {all -> 0x0175, blocks: (B:23:0x00dd, B:24:0x00e8, B:26:0x00ef, B:27:0x00f0, B:29:0x00fb, B:30:0x0101, B:31:0x0109, B:33:0x010d, B:34:0x011b, B:36:0x011f, B:46:0x0158, B:47:0x015d, B:37:0x0126, B:39:0x012a, B:41:0x0137, B:42:0x0141, B:44:0x0150, B:51:0x016f, B:25:0x00e9), top: B:65:0x00dd, outer: #2, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AbstractC64462w0 A02() throws Throwable {
        int iIncrementAndGet;
        String str;
        C066006y c066006yA01;
        boolean z;
        C1PK c1pk;
        AbstractC64462w0 abstractC64462w0 = this.A02;
        if (abstractC64462w0 == null || !abstractC64462w0.A01.A0A(this)) {
            A05();
            C1UG c1ug = this.A00;
            String str2 = null;
            if (c1ug != null && (c1pk = c1ug.A01) != null) {
                str2 = c1pk.A02;
            }
            AbstractC64462w0 abstractC64462w0A03 = A03(this.A02, str2);
            this.A02 = abstractC64462w0A03;
            try {
                C98954jo c98954jo = abstractC64462w0A03.A02;
                C94954cU c94954cU = this.A05;
                C98954jo.A00(c98954jo);
                Writer writer = c98954jo.A02;
                C06T c06tA02 = c94954cU.A03.A02();
                AbstractC12320Yq.A01("writeFixedData");
                try {
                    C06T.A00(c06tA02, Long.valueOf(System.currentTimeMillis()), "time");
                    C1LI c1li = c94954cU.A02;
                    C06T.A00(c06tA02, c1li.A01(), "app_id");
                    c1li.A00.get();
                    C06T.A00(c06tA02, BuildConfig.VERSION_NAME, "app_ver");
                    C06T.A00(c06tA02, Integer.valueOf(c1li.A00()), "build_num");
                    C06T.A00(c06tA02, Long.valueOf(c94954cU.A01.BMR().A00), "consent_state");
                    C06T.A00(c06tA02, Build.MODEL, "device");
                    C06T.A00(c06tA02, Build.VERSION.RELEASE, "os_ver");
                    C06T.A00(c06tA02, c94954cU.A04.AWO(), "device_id");
                    C48X c48x = c94954cU.A05;
                    if (c48x != null && c48x.AWO() != null) {
                        C06T.A00(c06tA02, c48x.AWO(), "family_device_id");
                    }
                    C77963jl c77963jl = c94954cU.A00;
                    if (c77963jl != null) {
                        C06T.A00(c06tA02, Integer.valueOf(c77963jl.A00.A00.getInt("event_seq", 0)), "event_seq");
                    }
                    C06U.A00().A04(c06tA02, writer);
                    c06tA02.A02();
                    AbstractC12330Yr.A00();
                    C98954jo c98954jo2 = this.A02.A02;
                    C95374dO c95374dO = this.A01;
                    C98954jo.A00(c98954jo2);
                    Writer writer2 = c98954jo2.A02;
                    AnonymousClass067 anonymousClass067 = c95374dO.A01;
                    C06T c06tA022 = anonymousClass067.A02();
                    AbstractC12320Yq.A01("writeNewSessionData");
                    try {
                        C1UG c1ug2 = c95374dO.A00;
                        C06T.A00(c06tA022, c1ug2.A02, "session_id");
                        synchronized (c1ug2) {
                            iIncrementAndGet = C1UG.A03.incrementAndGet();
                        }
                        C06T.A00(c06tA022, Integer.valueOf(iIncrementAndGet), "seq");
                        C1PK c1pk2 = c1ug2.A01;
                        if (c1pk2 == null) {
                            C06T.A00(c06tA022, null, "uid");
                        } else {
                            if (c1pk2 instanceof C30N) {
                                C06T.A00(c06tA022, c1pk2.A02, "actor_id");
                                C06T.A00(c06tA022, c1pk2.A00, "account_id");
                            } else if (c1pk2 instanceof C30O) {
                                C30O c30o = (C30O) c1pk2;
                                C06T.A00(c06tA022, c30o.A00, "app_uid");
                                str = c30o.A01;
                                if (str != null) {
                                    c066006yA01 = anonymousClass067.A01();
                                    C24750yX.A0F(c066006yA01);
                                    z = c30o.A03;
                                    if (z) {
                                        C066006y.A00(c066006yA01, "<falco_acs_placeholder_claim>");
                                    }
                                    C066006y.A00(c066006yA01, str);
                                    c06tA022.A0I(c066006yA01, "claims");
                                }
                            } else {
                                String str3 = c1pk2.A02;
                                C06T.A00(c06tA022, str3, "uid");
                                String str4 = c1pk2.A00;
                                if (!C24750yX.areEqual(str3, str4)) {
                                    C06T.A00(c06tA022, str4, "account_id");
                                }
                            }
                            str = c1pk2.A01;
                            if (str != null) {
                                c066006yA01 = anonymousClass067.A01();
                                z = c1pk2.A03;
                                if (z) {
                                }
                                C066006y.A00(c066006yA01, str);
                                c06tA022.A0I(c066006yA01, "claims");
                            }
                        }
                        C06U.A00().A04(c06tA022, writer2);
                        c06tA022.A02();
                        AbstractC12330Yr.A00();
                    } catch (Throwable th) {
                        th = th;
                        c06tA022.A02();
                        AbstractC12330Yr.A00();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c06tA02.A02();
                }
            } catch (IOException e) {
                this.A02.A01.A06(this);
                A05();
                throw e;
            }
        }
        return this.A02;
    }

    public int A01(int i) {
        AbstractC64462w0 abstractC64462w0 = this.A02;
        if (abstractC64462w0 == null) {
            return Math.min(i, this.A04);
        }
        int i2 = abstractC64462w0.A00;
        int i3 = i2 + i;
        int i4 = this.A04;
        if (i3 <= i4) {
            return i;
        }
        if (i2 < i4) {
            return i4 - i2;
        }
        int i5 = this.A03;
        return i5 <= i3 ? Math.max(1, i5 - i2) : i;
    }

    public abstract AbstractC64462w0 A03(AbstractC64462w0 abstractC64462w0, String str);

    public abstract Object A04();

    public void A05() throws IOException {
        AbstractC64462w0 abstractC64462w0 = this.A02;
        if (abstractC64462w0 != null) {
            try {
                abstractC64462w0.A03.close();
                abstractC64462w0.A01.A05();
            } catch (IOException unused) {
            }
            this.A02 = null;
        }
    }

    public void A06(C1UH c1uh) throws Throwable {
        AbstractC64462w0 abstractC64462w0A02 = A02();
        if (abstractC64462w0A02 == null) {
            this.A08.add(c1uh);
            return;
        }
        try {
            A00(abstractC64462w0A02);
            abstractC64462w0A02.A02.A01(c1uh.A07);
            abstractC64462w0A02.A03.flush();
            abstractC64462w0A02.A00++;
        } finally {
            abstractC64462w0A02.A01.A06(this);
        }
    }

    public void A07(C1UG c1ug) throws IOException {
        this.A00 = c1ug;
        this.A01 = new C95374dO(c1ug, this.A06);
        AbstractC64462w0 abstractC64462w0 = this.A02;
        if (abstractC64462w0 != null) {
            try {
                abstractC64462w0.A03.close();
                abstractC64462w0.A01.A05();
            } catch (IOException unused) {
            }
            this.A02 = null;
        }
    }

    public void A08(C1UH[] c1uhArr, int i, int i2) throws Throwable {
        AbstractC64462w0 abstractC64462w0A02 = A02();
        if (abstractC64462w0A02 == null) {
            int i3 = i2 + i;
            while (i < i3) {
                this.A08.add(c1uhArr[i]);
                i++;
            }
            return;
        }
        try {
            A00(abstractC64462w0A02);
            C98954jo c98954jo = abstractC64462w0A02.A02;
            int i4 = i2 + i;
            if (c1uhArr.length < i4) {
                throw new IllegalArgumentException();
            }
            while (i < i4) {
                c98954jo.A01(c1uhArr[i].A07);
                i++;
            }
            abstractC64462w0A02.A03.flush();
            abstractC64462w0A02.A00 += i2;
        } finally {
            abstractC64462w0A02.A01.A06(this);
        }
    }

    public boolean A09() {
        AbstractC64462w0 abstractC64462w0 = this.A02;
        return abstractC64462w0 != null && abstractC64462w0.A00 >= this.A03;
    }

    public boolean A0A() {
        AbstractC64462w0 abstractC64462w0 = this.A02;
        return abstractC64462w0 != null && abstractC64462w0.A00 >= this.A04;
    }
}
