package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.KEy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42629KEy implements OUB {
    public final C42628KEx A00 = (C42628KEx) AbstractC272018e.A05(115065);

    @Override // p000X.OUB
    public LMA Byp(ViewGroup viewGroup, FbUserSession fbUserSession, L6M l6m) {
        switch (l6m.Afs()) {
            case ACTIVATE_SECURITY_PIN:
            case INVITE_FB_FRIENDS:
            case SEE_RECEIPT:
            case SHARE_ON_FB:
            case VIEW_PURCHASED_ITEMS:
                List list = C44C.A0J;
                return new C38982Ide((PaymentsComponentViewGroup) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0816));
            case PRODUCT_PURCHASE_SECTION:
            case PRODUCT_USER_ENGAGE_OPTION:
            case HERO_IMAGE:
            default:
                return this.A00.Byp(viewGroup, fbUserSession, l6m);
            case SUBSCRIPTION_INFORMATION:
                List list2 = C44C.A0J;
                return new C38974IdW((PaymentsComponentViewGroup) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0817));
            case FOOTER:
                List list3 = C44C.A0J;
                return new C38973IdV((M2J) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0814));
            case CONFIRMATION_MESSAGE:
                List list4 = C44C.A0J;
                C38981Idd c38981Idd = new C38981Idd((M2J) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0815));
                c38981Idd.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38981Idd;
        }
    }
}
