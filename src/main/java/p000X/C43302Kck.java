package p000X;

import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler", m489f = "RichResponseLatexInlineEntitySpanHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, m490l = {93}, m491m = "drawWithScaledLatex", n = {"this", "context", "richText", "start", "end", "flags", "adjustPadding", "targetImageWidth", "targetImageHeight"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
/* renamed from: X.Kck */
/* loaded from: classes8.dex */
public final class C43302Kck extends C0M7 {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public int I$5;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RichResponseLatexInlineEntitySpanHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43302Kck(RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = richResponseLatexInlineEntitySpanHandler;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RichResponseLatexInlineEntitySpanHandler.A01(null, null, this.this$0, null, this, 0, 0, 0);
    }
}
