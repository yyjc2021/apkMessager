package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.HYc */
/* loaded from: classes8.dex */
public abstract class AbstractC36549HYc {
    public final C175698Hy A00;
    public final AbstractC186918qp A01;

    public AbstractC36549HYc(C175698Hy c175698Hy, AbstractC186918qp abstractC186918qp) {
        C18P.A1I(c175698Hy, abstractC186918qp);
        this.A00 = c175698Hy;
        this.A01 = abstractC186918qp;
    }

    public static void A00(FbUserSession fbUserSession, C0M4 c0m4, C39197Iiv c39197Iiv, EffectItem effectItem) {
        c39197Iiv.A0U(fbUserSession, ((AbstractC36549HYc) c0m4.get()).A00.A02(effectItem));
    }

    public final void A01(C9YP c9yp, InterfaceC22104Afm interfaceC22104Afm, EffectItem effectItem, String str) {
        String str2 = str;
        C24750yX.A0G(effectItem, 0);
        C175698Hy c175698Hy = this.A00;
        if (str == null) {
            str2 = this.A01.A01;
        }
        c175698Hy.A04(null, null, c9yp, interfaceC22104Afm, effectItem, str2);
    }

    public final void A02(InterfaceC44282Ku3 interfaceC44282Ku3, EffectItem effectItem) {
        C24750yX.A0G(effectItem, 0);
        C175698Hy c175698Hy = this.A00;
        if (!effectItem.A14) {
            interfaceC44282Ku3.C1W();
            return;
        }
        C48360Mzy c48360Mzy = new C48360Mzy();
        ((MZV) C273418w.A0D(c175698Hy.A01)).A01(((BaseItem) effectItem).A09);
        c48360Mzy.A00(new K4G(interfaceC44282Ku3, c175698Hy, effectItem));
    }

    public final void A03(InterfaceC44283Ku4 interfaceC44283Ku4) {
        ((C40290J8l) C273418w.A0D(this.A00.A05)).A01(interfaceC44283Ku4);
    }

    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        C48015Ms7 c48015Ms7 = ((C40290J8l) C273418w.A0D(this.A00.A05)).A06;
        if (c48015Ms7 == null) {
            throw AnonymousClass001.A0O();
        }
        c48015Ms7.A01.A05(str);
    }

    public final boolean A05(InterfaceC44080Kql interfaceC44080Kql, InterfaceC22103Afl interfaceC22103Afl, EffectItem effectItem, boolean z) {
        return this.A00.A05(interfaceC44080Kql, interfaceC22103Afl, effectItem, this.A01.A01, z);
    }

    public final boolean A06(EffectItem effectItem) {
        return this.A00.A02(effectItem) == EnumC39817IvO.A02;
    }
}
