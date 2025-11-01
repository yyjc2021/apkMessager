package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* renamed from: X.6tF */
/* loaded from: classes4.dex */
public final class C146846tF implements InterfaceC146816tC {
    public Map A00;
    public boolean A01;
    public C74U A02;
    public boolean A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final InterfaceC1518978u A06;
    public final C137236bs A07;
    public final C143526nJ A08;
    public final EBH A09;
    public final Object A0A;
    public final List A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final boolean A0F;
    public final Handler A0G;
    public final InterfaceC163917lH A0H;
    public volatile Capabilities A0I;
    public volatile boolean A0J;

    public C146846tF(C146836tE c146836tE) {
        this.A05 = c146836tE.A00;
        C146856tG c146856tG = new C146856tG(ImmutableList.builder());
        InterfaceC164487mG interfaceC164487mG = c146836tE.A02;
        if (interfaceC164487mG == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC164487mG.A7H(c146856tG);
        ImmutableList immutableListBuild = c146856tG.A00.build();
        C24750yX.A0C(immutableListBuild);
        this.A0B = immutableListBuild;
        C150826zy c150826zy = new C150826zy();
        InterfaceC164487mG interfaceC164487mG2 = c146836tE.A02;
        if (interfaceC164487mG2 == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC164487mG2.A6C(c150826zy);
        this.A06 = c150826zy;
        InterfaceC164487mG interfaceC164487mG3 = c146836tE.A02;
        if (interfaceC164487mG3 == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC163917lH interfaceC163917lHB9i = interfaceC164487mG3.B9i();
        if (interfaceC163917lHB9i == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0H = interfaceC163917lHB9i;
        this.A0G = new Handler(Looper.getMainLooper());
        C137236bs c137236bs = c146836tE.A01;
        if (c137236bs == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A07 = c137236bs;
        this.A0F = c146836tE.A04;
        this.A04 = C273518x.A00(16414);
        this.A0A = new Object();
        Integer num = C0RG.A0C;
        this.A0D = AnonymousClass016.A00(num, C1510571d.A00);
        this.A0E = AnonymousClass016.A00(num, C1510671e.A00);
        this.A0C = AnonymousClass016.A00(num, new C186628qL(this, 16));
        InterfaceC164487mG interfaceC164487mG4 = c146836tE.A02;
        if (interfaceC164487mG4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Capabilities capabilitiesAe2 = interfaceC164487mG4.Ae2();
        if (capabilitiesAe2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0I = capabilitiesAe2;
        C143526nJ c143526nJ = c146836tE.A03;
        c143526nJ = c143526nJ == null ? new C143526nJ() : c143526nJ;
        this.A08 = c143526nJ;
        this.A09 = c143526nJ;
    }

    public static final C72D A00(C146846tF c146846tF) {
        C72D c72d;
        AnonymousClass726 anonymousClass726 = (AnonymousClass726) C28231Dh.A01(c146846tF.A07.A00, 68996);
        ThreadKey threadKey = c146846tF.A05;
        Map map = anonymousClass726.A00;
        synchronized (map) {
            Object c72d2 = map.get(threadKey);
            if (c72d2 == null) {
                c72d2 = new C72D();
                map.put(threadKey, c72d2);
            }
            c72d = (C72D) c72d2;
        }
        return c72d;
    }

    public static final void A01(final FbUserSession fbUserSession, final C146846tF c146846tF, final Collection collection) {
        Thread threadCurrentThread = Thread.currentThread();
        C146826tD c146826tD = InterfaceC146816tC.A00;
        if (threadCurrentThread != C146826tD.A00) {
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (((ComposerEvent) it.next()).B9X()) {
                        c146846tF.A0G.postAtFrontOfQueue(new Runnable() { // from class: X.74G
                            public static final String __redex_internal_original_name = "ComposerController$enqueueInternal$2";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C146846tF.A01(fbUserSession, c146846tF, collection);
                            }
                        });
                        return;
                    }
                }
            }
            c146846tF.A0G.post(new Runnable() { // from class: X.7uQ
                public static final String __redex_internal_original_name = "ComposerController$enqueueInternal$3";

                @Override // java.lang.Runnable
                public final void run() {
                    C146846tF.A01(fbUserSession, c146846tF, collection);
                }
            });
            return;
        }
        for (Object obj : collection) {
            C143526nJ c143526nJ = c146846tF.A08;
            C24750yX.A0G(obj, 0);
            c143526nJ.A00.offer(obj);
        }
        if (c146846tF.A03 || c146846tF.A01) {
            return;
        }
        A03(c146846tF);
    }

    public static final void A02(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C146846tF c146846tF, boolean z) {
        C02M.A05("ComposerController.rerender", 1822714788);
        if (interfaceC1518978u != null) {
            try {
                if (z) {
                    c146846tF.A0H.render(c146846tF.A07, interfaceC1518978u, capabilities);
                } else {
                    c146846tF.A0H.renderSync(c146846tF.A07, interfaceC1518978u, capabilities);
                }
            } catch (Throwable th) {
                C02M.A00(-1911538785);
                throw th;
            }
        }
        C02M.A00(-1632461391);
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x01b1, code lost:
    
        r1 = r12.A0J;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x01b5, code lost:
    
        if (r3.A00 != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x01b7, code lost:
    
        if (r1 == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x01b9, code lost:
    
        r1 = r12.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x01bb, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x01bc, code lost:
    
        r12.A0J = !p000X.C24750yX.areEqual(r12.A0I, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x01c6, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x01c7, code lost:
    
        A02(r2, r3.BEV(), r12, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x01ce, code lost:
    
        r3.A01.remove();
        r12.A02 = null;
        r12.A03 = false;
        r0 = -512854210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x01e2, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:?, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:?, code lost:
    
        throw r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:155:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00b6 A[Catch: all -> 0x01a7, TryCatch #1 {all -> 0x01a7, blocks: (B:157:0x005a, B:159:0x0068, B:161:0x006c, B:163:0x007a, B:165:0x007e, B:167:0x0085, B:169:0x008b, B:171:0x008f, B:222:0x01a6, B:172:0x0097, B:200:0x0140, B:201:0x0144, B:203:0x014a, B:205:0x0160, B:221:0x01a3, B:178:0x00b6, B:180:0x00c1, B:181:0x00c9, B:182:0x00df, B:184:0x00e5, B:186:0x00f1, B:188:0x00f7, B:189:0x00fb, B:190:0x0104, B:192:0x010a, B:194:0x0116, B:195:0x012a, B:197:0x0131, B:198:0x0138, B:173:0x009e, B:175:0x00a2, B:176:0x00aa, B:206:0x0164, B:207:0x016a, B:209:0x0170, B:211:0x0186), top: B:248:0x005a, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0140 A[Catch: all -> 0x01a7, PHI: r0
      0x0140: PHI (r0v53 java.util.Set) = (r0v48 java.util.Set), (r0v58 java.util.Set) binds: [B:199:0x013e, B:177:0x00b4] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x01a7, blocks: (B:157:0x005a, B:159:0x0068, B:161:0x006c, B:163:0x007a, B:165:0x007e, B:167:0x0085, B:169:0x008b, B:171:0x008f, B:222:0x01a6, B:172:0x0097, B:200:0x0140, B:201:0x0144, B:203:0x014a, B:205:0x0160, B:221:0x01a3, B:178:0x00b6, B:180:0x00c1, B:181:0x00c9, B:182:0x00df, B:184:0x00e5, B:186:0x00f1, B:188:0x00f7, B:189:0x00fb, B:190:0x0104, B:192:0x010a, B:194:0x0116, B:195:0x012a, B:197:0x0131, B:198:0x0138, B:173:0x009e, B:175:0x00a2, B:176:0x00aa, B:206:0x0164, B:207:0x016a, B:209:0x0170, B:211:0x0186), top: B:248:0x005a, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[LOOP:0: B:147:0x0030->B:262:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C146846tF c146846tF) {
        int i;
        int i2;
        Set<InterfaceC164527mK> set;
        Object obj;
        C02M.A05("ComposerController.drainQueue", 1215845960);
        try {
            c146846tF.A03 = true;
            C74U c74u = c146846tF.A02;
            if (c74u == null) {
                c74u = new C74U(c146846tF.A06);
                c146846tF.A02 = c74u;
            }
            Capabilities capabilities = c146846tF.A0I;
            C137236bs c137236bs = c146846tF.A07;
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137236bs.A00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C1CO.A08();
            boolean z = true;
            while (true) {
                Queue queue = c146846tF.A08.A00;
                if (queue.isEmpty()) {
                    break;
                }
                ComposerEvent composerEvent = (ComposerEvent) queue.poll();
                if (composerEvent == null) {
                    throw AnonymousClass001.A0O();
                }
                capabilities = c146846tF.A0I;
                if (z) {
                    z = composerEvent.BAe() ? false : true;
                    C02M.A05(composerEvent.BKa(), 1816473218);
                    try {
                        if (!((Boolean) c146846tF.A0D.getValue()).booleanValue() || c146846tF.A00 == null) {
                            for (InterfaceC164527mK interfaceC164527mK : c146846tF.A0B) {
                                C02M.A05(interfaceC164527mK.BKa(), -1098993239);
                                try {
                                    interfaceC164527mK.BPn(capabilities, c74u, c137236bs, composerEvent);
                                    C02M.A00(-252062151);
                                } catch (Throwable th) {
                                    th = th;
                                    i2 = 780778461;
                                    C02M.A00(i2);
                                    throw th;
                                }
                            }
                            C02M.A00(-1242604716);
                            if (!c146846tF.A01) {
                                i = 1794700833;
                                break;
                            }
                        } else if (((Boolean) c146846tF.A0E.getValue()).booleanValue() && (composerEvent instanceof DataSourceComposerEvent) && (obj = ((DataSourceComposerEvent) composerEvent).A00) != null) {
                            Class<?> cls = obj.getClass();
                            if (cls != null) {
                                Map map = c146846tF.A00;
                                if (map == null) {
                                    C24750yX.A0O("eventToPluginMap");
                                    break;
                                } else {
                                    set = (Set) map.get(cls);
                                    if (set != null) {
                                    }
                                }
                            }
                        } else {
                            Map map2 = c146846tF.A00;
                            if (map2 == null) {
                                C24750yX.A0O("eventToPluginMap");
                                break;
                            }
                            set = (Set) map2.get(composerEvent.getClass());
                            if (set != null) {
                                A00(c146846tF);
                                Class<?> cls2 = composerEvent.getClass();
                                Map map3 = c146846tF.A00;
                                if (map3 == null) {
                                    C24750yX.A0O("eventToPluginMap");
                                    break;
                                }
                                List list = c146846tF.A0B;
                                C24750yX.A0G(cls2, 0);
                                C24750yX.A0G(list, 2);
                                Set<Class> setKeySet = map3.keySet();
                                ArrayList arrayList = new ArrayList();
                                for (Class cls3 : setKeySet) {
                                    if (!C24750yX.areEqual(cls3, cls2) && cls3.isAssignableFrom(cls2)) {
                                        arrayList.add(cls3);
                                    }
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    Set set2 = (Set) map3.get(it.next());
                                    if (set2 != null) {
                                        linkedHashSet.addAll(set2);
                                        linkedHashSet = new LinkedHashSet(AbstractC12100Xa.A0s(linkedHashSet, new C187428rm(list, 14)));
                                    }
                                }
                                map3.put(cls2, linkedHashSet);
                                Map map4 = c146846tF.A00;
                                if (map4 == null) {
                                    C24750yX.A0O("eventToPluginMap");
                                    break;
                                }
                                set = (Set) map4.get(cls2);
                                if (set != null) {
                                    for (InterfaceC164527mK interfaceC164527mK2 : set) {
                                        C02M.A05(interfaceC164527mK2.BKa(), 1825972933);
                                        try {
                                            interfaceC164527mK2.BPn(capabilities, c74u, c137236bs, composerEvent);
                                            C02M.A00(-2024276914);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i2 = -2057540737;
                                            C02M.A00(i2);
                                            throw th;
                                        }
                                    }
                                }
                                C02M.A00(-1242604716);
                                if (!c146846tF.A01) {
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        C02M.A00(-162886096);
                        throw th3;
                    }
                }
            }
            C02M.A00(i);
        } catch (Throwable th4) {
            C02M.A00(-271666492);
            throw th4;
        }
    }

    @Override // p000X.InterfaceC146816tC
    public void ARd(ComposerEvent... composerEventArr) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A07.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        List listAsList = Arrays.asList(composerEventArr);
        C24750yX.A0C(listAsList);
        A01(fbUserSessionA06, this, listAsList);
    }
}
