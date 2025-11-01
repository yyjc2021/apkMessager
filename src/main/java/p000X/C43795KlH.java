package p000X;

import com.instagram.direct.modularsync.retry.C0423x964fed90;
import com.instagram.direct.modularsync.retry.MDCoreRetryManager$attemptRequestBlocking$1$1;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KlH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43795KlH extends C0RQ implements Function1 {
    public final /* synthetic */ int $attemptCount;
    public final /* synthetic */ JQx $controller;
    public final /* synthetic */ Function1 $onFailure;
    public final /* synthetic */ Function1 $onSuccess;
    public final /* synthetic */ AbstractC40252J6p $overridePolicy;
    public final /* synthetic */ InterfaceC44158Ks2 $policySelector;
    public final /* synthetic */ InterfaceC44159Ks3 $request;
    public final /* synthetic */ Boolean $retryEnabled;
    public final /* synthetic */ C4D0 $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43795KlH(JQx jQx, AbstractC40252J6p abstractC40252J6p, InterfaceC44158Ks2 interfaceC44158Ks2, InterfaceC44159Ks3 interfaceC44159Ks3, Boolean bool, Function1 function1, Function1 function12, C4D0 c4d0, int i) {
        super(1);
        this.$attemptCount = i;
        this.$retryEnabled = bool;
        this.$policySelector = interfaceC44158Ks2;
        this.$overridePolicy = abstractC40252J6p;
        this.$scope = c4d0;
        this.$controller = jQx;
        this.$onFailure = function1;
        this.$request = interfaceC44159Ks3;
        this.$onSuccess = function12;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AbstractC40252J6p c0423x964fed90;
        Throwable th = (Throwable) obj;
        Boolean bool = this.$retryEnabled;
        if (bool == null || bool.booleanValue()) {
            c0423x964fed90 = this.$overridePolicy;
            if (c0423x964fed90 == null) {
                c0423x964fed90 = new C0423x964fed90(20);
            }
        } else {
            c0423x964fed90 = AbstractC40563JJe.A01;
        }
        C4D0 c4d0 = this.$scope;
        JQx jQx = this.$controller;
        int i = this.$attemptCount;
        Function1 function1 = this.$onFailure;
        AbstractC42681u7.A02(null, null, new MDCoreRetryManager$attemptRequestBlocking$1$1(jQx, c0423x964fed90, this.$overridePolicy, this.$policySelector, this.$request, bool, th, null, function1, this.$onSuccess, c4d0, i), c4d0, 3);
        return C0Es.A00;
    }
}
