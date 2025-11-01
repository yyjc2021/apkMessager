package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnN */
/* loaded from: classes6.dex */
public final class C29114DnN extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1490$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29114DnN(Object obj, Object obj2, String str, int i, boolean z) {
        super(0);
        this.f1490$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A03 = z;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        DAS das;
        FbUserSession fbUserSession;
        switch (this.f1490$t) {
            case 0:
                AiBotCreationViewModel aiBotCreationViewModel = ((C0C) this.A01).A0A;
                if (aiBotCreationViewModel != null) {
                    C03R c03r = (C03R) this.A00;
                    aiBotCreationViewModel.A0Q(c03r);
                    AiBotCreationViewModel.A0E(aiBotCreationViewModel, null, this.A02, null, null, null, c03r, this.A03);
                    break;
                }
                break;
            case 1:
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C0X0 c0x0 = (C0X0) this.A00;
                String str2 = this.A02;
                boolean z = this.A03;
                B6C b6c = (B6C) this.A01;
                AbstractC26259CaU.A00(c0x0, str2, z, C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(b6c.aiBotGating$delegate), b6c.fbUserSession$delegate.getValue()), 72341650292874665L));
                break;
            case 2:
                das = (DAS) this.A01;
                fbUserSession = (FbUserSession) this.A00;
                str = this.A02;
                DAS.A02(fbUserSession, das, null, null, str, this.A03);
                break;
            case 3:
                str = this.A02;
                if (str != null) {
                    das = (DAS) this.A01;
                    fbUserSession = (FbUserSession) this.A00;
                    DAS.A02(fbUserSession, das, null, null, str, this.A03);
                    break;
                }
                break;
            case 4:
                ((C2JG) this.A00).A03(this.A03 ? this.A02 : ((C24918BnX) this.A01).A00);
                break;
            default:
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = ((RGt) this.A01).A00;
                C142236l4 c142236l4 = (C142236l4) this.A00;
                lightweightQuickPerformanceLogger.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, this.A02, this.A03);
                break;
        }
        return C0Es.A00;
    }
}
