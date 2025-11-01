package p000X;

import com.facebook.presence.note.p096ui.consumption.reactions.ReactionsUtils;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.presence.note.ui.consumption.reactions.ReactionsUtils", m489f = "ReactionsUtils.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, m490l = {73}, m491m = "parseReactions", n = {"this", "context", "fbUserSession", "opFetchUserByKey", "strategies", "msysStrategies", "result", "userReactions"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8"})
/* renamed from: X.Dki, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28992Dki extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ReactionsUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28992Dki(ReactionsUtils reactionsUtils, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = reactionsUtils;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A01(null, null, null, this);
    }
}
