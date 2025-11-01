package p000X;

import com.mapbox.mapboxsdk.C0424R;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m489f = "Channels.kt", i = {0, 0, 0, 1, 1, 1}, m490l = {32, C0424R.styleable.mapbox_MapView_mapbox_uiLogo}, m491m = "emitAllImpl$FlowKt__ChannelsKt", n = {"$this$emitAllImpl", "channel", "consume", "$this$emitAllImpl", "channel", "consume"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
/* renamed from: X.0B2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0B2 extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC07450Ay.A01(this, null, null, false);
    }

    public C0B2(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }
}
