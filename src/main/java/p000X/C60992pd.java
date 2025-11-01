package p000X;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.inject.FbInjector;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.2pd */
/* loaded from: classes2.dex */
public final class C60992pd extends AbstractC120575mF implements InterfaceC165337nn {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public C60992pd() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        super(contextA00);
        this.A01 = C273518x.A00(65727);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A02 = contextA002;
        this.A00 = C27791Ba.A00(contextA002, 131411);
    }

    @Override // p000X.AbstractC120575mF
    public long A01() {
        return 0L;
    }

    @Override // p000X.AbstractC120575mF
    public Intent A02(Context context) {
        C24750yX.A0G(context, 0);
        Intent intent = new Intent();
        intent.addFlags(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
        intent.addFlags(DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE);
        intent.setComponent(new ComponentName("com.facebook.appmanager", "com.facebook.oxygen.appmanager.ui.FirstPartyDisclaimerActivity"));
        intent.putExtra(AbstractC93724aA.A00(193), context.getPackageName());
        return intent;
    }

    @Override // p000X.AbstractC120575mF
    public String A04() {
        return "Preloads Disclaimer Dialog";
    }

    @Override // p000X.AbstractC120575mF
    public boolean A07() {
        return true;
    }

    public void A09(Context context, Intent intent, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        try {
            C09a.A00().A0F(C3FS.A00).A0B(context, intent);
            C18N.A1I(((C48076MtD) C273418w.A0D(this.A00)).A02.edit(), C48076MtD.A04, true);
            QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) intent.getParcelableExtra(AbstractC44809L6o.A00(67));
            if (quickPromotionDefinition == null) {
                C273418w.A06(this.A01).CqM(EnumC16870jG.MEDIUM_SEVERITY, "QuickPromotionPreloadsDisclaimerDialogController", "Unable to log impression due to missing QP in intent");
            } else {
                NM5.A02(((HTL) AbstractC272018e.A05(448)).A1H(context, fbUserSession, null, quickPromotionDefinition.A05(), quickPromotionDefinition, "11365"), null, null);
            }
        } catch (ActivityNotFoundException e) {
            C273418w.A06(this.A01).softReport("QuickPromotionPreloadsDisclaimerDialogController", "activity not found", e);
        }
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "11365";
    }
}
