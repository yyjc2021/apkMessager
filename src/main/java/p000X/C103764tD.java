package p000X;

import androidx.room.TriggerBasedInvalidationTracker;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "androidx.room.TriggerBasedInvalidationTracker", m489f = "InvalidationTracker.kt", i = {0, 0, 0, 1, 1, 1, 1}, m490l = {323, 328}, m491m = "startTrackingTable", n = {"this", "connection", "tableId", "this", "connection", "tableName", "tableId"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* renamed from: X.4tD */
/* loaded from: classes4.dex */
public final class C103764tD extends C0M7 {
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C103764tD(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = triggerBasedInvalidationTracker;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TriggerBasedInvalidationTracker.A01(null, this.this$0, this, 0);
    }
}
