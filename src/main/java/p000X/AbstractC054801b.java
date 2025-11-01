package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import com.facebook.profilo.mmapbuf.core.MmapBufferManager;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* renamed from: X.01b */
/* loaded from: classes.dex */
public abstract class AbstractC054801b {
    public static void A00(Context context, SparseArray sparseArray, C0MM c0mm, String str, AbstractC24870yj[] abstractC24870yjArr, C01a[] c01aArr, boolean z) {
        C0Mj c0MjAq0;
        C0MM c054901e = c0mm;
        if (c0mm != null && c0mm.Aq0() == null) {
            throw AnonymousClass001.A0L("Non-null config provider with null config");
        }
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L("Null or empty process name");
        }
        if (abstractC24870yjArr == null || abstractC24870yjArr.length < 1) {
            throw AnonymousClass001.A0L("Null or empty list of trace providers");
        }
        if (sparseArray.size() < 1) {
            throw AnonymousClass001.A0L("Null or empty list of controllers");
        }
        if (c054901e == null) {
            c054901e = new C054901e();
        }
        C01l c01l = new C01l(c054901e, new C055201k(), new C055101i(context), str, abstractC24870yjArr, z);
        if (!AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(C01l.A0D, null, c01l)) {
            throw AnonymousClass001.A0P("Orchestrator already initialized");
        }
        synchronized (c01l) {
            c0MjAq0 = c01l.A00.Aq0();
            if (c0MjAq0 == null) {
                throw AnonymousClass001.A0L("We only support v2 configs now!");
            }
        }
        synchronized (c01l) {
            C055101i c055101i = c01l.A03;
            File file = c055101i.A06;
            MmapBufferManager mmapBufferManager = MmapBufferManager.$redex_init_class;
            MmapBufferManager mmapBufferManager2 = new MmapBufferManager(c055101i.A04);
            c01l.A04 = mmapBufferManager2;
            String str2 = c01l.A08;
            if (C055401p.A0C != null) {
                throw AnonymousClass001.A0P("TraceControl already initialized");
            }
            synchronized (C055401p.class) {
                try {
                    if (C055401p.A0C != null) {
                        throw AnonymousClass001.A0P("TraceControl already initialized");
                    }
                    C055401p.A0C = new C055401p(sparseArray, c0MjAq0, c01l, c01l, mmapBufferManager2, file, str2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            C20050pB.loadLibrary("profilo");
            C01l.A01(c0MjAq0, c01l);
            c055101i.A01 = TimeUnit.DAYS.toSeconds(1L) * 1000;
            c055101i.A00 = 10;
            c01l.A07.A00.add(new C055601t());
        }
        if (c01aArr != null) {
            for (C01a c01a : c01aArr) {
                C01l.A00().A07.A00.add(c01a);
            }
        }
    }
}
