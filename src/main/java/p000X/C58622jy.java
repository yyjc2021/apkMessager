package p000X;

/* renamed from: X.2jy */
/* loaded from: classes2.dex */
public final class C58622jy extends L7A {
    public final C0M4 A00;
    public volatile boolean A01;

    public C58622jy() {
        super(new C271818c(9), new C271818c(16841));
        this.A00 = new C271818c(16414);
        this.A01 = false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.2kO.<init>(X.2jy, X.2jz):void, class status: GENERATED_AND_UNLOADED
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
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(android.content.Context r5, android.content.Intent r6, java.lang.Object r7) {
        /*
            r4 = this;
            X.2jz r7 = (p000X.C58632jz) r7
            if (r6 == 0) goto L57
            java.lang.Integer r0 = p000X.C0RG.A0N
            int r1 = p000X.AbstractC58222jC.A00(r0)
            java.lang.String r0 = "event"
            int r0 = r6.getIntExtra(r0, r1)
            java.lang.Integer r1 = p000X.AbstractC58222jC.A01(r0)
            java.lang.Integer r0 = p000X.C0RG.A01
            if (r0 != r1) goto L57
            boolean r0 = r4.A01
            if (r0 != 0) goto L57
            X.2kO r3 = new X.2kO
            r3.<init>()
            android.content.Context r0 = com.facebook.inject.FbInjector.A02
            if (r0 != 0) goto L80
            android.content.Context r2 = com.facebook.inject.FbInjector.A00()
        L29:
            r1 = 65552(0x10010, float:9.1858E-41)
            r0 = 0
            java.lang.Object r1 = p000X.AbstractC272018e.A08(r2, r0, r1)
            X.4Iy r1 = (p000X.InterfaceC90234Iy) r1
            com.facebook.auth.usersession.FbUserSession r0 = p000X.C19p.A07
            p000X.C1BN.A06(r1)
            X.4Io r2 = p000X.C1CO.A08()
            r0 = 36323938585105335(0x810c6e003553b7, double:3.034743253756714E-306)
            com.facebook.mobileconfig.factory.MobileConfigUnsafeContext r2 = (com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) r2
            boolean r0 = r2.Ac4(r0)
            if (r0 != 0) goto L58
            X.0M4 r0 = r4.A00
            java.lang.Object r0 = r0.get()
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            r0.execute(r3)
        L54:
            r0 = 1
            r4.A01 = r0
        L57:
            return
        L58:
            r0 = 67028(0x105d4, float:9.3926E-41)
            java.lang.Object r2 = p000X.C272118f.A01(r0)
            X.1IT r2 = (p000X.C1IT) r2
            r0 = 67032(0x105d8, float:9.3932E-41)
            java.lang.Object r1 = p000X.AbstractC272018e.A05(r0)
            X.1I7 r1 = (p000X.C1I7) r1
            r1.A01 = r3
            java.lang.String r0 = "OmnistoreInit"
            r1.A03(r0)
            java.lang.String r0 = "Background"
            r1.A02(r0)
            X.1IR r1 = r1.A01()
            java.lang.String r0 = "ReplaceExisting"
            r2.A03(r1, r0)
            goto L54
        L80:
            android.content.Context r2 = com.facebook.inject.FbInjector.A02
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C58622jy.A01(android.content.Context, android.content.Intent, java.lang.Object):void");
    }
}
