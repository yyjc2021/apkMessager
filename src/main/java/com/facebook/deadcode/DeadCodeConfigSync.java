package com.facebook.deadcode;

import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import com.facebook.common.dextricks.classid.ClassId;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.irpgo.IRPGO;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import p000X.AbstractC10760Rg;
import p000X.AbstractC28041Cc;
import p000X.AbstractC62132rj;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C0w6;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1DO;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273518x;
import p000X.C28061Ce;
import p000X.C62112rg;
import p000X.InterfaceC88924Cq;

/* loaded from: classes4.dex */
public final class DeadCodeConfigSync {
    public static final C28061Ce A06 = AbstractC28041Cc.A0B.A06("mdcd_previous_collection_time");
    public boolean A00;
    public boolean A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04 = C273518x.A00(131091);
    public final C0M4 A05;

    public DeadCodeConfigSync() {
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = new C271918d(131137);
        this.A03 = new C271818c(16518);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x006c  */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean zAcD;
        boolean z;
        boolean zAcD2;
        long jAxU;
        ?? r3;
        int i;
        if (EndToEnd.isRunningEndToEndTest()) {
            return;
        }
        C0M4 c0m4 = this.A04;
        InterfaceC88924Cq interfaceC88924Cq = (InterfaceC88924Cq) c0m4.get();
        C1DO c1doA01 = C1DO.A01(new C1DO().A02());
        ((AbstractC62132rj) c1doA01).A00 = true;
        boolean zAcD3 = ((MobileConfigUnsafeContext) interfaceC88924Cq).AcD(c1doA01, 36311315672796173L);
        long jAxU2 = 100;
        boolean z2 = ClassTracingLogger.A01;
        boolean z3 = ClassId.sInitialized;
        if (zAcD3) {
            if (z3) {
                zAcD = true;
            } else {
                C18960nH.A03(DeadCodeConfigSync.class, "Can't enable ClassTracingLogger on this device");
                zAcD = false;
            }
            IRPGO irpgo = IRPGO.INSTANCE;
            InterfaceC88924Cq interfaceC88924CqA0N = C18N.A0N(c0m4);
            C1DO c1do = C1DO.A07;
            zAcD2 = C18N.A1V(c1do, interfaceC88924CqA0N, 36311315673451534L);
            jAxU = C18N.A0A(c1do, C18N.A0N(c0m4), 36592790650094674L);
            r3 = 1;
        } else {
            if (z3) {
                InterfaceC88924Cq interfaceC88924Cq2 = (InterfaceC88924Cq) c0m4.get();
                C1DO c1do2 = C1DO.A07;
                zAcD = ((MobileConfigUnsafeContext) interfaceC88924Cq2).AcD(c1do2, 36310628478026674L);
                boolean zAcD4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AcD(c1do2, 36310628478288819L);
                jAxU2 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxU(c1do2, 36592103454802420L);
                z = zAcD4;
            } else {
                C18960nH.A03(DeadCodeConfigSync.class, "Can't enable ClassTracingLogger on this device");
                zAcD = false;
                z = true;
            }
            IRPGO irpgo2 = IRPGO.INSTANCE;
            InterfaceC88924Cq interfaceC88924Cq3 = (InterfaceC88924Cq) c0m4.get();
            C1DO c1do3 = C1DO.A07;
            zAcD2 = ((MobileConfigUnsafeContext) interfaceC88924Cq3).AcD(c1do3, 36310628478485428L);
            jAxU = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxU(c1do3, 36592103455130102L);
            r3 = z;
        }
        if (!zAcD || jAxU2 <= 0) {
            i = 0;
        } else {
            i = 1;
            if (((Random) this.A05.get()).nextInt((int) jAxU2) != 0) {
            }
        }
        boolean z4 = zAcD2 && jAxU > 0 && ((Random) this.A05.get()).nextInt((int) jAxU) == 0;
        if (this.A00) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), "mdcd_tracing_started");
            if (c62112rgA0A.isSampled()) {
                C62112rg.A07(c62112rgA0A, Property.SYMBOL_Z_ORDER_SOURCE, 6);
                c62112rgA0A.A5N("multiprocess", Boolean.valueOf((boolean) r3));
                c62112rgA0A.Beo();
            }
        }
        if (z4) {
            C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93734aB.A0J(this.A03), "mdcd_tracing_started");
            if (c62112rgA0A2.isSampled()) {
                C62112rg.A07(c62112rgA0A2, Property.SYMBOL_Z_ORDER_SOURCE, 9);
                c62112rgA0A2.A0E("multiprocess");
                c62112rgA0A2.Beo();
            }
        }
        Context context = this.A02;
        try {
            HashSet hashSet = new HashSet();
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo[] serviceInfoArr = packageManager.getPackageInfo(context.getPackageName(), 516).services;
                if (serviceInfoArr != null) {
                    for (ServiceInfo serviceInfo : serviceInfoArr) {
                        hashSet.add(((ComponentInfo) serviceInfo).processName);
                    }
                }
            } else {
                C18960nH.A02(ClassTracingLogger.class, "getPackageManager failed. Not logging.");
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C0w6.A01(context, AbstractC10760Rg.A0Z("classtracinglogger_enable_", (String) it.next()), i);
            }
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A05(ClassTracingLogger.class, "Package manager failed. Not logging.", e);
        } catch (RuntimeException e2) {
            if (!(e2.getCause() instanceof DeadObjectException)) {
                throw e2;
            }
            C18960nH.A05(ClassTracingLogger.class, "DeadObjectException while attempting to update enabled state.", e2);
        }
        C0w6.A01(context, "mdcd_multiprocess_enable", r3);
        synchronized (this) {
            this.A01 = z4;
        }
    }
}
