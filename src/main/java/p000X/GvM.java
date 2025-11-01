package p000X;

import android.view.View;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.DeliverySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class GvM implements HPZ {
    public final /* synthetic */ C34106G5n A00;
    public final /* synthetic */ ReachabilitySetting A01;

    public GvM(C34106G5n c34106G5n, ReachabilitySetting reachabilitySetting) {
        this.A01 = reachabilitySetting;
        this.A00 = c34106G5n;
    }

    @Override // p000X.HPZ
    public void C50() {
        C34820Gfu c34820Gfu = this.A00.A09.A01;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
    }

    @Override // p000X.HPZ
    public void onSuccess() {
        ReachabilitySetting reachabilitySetting = this.A01;
        C2N6.A06(reachabilitySetting);
        String str = reachabilitySetting.A06;
        DeliverySetting deliverySetting = reachabilitySetting.A02;
        String str2 = reachabilitySetting.A07;
        ImmutableList immutableList = reachabilitySetting.A03;
        String str3 = reachabilitySetting.A08;
        ImmutableList immutableList2 = reachabilitySetting.A04;
        ImmutableList immutableList3 = reachabilitySetting.A05;
        MIL mil = reachabilitySetting.A00;
        String str4 = reachabilitySetting.A0B;
        String str5 = reachabilitySetting.A0C;
        String str6 = reachabilitySetting.A0D;
        HashSet hashSetA0y = C18N.A0y(reachabilitySetting.A0E);
        ReachabilitySetting reachabilitySetting2 = new ReachabilitySetting(mil, EnumC32498FMq.TEEN_MODIFY_RESTRICTED, deliverySetting, immutableList, immutableList2, immutableList3, str, str2, str3, null, null, str4, str5, str6, AbstractC93764aE.A0e("accessType", hashSetA0y, hashSetA0y));
        F4F f4f = this.A00.A09;
        f4f.A1f(reachabilitySetting2);
        C34820Gfu c34820Gfu = f4f.A01;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        C93834aM c93834aMA0X = AbstractC22361AkM.A0X(f4f);
        View viewRequireView = f4f.requireView();
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(f4f);
        C273418w.A0G(f4f.A0E);
        AbstractC22359AkK.A17(f4f.requireContext(), viewRequireView, migColorSchemeA0k, c93834aMA0X, 2132019764);
    }
}
