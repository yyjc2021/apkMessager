package p000X;

import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.AbL, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21846AbL extends C0RQ implements Function3 {
    public final /* synthetic */ AbstractC186988qx $activeCallAppModel;
    public final /* synthetic */ String $multiCallLocalCallId;
    public final /* synthetic */ A1D this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21846AbL(AbstractC186988qx abstractC186988qx, A1D a1d, String str) {
        super(3);
        this.this$0 = a1d;
        this.$multiCallLocalCallId = str;
        this.$activeCallAppModel = abstractC186988qx;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        State state = (State) obj3;
        if (state != null && (state.isActive || (i = state.callState) == 4 || i == 0)) {
            A1D a1d = this.this$0;
            String str = this.$multiCallLocalCallId;
            AbstractC186988qx abstractC186988qx = this.$activeCallAppModel;
            C24750yX.A0G(abstractC186988qx, 0);
            A1D.A00(null, a1d, str, C8QV.A00(abstractC186988qx).localCallId);
            Function0 function0 = this.this$0.A01;
            if (function0 != null) {
                function0.invoke();
            }
            this.this$0.A01 = null;
        }
        return C0Es.A00;
    }
}
