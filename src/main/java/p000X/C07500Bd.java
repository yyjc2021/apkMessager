package p000X;

import com.mapbox.mapboxsdk.C0424R;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", m489f = "Limit.kt", i = {1, 1}, m490l = {C0424R.styleable.mapbox_MapView_mapbox_uiLogo, 34, 36}, m491m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
/* renamed from: X.0Bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07500Bd extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AnonymousClass180 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07500Bd(AnonymousClass180 anonymousClass180, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = anonymousClass180;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
