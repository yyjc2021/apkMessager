package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKE extends C0RQ implements Function1 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isCardExternal = false;
    public final /* synthetic */ boolean $isEffectAttributionAvailable;
    public final /* synthetic */ boolean $isEffectRemovable;
    public final /* synthetic */ C2JG $isShowingLicenseInfo;
    public final /* synthetic */ InterfaceC881248q $this_createMoreButton;
    public final /* synthetic */ C25095BqO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKE(FbUserSession fbUserSession, C25095BqO c25095BqO, InterfaceC881248q interfaceC881248q, C2JG c2jg, boolean z, boolean z2) {
        super(1);
        this.this$0 = c25095BqO;
        this.$this_createMoreButton = interfaceC881248q;
        this.$fbUserSession = fbUserSession;
        this.$isEffectAttributionAvailable = z;
        this.$isEffectRemovable = z2;
        this.$isShowingLicenseInfo = c2jg;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC881248q interfaceC881248q = this.$this_createMoreButton;
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z = this.$isEffectAttributionAvailable;
        boolean z2 = this.$isCardExternal;
        boolean z3 = this.$isEffectRemovable;
        C2JG c2jg = this.$isShowingLicenseInfo;
        C32828Fcv c32828Fcv = (C32828Fcv) AbstractC22355AkG.A0q(interfaceC881248q, 100199);
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        H9P h9p = new H9P(c2jg);
        C24750yX.A0G(fbUserSession, 0);
        Resources resources = contextA00.getResources();
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(resources);
        EffectItem effectItem = ((C91K) AbstractC93754aD.A0m(c32828Fcv.A03, fbUserSession, 66492)).A00;
        if (C273418w.A0K(c32828Fcv.A0B) && effectItem != null) {
            arrayListA0y.add(AbstractC10760Rg.A0Z("[FB-only] effect_id: ", ((BaseItem) effectItem).A09));
            arrayListA0y.add("[FB-only] Report Bug");
        }
        arrayListA0y.add(AbstractC93744aC.A0k(resources, 2132021987));
        if (!z2 && z3) {
            arrayListA0y.add(AbstractC93744aC.A0k(resources, 2132021986));
        }
        if (z) {
            arrayListA0y.add(AbstractC93744aC.A0k(resources, 2132021982));
        }
        c32828Fcv.A0G = C18O.A1b(arrayListA0y, 0);
        C273418w.A0G(c32828Fcv.A0C);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(contextA00, c32828Fcv.A0D);
        c23061AwOA0U.A0M(2132021984);
        c23061AwOA0U.A0N(new GTc(0, contextA00, fbUserSession, h9p, c32828Fcv), c32828Fcv.A0G);
        c23061AwOA0U.A0H(new GUT(fbUserSession, c32828Fcv, 0));
        c23061AwOA0U.A06(new GTJ(fbUserSession, c32828Fcv, 0));
        c32828Fcv.A01 = c23061AwOA0U.A03();
        ((C40601pw) AbstractC93754aD.A0m(c32828Fcv.A03, fbUserSession, 68132)).A02(c32828Fcv.A0F);
        return C0Es.A00;
    }
}
