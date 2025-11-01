package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.zero.common.ZeroToken;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.L9w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44880L9w implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2671$t;
    public final Object A00;
    public final Object A01;

    public C44880L9w(Object obj, Object obj2, int i) {
        this.f2671$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.OTI] */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        ?? A1R;
        InterfaceC50668OcM interfaceC50668OcMAaS;
        ZeroToken zeroTokenA00;
        Object objBAr;
        switch (this.f2671$t) {
            case 0:
                Object objBAr2 = interfaceC50532OXf.BAr();
                if (objBAr2 != null) {
                    InterfaceC50669OcN interfaceC50669OcN = (InterfaceC50669OcN) objBAr2;
                    if (interfaceC50669OcN == null || (interfaceC50668OcMAaS = interfaceC50669OcN.AaS()) == null) {
                        A1R = C17700kr.A00;
                    } else {
                        ImmutableList immutableListAaQ = interfaceC50668OcMAaS.AaQ();
                        C99444kj c99444kj = (C99444kj) this.A01;
                        A1R = AnonymousClass177.A1R(immutableListAaQ);
                        Iterator it = immutableListAaQ.iterator();
                        while (it.hasNext()) {
                            InterfaceC50829Oex interfaceC50829Oex = (InterfaceC50829Oex) it.next();
                            C24750yX.A0F(interfaceC50829Oex);
                            ContactValuesModel contactValuesModel = new ContactValuesModel(interfaceC50829Oex.AlW(), interfaceC50829Oex.AqF(), interfaceC50829Oex.Anw(), null, interfaceC50829Oex.AY3(), interfaceC50829Oex.AY5(), interfaceC50829Oex.AY7(), interfaceC50829Oex.AXv(), interfaceC50829Oex.AXx(), interfaceC50829Oex.AXz(), interfaceC50829Oex.AY1(), interfaceC50829Oex.B6j(), interfaceC50829Oex.BGB(), interfaceC50829Oex.BI5(), interfaceC50829Oex.BI7(), interfaceC50829Oex.BI9(), interfaceC50829Oex.BIB(), interfaceC50829Oex.BID(), interfaceC50829Oex.BIF(), interfaceC50829Oex.BIH(), interfaceC50829Oex.Agq(), null);
                            C99424kh c99424kh = c99444kj.A01;
                            C28471Ev c28471Ev = AbstractC99644l3.A0R;
                            InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
                            C1DO c1do = C1DO.A0A;
                            String strA03 = interfaceC90164Io.AcC(c28471Ev, c1do) ? C99444kj.A03(interfaceC50829Oex.AlX(), interfaceC50829Oex.B5J(), interfaceC50829Oex.Axi()) : interfaceC50829Oex.AmO();
                            InterfaceC90164Io interfaceC90164Io2 = c99424kh.A00;
                            String string = null;
                            String strAlX = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50829Oex.AlX() : null;
                            String strB5J = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50829Oex.B5J() : null;
                            String strAxi = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50829Oex.Axi() : null;
                            int iBMK = interfaceC50829Oex.BMK();
                            Integer numValueOf = Integer.valueOf(iBMK);
                            if (iBMK != 0 && numValueOf != null) {
                                string = numValueOf.toString();
                            }
                            A1R.add(new ContactEntryModel(contactValuesModel, null, EnumC99904lX.A03, strA03, string, null, strAxi, strB5J, strAlX));
                        }
                    }
                    if (interfaceC50532OXf.Apw() == EnumC94414bQ.A06) {
                        C99444kj c99444kj2 = (C99444kj) this.A01;
                        AbstractC99534ks.A02(c99444kj2.A02, c99444kj2.A04, C100314mH.A06(A1R));
                    }
                    ((OTI) this.A00).BzR(A1R, false);
                    break;
                } else {
                    C99444kj c99444kj3 = (C99444kj) this.A01;
                    C99434ki c99434ki = c99444kj3.A02;
                    String str = c99444kj3.A04;
                    EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                    Integer num = C0RG.A00;
                    AbstractC99534ks.A00(enumC99524kr, c99434ki, num, num, str, null);
                    break;
                }
                break;
            case 1:
                String.valueOf(interfaceC50532OXf.BAr());
                C110965Ii c110965Ii = (C110965Ii) this.A01;
                if (c110965Ii != null) {
                    PushInfraMetaData pushInfraMetaData = (PushInfraMetaData) this.A00;
                    C24750yX.A0G(pushInfraMetaData, 0);
                    C110965Ii.A00(c110965Ii, pushInfraMetaData, "notif_acked", "", C18N.A10());
                    break;
                }
                break;
            default:
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                if (interfaceC50532OXf == null || (objBAr = interfaceC50532OXf.BAr()) == null) {
                    zeroTokenA00 = ZeroToken.A0N;
                } else {
                    HT4 ht4 = (HT4) objBAr;
                    if (ht4.A0O(C45858LlN.class, 1704977238) != null) {
                        HT4 ht4A0J = C18N.A0J(AbstractC165607oQ.A0F(ht4, C45858LlN.class, 1704977238), C45856LlL.class, 685661281, 690701490);
                        HT4 ht4A0J2 = C18N.A0J(AbstractC165607oQ.A0F(ht4, C45858LlN.class, 1704977238), C45857LlM.class, -993231454, -1558650506);
                        if (ht4A0J != null && ht4A0J2 != null) {
                            zeroTokenA00 = C5H9.A00((C31615Epe) AbstractC165607oQ.A0H(ht4A0J, C31615Epe.class, -2075953448, -1857807958), (C31621Epk) AbstractC165607oQ.A0H(ht4A0J2, C31621Epk.class, 80988633, 1167748985));
                        }
                    }
                }
                abstractC62992t9.set(zeroTokenA00);
                break;
        }
    }
}
