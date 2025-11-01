package p000X;

import android.content.Context;
import com.meta.wearable.acdc.common.binderclient.BinderClient;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KPl */
/* loaded from: classes8.dex */
public final class C42886KPl implements InterfaceC44499Kxg {
    public final Context A00;
    public final /* synthetic */ C42887KPm A01;

    public C42886KPl(Context context) {
        C24750yX.A0G(context, 1);
        C41798Jnl c41798JnlA00 = AbstractC40532JHz.A00(context);
        C43081up c43081upA02 = AbstractC42831uN.A02(AbstractC42501to.A00);
        C24750yX.A0G(c41798JnlA00, 2);
        C42887KPm c42887KPm = new C42887KPm();
        c42887KPm.A01 = c41798JnlA00;
        c42887KPm.A03 = c43081upA02;
        c42887KPm.A00 = new BinderClient(context, "ACDC: ACDCSecureRegistrarDelegate", AbstractC16250gj.A1H("com.facebook.stella", "com.facebook.stella_debug", "com.facebook.connest_debug"), C43978KoV.A00);
        c42887KPm.A02 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c42887KPm;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC44499Kxg
    public void CmO(Function1 function1) {
        this.A01.CmO(function1);
    }

    @Override // p000X.InterfaceC44499Kxg
    public void DGx(Function1 function1) {
        this.A01.DGx(function1);
    }
}
