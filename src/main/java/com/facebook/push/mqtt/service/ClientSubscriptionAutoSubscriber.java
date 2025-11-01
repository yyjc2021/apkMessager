package com.facebook.push.mqtt.service;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.Set;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C0SN;
import p000X.C19p;
import p000X.C1BN;
import p000X.C26V;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C49Y;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceC90414Jv;

/* loaded from: classes2.dex */
public final class ClientSubscriptionAutoSubscriber implements InterfaceC90414Jv {
    public Context A00;
    public boolean A01;
    public final Handler A02;
    public final C49Y A03;
    public final C0M4 A04;
    public final Set A05;
    public final C0M4 A06;

    public ClientSubscriptionAutoSubscriber() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A03 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A04 = new C271818c(16749);
        this.A02 = (Handler) C272118f.A01(32856);
        C271818c c271818c = new C271818c(16738);
        this.A06 = c271818c;
        C0SN c0sn = new C0SN(0);
        this.A05 = c0sn;
        c0sn.addAll(((C26V) c271818c.get()).A00());
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.27S.<init>(com.facebook.auth.usersession.FbUserSession, X.27P, com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableList):void, class status: GENERATED_AND_UNLOADED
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
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    private synchronized void A00(java.lang.Boolean r15) {
        /*
            r14 = this;
            r7 = r14
            monitor-enter(r7)
            X.0M4 r0 = r14.A06     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L8d
            X.26V r0 = (p000X.C26V) r0     // Catch: java.lang.Throwable -> L8d
            com.google.common.collect.ImmutableMap r3 = r0.A01()     // Catch: java.lang.Throwable -> L8d
            boolean r0 = r14.A01     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L15
            X.26O r2 = p000X.C26O.A03     // Catch: java.lang.Throwable -> L8b
            goto L17
        L15:
            X.26O r2 = p000X.C26O.A02     // Catch: java.lang.Throwable -> L8b
        L17:
            r1 = 1
            X.2sn r0 = new X.2sn     // Catch: java.lang.Throwable -> L8d
            r0.<init>(r2, r1)     // Catch: java.lang.Throwable -> L8d
            X.27A r0 = p000X.AnonymousClass272.A02(r0, r3)     // Catch: java.lang.Throwable -> L8d
            java.util.Set r4 = r0.keySet()     // Catch: java.lang.Throwable -> L8d
            java.util.Set r3 = r14.A05     // Catch: java.lang.Throwable -> L8d
            X.27N r2 = p000X.C27C.A03(r4, r3)     // Catch: java.lang.Throwable -> L8d
            X.27N r1 = p000X.C27C.A03(r3, r4)     // Catch: java.lang.Throwable -> L8d
            X.0M4 r0 = r14.A04     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r10 = r0.get()     // Catch: java.lang.Throwable -> L8d
            if (r15 == 0) goto L65
            X.27P r10 = (p000X.C27P) r10     // Catch: java.lang.Throwable -> L8d
            boolean r13 = r15.booleanValue()     // Catch: java.lang.Throwable -> L8d
            com.google.common.collect.ImmutableList r11 = com.google.common.collect.ImmutableList.copyOf(r2)     // Catch: java.lang.Throwable -> L8d
            com.google.common.collect.ImmutableList r12 = com.google.common.collect.ImmutableList.copyOf(r1)     // Catch: java.lang.Throwable -> L8d
            r0 = 65552(0x10010, float:9.1858E-41)
            java.lang.Object r1 = p000X.AbstractC272018e.A05(r0)     // Catch: java.lang.Throwable -> L8d
            X.4Iy r1 = (p000X.InterfaceC90234Iy) r1     // Catch: java.lang.Throwable -> L8d
            com.facebook.auth.usersession.FbUserSession r0 = p000X.C19p.A07     // Catch: java.lang.Throwable -> L8d
            com.facebook.auth.usersession.FbUserSession r9 = p000X.C1BN.A06(r1)     // Catch: java.lang.Throwable -> L8d
            X.48J r0 = r10.A02     // Catch: java.lang.Throwable -> L8d
            X.5FX r8 = new X.5FX     // Catch: java.lang.Throwable -> L8d
            r8.<init>()     // Catch: java.lang.Throwable -> L8d
            r0.execute(r8)     // Catch: java.lang.Throwable -> L8d
        L5e:
            r3.clear()     // Catch: java.lang.Throwable -> L8d
            r3.addAll(r4)     // Catch: java.lang.Throwable -> L8d
            goto L89
        L65:
            X.27P r10 = (p000X.C27P) r10     // Catch: java.lang.Throwable -> L8d
            com.google.common.collect.ImmutableList r6 = com.google.common.collect.ImmutableList.copyOf(r2)     // Catch: java.lang.Throwable -> L8d
            com.google.common.collect.ImmutableList r5 = com.google.common.collect.ImmutableList.copyOf(r1)     // Catch: java.lang.Throwable -> L8d
            r0 = 65552(0x10010, float:9.1858E-41)
            java.lang.Object r1 = p000X.AbstractC272018e.A05(r0)     // Catch: java.lang.Throwable -> L8d
            X.4Iy r1 = (p000X.InterfaceC90234Iy) r1     // Catch: java.lang.Throwable -> L8d
            com.facebook.auth.usersession.FbUserSession r0 = p000X.C19p.A07     // Catch: java.lang.Throwable -> L8d
            com.facebook.auth.usersession.FbUserSession r2 = p000X.C1BN.A06(r1)     // Catch: java.lang.Throwable -> L8d
            X.48J r1 = r10.A02     // Catch: java.lang.Throwable -> L8d
            X.27S r0 = new X.27S     // Catch: java.lang.Throwable -> L8d
            r0.<init>()     // Catch: java.lang.Throwable -> L8d
            r1.submit(r0)     // Catch: java.lang.Throwable -> L8d
            goto L5e
        L89:
            monitor-exit(r7)
            return
        L8b:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L8d
        L8d:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber.A00(java.lang.Boolean):void");
    }

    public synchronized void A01() {
        A00(null);
    }

    @Override // p000X.InterfaceC90414Jv
    public synchronized void onAppActive() {
        this.A01 = true;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A00(true);
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppPaused() {
    }

    @Override // p000X.InterfaceC90414Jv
    public synchronized void onAppStopped() {
        this.A01 = false;
        C1BN.A0B();
        A00(false);
    }

    @Override // p000X.InterfaceC90414Jv
    public synchronized void onDeviceActive() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A01();
    }

    @Override // p000X.InterfaceC90414Jv
    public synchronized void onDeviceStopped() {
        C1BN.A0B();
        A01();
    }
}
