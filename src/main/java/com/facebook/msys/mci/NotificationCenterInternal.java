package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.C0RU;
import p000X.C1RM;
import p000X.C30861Py;
import p000X.C40411pb;
import p000X.InterfaceC89124Do;

/* loaded from: classes3.dex */
public abstract class NotificationCenterInternal {
    public final Map A00;
    public final Map A01;
    public final Set A02;
    public NativeHolder mNativeHolder;

    public interface NotificationCallbackInternal {
        void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map);
    }

    static {
        C30861Py.A00();
    }

    public NotificationCenterInternal(boolean z) {
        this.A00 = new HashMap();
        this.A01 = new HashMap();
        this.A02 = new HashSet();
        if (z) {
            return;
        }
        this.mNativeHolder = initNativeHolder();
    }

    public synchronized void A00(InterfaceC89124Do interfaceC89124Do, NotificationCallbackInternal notificationCallbackInternal, String str) {
        Set set;
        if (notificationCallbackInternal == null) {
            C1RM.A00(notificationCallbackInternal);
        } else if (str != null) {
            Map map = this.A01;
            C40411pb c40411pb = (C40411pb) map.get(notificationCallbackInternal);
            if (c40411pb != null) {
                if (interfaceC89124Do == null) {
                    set = c40411pb.A01;
                } else {
                    set = (Set) c40411pb.A00.get(interfaceC89124Do);
                    if (set == null) {
                    }
                }
                if (set.contains(str)) {
                    C40411pb c40411pb2 = (C40411pb) map.get(notificationCallbackInternal);
                    if (c40411pb2 != null) {
                        if (interfaceC89124Do == null) {
                            c40411pb2.A01.remove(str);
                        } else {
                            Map map2 = c40411pb2.A00;
                            Set set2 = (Set) map2.get(interfaceC89124Do);
                            if (set2 != null) {
                                set2.remove(str);
                                if (set2.isEmpty()) {
                                    map2.remove(interfaceC89124Do);
                                }
                            }
                        }
                        if (c40411pb2.A01.isEmpty() && c40411pb2.A00.isEmpty()) {
                            map.remove(notificationCallbackInternal);
                        }
                    }
                    if (interfaceC89124Do != null) {
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                this.A00.remove(Long.valueOf(interfaceC89124Do.getNativeReference()));
                                break;
                            } else if (((C40411pb) ((Map.Entry) it.next()).getValue()).A00.containsKey(interfaceC89124Do)) {
                                break;
                            }
                        }
                    }
                    Iterator it2 = map.entrySet().iterator();
                    loop1: while (true) {
                        if (!it2.hasNext()) {
                            this.A02.remove(str);
                            removeObserverNative(str);
                            break;
                        }
                        C40411pb c40411pb3 = (C40411pb) ((Map.Entry) it2.next()).getValue();
                        if (c40411pb3.A01.contains(str)) {
                            break;
                        }
                        Iterator it3 = c40411pb3.A00.entrySet().iterator();
                        while (it3.hasNext()) {
                            if (((Set) ((Map.Entry) it3.next()).getValue()).contains(str)) {
                                break loop1;
                            }
                        }
                    }
                }
            }
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v19 java.util.Set, still in use, count: 2, list:
          (r0v19 java.util.Set) from 0x001d: IF  (r0v19 java.util.Set) == (null java.util.Set)  -> B:91:0x001f A[HIDDEN]
          (r0v19 java.util.Set) from 0x003f: PHI (r0v20 java.util.Set) = (r0v19 java.util.Set) binds: [B:90:0x001d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0048 A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:83:0x0005, B:95:0x003d, B:96:0x003f, B:89:0x0015, B:91:0x001f, B:92:0x002c, B:94:0x0034, B:100:0x0048, B:104:0x005d, B:106:0x0068, B:101:0x004b, B:103:0x0055, B:109:0x006d, B:111:0x0074, B:112:0x0078, B:110:0x0071), top: B:116:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x004b A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:83:0x0005, B:95:0x003d, B:96:0x003f, B:89:0x0015, B:91:0x001f, B:92:0x002c, B:94:0x0034, B:100:0x0048, B:104:0x005d, B:106:0x0068, B:101:0x004b, B:103:0x0055, B:109:0x006d, B:111:0x0074, B:112:0x0078, B:110:0x0071), top: B:116:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0068 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #0 {, blocks: (B:83:0x0005, B:95:0x003d, B:96:0x003f, B:89:0x0015, B:91:0x001f, B:92:0x002c, B:94:0x0034, B:100:0x0048, B:104:0x005d, B:106:0x0068, B:101:0x004b, B:103:0x0055, B:109:0x006d, B:111:0x0074, B:112:0x0078, B:110:0x0071), top: B:116:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0034 A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:83:0x0005, B:95:0x003d, B:96:0x003f, B:89:0x0015, B:91:0x001f, B:92:0x002c, B:94:0x0034, B:100:0x0048, B:104:0x005d, B:106:0x0068, B:101:0x004b, B:103:0x0055, B:109:0x006d, B:111:0x0074, B:112:0x0078, B:110:0x0071), top: B:116:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A01(p000X.InterfaceC89124Do r5, com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal r6, java.lang.String r7, int r8) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r6 == 0) goto L71
            if (r7 == 0) goto L6d
            java.util.Map r3 = r4.A01     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r3.get(r6)     // Catch: java.lang.Throwable -> L79
            X.1pb r0 = (p000X.C40411pb) r0     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L12
            if (r5 != 0) goto L15
            goto L3d
        L12:
            if (r5 == 0) goto L2c
            goto L1f
        L15:
            java.util.Map r0 = r0.A00     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L79
            java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L3f
        L1f:
            java.util.Map r2 = r4.A00     // Catch: java.lang.Throwable -> L79
            long r0 = r5.getNativeReference()     // Catch: java.lang.Throwable -> L79
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L79
            r2.put(r0, r5)     // Catch: java.lang.Throwable -> L79
        L2c:
            java.lang.Object r0 = r3.get(r6)     // Catch: java.lang.Throwable -> L79
            X.1pb r0 = (p000X.C40411pb) r0     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L46
            X.1pb r0 = new X.1pb     // Catch: java.lang.Throwable -> L79
            r0.<init>()     // Catch: java.lang.Throwable -> L79
            r3.put(r6, r0)     // Catch: java.lang.Throwable -> L79
            goto L46
        L3d:
            java.util.Set r0 = r0.A01     // Catch: java.lang.Throwable -> L79
        L3f:
            boolean r0 = r0.contains(r7)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L12
            goto L6b
        L46:
            if (r5 != 0) goto L4b
            java.util.Set r0 = r0.A01     // Catch: java.lang.Throwable -> L79
            goto L5d
        L4b:
            java.util.Map r1 = r0.A00     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r1.get(r5)     // Catch: java.lang.Throwable -> L79
            java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L5d
            java.util.HashSet r0 = new java.util.HashSet     // Catch: java.lang.Throwable -> L79
            r0.<init>()     // Catch: java.lang.Throwable -> L79
            r1.put(r5, r0)     // Catch: java.lang.Throwable -> L79
        L5d:
            r0.add(r7)     // Catch: java.lang.Throwable -> L79
            java.util.Set r0 = r4.A02     // Catch: java.lang.Throwable -> L79
            boolean r0 = r0.add(r7)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L6b
            r4.addObserverNative(r7, r8)     // Catch: java.lang.Throwable -> L79
        L6b:
            monitor-exit(r4)
            return
        L6d:
            p000X.C1RM.A00(r7)     // Catch: java.lang.Throwable -> L79
            goto L74
        L71:
            p000X.C1RM.A00(r6)     // Catch: java.lang.Throwable -> L79
        L74:
            X.0RU r0 = p000X.C0RU.createAndThrow()     // Catch: java.lang.Throwable -> L79
            throw r0     // Catch: java.lang.Throwable -> L79
        L79:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L79
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.msys.mci.NotificationCenterInternal.A01(X.4Do, com.facebook.msys.mci.NotificationCenterInternal$NotificationCallbackInternal, java.lang.String, int):void");
    }

    public abstract void addObserverNative(String str, int i);

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.2Qr.<init>(X.4Do, com.facebook.msys.mci.NotificationCenterInternal, java.lang.String, java.util.ArrayList, java.util.Map):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public void dispatchNotificationToCallbacks(java.lang.String r16, java.lang.Long r17, java.lang.Object r18) {
        /*
            r15 = this;
            r8 = r18
            if (r18 == 0) goto L17
            boolean r0 = r8 instanceof java.util.Map
            if (r0 != 0) goto L17
            java.lang.String r1 = "Native layer of msys reported a notification whose payload could not be serialized into a Java Map. Instead, it's of type "
            java.lang.String r0 = p000X.AnonymousClass001.A0Y(r8)
            java.lang.String r0 = p000X.AbstractC10760Rg.A0Z(r1, r0)
            java.lang.RuntimeException r0 = p000X.AnonymousClass001.A0T(r0)
            throw r0
        L17:
            java.util.Map r8 = (java.util.Map) r8
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r5 = r15
            monitor-enter(r5)
            r1 = r17
            if (r17 == 0) goto L25
            goto L27
        L25:
            r4 = 0
            goto L2f
        L27:
            java.util.Map r0 = r15.A00     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r4 = r0.get(r1)     // Catch: java.lang.Throwable -> L9f
            X.4Do r4 = (p000X.InterfaceC89124Do) r4     // Catch: java.lang.Throwable -> L9f
        L2f:
            java.util.Map r0 = r15.A01     // Catch: java.lang.Throwable -> L9f
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L39:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L9f
            r6 = r16
            if (r0 == 0) goto L6f
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L9f
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r1 = r2.getValue()     // Catch: java.lang.Throwable -> L9f
            X.1pb r1 = (p000X.C40411pb) r1     // Catch: java.lang.Throwable -> L9f
            java.util.Set r0 = r1.A01     // Catch: java.lang.Throwable -> L9f
            boolean r0 = r0.contains(r6)     // Catch: java.lang.Throwable -> L9f
            if (r0 != 0) goto L65
            java.util.Map r0 = r1.A00     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L9f
            java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L39
            boolean r0 = r0.contains(r6)     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L39
        L65:
            java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Throwable -> L9f
            com.facebook.msys.mci.NotificationCenterInternal$NotificationCallbackInternal r0 = (com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal) r0     // Catch: java.lang.Throwable -> L9f
            r7.add(r0)     // Catch: java.lang.Throwable -> L9f
            goto L39
        L6f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9f
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L88
            com.facebook.msys.mci.AccountSession r9 = r15.getAccountSession()
            X.2Qr r3 = new X.2Qr
            r3.<init>()
            r14 = 1
            if (r9 != 0) goto L89
            r2 = 0
            r0 = 0
            com.facebook.msys.mci.Execution.executeOnMainContext(r3, r2, r0, r14)
        L88:
            return
        L89:
            java.lang.String r0 = "MCIDatabaseCommitNotificationV2"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L9d
            int r10 = com.facebook.msys.mci.Execution.getExecutionContext()
        L95:
            r12 = 0
            r11 = 0
            r8 = r3
            com.facebook.msys.mci.Execution.execute(r8, r9, r10, r11, r12, r14)
            return
        L9d:
            r10 = 1
            goto L95
        L9f:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.msys.mci.NotificationCenterInternal.dispatchNotificationToCallbacks(java.lang.String, java.lang.Long, java.lang.Object):void");
    }

    public abstract AccountSession getAccountSession();

    public abstract NativeHolder initNativeHolder();

    public abstract void postNotificationNative(String str);

    public abstract void removeObserverNative(String str);

    public void setNativeHolder(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public NotificationCenterInternal() {
        this(false);
    }
}
