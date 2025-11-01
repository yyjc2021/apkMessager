package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2hH */
/* loaded from: classes2.dex */
public final class C57192hH extends C0RQ implements Function0 {
    public final /* synthetic */ String $dialerResolverType;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ boolean $isSecondaryDnsResolverAllowed;
    public final /* synthetic */ List $resolvedIps;
    public final /* synthetic */ AbstractC63262tc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C57192hH(AbstractC63262tc abstractC63262tc, String str, String str2, List list, boolean z) {
        super(0);
        this.this$0 = abstractC63262tc;
        this.$resolvedIps = list;
        this.$dialerResolverType = str;
        this.$errorMsg = str2;
        this.$isSecondaryDnsResolverAllowed = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        AbstractC63262tc.A01(this.this$0, this.$dialerResolverType, this.$errorMsg, this.$resolvedIps, 2, this.$isSecondaryDnsResolverAllowed);
        return C0Es.A00;
    }
}
