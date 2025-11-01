package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.ENx */
/* loaded from: classes7.dex */
public final class C30454ENx implements C4EX, CallerContextable {
    public static final String __redex_internal_original_name = "StickerToPackMetadataLoader";
    public C475727j A00;
    public C4G2 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;

    public void A00(C32649FTj c32649FTj) {
        Object m1u;
        C4G2 c4g2 = this.A01;
        if (c4g2 != null) {
            FbUserSession fbUserSessionA0A = ECJ.A0A(this.A02);
            C139266fc c139266fc = (C139266fc) AbstractC165617oR.A0m(this.A02, fbUserSessionA0A, 66663);
            Sticker stickerA02 = c139266fc.A02(c32649FTj.A00);
            if (stickerA02 != null) {
                EnumC143496nE enumC143496nE = stickerA02.A0A;
                if (enumC143496nE == EnumC143496nE.AVATAR) {
                    m1u = new M1S();
                } else if (enumC143496nE == EnumC143496nE.PAIR_AI_GENERATED) {
                    m1u = new M1T();
                } else {
                    String str = stickerA02.A0F;
                    if (str != null) {
                        StickerPack stickerPackA03 = c139266fc.A03(str);
                        TriState triStateA01 = c139266fc.A01(str);
                        if (stickerPackA03 != null && triStateA01.isSet()) {
                            m1u = new M1U(stickerPackA03, triStateA01.asBoolean() ? FKn.A02 : FKn.A03);
                        }
                    }
                }
                c4g2.CCl(c32649FTj, m1u);
                return;
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable(AbstractC93724aA.A00(C0251MC.android_payment.CONFIG_ID), new FetchStickersParams(C0RG.A01, AbstractC93734aB.A0y(c32649FTj.A00)));
            C2AC c2acA00 = C2AA.A00(new H84(fbUserSessionA0A, c32649FTj, this), ECG.A09(C1EO.A00(bundleA0G, fbUserSessionA0A, AbstractC93744aC.A0C(this), ECH.A0A(this.A03), C18M.A00(1316), -813646330), true), C273418w.A0E(this.A04));
            EZ3 ez3 = new EZ3(fbUserSessionA0A, c32649FTj, this, settableFutureA0f);
            C273418w.A0J(this.A04, ez3, c2acA00);
            this.A00 = new C475727j(ez3, c2acA00);
            C24750yX.A0F(c2acA00);
            c4g2.CD3(c2acA00, c32649FTj);
        }
    }

    @Override // p000X.C4EX
    public void AEA() {
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            c475727j.A00(true);
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A01 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
