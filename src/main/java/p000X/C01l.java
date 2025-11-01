package p000X;

import android.os.Process;
import android.util.Log;
import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import com.facebook.common.dextricks.Constants;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.mmapbuf.core.MmapBufferManager;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: X.01l */
/* loaded from: classes.dex */
public final class C01l implements C0NV, C0Kt, InterfaceC09580Ln, C0MU {
    public static AtomicReference A0D = new AtomicReference(null);
    public C0MM A00;
    public InterfaceC09420Kp A02;
    public C055101i A03;
    public MmapBufferManager A04;
    public AbstractC24870yj[] A05;
    public AbstractC24870yj[] A06;
    public final C055201k A07;
    public final String A08;
    public final boolean A0B;
    public final Object A09 = new Object();
    public volatile C0Mj A0C = null;
    public InterfaceC24860yi A01 = null;
    public final Random A0A = new Random();

    public void A08() {
        InterfaceC24860yi interfaceC24860yi;
        InterfaceC09420Kp interfaceC09420Kp;
        InterfaceC24860yi interfaceC24860yiBMA;
        synchronized (this) {
            if (this.A01 == null && (interfaceC09420Kp = this.A02) != null && (interfaceC24860yiBMA = interfaceC09420Kp.BMA()) != null) {
                if (this.A01 != interfaceC24860yiBMA) {
                    this.A01 = interfaceC24860yiBMA;
                }
            }
            interfaceC24860yi = this.A01;
        }
        if (interfaceC24860yi != null) {
            C055101i c055101i = this.A03;
            File file = c055101i.A05;
            File file2 = c055101i.A06;
            long j = c055101i.A01;
            FilenameFilter filenameFilter = C055101i.A07;
            C055101i.A01(c055101i, file, file2, new FilenameFilter[]{filenameFilter}, j);
            File[] fileArrListFiles = file.listFiles(filenameFilter);
            List listAsList = fileArrListFiles == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles);
            Collections.sort(listAsList, new C270417n(c055101i, 0));
            long j2 = c055101i.A01;
            FilenameFilter filenameFilter2 = C055101i.A08;
            C055101i.A01(c055101i, file, file2, new FilenameFilter[]{filenameFilter2}, j2);
            File[] fileArrListFiles2 = file.listFiles(filenameFilter2);
            List listAsList2 = fileArrListFiles2 == null ? Collections.EMPTY_LIST : Arrays.asList(fileArrListFiles2);
            Collections.sort(listAsList2, new C270417n(c055101i, 1));
            interfaceC24860yi.DJm(this, listAsList, listAsList2);
        }
    }

    public void A09(C0MM c0mm) {
        synchronized (this) {
            if (c0mm.equals(this.A00)) {
                return;
            }
            C055201k c055201k = this.A07;
            c055201k.CHC();
            synchronized (this) {
                this.A00 = c0mm;
                A01(c0mm.Aq0(), this);
            }
            c055201k.Bx6();
        }
    }

    public synchronized void A0A(C01a c01a) {
        this.A07.A00.remove(c01a);
    }

    @Override // p000X.InterfaceC09580Ln
    public void Cap(TraceContext traceContext) {
        AbstractC24870yj[] abstractC24870yjArr;
        synchronized (this) {
            abstractC24870yjArr = this.A05;
        }
        for (AbstractC24870yj abstractC24870yj : abstractC24870yjArr) {
            abstractC24870yj.onEnable(traceContext, this);
        }
        C055201k c055201k = this.A07;
        c055201k.CN5(traceContext);
        c055201k.onTraceStart(traceContext);
    }

    @Override // p000X.C0Kt
    public void Cck(File file) {
        synchronized (this) {
            C055101i c055101i = this.A03;
            File file2 = c055101i.A06;
            if (C055101i.A03(c055101i, file, AnonymousClass001.A0F(file2, file.getName()))) {
                C055101i.A02(c055101i, file2, new FilenameFilter[]{C055101i.A07, C055101i.A08}, c055101i.A00);
            }
        }
        this.A07.Cck(file);
    }

    @Override // p000X.InterfaceC09580Ln
    public void onTraceAbort(TraceContext traceContext) {
        AbstractC24870yj[] abstractC24870yjArr;
        AbstractC24870yj[] abstractC24870yjArr2;
        int i;
        synchronized (this) {
            abstractC24870yjArr = this.A05;
            abstractC24870yjArr2 = this.A06;
        }
        this.A07.onTraceAbort(traceContext);
        int i2 = traceContext.A02;
        synchronized (TraceEvents.class) {
            TraceEvents.sProviders = TraceEvents.nativeDisableProviders(i2);
        }
        synchronized (this.A09) {
            for (AbstractC24870yj abstractC24870yj : abstractC24870yjArr2) {
                abstractC24870yj.onDisable(traceContext, this);
            }
        }
        for (AbstractC24870yj abstractC24870yj2 : abstractC24870yjArr) {
            abstractC24870yj2.onDisable(traceContext, this);
        }
    }

    public static C01l A00() {
        C01l c01l = (C01l) A0D.get();
        if (c01l != null) {
            return c01l;
        }
        throw AnonymousClass001.A0P("TraceOrchestrator has not been initialized");
    }

    public static void A01(C0Mj c0Mj, C01l c01l) {
        if (c0Mj.equals(c01l.A0C)) {
            return;
        }
        c01l.A0C = c0Mj;
        C055401p c055401p = C055401p.A0C;
        if (c055401p == null) {
            throw AnonymousClass001.A0P("Performing config change before TraceControl has been initialized");
        }
        AtomicReference atomicReference = c055401p.A04;
        AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(atomicReference, atomicReference.get(), c0Mj);
        Log.w("Profilo/TraceControl", AbstractC10760Rg.A0W("Loom client config id: ", c0Mj.getID()));
    }

    private void A02(TraceContext traceContext) {
        for (Buffer buffer : traceContext.A0F) {
            if (!this.A04.deallocateBuffer(buffer)) {
                Log.e("Profilo/TraceOrchestrator", AbstractC10760Rg.A0Z("Could not release memory for buffer for trace: ", traceContext.A0D));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(TraceContext traceContext) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        File file;
        File parentFile;
        String name;
        C01j c01j;
        File file2 = traceContext.A0A;
        if (file2.isDirectory()) {
            z = file2.list().length > 1;
        }
        File file3 = traceContext.A0A;
        if (z) {
            file = null;
            if (file3.isDirectory()) {
                File file4 = new File(file3.getParent(), AbstractC10760Rg.A0Z(file3.getName(), ".zip.tmp"));
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file4), Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                    try {
                        ZipOutputStream zipOutputStream = new ZipOutputStream(bufferedOutputStream);
                        try {
                            A05(file3, ".", zipOutputStream);
                            zipOutputStream.flush();
                            zipOutputStream.finish();
                            zipOutputStream.close();
                            bufferedOutputStream.close();
                            file = file4;
                        } finally {
                        }
                    } finally {
                    }
                } catch (IOException unused) {
                    file4.delete();
                }
            }
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH-mm-ss", Locale.US).format(new Date());
            parentFile = file.getParentFile();
            name = AbstractC10760Rg.A0k(str, "-", file.getName());
        } else {
            File[] fileArrListFiles = file3.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            file = fileArrListFiles[0];
            parentFile = traceContext.A0A.getParentFile();
            name = file.getName();
        }
        File fileA0F = AnonymousClass001.A0F(parentFile, name);
        if (file.renameTo(fileA0F)) {
            C055201k c055201k = this.A07;
            if (c055201k.ADp(traceContext, fileA0F)) {
                synchronized (this) {
                    boolean z2 = (traceContext.A03 & 3) != 0;
                    C055101i c055101i = this.A03;
                    c055101i.A04(fileA0F, z2);
                    A08();
                    c01j = c055101i.A02;
                    c055101i.A02 = new C01j();
                }
                c055201k.Cao(traceContext);
                c055201k.Can(c01j.A02 + c01j.A03 + c01j.A01 + c01j.A04, c01j.A06, c01j.A05, c01j.A00);
            }
        }
    }

    public static boolean A06() {
        return A0D.get() != null;
    }

    public C0Mj A07() {
        return this.A0C;
    }

    @Override // p000X.C0MU
    public File Anc(AbstractC24870yj abstractC24870yj, TraceContext traceContext) {
        File file;
        if ((traceContext.A03 & 2) == 0) {
            HashSet hashSetA03 = ProvidersRegistry.A00.A03(abstractC24870yj.getSupportedProviders());
            if (!hashSetA03.isEmpty()) {
                synchronized (this) {
                    file = this.A03.A06;
                }
                File fileA0F = AnonymousClass001.A0F(AnonymousClass001.A0F(file, traceContext.A0D.replace("+", "_p_").replace("/", "_s_")), "extra");
                if (!fileA0F.isDirectory() && !fileA0F.mkdirs()) {
                    Log.w("Profilo/TraceOrchestrator", "Failed to create extra data file! This could be because another process created it");
                    if (!fileA0F.exists() || !fileA0F.isDirectory()) {
                        return null;
                    }
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(this.A08);
                sbA0k.append("-");
                sbA0k.append(Process.myPid());
                sbA0k.append("-");
                return AnonymousClass001.A0F(fileA0F, AnonymousClass001.A0e(AnonymousClass001.A0h(hashSetA03.iterator()), sbA0k));
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC09580Ln
    public void Caq(TraceContext traceContext) {
        AbstractC24870yj[] abstractC24870yjArr;
        ArrayList arrayList;
        synchronized (TraceEvents.class) {
            C24890yl c24890yl = ProvidersRegistry.A00;
            ArrayList arrayList2 = c24890yl.A01;
            int iA00 = c24890yl.A00(arrayList2);
            if (iA00 != TraceEvents.sLastNameRefreshProvidersState) {
                TraceEvents.sLastNameRefreshProvidersState = iA00;
                synchronized (arrayList2) {
                    arrayList = new ArrayList(arrayList2);
                }
                int size = arrayList.size();
                int[] iArr = new int[size];
                String[] strArr = new String[size];
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    String str = (String) it.next();
                    strArr[i] = str;
                    iArr[i] = c24890yl.A01(str);
                    i++;
                }
                TraceEvents.nativeRefreshProviderNames(iArr, strArr);
            }
        }
        int i2 = traceContext.A02;
        synchronized (TraceEvents.class) {
            TraceEvents.sProviders = TraceEvents.nativeEnableProviders(i2);
        }
        synchronized (this) {
            abstractC24870yjArr = this.A06;
        }
        synchronized (this.A09) {
            for (AbstractC24870yj abstractC24870yj : abstractC24870yjArr) {
                abstractC24870yj.onEnable(traceContext, this);
            }
        }
    }

    @Override // p000X.C0NV
    public void Cat(TraceContext traceContext, int i) {
        C0Mj c0Mj;
        int iOptSystemConfigParamInt;
        try {
            this.A07.Cat(traceContext, i);
            AbstractC10760Rg.A1F("Trace is aborted with code: ", AbstractC24900yn.A00(i), "Profilo/TraceOrchestrator");
            C055401p c055401p = C055401p.A0C;
            if (c055401p == null) {
                throw AnonymousClass001.A0P("No TraceControl when cleaning up aborted trace");
            }
            c055401p.A0D(traceContext.A06, i);
            if (this.A0B) {
                File file = traceContext.A0A;
                if (file.exists()) {
                    synchronized (this) {
                        try {
                            c0Mj = this.A0C;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (c0Mj != null && i == 4 && (iOptSystemConfigParamInt = c0Mj.optSystemConfigParamInt("system_config.timed_out_upload_sample_rate", 0)) != 0 && this.A0A.nextInt(iOptSystemConfigParamInt) == 0) {
                        A03(traceContext);
                    }
                    try {
                        A04(file);
                    } catch (Exception e) {
                        Log.e("Profilo/TraceOrchestrator", "failed to delete directory", e);
                    }
                }
            }
        } finally {
            A02(traceContext);
        }
    }

    @Override // p000X.C0NV
    public void Cau(TraceContext traceContext) {
        try {
            this.A07.Cau(traceContext);
            if (traceContext.A0A.exists() && this.A0B) {
                A03(traceContext);
                try {
                    A04(traceContext.A0A);
                } catch (Exception e) {
                    Log.e("Profilo/TraceOrchestrator", "failed to delete directory", e);
                }
            }
        } finally {
            A02(traceContext);
        }
    }

    @Override // p000X.C0NV
    public void Cav(TraceContext traceContext, Throwable th) {
        Log.e("Profilo/TraceOrchestrator", "Write exception", th);
        this.A07.Cav(traceContext, th);
        Cat(traceContext, 8);
    }

    @Override // p000X.C0NV
    public void Caw(TraceContext traceContext) {
        this.A07.Caw(traceContext);
    }

    @Override // p000X.C0Kt
    public void Ccd(File file, int i) {
        this.A07.Ccd(file, i);
    }

    @Override // p000X.InterfaceC09580Ln
    public void onTraceStop(TraceContext traceContext) throws NumberFormatException {
        AbstractC24870yj[] abstractC24870yjArr;
        AbstractC24870yj[] abstractC24870yjArr2;
        long id;
        String strA01;
        synchronized (this) {
            abstractC24870yjArr = this.A05;
            abstractC24870yjArr2 = this.A06;
        }
        if (this.A0B) {
            if (!traceContext.A08.A02("trace_config.trace_config_id_switch", false) || (strA01 = traceContext.A08.A01("trace_config.id", null)) == null) {
                id = 0;
            } else {
                id = Long.parseLong(strA01);
                if (id == 0) {
                }
                BufferLogger.writeStandardEntry(traceContext.A09, 6, 52, 0L, 0, 8126470, 0, id);
            }
            C0Mj c0Mj = traceContext.A07;
            if (c0Mj != null) {
                id = c0Mj.getID();
            }
            BufferLogger.writeStandardEntry(traceContext.A09, 6, 52, 0L, 0, 8126470, 0, id);
        }
        int activeProviders = 0;
        for (AbstractC24870yj abstractC24870yj : abstractC24870yjArr) {
            activeProviders |= abstractC24870yj.getActiveProviders();
        }
        for (AbstractC24870yj abstractC24870yj2 : abstractC24870yjArr2) {
            activeProviders |= abstractC24870yj2.getActiveProviders();
        }
        int i = traceContext.A02;
        int i2 = i & activeProviders;
        synchronized (TraceEvents.class) {
            TraceEvents.sProviders = TraceEvents.nativeDisableProviders(i);
        }
        synchronized (this.A09) {
            for (AbstractC24870yj abstractC24870yj3 : abstractC24870yjArr2) {
                abstractC24870yj3.onDisable(traceContext, this);
            }
        }
        for (AbstractC24870yj abstractC24870yj4 : abstractC24870yjArr) {
            abstractC24870yj4.onDisable(traceContext, this);
        }
        C055201k c055201k = this.A07;
        c055201k.CN6(traceContext, i2);
        c055201k.onTraceStop(traceContext);
    }

    public C01l(C0MM c0mm, C055201k c055201k, C055101i c055101i, String str, AbstractC24870yj[] abstractC24870yjArr, boolean z) {
        this.A00 = c0mm;
        this.A03 = c055101i;
        this.A07 = c055201k;
        this.A08 = str;
        this.A0B = z;
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (AbstractC24870yj abstractC24870yj : abstractC24870yjArr) {
                if (abstractC24870yj.requiresSynchronousCallbacks()) {
                    arrayList.add(abstractC24870yj);
                } else {
                    arrayList2.add(abstractC24870yj);
                }
            }
            this.A05 = (AbstractC24870yj[]) arrayList2.toArray(new AbstractC24870yj[arrayList2.size()]);
            this.A06 = (AbstractC24870yj[]) arrayList.toArray(new AbstractC24870yj[arrayList.size()]);
        }
    }

    public static void A04(File file) {
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list != null) {
                for (String str : list) {
                    File fileA0F = AnonymousClass001.A0F(file, str);
                    if (fileA0F.isDirectory()) {
                        A04(fileA0F);
                    } else {
                        fileA0F.delete();
                    }
                }
            }
            file.delete();
        }
    }

    public static void A05(File file, String str, ZipOutputStream zipOutputStream) throws IOException {
        File absoluteFile = AnonymousClass001.A0F(file, str).getAbsoluteFile();
        URI uri = file.toURI();
        for (String str2 : absoluteFile.list()) {
            File fileA0F = AnonymousClass001.A0F(absoluteFile, str2);
            if (fileA0F.exists()) {
                String path = uri.relativize(fileA0F.toURI()).getPath();
                if (fileA0F.isFile()) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(AnonymousClass001.A0F(file, path));
                        try {
                            byte[] bArr = new byte[1024];
                            zipOutputStream.putNextEntry(new ZipEntry(path));
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                } else {
                                    zipOutputStream.write(bArr, 0, i);
                                }
                            }
                            fileInputStream.close();
                        } finally {
                        }
                    } finally {
                        zipOutputStream.closeEntry();
                    }
                } else if (fileA0F.isDirectory()) {
                    A05(file, path, zipOutputStream);
                }
            }
        }
    }
}
