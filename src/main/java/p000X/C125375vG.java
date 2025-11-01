package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5vG */
/* loaded from: classes4.dex */
public final class C125375vG implements C4EX {
    public C4G2 A00;
    public C475727j A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C1Ae A04;
    public final C125385vH A05;

    public C125375vG(C1Ae c1Ae) {
        this.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 65947);
        this.A03 = C273518x.A00(16398);
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C24750yX.A0G(context, 1);
        this.A05 = (C125385vH) C28231Dh.A01(context, 69183);
    }

    public void A00(C156977Xi c156977Xi) {
        InterfaceC76673fl interfaceC76673fl = this.A04.A00.A00;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552));
        C139266fc c139266fc = (C139266fc) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA08, 66663);
        List list = c156977Xi.A00;
        ImmutableList immutableListA05 = c139266fc.A05(list);
        if (immutableListA05.size() == list.size()) {
            C125385vH c125385vH = this.A05;
            if (AbstractC879047q.A01(c125385vH.A00, true) && (!(immutableListA05 instanceof Collection) || !immutableListA05.isEmpty())) {
                Iterator<E> it = immutableListA05.iterator();
                while (it.hasNext()) {
                    if (c125385vH.A01((Sticker) it.next())) {
                    }
                }
            }
            C4G2 c4g2 = this.A00;
            if (c4g2 != null) {
                J2M j2m = new J2M();
                j2m.A00 = immutableListA05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4g2.CCl(c156977Xi, j2m);
                return;
            }
            return;
        }
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 3);
        FetchStickersParams fetchStickersParams = new FetchStickersParams(num, list);
        fetchStickersParams.A00 = false;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("fetchStickersParams", fetchStickersParams);
        try {
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSessionA08, CallerContext.A0B("StickersLoader"), (BlueServiceOperationFactory) C273418w.A0D(this.A02), "fetch_stickers", -437720113), true);
            C24750yX.A0C(c1ezA00);
            C9CO c9co = new C9CO(this, c156977Xi, 1);
            C4G2 c4g22 = this.A00;
            if (c4g22 != null) {
                c4g22.CD3(c1ezA00, c156977Xi);
            }
            C273418w.A0J(this.A03, c9co, c1ezA00);
            this.A01 = new C475727j(c9co, c1ezA00);
        } catch (Exception e) {
            C4G2 c4g23 = this.A00;
            if (c4g23 != null) {
                c4g23.CCM(c156977Xi, e);
            }
        }
    }

    @Override // p000X.C4EX
    public void AEA() {
        C475727j c475727j = this.A01;
        if (c475727j != null) {
            c475727j.A00(true);
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A00 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
