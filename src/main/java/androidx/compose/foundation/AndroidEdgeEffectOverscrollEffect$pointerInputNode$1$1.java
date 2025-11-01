package androidx.compose.foundation;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.C0Es;
import p000X.C0V6;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", m489f = "AndroidOverscroll.android.kt", i = {0, 1}, m490l = {783, 787}, m491m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0"})
/* loaded from: classes11.dex */
public final class AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1 extends C0V6 implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AndroidEdgeEffectOverscrollEffect this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = androidEdgeEffectOverscrollEffect;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1 androidEdgeEffectOverscrollEffect$pointerInputNode$1$1 = new AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1(this.this$0, interfaceC09350Kg);
        androidEdgeEffectOverscrollEffect$pointerInputNode$1$1.L$0 = obj;
        return androidEdgeEffectOverscrollEffect$pointerInputNode$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:21:0x0054, B:23:0x005c], limit reached: 43 */
    /* JADX WARN: Path cross not found for [B:23:0x005c, B:21:0x0054], limit reached: 43 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a7 -> B:7:0x0014). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            X.0AY r5 = p000X.C0AY.A02
            int r1 = r14.label
            r4 = 2
            r13 = 0
            r0 = 1
            if (r1 == 0) goto L75
            if (r1 == r0) goto L8a
            if (r1 != r4) goto Laa
            java.lang.Object r3 = r14.L$0
            X.UCe r3 = (p000X.InterfaceC60174UCe) r3
            p000X.C0AX.A01(r15)
        L14:
            X.TCs r15 = (p000X.TCs) r15
            java.util.List r7 = r15.A03
            java.util.ArrayList r9 = p000X.C18O.A0r(r7)
            int r6 = r7.size()
            r12 = 0
            r2 = 0
        L22:
            if (r2 >= r6) goto L35
            java.lang.Object r1 = r7.get(r2)
            r0 = r1
            X.SlT r0 = (p000X.C57329SlT) r0
            boolean r0 = r0.A0D
            if (r0 == 0) goto L32
            r9.add(r1)
        L32:
            int r2 = r2 + 1
            goto L22
        L35:
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r11 = r14.this$0
            int r10 = r9.size()
        L3b:
            if (r12 >= r10) goto L4f
            java.lang.Object r8 = r9.get(r12)
            r0 = r8
            X.SlT r0 = (p000X.C57329SlT) r0
            long r6 = r0.A02
            long r0 = r11.A01
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 == 0) goto L50
            int r12 = r12 + 1
            goto L3b
        L4f:
            r8 = r13
        L50:
            X.SlT r8 = (p000X.C57329SlT) r8
            if (r8 != 0) goto L5c
            java.lang.Object r8 = p000X.AbstractC12100Xa.A0V(r9)
            X.SlT r8 = (p000X.C57329SlT) r8
            if (r8 == 0) goto L66
        L5c:
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r2 = r14.this$0
            long r0 = r8.A02
            r2.A01 = r0
            long r0 = r8.A04
            r2.A02 = r0
        L66:
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L9d
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r2 = r14.this$0
            r0 = -1
            r2.A01 = r0
            X.0Es r0 = p000X.C0Es.A00
            return r0
        L75:
            p000X.C0AX.A01(r15)
            java.lang.Object r3 = r14.L$0
            X.UCe r3 = (p000X.InterfaceC60174UCe) r3
            r14.L$0 = r3
            r14.label = r0
            r1 = 0
            X.SUB r0 = p000X.SUB.A04
            java.lang.Object r15 = androidx.compose.foundation.gestures.TapGestureDetectorKt.A02(r3, r0, r14, r1)
            if (r15 != r5) goto L91
            return r5
        L8a:
            java.lang.Object r3 = r14.L$0
            X.UCe r3 = (p000X.InterfaceC60174UCe) r3
            p000X.C0AX.A01(r15)
        L91:
            X.SlT r15 = (p000X.C57329SlT) r15
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r2 = r14.this$0
            long r0 = r15.A02
            r2.A01 = r0
            long r0 = r15.A04
            r2.A02 = r0
        L9d:
            r14.L$0 = r3
            r14.label = r4
            X.SUB r0 = p000X.SUB.A04
            java.lang.Object r15 = r3.AAj(r0, r14)
            if (r15 != r5) goto L14
            return r5
        Laa:
            java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0N()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
