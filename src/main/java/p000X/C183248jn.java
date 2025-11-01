package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.8jn */
/* loaded from: classes5.dex */
public final class C183248jn {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;

    public C183248jn(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = C273518x.A00(67425);
        this.A06 = C273318u.A00(68020);
        this.A02 = C273518x.A00(16413);
        this.A04 = C273318u.A01(context, 67082);
        this.A07 = C273518x.A00(66024);
        this.A03 = C273318u.A00(68375);
        this.A05 = C273518x.A00(65727);
        this.A00 = C273518x.A00(68133);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.8lN.<init>(android.content.Context, com.facebook.auth.usersession.FbUserSession, X.AjQ, com.facebook.messaging.model.messages.Message, X.8YU, com.facebook.messaging.model.threadkey.ThreadKey, X.8r0, X.8jo, X.8jn, X.8jj, com.facebook.mig.scheme.interfaces.MigColorScheme, java.lang.String, java.lang.String, java.lang.String, boolean):void, class status: NOT_LOADED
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final p000X.AnonymousClass834 A00(android.content.Context r26, com.facebook.auth.usersession.FbUserSession r27, p000X.InterfaceC22303AjQ r28, com.facebook.messaging.model.messages.Message r29, p000X.C8YU r30, com.facebook.messaging.model.threadkey.ThreadKey r31, p000X.InterfaceC187018r0 r32, p000X.C183258jo r33, p000X.C183208jj r34, com.facebook.mig.scheme.interfaces.MigColorScheme r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, boolean r39) {
        /*
            r25 = this;
            r3 = r28
            if (r28 != 0) goto L7
            r16 = 0
            return r16
        L7:
            if (r39 != 0) goto L1c
            r1 = r3
            X.HT4 r1 = (p000X.HT4) r1
            r0 = 3575610(0x368f3a, float:5.010497E-39)
            java.lang.String r1 = r1.A0t(r0)
            java.lang.String r0 = "xma_disabled_cta"
            boolean r0 = p000X.C24750yX.areEqual(r1, r0)
            r15 = 1
            if (r0 == 0) goto L1d
        L1c:
            r15 = 0
        L1d:
            r2 = r3
            X.HT4 r2 = (p000X.HT4) r2
            r0 = -1390416064(0xffffffffad1fef40, float:-9.091228E-12)
            int r1 = r2.getIntValue(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            if (r0 == 0) goto L7f
            r0 = 1
            if (r1 != r0) goto L79
            X.1dQ r17 = p000X.EnumC34131dQ.A0J
        L32:
            int r1 = r17.ordinal()
            r0 = 19
            if (r1 != r0) goto L76
            X.1zm r19 = p000X.EnumC45781zm.A02
        L3c:
            r0 = 110371416(0x6942258, float:5.5721876E-35)
            java.lang.String r21 = r2.A0t(r0)
            if (r21 != 0) goto L47
            java.lang.String r21 = ""
        L47:
            X.8lN r0 = new X.8lN
            r13 = r37
            r14 = r38
            r9 = r25
            r1 = r26
            r2 = r27
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r0.<init>()
            r22 = 0
            X.6GG r18 = p000X.C6GG.A02
            X.834 r16 = new X.834
            r20 = r0
            r23 = r22
            r24 = r15
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            return r16
        L76:
            X.1zm r19 = p000X.EnumC45781zm.A0J
            goto L3c
        L79:
            r0 = 3
            if (r1 != r0) goto L7f
            X.1dQ r17 = p000X.EnumC34131dQ.A2l
            goto L32
        L7f:
            r17 = 0
            r19 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C183248jn.A00(android.content.Context, com.facebook.auth.usersession.FbUserSession, X.AjQ, com.facebook.messaging.model.messages.Message, X.8YU, com.facebook.messaging.model.threadkey.ThreadKey, X.8r0, X.8jo, X.8jj, com.facebook.mig.scheme.interfaces.MigColorScheme, java.lang.String, java.lang.String, java.lang.String, boolean):X.834");
    }

    public static final void A01(View view, C183248jn c183248jn, MigColorScheme migColorScheme, String str) {
        if (migColorScheme != null) {
            try {
                ((C93834aM) C273418w.A0D(c183248jn.A04)).A03(view, migColorScheme, C18N.A0t(view.getContext(), 2132023214));
            } catch (IllegalArgumentException e) {
                C273418w.A06(c183248jn.A05).softReport(str, "Failed to show CTA error snackbar", e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnonymousClass834 A02(Context context, FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, Message message, C8YU c8yu, ThreadKey threadKey, InterfaceC187018r0 interfaceC187018r0, C183208jj c183208jj, MigColorScheme migColorScheme, String str, boolean z) {
        C118285hP c118285hPA11;
        String strA0t;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC22305AjS, 4);
        C24750yX.A0G(str, 6);
        C24750yX.A0G(c183208jj, 10);
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        if (c118275hOAzx != null) {
            c118285hPA11 = c118275hOAzx.A11();
            strA0t = c118275hOAzx.A0t(-2011102794);
        } else {
            c118285hPA11 = null;
            strA0t = null;
        }
        HT4 ht4 = (HT4) interfaceC22305AjS;
        AnonymousClass834 anonymousClass834A00 = A00(context, fbUserSession, c118285hPA11, message, c8yu, threadKey, interfaceC187018r0, new C183258jo(interfaceC22305AjS), c183208jj, migColorScheme, strA0t, str, ht4.A0q(), z);
        if (anonymousClass834A00 != null) {
            return anonymousClass834A00;
        }
        String strA0t2 = ht4.A0t(116079);
        String strA0t3 = c118275hOAzx != null ? c118275hOAzx.A0t(-2011102794) : null;
        if (strA0t2 != null) {
            return AnonymousClass833.A00(new C21265AEu(context, fbUserSession, message, c8yu, threadKey, interfaceC187018r0, this, c183208jj, migColorScheme, strA0t3, str));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c A[PHI: r5
      0x009c: PHI (r5v1 X.834) = (r5v0 X.834), (r5v3 X.834) binds: [B:45:0x0099, B:32:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List A03(Context context, FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, Message message, C8YU c8yu, ThreadKey threadKey, InterfaceC187018r0 interfaceC187018r0, C183258jo c183258jo, C183208jj c183208jj, MigColorScheme migColorScheme, String str, int i, boolean z) {
        AnonymousClass834 anonymousClass834A00;
        AnonymousClass834 anonymousClass834A002;
        AnonymousClass834[] anonymousClass834Arr;
        C118285hP c118285hPA10;
        C118285hP c118285hPA0y;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC22305AjS, 3);
        C24750yX.A0G(str, 7);
        C24750yX.A0G(c183208jj, 12);
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        AnonymousClass834 anonymousClass834A003 = null;
        if (c118275hOAzx == null || (c118285hPA0y = c118275hOAzx.A0y()) == null) {
            anonymousClass834A00 = null;
            if (c118275hOAzx == null) {
                anonymousClass834A002 = null;
            }
            if (i != 2) {
                anonymousClass834Arr = new AnonymousClass834[]{anonymousClass834A00, anonymousClass834A002};
            } else {
                if (c118275hOAzx != null && (c118285hPA10 = c118275hOAzx.A10()) != null) {
                    anonymousClass834A003 = A00(context, fbUserSession, c118285hPA10, message, c8yu, threadKey, interfaceC187018r0, c183258jo, c183208jj, migColorScheme, c118275hOAzx.A0t(-2011102794), str, c183258jo.A02, z);
                }
                anonymousClass834Arr = new AnonymousClass834[]{anonymousClass834A00, anonymousClass834A002, anonymousClass834A003};
            }
            return AbstractC061004r.A0C(anonymousClass834Arr);
        }
        anonymousClass834A00 = A00(context, fbUserSession, c118285hPA0y, message, c8yu, threadKey, interfaceC187018r0, c183258jo, c183208jj, migColorScheme, c118275hOAzx.A0t(-2011102794), str, c183258jo.A02, z);
        C118285hP c118285hPA0z = c118275hOAzx.A0z();
        if (c118285hPA0z != null) {
            anonymousClass834A002 = A00(context, fbUserSession, c118285hPA0z, message, c8yu, threadKey, interfaceC187018r0, c183258jo, c183208jj, migColorScheme, c118275hOAzx.A0t(-2011102794), str, c183258jo.A02, z);
        }
        if (i != 2) {
        }
        return AbstractC061004r.A0C(anonymousClass834Arr);
    }
}
