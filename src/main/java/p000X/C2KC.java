package p000X;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.2KC */
/* loaded from: classes2.dex */
public abstract class C2KC {
    public static Integer A00(View view) {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        CharSequence className = accessibilityNodeInfoObtain.getClassName();
        if (className == null) {
            return C0RG.A00;
        }
        Integer numA00 = AbstractC41809Jo2.A00(className.toString());
        Integer num = C0RG.A15;
        return (numA00.equals(num) || numA00.equals(C0RG.A0u)) ? accessibilityNodeInfoObtain.isClickable() ? num : C0RG.A0u : (!numA00.equals(C0RG.A00) || (collectionInfo = accessibilityNodeInfoObtain.getCollectionInfo()) == null) ? numA00 : (collectionInfo.getRowCount() <= 1 || collectionInfo.getColumnCount() <= 1) ? C0RG.A1G : C0RG.A0j;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.2KZ.<init>(boolean, java.lang.Integer):void, class status: NOT_LOADED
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
    public static void A01(android.view.View r2, java.lang.Integer r3) {
        /*
            boolean r1 = r2.isLongClickable()
            android.view.View$AccessibilityDelegate r0 = p000X.C0AH.A00(r2)
            if (r0 != 0) goto L14
            if (r3 == 0) goto L14
            X.2KZ r0 = new X.2KZ
            r0.<init>()
            p000X.C0AH.A0B(r2, r0)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C2KC.A01(android.view.View, java.lang.Integer):void");
    }

    public static void A02(AccessibilityNodeInfo accessibilityNodeInfo, Integer num) {
        accessibilityNodeInfo.setClassName(AbstractC41809Jo2.A01(num));
        if (num.equals(C0RG.A01) || num.equals(C0RG.A15)) {
            accessibilityNodeInfo.setClickable(true);
        }
    }

    public static void A03(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, Integer num) {
        accessibilityNodeInfoCompat.A0C(AbstractC41809Jo2.A01(num));
        if (num.equals(C0RG.A01) || num.equals(C0RG.A15)) {
            accessibilityNodeInfoCompat.A0L(true);
        } else if (num.equals(C0RG.A04) || num.equals(C0RG.A06)) {
            accessibilityNodeInfoCompat.A0J(true);
        }
    }
}
