package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2r6 */
/* loaded from: classes2.dex */
public final class C2r6 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f108$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2r6(Object obj, int i) {
        super(0);
        this.f108$t = i;
        this.A00 = obj;
    }

    public static Object A00(C48602Cc c48602Cc, C0M4 c0m4, MobileConfigUnsafeContext mobileConfigUnsafeContext) {
        A01(9, c48602Cc, true);
        A01(2, c48602Cc, mobileConfigUnsafeContext.Ac4(36310688611304662L));
        new C61852rF(1, c48602Cc, true).invoke();
        A01(3, c48602Cc, !mobileConfigUnsafeContext.Ac4(36311560486849964L));
        A01(5, c48602Cc, mobileConfigUnsafeContext.Ac4(36310688613991655L));
        A01(6, c48602Cc, false);
        A01(17, c48602Cc, true);
        A01(16, c48602Cc, mobileConfigUnsafeContext.Ac4(36310688614515945L));
        A01(13, c48602Cc, mobileConfigUnsafeContext.Ac4(36310688615630068L));
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310688616416505L);
        int iA03 = C18N.A03(mobileConfigUnsafeContext, 36592163593192009L);
        int iA032 = C18N.A03(mobileConfigUnsafeContext, 36592163593257546L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36310688616613114L);
        c48602Cc.A0S = zAc4;
        c48602Cc.A02 = iA03;
        c48602Cc.A01 = iA032;
        c48602Cc.A08 = zAc42;
        new C61862rG(3, new C48612Cd(mobileConfigUnsafeContext.Ac4(36310688615826677L), mobileConfigUnsafeContext.Ac4(36310688615892214L)), c48602Cc).invoke();
        A01(10, c48602Cc, C18N.A1X((C4A5) c0m4.get(), 72342427679073046L));
        A01(11, c48602Cc, C18N.A1X((C4A5) c0m4.get(), 72342427679269655L));
        A01(14, c48602Cc, mobileConfigUnsafeContext.Ac4(36318355133642552L));
        A01(15, c48602Cc, mobileConfigUnsafeContext.Ac4(36318355134625600L));
        A01(7, c48602Cc, mobileConfigUnsafeContext.Ac4(36310688617530624L));
        A01(8, c48602Cc, mobileConfigUnsafeContext.Ac4(36310688617596161L));
        A01(12, c48602Cc, C18N.A1X((C4A5) c0m4.get(), 72343557255669783L));
        new C22430AlU(1, c48602Cc, C18N.A1X((C4A5) c0m4.get(), 72340258720715415L)).invoke();
        return new C48672Cl(c48602Cc);
    }

    public static void A01(int i, Object obj, boolean z) {
        new C61852rF(i, obj, z).invoke();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.2O7.<init>(android.graphics.Paint):void, class status: NOT_LOADED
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
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v86, types: [java.lang.Object, java.util.Collection, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r1v87, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v90, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.AbstractMap, java.util.HashMap] */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        /*
            Method dump skipped, instructions count: 1914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C2r6.invoke():java.lang.Object");
    }
}
