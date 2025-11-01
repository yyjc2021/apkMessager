package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksByIdParams;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.6uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147736uj implements InterfaceC163957lL {
    public final C273418w A00;
    public final C147746uk A01;
    public final C142896mE A02;

    public C147736uj(FbUserSession fbUserSession, Context context) {
        this.A00 = C273318u.A01(context, 100965);
        this.A02 = (C142896mE) AbstractC272018e.A07(context, 98416);
        this.A01 = new C147746uk(fbUserSession, context);
    }

    @Override // p000X.InterfaceC163957lL
    public void ATg(String str, Function1 function1) {
        C0M4 c0m4 = this.A00.A00;
        ((C30454ENx) c0m4.get()).A01 = new C49205Njj(function1, this, 1);
        C30454ENx c30454ENx = (C30454ENx) c0m4.get();
        C32649FTj c32649FTj = new C32649FTj();
        c32649FTj.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30454ENx.A00(c32649FTj);
    }

    @Override // p000X.InterfaceC163957lL
    public void ATh(String str, Function1 function1) {
        C147746uk c147746uk = this.A01;
        C49205Njj c49205Njj = new C49205Njj(function1, this, 2);
        c147746uk.A01 = c49205Njj;
        C7PZ c7pz = new C7PZ();
        c7pz.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = c147746uk.A02;
        C139266fc c139266fc = (C139266fc) AbstractC29061Hl.A06(fbUserSession, 66663);
        String str2 = c7pz.A00;
        if (str2 != null) {
            StickerPack stickerPackA03 = c139266fc.A03(str2);
            TriState triStateA01 = c139266fc.A01(str2);
            if (stickerPackA03 != null && triStateA01.isSet()) {
                c49205Njj.CCl(c7pz, new M1U(stickerPackA03, triStateA01.asBoolean() ? FKn.A02 : FKn.A03));
                return;
            }
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        FetchStickerPacksByIdParams fetchStickerPacksByIdParams = new FetchStickerPacksByIdParams(AbstractC29301Ir.A03(c7pz.A00));
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("fetchStickerPacksByIdParams", fetchStickerPacksByIdParams);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, AbstractC93744aC.A0C(c147746uk), (BlueServiceOperationFactory) C273418w.A0D(c147746uk.A03), "fetch_sticker_packs_by_id", -523821501), true);
        C24750yX.A0C(c1ezA00);
        EZ0 ez0 = new EZ0(c7pz, c147746uk, settableFutureA0f);
        C273418w.A0J(c147746uk.A04, ez0, c1ezA00);
        c147746uk.A00 = new C475727j(ez0, c1ezA00);
    }
}
