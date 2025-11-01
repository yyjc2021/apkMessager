package p000X;

import android.app.Application;
import android.net.Uri;
import com.facebook.acra.util.HttpConnectionProvider;
import com.facebook.acra.util.UnsafeConnectionProvider;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.errorreporting.lacrima.common.mappedfile.mlocked.MLockedFile;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.17T */
/* loaded from: classes.dex */
public final class C17T extends AbstractC20310pc {

    /* renamed from: $t */
    public final int f33$t;
    public final Object A00;

    public C17T(Object obj, int i) {
        this.f33$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0348  */
    @Override // p000X.AbstractC20310pc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00() throws Throwable {
        long j;
        int i;
        Uri uriA04;
        HttpConnectionProvider c0gw;
        switch (this.f33$t) {
            case 0:
                return this.A00;
            case 1:
                return ((InterfaceC12750aj) this.A00).get();
            case 2:
                C23400v1 c23400v1 = new C23400v1();
                c23400v1.A05 = false;
                c23400v1.A03 = "";
                c23400v1.A04 = "";
                c23400v1.A02 = "";
                c23400v1.A01 = "";
                c23400v1.A00 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23400v1;
            case 3:
                C21070r1 c21070r1 = (C21070r1) this.A00;
                InterfaceC12750aj c17t = c21070r1.A0Z;
                if (c17t == null) {
                    c17t = new C17T(c21070r1, 2);
                    c21070r1.A0Z = c17t;
                }
                C23400v1 c23400v12 = (C23400v1) c17t.get();
                if (AbstractC20300pb.A04 || AbstractC21280rO.A00 == null) {
                    List list = C0GV.A04;
                    uriA04 = C0C4.A04(C21070r1.A0u);
                    if (c21070r1.A0l) {
                        InterfaceC12750aj c17t2 = c21070r1.A0L;
                        if (c17t2 == null) {
                            c17t2 = new C17T(c21070r1, 9);
                            c21070r1.A0L = c17t2;
                        }
                        c17t2.get();
                    }
                    c0gw = new C0GW();
                } else {
                    List list2 = C0GV.A04;
                    uriA04 = C0C4.A04(C21070r1.A0u).buildUpon().authority(AbstractC21280rO.A00).build();
                    c0gw = new UnsafeConnectionProvider(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS, null);
                }
                return new C0GV(uriA04, c0gw, c23400v12, false);
            case 4:
                return new C21030qx(this);
            case 5:
                C21070r1 c21070r12 = (C21070r1) this.A00;
                C0v3 c0v3A05 = c21070r12.A0B;
                if (c0v3A05 == null) {
                    c0v3A05 = c21070r12.A05();
                }
                C20430po c20430poA01 = c0v3A05.A03;
                if (c20430poA01 == null) {
                    c20430poA01 = c0v3A05.A01();
                }
                return new C12460a5(c20430poA01.A01.A01);
            case 6:
                C21070r1 c21070r13 = (C21070r1) this.A00;
                C0v3 c0v3A052 = c21070r13.A0B;
                if (c0v3A052 == null) {
                    c0v3A052 = c21070r13.A05();
                }
                return new C20910ql(new File(c0v3A052.A06, "reports"), c21070r13.A05, c21070r13.A06, c21070r13.A0j);
            case 7:
                C21070r1 c21070r14 = (C21070r1) this.A00;
                C21070r1 c21070r15 = C21070r1.A0t;
                return new C20850qf(c21070r14.A08);
            case 8:
                AbstractC11170Te.A02("ReportSender", -502419827);
                try {
                    C21070r1 c21070r16 = (C21070r1) this.A00;
                    if (c21070r16.A0X == null && c21070r16.A06 > 0 && c21070r16.A07()) {
                        c21070r16.A0X = new C17T(c21070r16, 6);
                    }
                    InterfaceC12750aj interfaceC12750aj = c21070r16.A0X;
                    Application application = c21070r16.A08;
                    InterfaceC12750aj interfaceC12750aj2 = c21070r16.A0g;
                    InterfaceC12750aj interfaceC12750aj3 = c21070r16.A0J;
                    InterfaceC12750aj interfaceC12750aj4 = c21070r16.A0I;
                    InterfaceC12750aj interfaceC12750aj5 = c21070r16.A0e;
                    InterfaceC12750aj c17t3 = c21070r16.A0R;
                    if (c17t3 == null) {
                        c17t3 = new C17T(c21070r16, 3);
                        c21070r16.A0R = c17t3;
                    }
                    InterfaceC12750aj interfaceC12750ajA06 = c21070r16.A06();
                    InterfaceC12750aj c17t4 = c21070r16.A0P;
                    if (c17t4 == null) {
                        c17t4 = new C17T(c21070r16, 14);
                        c21070r16.A0P = c17t4;
                    }
                    C23260un c23260un = new C23260un(application, (C0q2) c17t4.get(), interfaceC12750aj == null ? null : (C20910ql) interfaceC12750aj.get(), new Runnable() { // from class: X.0qz
                        public static final String __redex_internal_original_name = "LacrimaConfig$2$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C18960nH.A0F("lacrima", "Deleting report, reached max attempt count");
                        }
                    }, (Executor) c21070r16.A0a.get(), interfaceC12750aj2, interfaceC12750aj3, interfaceC12750aj4, interfaceC12750aj5, c17t3, interfaceC12750ajA06, c21070r16.A0Q, c21070r16.A0c, c21070r16.A01, c21070r16.A0j, c21070r16.A0l, c21070r16.A0n);
                    AbstractC11170Te.A00(799808675);
                    return c23260un;
                } catch (Throwable th) {
                    th = th;
                    i = 1393289732;
                    break;
                }
                break;
            case 9:
                C21070r1 c21070r17 = (C21070r1) this.A00;
                C21070r1 c21070r18 = C21070r1.A0t;
                Application application2 = c21070r17.A08;
                C17380kK c17380kK = new C17380kK(application2, new C17410kN(application2));
                return Long.valueOf(C17380kK.A00(c17380kK, c17380kK.A01).A00);
            case 10:
                C21070r1 c21070r19 = (C21070r1) this.A00;
                C21070r1 c21070r110 = C21070r1.A0t;
                Application application3 = c21070r19.A08;
                c21070r19.A0O.get();
                return new RunnableC23440v6(application3);
            case 11:
                C21070r1 c21070r111 = (C21070r1) this.A00;
                InterfaceC12750aj c17t5 = c21070r111.A0T;
                if (c17t5 == null) {
                    c17t5 = new C17T(c21070r111, 12);
                    c21070r111.A0T = c17t5;
                }
                return new C20880qi((InterfaceC20660qI) c17t5.get());
            case 12:
                return new InterfaceC20660qI() { // from class: X.0r0
                    @Override // p000X.InterfaceC20660qI
                    public final C20670qJ AIv(File file, int i2) {
                        C21070r1 c21070r112 = (C21070r1) this.A00.A00;
                        C21070r1 c21070r113 = C21070r1.A0t;
                        if (c21070r112.A0q) {
                            try {
                                MLockedFile mLockedFile = new MLockedFile(file, i2);
                                mLockedFile.mlockBuffer();
                                return mLockedFile;
                            } catch (IOException e) {
                                AbstractC23000uN.A00().C3q("MLockedFileCreate", e, null);
                                C18960nH.A0I("lacrima", "Failed to initialize mlocked file, using fallback", e);
                            }
                        }
                        try {
                            return new C20670qJ(file, i2);
                        } catch (IOException e2) {
                            AbstractC23000uN.A00().C3q("SimpleMappedFileCreate", e2, null);
                            C18960nH.A0I("lacrima", "Failed to initialize mapped file", e2);
                            return null;
                        }
                    }
                };
            case 13:
                AbstractC11170Te.A02("ReportAssembler", 758138135);
                try {
                    C21070r1 c21070r112 = (C21070r1) this.A00;
                    C0v3 c0v3A053 = c21070r112.A0B;
                    if (c0v3A053 == null) {
                        c0v3A053 = c21070r112.A05();
                    }
                    InterfaceC12750aj c17t6 = c21070r112.A0W;
                    if (c17t6 == null) {
                        c17t6 = new C17T(c21070r112, 11);
                        c21070r112.A0W = c17t6;
                    }
                    C23050uS c23050uS = new C23050uS((C20880qi) c17t6.get(), c0v3A053, c21070r112.A0p, c21070r112.A0s);
                    AbstractC11170Te.A00(888590823);
                    return c23050uS;
                } catch (Throwable th2) {
                    th = th2;
                    i = -1976627921;
                    break;
                }
            case 14:
                AbstractC11170Te.A02("GlobalCleanup", -2105190483);
                try {
                    List list3 = C0q2.A05;
                    C21070r1 c21070r113 = (C21070r1) this.A00;
                    C21070r1 c21070r114 = C21070r1.A0t;
                    Application application4 = c21070r113.A08;
                    C0q2 c0q2 = new C0q2(application4, new C0q0(), application4.getDir("errorreporting", 0));
                    AbstractC11170Te.A00(-1214118721);
                    return c0q2;
                } catch (Throwable th3) {
                    th = th3;
                    i = -414201066;
                    break;
                }
            case 15:
                C23290uq c23290uq = new C23290uq();
                C24320xZ c24320xZ = ((C22250t1) this.A00).A00;
                c23290uq.A00 = (c24320xZ.A00.A9t || c24320xZ.A01.A9s) ? 0 : c24320xZ.A02.A1e;
                c23290uq.A01 = c24320xZ.A02.A1i;
                return c23290uq;
            case 16:
                C22260t2 c22260t2 = (C22260t2) this.A00;
                Application application5 = c22260t2.A00;
                C23400v1 c23400v13 = (C23400v1) c22260t2.A01.get();
                C23350uw c23350uw = new C23350uw();
                c23350uw.A00 = application5;
                c23350uw.A01 = c23400v13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23350uw;
            case 17:
                return C20390pk.A01(C0v3.A0B, ((C24320xZ) this.A00).A02.AAZ);
            case 18:
                List list4 = C0GV.A04;
                Uri uriA042 = C0C4.A04(AbstractC23410v2.A00("mobile", "reliability_event_log_upload").toString());
                C24750yX.A0C(uriA042);
                return new C0GX(uriA042, new C0GW(), null, ((C16390h0) this.A00).A7u);
            case 19:
                Application application6 = ((C24310xY) this.A00).A02;
                C0w9 c0w9 = new C0w9();
                c0w9.A00 = application6;
                long j2 = AbstractC23830wA.A00(c0w9, "breakpad_write_only_crash_thread", 0) == 1 ? 0L : 1L;
                int iA00 = C0w6.A00(application6, "breakpad_record_libs", 0);
                if (iA00 != 1) {
                    j = iA00 == 2 ? OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED : 512L;
                    if (C0w6.A04(application6, "breakpad_proc_smaps_enabled")) {
                        j2 |= OdexSchemeArtXdex.STATE_PGO_ATTEMPTED;
                    }
                    if (C0w6.A04(application6, "breakpad_disable_custom_data")) {
                        j2 |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED;
                    }
                    if (C0w6.A04(application6, "unifex_enable_async_stacks")) {
                        j2 |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED;
                    }
                    return Long.valueOf(j2);
                }
                j2 |= j;
                if (C0w6.A04(application6, "breakpad_proc_smaps_enabled")) {
                }
                if (C0w6.A04(application6, "breakpad_disable_custom_data")) {
                }
                if (C0w6.A04(application6, "unifex_enable_async_stacks")) {
                }
                return Long.valueOf(j2);
            case 20:
                return Boolean.valueOf(C0w6.A04(((C24310xY) this.A00).A02, "breakpad_coredump_enabled"));
            default:
                C16390h0 c16390h0 = ((C24320xZ) this.A00).A02;
                boolean z = c16390h0.A7X;
                String str = c16390h0.A2i;
                C16390h0.A00(str);
                String str2 = c16390h0.A2e;
                C16390h0.A00(str2);
                String str3 = c16390h0.A2m;
                C16390h0.A00(str3);
                String str4 = c16390h0.A2q;
                C16390h0.A00(str4);
                String str5 = c16390h0.A2s;
                C16390h0.A00(str5);
                C23400v1 c23400v14 = new C23400v1();
                c23400v14.A05 = z;
                c23400v14.A03 = str3;
                c23400v14.A04 = str4;
                c23400v14.A02 = str5;
                c23400v14.A01 = str;
                c23400v14.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23400v14;
        }
        AbstractC11170Te.A00(i);
        throw th;
    }
}
