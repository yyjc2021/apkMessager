package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.stash.core.FileStash;
import com.facebook.stash.core.Stash;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.45O */
/* loaded from: classes3.dex */
public abstract class C45O implements InterfaceC89584Fv {
    public static final AtomicInteger A04 = new AtomicInteger(0);
    public final LightweightQuickPerformanceLogger A00;
    public final InterfaceC884049y A01;
    public final C32411Zu A02;
    public final C1HD A03;

    public C45O(InterfaceC884049y interfaceC884049y, C1HD c1hd, C32411Zu c32411Zu) {
        C24750yX.A0G(interfaceC884049y, 1);
        C24750yX.A0G(c32411Zu, 2);
        C24750yX.A0G(c1hd, 3);
        this.A01 = interfaceC884049y;
        this.A02 = c32411Zu;
        this.A03 = c1hd;
        this.A00 = C32411Zu.A00(c32411Zu);
    }

    public static final C2OY A00(C45O c45o, C50712Li c50712Li, int i) {
        int iIncrementAndGet = A04.incrementAndGet();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c45o.A00;
        lightweightQuickPerformanceLogger.markerStart(42991640, iIncrementAndGet);
        try {
            String str = c50712Li.A05;
            lightweightQuickPerformanceLogger.markerAnnotate(42991640, iIncrementAndGet, "stash_name", str);
            C1S5 c1s5A02 = A02(c50712Li, str);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_path_retrieval");
            InterfaceC884049y interfaceC884049y = c45o.A01;
            File fileBOp = interfaceC884049y.BOp(A03(c50712Li), i);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_path_retrieval");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_path_migrator");
            File file = c50712Li.A04;
            if (file != null) {
                AbstractC96814g7.A00(file, fileBOp, false);
            }
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_path_migrator");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_stash_creation_with_wrappers");
            C2OY c2oyA01 = c45o.A01(c50712Li, fileBOp);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_stash_creation_with_wrappers");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_invoke_stash_plugins");
            A05(c2oyA01, c1s5A02);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_invoke_stash_plugins");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_register_stash_plugins");
            interfaceC884049y.Aw0().Cma(c1s5A02, fileBOp);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_register_stash_plugins");
            lightweightQuickPerformanceLogger.markerEnd(42991640, iIncrementAndGet, (short) 2);
            return c2oyA01;
        } catch (Throwable th) {
            lightweightQuickPerformanceLogger.markerEnd(42991640, iIncrementAndGet, (short) 3);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C2OY A01(C50712Li c50712Li, File file) {
        InterfaceC90164Io interfaceC90164Io;
        long j;
        List listA07;
        C24750yX.A0G(file, 0);
        final FileStash fileStashA06 = A06(file);
        C50722Lj c50722Lj = (C50722Lj) this;
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) ((C2OT) c50722Lj.A01.A00.get()).A00.get())).Ac4(36313686494879288L)) {
            fileStashA06 = new AbstractC89994Hs(fileStashA06) { // from class: X.35Z
                public final FileStash A00;

                {
                    super(fileStashA06);
                    this.A00 = fileStashA06;
                }

                @Override // p000X.AbstractC89994Hs
                public InputStream A04(String str) {
                    FileStash fileStash = this.A00;
                    File filePath = fileStash.getFilePath(str);
                    InputStream inputStreamA04 = super.A00 ? ((AbstractC89994Hs) fileStash).A04(str) : fileStash.read(str);
                    if (inputStreamA04 == null) {
                        return null;
                    }
                    C24750yX.A0G(filePath, 0);
                    if (!AbstractC38251l8.A00()) {
                        return inputStreamA04;
                    }
                    C676535a c676535a = new C676535a();
                    ((C38T) c676535a).A00 = inputStreamA04;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c676535a.A00 = new C48324MzJ(filePath, 0);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c676535a;
                }

                @Override // p000X.AbstractC89994Hs
                public OutputStream A05(String str) {
                    FileStash fileStash = this.A00;
                    File filePath = fileStash.getFilePath(str);
                    OutputStream outputStreamA05 = super.A00 ? ((AbstractC89994Hs) fileStash).A05(str) : fileStash.write(str);
                    boolean zA0Q = C24750yX.A0Q(0, filePath, outputStreamA05);
                    if (!AbstractC38251l8.A00()) {
                        return outputStreamA05;
                    }
                    C110675Gv c110675Gv = new C110675Gv(outputStreamA05);
                    c110675Gv.A00 = new C48324MzJ(filePath, zA0Q ? 1 : 0);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c110675Gv;
                }

                @Override // p000X.AbstractC89994Hs
                public byte[] A09(String str) throws IOException {
                    InputStream inputStreamA04 = A04(str);
                    if (inputStreamA04 == null) {
                        return null;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    AbstractC38271lA.A00(inputStreamA04, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C24750yX.A0C(byteArray);
                    return byteArray;
                }
            };
        }
        if (c50712Li.A09) {
            C2OU c2ou = new C2OU(fileStashA06);
            this.A02.A03(C0RG.A0C).execute(new Runnable() { // from class: X.2OV
                public static final String __redex_internal_original_name = "StashFactory$createWithKeyCache$1";

                public C2OV() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c2ou.getAllKeys();
                }
            });
            fileStashA06 = c2ou;
        }
        if (c50712Li.A0A) {
            throw AnonymousClass001.A0p();
        }
        List list = c50712Li.A08;
        if (list == null) {
            list = C17700kr.A00;
        }
        C0M4 c0m4 = c50722Lj.A04.A00;
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C2OW) c0m4.get()).A00.A00.get())).Ac4(36312312108094327L)) {
            C118045gr c118045gr = (C118045gr) C273418w.A0D(c50722Lj.A03);
            String str = c50712Li.A05;
            boolean z = c50712Li.A0C;
            C2OW c2ow = (C2OW) c0m4.get();
            if (str == null) {
                interfaceC90164Io = (InterfaceC90164Io) C273418w.A0D(c2ow.A00);
                j = 36594461392963802L;
                listA07 = C24750yX.A07(c118045gr.A00(str, C18N.A0B(interfaceC90164Io, j), z));
            } else {
                int iHashCode = str.hashCode();
                if (iHashCode != -1266389914) {
                    if (iHashCode != 518193134) {
                        if (iHashCode == 1937731655 && str.equals("graph_service_cache")) {
                            interfaceC90164Io = (InterfaceC90164Io) C273418w.A0D(c2ow.A00);
                            j = 36594461392636120L;
                        }
                    } else if (str.equals("fresco_small")) {
                        interfaceC90164Io = (InterfaceC90164Io) C273418w.A0D(c2ow.A00);
                        j = 36594461392701657L;
                    }
                    interfaceC90164Io = (InterfaceC90164Io) C273418w.A0D(c2ow.A00);
                    j = 36594461392963802L;
                } else if (!str.equals("fresco")) {
                }
                listA07 = C24750yX.A07(c118045gr.A00(str, C18N.A0B(interfaceC90164Io, j), z));
            }
        } else {
            listA07 = C17700kr.A00;
        }
        if (!list.isEmpty() || !listA07.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            arrayList.addAll(listA07);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!(next instanceof C4HA)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AnonymousClass001.A1D(next, "StashWithEvents can only be created with IStashEventListeners (passed ", sbA0k);
                    throw AnonymousClass001.A0M(" instead)", sbA0k);
                }
                arrayList2.add(next);
            }
            fileStashA06 = new AbstractC89994Hs(fileStashA06, arrayList2) { // from class: X.2OX
                public final List A00;
                public final FileStash A01;
                public final List A02;
                public final List A03;

                public C2OX(final FileStash fileStashA062, List arrayList22) {
                    super(fileStashA062);
                    this.A01 = fileStashA062;
                    this.A03 = new LinkedList();
                    this.A02 = new LinkedList();
                    this.A00 = new LinkedList();
                    Iterator it2 = arrayList22.iterator();
                    while (it2.hasNext()) {
                        C4HA c4ha = (C4HA) it2.next();
                        c4ha.AAQ(this);
                        if (c4ha.BYb(2)) {
                            this.A03.add(c4ha);
                        }
                        if (c4ha.BYb(1)) {
                            this.A02.add(c4ha);
                        }
                        if (c4ha.BYb(4)) {
                            this.A00.add(c4ha);
                        }
                    }
                }

                @NeverInline
                private final void A00(String str2, int i) {
                    Iterator it2 = this.A02.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC873244m) it2.next()).C7n(str2, i);
                    }
                }

                private final void A01(String str2, int i) {
                    Iterator it2 = this.A03.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC873244m) it2.next()).C9b(str2, i);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0 */
                /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
                @Override // p000X.AbstractC89994Hs
                public File A02(String str2) {
                    int iHasKey = 0;
                    if (this.A02.isEmpty()) {
                        return this.A01.getFile(str2);
                    }
                    try {
                        FileStash fileStash = this.A01;
                        File file2 = fileStash.getFile(str2);
                        iHasKey = fileStash.hasKey(str2);
                        iHasKey = iHasKey != 0 ? 6 : 1;
                        return file2;
                    } finally {
                        A00(str2, iHasKey);
                    }
                }

                @Override // p000X.AbstractC89994Hs
                public File A03(String str2) {
                    boolean zIsEmpty = this.A03.isEmpty();
                    FileStash fileStash = this.A01;
                    if (zIsEmpty) {
                        return fileStash.insertFile(str2);
                    }
                    int i = fileStash.hasKey(str2) ? 8 : 0;
                    try {
                        return fileStash.insertFile(str2);
                    } finally {
                        A01(str2, i | 4 | 2);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0 */
                /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
                @Override // p000X.AbstractC89994Hs
                public InputStream A04(String str2) {
                    int i = 0;
                    if (this.A02.isEmpty()) {
                        return this.A01.read(str2);
                    }
                    try {
                        i = this.A01.read(str2);
                        i = i != 0 ? 6 : 1;
                        return i;
                    } finally {
                        A00(str2, i);
                    }
                }

                @Override // p000X.AbstractC89994Hs
                public OutputStream A05(String str2) throws Throwable {
                    if (this.A03.isEmpty()) {
                        return this.A01.write(str2);
                    }
                    try {
                        FileStash fileStash = this.A01;
                        i = fileStash.hasKey(str2) ? 8 : 0;
                        OutputStream outputStreamWrite = fileStash.write(str2);
                        A01(str2, outputStreamWrite != null ? i | 4 | 2 : 1);
                        return outputStreamWrite;
                    } catch (IOException e) {
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            i = 1;
                            A01(str2, i);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        A01(str2, i);
                        throw th;
                    }
                }

                @Override // p000X.AbstractC89994Hs
                public void A06(String str2, byte[] bArr) {
                    boolean zIsEmpty = this.A03.isEmpty();
                    FileStash fileStash = this.A01;
                    if (zIsEmpty) {
                        fileStash.write(str2, bArr);
                        return;
                    }
                    int i = fileStash.hasKey(str2) ? 8 : 0;
                    try {
                        try {
                            fileStash.write(str2, bArr);
                            A01(str2, i | 2);
                        } catch (IOException e) {
                            i |= 1;
                            throw e;
                        }
                    } catch (Throwable th) {
                        A01(str2, i);
                        throw th;
                    }
                }

                @Override // p000X.AbstractC89994Hs
                public boolean A07(String str2) {
                    return A08(str2, 0);
                }

                @Override // p000X.AbstractC89994Hs
                public boolean A08(String str2, int i) {
                    List list2 = this.A00;
                    boolean zIsEmpty = list2.isEmpty();
                    boolean zRemove = this.A01.remove(str2, i);
                    if (!zIsEmpty) {
                        int i2 = zRemove ? 2 : 1;
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC873244m) it2.next()).CP3(i, i2, str2);
                        }
                    }
                    return zRemove;
                }

                @Override // p000X.AbstractC89994Hs
                public byte[] A09(String str2) throws Throwable {
                    if (this.A02.isEmpty()) {
                        return this.A01.readResourceToMemory(str2);
                    }
                    int i = 0;
                    try {
                        byte[] resourceToMemory = this.A01.readResourceToMemory(str2);
                        A00(str2, resourceToMemory != null ? 2 : 1);
                        return resourceToMemory;
                    } catch (IOException e) {
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            i = 1;
                            A00(str2, i);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        A00(str2, i);
                        throw th;
                    }
                }
            };
        }
        return new C2OY(this.A00, fileStashA062, c50712Li.A05, c50712Li.A06, c50712Li.A0B);
    }

    public static final C1S5 A02(C50712Li c50712Li, String str) {
        C24750yX.A0G(str, 1);
        C1S5 c1s5 = new C1S5(str);
        c1s5.A00 = -1;
        c1s5.A01(c50712Li.A03);
        C1S6 c1s6 = c50712Li.A01;
        if (c1s6 == null && c50712Li.A02 == null) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0k("Config for ", c50712Li.A05, " didn't specify an eviction config. Is this what you want?"));
        }
        C2OP c2op = new C2OP(c1s6, c50712Li.A02, "stash", c50712Li.A05);
        c2op.A00 = new WeakReference(null);
        c1s5.A01(c2op);
        return c1s5;
    }

    public static final C2OR A03(C50712Li c50712Li) {
        C2OQ c2oq = new C2OQ();
        String str = c50712Li.A07;
        if (str != null) {
            c2oq.A02("__subdir__", str);
        }
        C32471a2 c32471a2 = c50712Li.A00;
        if (c32471a2 != null) {
            c2oq.A02("__scope__", c32471a2.A01);
            c2oq.A00 = c32471a2;
        }
        File file = c50712Li.A04;
        if (file != null) {
            c2oq.A01 = file;
        }
        return new C2OR(c2oq);
    }

    public static final C50712Li A04(C50712Li c50712Li, int i) {
        C1S6 c1s6A00;
        C1S7 c1s7A01;
        C50682Lf c50682Lf;
        String strA00;
        C1S3 c1s3;
        if (c50712Li != null) {
            String str = c50712Li.A05;
            if (!"<override-ignore>".equals(str) || (c1s3 = c50712Li.A03) != null) {
                throw AnonymousClass001.A0L("Cannot override cache name or UserScopeConfig. Use CacheLike.builderForOverrides().");
            }
            c1s6A00 = c50712Li.A01;
            if (c1s6A00 == null) {
                c1s6A00 = C1S2.A00(i);
            }
            c1s7A01 = c50712Li.A02;
            if (c1s7A01 == null) {
                c1s7A01 = C1S2.A01(i);
            }
            c50682Lf = new C50682Lf();
            C24750yX.A0G(str, 0);
            c50682Lf.A05 = str;
            c50682Lf.A06 = c50712Li.A06;
            c50682Lf.A09 = c50712Li.A09;
            c50682Lf.A0A = c50712Li.A0A;
            c50682Lf.A0B = c50712Li.A0B;
            c50682Lf.A00 = c50712Li.A00;
            c50682Lf.A03 = c1s3;
            c50682Lf.A01 = c1s6A00;
            c50682Lf.A02 = c1s7A01;
            c50682Lf.A08 = c50712Li.A08;
            c50682Lf.A07 = c50712Li.A07;
            c50682Lf.A04 = c50712Li.A04;
        } else {
            c1s6A00 = C1S2.A00(i);
            c1s7A01 = C1S2.A01(i);
            c50682Lf = new C50682Lf();
        }
        String strA03 = C1S2.A03(i);
        C24750yX.A0C(strA03);
        c50682Lf.A05 = strA03;
        switch (i) {
            case 151248367:
                strA00 = "graph_service_cache";
                break;
            case 1135097519:
                strA00 = "videocache_logging";
                break;
            case 1366683637:
                strA00 = "images";
                break;
            case 1612606635:
                strA00 = C18M.A00(1201);
                break;
            case 1684905197:
                strA00 = "ras_blobs";
                break;
            default:
                strA00 = null;
                break;
        }
        c50682Lf.A06 = strA00;
        c50682Lf.A03 = C1S2.A02(i);
        c50682Lf.A01 = c1s6A00;
        c50682Lf.A02 = c1s7A01;
        return new C50712Li(c50682Lf);
    }

    public static final void A05(Stash stash, C1S5 c1s5) {
        Iterator it = new ArrayList(c1s5.A04.values()).iterator();
        while (it.hasNext()) {
            C4KT c4kt = (C4KT) it.next();
            if (c4kt instanceof C2OP) {
                ((C2OP) c4kt).A00 = new WeakReference(stash);
            }
        }
    }

    public abstract C2OS A06(File file);

    public /* synthetic */ Stash A07() {
        return A00(this, A04(null, 1753278902), 1753278902);
    }

    public final C2OY A08(C50712Li c50712Li, C32471a2 c32471a2, int i) {
        C50712Li c50712LiA04 = A04(c50712Li, i);
        int iIncrementAndGet = A04.incrementAndGet();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A00;
        lightweightQuickPerformanceLogger.markerStart(42991640, iIncrementAndGet);
        try {
            String str = c50712LiA04.A05;
            lightweightQuickPerformanceLogger.markerAnnotate(42991640, iIncrementAndGet, "stash_name", str);
            C1S5 c1s5A02 = A02(c50712LiA04, str);
            c1s5A02.A01 = c32471a2;
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_path_retrieval");
            InterfaceC884049y interfaceC884049y = this.A01;
            File fileBOn = interfaceC884049y.BOn(A03(c50712LiA04), c32471a2, i);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_path_retrieval");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_path_migrator");
            File file = c50712LiA04.A04;
            if (file != null) {
                AbstractC96814g7.A00(file, fileBOn, false);
            }
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_path_migrator");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_stash_creation_with_wrappers");
            C2OY c2oyA01 = A01(c50712LiA04, fileBOn);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_stash_creation_with_wrappers");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_invoke_stash_plugins");
            A05(c2oyA01, c1s5A02);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_invoke_stash_plugins");
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "start_register_stash_plugins");
            interfaceC884049y.Aw0().Cma(c1s5A02, fileBOn);
            lightweightQuickPerformanceLogger.markerPoint(42991640, iIncrementAndGet, "end_register_stash_plugins");
            lightweightQuickPerformanceLogger.markerEnd(42991640, iIncrementAndGet, (short) 2);
            return c2oyA01;
        } catch (Throwable th) {
            lightweightQuickPerformanceLogger.markerEnd(42991640, iIncrementAndGet, (short) 3);
            throw th;
        }
    }

    @Override // p000X.InterfaceC89584Fv
    public Stash AMI(int i) {
        return A00(this, A04(null, i), i);
    }
}
