package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import com.facebook.widget.text.BetterButton;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.KEx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42628KEx implements OUB {
    @Override // p000X.OUB
    public LMA Byp(ViewGroup viewGroup, FbUserSession fbUserSession, L6M l6m) {
        MGl mGlAfs = l6m.Afs();
        switch (mGlAfs) {
            case ACTIVATE_SECURITY_PIN:
            case SEE_RECEIPT:
            case SHARE_ON_FB:
            case VIEW_PURCHASED_ITEMS:
                break;
            case INVITE_FB_FRIENDS:
                if (((C49709Nut) l6m).A02) {
                    List list = C44C.A0J;
                    return new C38978Ida((PaymentsComponentViewGroup) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0810));
                }
                break;
            case PRODUCT_PURCHASE_SECTION:
                List list2 = C44C.A0J;
                return new C38972IdU((M2J) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0812));
            case PRODUCT_USER_ENGAGE_OPTION:
            default:
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mGlAfs, "Unhandled row : ", AnonymousClass001.A0k()));
            case SUBSCRIPTION_INFORMATION:
                List list3 = C44C.A0J;
                C38980Idc c38980Idc = new C38980Idc((PaymentsComponentViewGroup) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0813));
                c38980Idc.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38980Idc;
            case FOOTER:
                List list4 = C44C.A0J;
                return new C38971IdT((PaymentsComponentViewGroup) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e080b));
            case HERO_IMAGE:
                List list5 = C44C.A0J;
                return new C38970IdS((PaymentsComponentViewGroup) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e080c));
            case CONFIRMATION_MESSAGE:
                List list6 = C44C.A0J;
                C38976IdY c38976IdY = new C38976IdY((M2J) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0809));
                c38976IdY.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38976IdY;
            case CONFIRMATION_CONFIGURATION_COMPONENT:
                List list7 = C44C.A0J;
                C38975IdX c38975IdX = new C38975IdX((M2J) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0808));
                c38975IdX.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38975IdX;
            case BACKLOADED_CREATE_PIN:
                List list8 = C44C.A0J;
                Context context = viewGroup.getContext();
                C38994IeB c38994IeB = new C38994IeB(context, null, 0, 0);
                c38994IeB.A01 = C271818c.A00(132002);
                FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
                c38994IeB.A00 = AbstractC22352AkD.A0J(context, 131998);
                int iA0J = AbstractC36435HSq.A0J(c38994IeB.getResources(), C01882._name_removed__res_0x7f19001b);
                c38994IeB.setPadding(iA0J, iA0J, iA0J, iA0J);
                LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0615, c38994IeB);
                BetterButton betterButton = (BetterButton) c38994IeB.requireViewById(R.id._name_removed__res_0x7f0b05eb);
                c38994IeB.A05 = betterButton;
                K0A.A02(betterButton, fbUserSessionA0N, c38994IeB, 55);
                AbstractC165617oR.A11(c38994IeB.A05, AbstractC41929Jru.A03(context) ? -1512722 : -16769987);
                c38994IeB.A05.setTextColor(AbstractC41929Jru.A03(context) ? -16769987 : AbstractC22353AkE.A03(context, EnumC41571rt.A1O));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C38977IdZ(c38994IeB);
        }
        List list9 = C44C.A0J;
        return new C38979Idb((M2J) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0811));
    }
}
