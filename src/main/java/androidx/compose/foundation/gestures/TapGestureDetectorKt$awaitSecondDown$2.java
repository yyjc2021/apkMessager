package androidx.compose.foundation.gestures;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.C0Es;
import p000X.C0V6;
import p000X.C57329SlT;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", m489f = "TapGestureDetector.kt", i = {0, 0}, m490l = {227}, m491m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
/* loaded from: classes11.dex */
public final class TapGestureDetectorKt$awaitSecondDown$2 extends C0V6 implements Function2 {
    public final /* synthetic */ C57329SlT $firstUp;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapGestureDetectorKt$awaitSecondDown$2(C57329SlT c57329SlT, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$firstUp = c57329SlT;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        TapGestureDetectorKt$awaitSecondDown$2 tapGestureDetectorKt$awaitSecondDown$2 = new TapGestureDetectorKt$awaitSecondDown$2(this.$firstUp, interfaceC09350Kg);
        tapGestureDetectorKt$awaitSecondDown$2.L$0 = obj;
        return tapGestureDetectorKt$awaitSecondDown$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((TapGestureDetectorKt$awaitSecondDown$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003d -> B:6:0x0012). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            X.0AY r8 = p000X.C0AY.A02
            int r0 = r9.label
            r7 = 1
            if (r0 == 0) goto L1b
            if (r0 != r7) goto L40
            long r2 = r9.J$0
            java.lang.Object r6 = r9.L$0
            X.UCe r6 = (p000X.InterfaceC60174UCe) r6
            p000X.C0AX.A01(r10)
        L12:
            X.SlT r10 = (p000X.C57329SlT) r10
            long r4 = r10.A08
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 < 0) goto L31
            return r10
        L1b:
            p000X.C0AX.A01(r10)
            java.lang.Object r6 = r9.L$0
            X.UCe r6 = (p000X.InterfaceC60174UCe) r6
            X.SlT r0 = r9.$firstUp
            long r2 = r0.A08
            r0 = r6
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r0 = (androidx.compose.p002ui.input.pointer.C0002x1c3886a3) r0
            X.S6O r0 = r0.A04
            p000X.TVU.A02(r0)
            r0 = 40
            long r2 = r2 + r0
        L31:
            r9.L$0 = r6
            r9.J$0 = r2
            r9.label = r7
            X.SUB r0 = p000X.SUB.A04
            java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.A02(r6, r0, r9, r7)
            if (r10 != r8) goto L12
            return r8
        L40:
            java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0N()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
