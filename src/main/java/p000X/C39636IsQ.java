package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.orca.R;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.IsQ */
/* loaded from: classes8.dex */
public final class C39636IsQ extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "MetaAIPsiBaseLauncherFragment";
    public final C0K4 A00;

    public C39636IsQ() {
        C43744KkS c43744KkSA00 = C43744KkS.A00(this, 44);
        C0K4 c0k4A01 = AbstractC39424Ioo.A01(C0RG.A0C, C43744KkS.A00(this, 41), 42);
        this.A00 = AbstractC22352AkD.A0C(C43744KkS.A00(c0k4A01, 43), c43744KkSA00, C43754Kkc.A00(null, c0k4A01, 21), AbstractC93734aB.A1G(C37462Hr8.class));
    }

    public final void A0J() {
        List list = ((MetaAIPsiQueryModel) ((C37462Hr8) this.A00.getValue()).A02.getValue()).A02;
        if (list == null) {
            list = C17700kr.A00;
        }
        if (list.size() == 1) {
            A0H(null);
            return;
        }
        C0X0 childFragmentManager = getChildFragmentManager();
        Map map = C08O.A03;
        childFragmentManager.A1O(AbstractC069208n.A01(C39630IsK.class), 1);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0K4 c0k4 = this.A00;
        List list = ((MetaAIPsiQueryModel) ((C37462Hr8) c0k4.getValue()).A02.getValue()).A02;
        if (list == null) {
            list = C17700kr.A00;
        }
        if (AbstractC93754aD.A1R(list.size())) {
            MetaAIPsiQueryModel metaAIPsiQueryModel = (MetaAIPsiQueryModel) ((C37462Hr8) c0k4.getValue()).A02.getValue();
            String str = metaAIPsiQueryModel.A00;
            if (str == null) {
                str = "";
            }
            List list2 = metaAIPsiQueryModel.A02;
            if (list2 == null) {
                list2 = C17700kr.A00;
            }
            MetaAIPsiConversationModel metaAIPsiConversationModel = (MetaAIPsiConversationModel) AbstractC12100Xa.A0U(list2);
            C24750yX.A0G(str, 0);
            C24750yX.A0G(metaAIPsiConversationModel, 1);
            Bundle bundle2 = new Bundle(0);
            bundle2.putString("USER_PROMPT_KEY", str);
            bundle2.putParcelable("CONVERSATION_MODEL_KEY", new OpaqueParcelable(metaAIPsiConversationModel));
            bundle2.putBoolean("IS_SINGLE_FRAGMENT", true);
            C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
            c0a7A0H.A0G(bundle2, C39630IsK.class, R.id._name_removed__res_0x7f0b0e4b);
            AbstractC36438HSt.A1F(c0a7A0H, C39630IsK.class, true);
        } else {
            C0A7 c0a7A0H2 = AbstractC22360AkL.A0H(this);
            c0a7A0H2.A0G(null, C39613Is3.class, R.id._name_removed__res_0x7f0b0e4b);
            AbstractC36438HSt.A1F(c0a7A0H2, C39613Is3.class, true);
        }
        C43329KdW.A02(this, LifecycleOwnerKt.getLifecycleScope(this), 16);
    }
}
