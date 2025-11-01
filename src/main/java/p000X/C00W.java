package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.provider.api.ExternalApiProvider;
import com.facebook.profilo.provider.class_load.ClassLoadProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.profilo.provider.gcstats.GcStatsProvider;
import com.facebook.profilo.provider.libcio.LibcIOProvider;
import com.facebook.profilo.provider.mappings.MemoryMappingsProvider;
import com.facebook.profilo.provider.memory.MemoryAllocationProvider;
import com.facebook.profilo.provider.memorymappings.MemoryMappingActionsProvider;
import com.facebook.profilo.provider.nativememory.NativeMemoryAllocationProvider;
import com.facebook.profilo.provider.stacktrace.StackFrameThread;
import com.facebook.profilo.provider.systemcounters.SystemCounterThread;
import com.facebook.profilo.provider.threadlifecycle.ThreadLifecycleProvider;
import com.facebook.profilo.provider.threadmetadata.ThreadMetadataProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.system.DelegateLastClassLoader;
import java.util.ArrayList;

/* renamed from: X.00W */
/* loaded from: classes.dex */
public abstract class C00W {
    public static AbstractC24870yj[] A00(Context context) {
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(ExternalProviders.A07);
        arrayList.add(ExternalProviders.A00);
        arrayList.add(ExternalProviders.A01);
        arrayList.add(ExternalProviders.A02);
        arrayList.add(ExternalProviders.A03);
        arrayList.add(ExternalProviders.A04);
        arrayList.add(ExternalProviders.A05);
        arrayList.add(ExternalProviders.A06);
        arrayList.add(ExternalProviders.A08);
        arrayList.add(new ExternalApiProvider());
        arrayList.add(new ThreadMetadataProvider());
        arrayList.add(new C00k(null, null));
        if ((C09280Jv.class.getClassLoader() instanceof DelegateLastClassLoader) || C09280Jv.A00.get()) {
            arrayList.add(new ClassLoadProvider());
        }
        arrayList.add(new StackFrameThread(context));
        int i = SystemCounterThread.PROVIDER_SYSTEM_COUNTERS;
        arrayList.add(new SystemCounterThread(new C00r()));
        arrayList.add(new C054400u());
        arrayList.add(new MemoryAllocationProvider());
        arrayList.add(C00z.A00());
        arrayList.add(new AnonymousClass010());
        arrayList.add(new LibcIOProvider());
        arrayList.add(new AnonymousClass014());
        AnonymousClass019 anonymousClass019 = new AnonymousClass019(null, null);
        anonymousClass019.A00 = context;
        arrayList.add(anonymousClass019);
        arrayList.add(new MemoryMappingsProvider());
        arrayList.add(new C0KB(context) { // from class: X.01C
            public int A00;
            public String A01;
            public String A02;
            public final Context A03;

            public C01C(Context context2) {
                super(null, null);
                Context applicationContext = context2.getApplicationContext();
                this.A03 = applicationContext != null ? applicationContext : context2;
            }

            @Override // p000X.C0KB
            public void logOnTraceEnd(TraceContext traceContext, C0MU c0mu) throws PackageManager.NameNotFoundException {
                Context context2;
                PackageManager packageManager;
                if (this.A02 == null && (packageManager = (context2 = this.A03).getPackageManager()) != null) {
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                        this.A02 = packageInfo.versionName;
                        this.A00 = packageInfo.versionCode;
                        try {
                            this.A01 = packageManager.getInstallerPackageName(context2.getPackageName());
                        } catch (RuntimeException unused) {
                            this.A01 = "<exception>";
                        }
                    } catch (PackageManager.NameNotFoundException | RuntimeException unused2) {
                    }
                }
                if (this.A02 != null) {
                    Buffer buffer = traceContext.A09;
                    BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8126519, 0, 0L), "App version"), this.A02);
                    BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8126518, 0, this.A00);
                    int iWriteBytesEntry = BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 0, 0, 0L), "Installer");
                    String str = this.A01;
                    if (str == null) {
                        str = StrictModeDI.empty;
                    }
                    BufferLogger.writeBytesEntry(buffer, 0, 57, iWriteBytesEntry, str);
                }
            }
        });
        arrayList.add(new NativeMemoryAllocationProvider(context2));
        int i2 = MemoryMappingActionsProvider.PROVIDER_MAPPINGS;
        arrayList.add(new MemoryMappingActionsProvider("profilo_memory_mapping_actions", new Runnable() { // from class: X.01G
            public static final String __redex_internal_original_name = "MemoryMappingActionsProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = MemoryMappingActionsProvider.PROVIDER_MAPPINGS;
                C20050pB.loadLibrary("profilo_memory_mapping_actions");
            }
        }));
        arrayList.add(new ThreadLifecycleProvider());
        arrayList.add(new GcStatsProvider());
        return (AbstractC24870yj[]) arrayList.toArray(new AbstractC24870yj[arrayList.size()]);
    }
}
