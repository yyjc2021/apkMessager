package p000X;

import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.inbox.jewel.data.JewelDataProvider", m489f = "JewelDataProvider.kt", i = {0, 0, 1, 1}, m490l = {396, 404}, m491m = "applyResultsTransformers", n = {"fetchedJewels", "resultsTransformers", "resultsTransformers", "destination$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* renamed from: X.5r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123175r0 extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ JewelDataProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C123175r0(JewelDataProvider jewelDataProvider, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = jewelDataProvider;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return JewelDataProvider.A04(this.this$0, null, this);
    }
}
