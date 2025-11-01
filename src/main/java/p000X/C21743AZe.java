package p000X;

import com.facebook.rsys.appstate.gen.AppstateApi;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AZe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21743AZe extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $isInAppBackgrounded;
    public final /* synthetic */ boolean $isOutOfAppBackgrounded;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21743AZe(boolean z, boolean z2) {
        super(1);
        this.$isOutOfAppBackgrounded = z;
        this.$isInAppBackgrounded = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
        C24750yX.A0G(interfaceC186928qq, 0);
        AppstateApi appstateApi = (AppstateApi) InterfaceC186928qq.A00(AppstateApi.CONVERTER, interfaceC186928qq);
        if (appstateApi != null) {
            appstateApi.setIsBackgrounded(this.$isOutOfAppBackgrounded);
            appstateApi.setIsInAppBackgrounded(this.$isInAppBackgrounded);
        }
        return C0Es.A00;
    }
}
