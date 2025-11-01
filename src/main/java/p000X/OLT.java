package p000X;

import androidx.room.coroutines.ConnectionPoolImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "androidx.room.coroutines.ConnectionPoolImpl", m489f = "ConnectionPoolImpl.kt", i = {2, 2, 2, 2, 2, 2, 2, 3, 3}, m490l = {114, 118, 541, 147}, m491m = "useConnection", n = {"this", "block", "pool", "connection", "currentContext", "connection$iv", "isReadOnly", "pool", "connection"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1"})
/* loaded from: classes9.dex */
public final class OLT extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConnectionPoolImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLT(ConnectionPoolImpl connectionPoolImpl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = connectionPoolImpl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.DJv(this, null, false);
    }
}
