package p000X;

import com.facebook.quickpromotion.tooltip.QPTooltipImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.quickpromotion.tooltip.QPTooltipImpl", m489f = "QPTooltipImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, m490l = {236}, m491m = "showTooltipAsyncImpl$fbandroid_java_com_facebook_quickpromotion_tooltip_impl", n = {"this", "fbUserSession", "context", "trigger", "anchorManager", "callback", "useWhiteStyle", "focusable"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1"})
/* loaded from: classes9.dex */
public final class OLW extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ QPTooltipImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLW(QPTooltipImpl qPTooltipImpl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = qPTooltipImpl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(null, null, null, null, this, null, false, false);
    }
}
