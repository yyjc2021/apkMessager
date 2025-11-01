package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GvT implements InterfaceC36349HPa {
    public final /* synthetic */ long A00;
    public final /* synthetic */ GTD A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public GvT(GTD gtd, String str, String str2, long j, boolean z) {
        this.A01 = gtd;
        this.A04 = z;
        this.A00 = j;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC36349HPa
    public void onFailure(Throwable th) throws Resources.NotFoundException {
        BlockUserFragment blockUserFragmentA02;
        GQZ gqz;
        GTD gtd = this.A01;
        String str = this.A03;
        boolean z = this.A04;
        C27760D2v.A00((C27760D2v) C273418w.A0D(gtd.A06), "block_on_facebook_failed", z ? "block" : "unblock");
        C273418w.A0C(gtd.A0E).markerEnd(z ? 30282654 : 30289127, (short) 3);
        C34212GCs c34212GCs = gtd.A0O;
        Map map = c34212GCs != null ? c34212GCs.A02 : null;
        if (map == null) {
            map = AbstractC34294GGw.A00;
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (AnonymousClass001.A01(entryA13.getKey()) != 1) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        GTD.A08(gtd, ImmutableMap.copyOf((Map) linkedHashMapA10));
        if (GTD.A0E(gtd) && (gqz = (blockUserFragmentA02 = GTD.A02(gtd)).A03) != null) {
            GTQ gtq = new GTQ(1, blockUserFragmentA02, z);
            if (blockUserFragmentA02.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = blockUserFragmentA02.requireContext();
            String strA11 = AbstractC22359AkK.A11((HT1) C273418w.A0D(gqz.A03), str, z ? 2132019232 : 2132034779);
            C273418w.A0G(gqz.A01);
            MigColorScheme migColorScheme = gqz.A04;
            C24750yX.A0I(contextRequireContext, migColorScheme);
            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
            c23061AwO.A0J(strA11);
            c23061AwO.A0K(true);
            c23061AwO.A08(null);
            c23061AwO.A0D(gtq, 2132034698);
            gqz.A00 = c23061AwO.A03();
        }
        AbstractC93744aC.A0O(gtd.A0L).flowEndFail(this.A00, "BlockUserPresenter::getFacebookBlockCallback", th.getMessage());
        GTD.A09(gtd, C0RG.A0C);
    }

    @Override // p000X.InterfaceC36349HPa
    public void onSuccess() {
        GTD gtd = this.A01;
        boolean z = this.A04;
        C27760D2v.A00((C27760D2v) C273418w.A0D(gtd.A06), "block_on_facebook_completed", z ? "block" : "unblock");
        C273418w.A0C(gtd.A0E).markerEnd(z ? 30282654 : 30289127, (short) 2);
        AbstractC93744aC.A0O(gtd.A0L).flowEndSuccess(this.A00);
        C476427v c476427v = gtd.A05;
        String str = this.A02;
        C34815Gfp c34815Gfp = new C34815Gfp();
        c34815Gfp.A00 = str;
        c34815Gfp.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c476427v.A03(c34815Gfp);
        GTD.A09(gtd, C0RG.A01);
    }
}
