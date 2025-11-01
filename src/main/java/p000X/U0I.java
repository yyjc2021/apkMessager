package p000X;

import androidx.compose.p002ui.input.nestedscroll.NestedScrollNode;
import com.facebook.common.dextricks.StringTreeSet;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", m489f = "NestedScrollNode.kt", i = {0, 0, 1}, m490l = {122, StringTreeSet.OFFSET_BASE_ENCODING}, m491m = "onPostFling-RZ2iAVY", n = {"consumed", "available", "selfConsumed"}, s = {"J$0", "J$1", "J$0"})
/* loaded from: classes11.dex */
public final class U0I extends C0M7 {
    public long J$0;
    public long J$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NestedScrollNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0I(NestedScrollNode nestedScrollNode, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = nestedScrollNode;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.CLP(this, 0L, 0L);
    }
}
