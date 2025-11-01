package p000X;

import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl", m489f = "RichResponseInlineEntityManagerImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, m490l = {169, 178, 187, 196, 205}, m491m = "applyInlineEntitiesAsync", n = {"this", "context", "entities", "richText", "$this$forEach$iv", "this", "context", "entities", "richText", "$this$forEach$iv", "this", "context", "entities", "richText", "$this$forEach$iv", "this", "context", "entities", "richText", "$this$forEach$iv", "this", "context", "entities", "richText", "$this$forEach$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* renamed from: X.Kcg */
/* loaded from: classes8.dex */
public final class C43298Kcg extends C0M7 {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RichResponseInlineEntityManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43298Kcg(RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = richResponseInlineEntityManagerImpl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A03(null, null, null, this);
    }
}
