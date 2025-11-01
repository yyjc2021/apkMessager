package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sg */
/* loaded from: classes5.dex */
public final class C187848sg extends C0RQ implements Function1 {
    public final /* synthetic */ int $action;
    public final /* synthetic */ InterfaceC881248q $this_onProfileImageVisibleHandler;
    public final /* synthetic */ C138006dI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187848sg(InterfaceC881248q interfaceC881248q, C138006dI c138006dI, int i) {
        super(1);
        this.$action = i;
        this.this$0 = c138006dI;
        this.$this_onProfileImageVisibleHandler = interfaceC881248q;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.$action;
        C138006dI c138006dI = this.this$0;
        if (i == 2 && c138006dI.A03 != null) {
            AbstractC165607oQ.A1O(this.$this_onProfileImageVisibleHandler.AgU());
            C138006dI c138006dI2 = this.this$0;
            FbUserSession fbUserSession = c138006dI2.A00;
            MontageBucketInfo montageBucketInfo = c138006dI2.A03;
            C272118f.A01(68038);
            if (C18N.A1X(C1CO.A05(fbUserSession), 72340842839873525L)) {
                ((C868842l) AbstractC29061Hl.A06(fbUserSession, 68045)).A00(EnumC476227t.A04, AbstractC93734aB.A0y(montageBucketInfo));
            }
        }
        return C0Es.A00;
    }
}
