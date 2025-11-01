package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.stash.core.FileStash;
import com.facebook.stash.core.Stash;
import com.facebook.storage.monitor.fbapps.FBAppsStorageResourceMonitor;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.2OZ */
/* loaded from: classes2.dex */
public final class C2OZ extends AbstractC874645f implements InterfaceC76653fj, InterfaceC883849v {
    public boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public C2OZ() {
        super((C32411Zu) AbstractC272018e.A05(67165));
        this.A01 = C273318u.A00(68957);
        this.A02 = C273518x.A00(132353);
        this.A03 = C273518x.A00(131091);
        this.A04 = C273518x.A00(131090);
    }

    @Override // p000X.AbstractC874645f
    public long A00(C878147b c878147b) {
        double d;
        long j;
        C5PD c5pd = (C5PD) C273418w.A0D(this.A01);
        C1S6 c1s6 = c878147b.A01;
        InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) C273418w.A0D(c5pd.A00);
        if (c1s6 != null) {
            long j2 = c1s6.A00;
            if (j2 > 0) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
                if (mobileConfigUnsafeContext.Ac4(36312312108553080L)) {
                    double d2 = j2;
                    long jAkJ = (long) (d2 * mobileConfigUnsafeContext.AkJ(37156737038811463L));
                    long jAkJ2 = c1s6.A01;
                    if (jAkJ2 >= j2) {
                        jAkJ2 = (long) (d2 * mobileConfigUnsafeContext.AkJ(37156737038942536L));
                    }
                    long jAkJ3 = c1s6.A02;
                    if (jAkJ3 >= j2) {
                        jAkJ3 = (long) (d2 * mobileConfigUnsafeContext.AkJ(37156737038745926L));
                    }
                    long jA07 = C05E.A01().A07(C0RG.A00);
                    long jAxI = mobileConfigUnsafeContext.AxI(36593787085457200L);
                    long j3 = Long.MAX_VALUE;
                    if (!mobileConfigUnsafeContext.Ac4(36312312108880761L)) {
                        C0M4 c0m4 = c5pd.A01.A00;
                        if (((FBAppsStorageResourceMonitor) c0m4.get()).A04()) {
                            j3 = jAkJ3;
                        } else if (((FBAppsStorageResourceMonitor) c0m4.get()).A03()) {
                            j3 = jAkJ2;
                        }
                    }
                    if (jA07 > jAxI) {
                        j2 = jAkJ;
                    } else {
                        if (jA07 > 2097152000) {
                            d = ((jA07 - 2097152000) * 1.0d) / (jAxI - 2097152000);
                            j = jAkJ - j2;
                        } else if (jA07 <= 1048576000) {
                            if (jA07 > 629145600) {
                                d = ((jA07 - 629145600) * 1.0d) / 4.194304E8d;
                                d2 = jAkJ2;
                                j = j2 - jAkJ2;
                            } else if (jA07 > 104857600) {
                                d = ((jA07 - 104857600) * 1.0d) / 5.24288E8d;
                                d2 = jAkJ3;
                                j = jAkJ2 - jAkJ3;
                            } else {
                                j2 = jAkJ3;
                            }
                        }
                        j2 = (long) (d2 + (j * d));
                    }
                    long jMin = Math.min(j3, j2);
                    if (Long.valueOf(jMin) != null) {
                        return jMin;
                    }
                }
            }
        }
        return super.A00(c878147b);
    }

    @Override // p000X.AbstractC874645f
    public C5PE A01(C878147b c878147b, File file) {
        InterfaceC88924Cq interfaceC88924CqA0N;
        long j;
        C24750yX.A0G(file, 0);
        if (C24750yX.areEqual(super.A04.A02(), C32471a2.A02)) {
            interfaceC88924CqA0N = C18N.A0N(this.A04);
            j = 18298845605141372L;
        } else {
            interfaceC88924CqA0N = C18N.A0N(this.A03);
            j = 36313239820442488L;
        }
        this.A00 = C18N.A1X(interfaceC88924CqA0N, j);
        return super.A01(c878147b, file);
    }

    @Override // p000X.AbstractC874645f
    public Map A02() {
        Map mapA02 = super.A02();
        C273418w.A0G(this.A02);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (int i = 0; i < 13; i++) {
        }
        mapA02.putAll(linkedHashMapA10);
        return mapA02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4ZY A04(C878147b c878147b, File file, boolean z) {
        C5PC c5pc;
        String str = c878147b.A03;
        if ("sqlite_stash".equals(str)) {
            C273418w.A0G(this.A02);
            C0OO.A00(null);
            throw C0RU.createAndThrow();
        }
        if ("stash".equals(str)) {
            Stash c2os = c878147b instanceof C2OP ? (Stash) ((C2OP) c878147b).A00.get() : null;
            if (!(c2os instanceof FileStash)) {
                c2os = new C2OS(super.A04, file);
            }
            FileStash fileStash = (FileStash) c2os;
            C24750yX.A0G(fileStash, 1);
            C5PA c5pa = new C5PA();
            c5pa.A00 = fileStash;
            c5pa.A01 = z;
            c5pc = c5pa;
        } else {
            C32411Zu c32411Zu = super.A04;
            C5PC c5pc2 = new C5PC();
            c5pc2.A00 = c32411Zu;
            c5pc2.A01 = file;
            c5pc = c5pc2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5pc;
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToMinimum() {
        super.A00 = AnonymousClass001.A0K();
        A03();
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToNothing() {
        Boolean boolA0K = AnonymousClass001.A0K();
        super.A00 = boolA0K;
        super.A01 = boolA0K;
        Iterator itA12 = AnonymousClass001.A12(A02());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            final File file = (File) entryA13.getKey();
            final C878147b c878147b = (C878147b) entryA13.getValue();
            this.A06.execute(new Runnable() { // from class: X.3ZN
                public static final String __redex_internal_original_name = "DefaultEvictionPluginController$deleteEverythingAsync$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C878147b c878147b2 = c878147b;
                    AbstractC874645f abstractC874645f = this;
                    File file2 = file;
                    synchronized (c878147b2) {
                        abstractC874645f.A04.A05(file2);
                    }
                }
            });
        }
    }
}
