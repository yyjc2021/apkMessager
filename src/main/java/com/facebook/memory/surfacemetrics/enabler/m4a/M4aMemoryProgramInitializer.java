package com.facebook.memory.surfacemetrics.enabler.m4a;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import com.facebook.common.build.BuildConstants;
import com.facebook.memory.surfacemetrics.SurfaceLifecycleTracker;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC117145eu;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C117065em;
import p000X.C117075en;
import p000X.C117125es;
import p000X.C117135et;
import p000X.C117155ev;
import p000X.C117165ew;
import p000X.C117175ex;
import p000X.C117185ez;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1PD;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C56252fD;
import p000X.C5f0;
import p000X.C7L0;
import p000X.EnumC117085eo;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class M4aMemoryProgramInitializer {
    public final C0M4 A02 = C271918d.A00(49685);
    public final C0M4 A00 = C271918d.A00(49686);
    public final C0M4 A01 = C271918d.A00(49687);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r9v10, types: [X.5et, X.7ZL] */
    public void A00() {
        ?? A0w;
        String next;
        C18O.A0C().A02();
        C0M4 c0m4 = this.A02;
        c0m4.get();
        if (C18N.A1X(AbstractC93764aE.A0K(), 36310456681628015L)) {
            C117065em c117065em = (C117065em) this.A00.get();
            C0M4 c0m42 = c117065em.A03;
            MemoryTimeline memoryTimeline = (MemoryTimeline) c0m42.get();
            boolean zA03 = BuildConstants.A03();
            C117075en c117075en = new C117075en();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            c117075en.A00 = hashSetA0x;
            EnumC117085eo enumC117085eo = EnumC117085eo.A01;
            hashSetA0x.add(enumC117085eo);
            memoryTimeline.A7i(enumC117085eo);
            EnumC117085eo enumC117085eo2 = EnumC117085eo.A02;
            hashSetA0x.add(enumC117085eo2);
            memoryTimeline.A7i(enumC117085eo2);
            if (!zA03) {
                EnumC117085eo enumC117085eo3 = EnumC117085eo.A00;
                hashSetA0x.add(enumC117085eo3);
                memoryTimeline.A7i(enumC117085eo3);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MemoryTimeline memoryTimeline2 = (MemoryTimeline) c0m42.get();
            C0M4 c0m43 = c117065em.A02;
            c0m43.get();
            int iA08 = C18N.A08(AbstractC93764aE.A0K(), 36591931658928420L);
            C117125es c117125es = new C117125es();
            c117125es.A01 = new LruCache(30);
            c117125es.A02 = new LruCache(30);
            c117125es.A03 = memoryTimeline2;
            c117125es.A00 = iA08;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            hashSetA0x2.add(c117075en);
            hashSetA0x2.add(c117125es);
            c0m43.get();
            boolean zA1X = C18N.A1X(AbstractC93764aE.A0K(), 36310456682283381L);
            C7L0 c7l0 = null;
            c0m43.get();
            if (C18N.A1X(AbstractC93764aE.A0K(), 36310456681955699L)) {
                c0m43.get();
                String strBGD = ((MobileConfigUnsafeContext) AbstractC93764aE.A0K()).BGD(36873406635507765L);
                c0m43.get();
                int iA082 = C18N.A08(AbstractC93764aE.A0K(), 36591931658404130L);
                c0m43.get();
                boolean zA1X2 = C18N.A1X(AbstractC93764aE.A0K(), 36310456681824625L);
                c0m43.get();
                boolean zA1X3 = C18N.A1X(AbstractC93764aE.A0K(), 36310456681759088L);
                c0m43.get();
                boolean zA1X4 = C18N.A1X(AbstractC93764aE.A0K(), 36310456682021236L);
                ?? c117135et = new C117135et();
                c117135et.A01 = AbstractC117145eu.class;
                if (iA082 < 1) {
                    iA082 = 10;
                }
                c117135et.A00 = iA082;
                c117135et.A04 = zA1X2;
                c117135et.A03 = zA1X3;
                c117135et.A05 = zA1X4;
                try {
                    A0w = AnonymousClass001.A0w();
                    TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(' ');
                    simpleStringSplitter.setString(strBGD);
                    while (simpleStringSplitter.hasNext() && (next = simpleStringSplitter.next()) != null) {
                        int iLastIndexOf = next.lastIndexOf(47);
                        if (iLastIndexOf >= 1) {
                            String strSubstring = next.substring(0, iLastIndexOf);
                            int i = Integer.parseInt(next.substring(iLastIndexOf + 1));
                            if (i >= 1) {
                                AnonymousClass001.A1E(strSubstring, A0w, i);
                            }
                        }
                    }
                } catch (Exception e) {
                    C18960nH.A0A(c117135et.A01, "Failed to parse downsample string: %s", e, strBGD);
                    A0w = Collections.EMPTY_MAP;
                }
                c117135et.A02 = A0w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c7l0 = c117135et;
            }
            QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c117065em.A04);
            Handler handler = (Handler) c117065em.A01.get();
            c0m43.get();
            long jA0B = C18N.A0B(AbstractC93764aE.A0K(), 36591931658862883L);
            c0m43.get();
            c0m43.get();
            C117155ev c117155ev = new C117155ev();
            c117155ev.A01 = 21371299;
            c117155ev.A00 = 1;
            C7L0 c7l02 = c7l0;
            if (c7l0 == null) {
                c7l02 = new C7L0();
            }
            c117155ev.A05 = quickPerformanceLoggerA0W;
            c117155ev.A03 = handler;
            c117155ev.A04 = c7l02;
            c117155ev.A02 = jA0B;
            c117155ev.A06 = hashSetA0x2;
            c117155ev.A07 = zA1X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c117065em.A00 = c117155ev;
            ((C56252fD) c117065em.A05.get()).A02.add(new C117165ew(c117065em));
        }
        c0m4.get();
        if (C18N.A1X(AbstractC93764aE.A0K(), 36310456681890162L)) {
            C117175ex c117175ex = (C117175ex) this.A01.get();
            Context context = c117175ex.A00;
            if (!(context.getApplicationContext() instanceof Application)) {
                C18960nH.A02(C117175ex.class, "getApplicationContext() was not an Application?!");
                return;
            }
            Application application = (Application) context.getApplicationContext();
            SurfaceLifecycleTracker surfaceLifecycleTracker = c117175ex.A04;
            application.registerActivityLifecycleCallbacks(surfaceLifecycleTracker);
            QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c117175ex.A03);
            C5f0 c5f0 = new C5f0();
            c5f0.A03 = AnonymousClass001.A0x();
            c5f0.A02 = AnonymousClass001.A0w();
            c5f0.A00 = surfaceLifecycleTracker;
            c5f0.A01 = quickPerformanceLoggerA0V;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((MemoryTimeline) c117175ex.A02.get()).A7i(c5f0);
            Set set = surfaceLifecycleTracker.A05;
            synchronized (set) {
                set.add(c5f0);
            }
            C1PD c1pd = (C1PD) c117175ex.A01.get();
            C117185ez c117185ez = c117175ex.A05;
            synchronized (c1pd) {
                C24750yX.A0G(c117185ez, 0);
                c1pd.A04.A00("HierarchicalSessionManagerListenerManager", c117185ez);
            }
        }
    }
}
