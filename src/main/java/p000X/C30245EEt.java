package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EEt */
/* loaded from: classes7.dex */
public final class C30245EEt implements Function {
    public final Context A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C273418w A03;
    public final EF9 A04;
    public final C35391GrF A05;

    public C30245EEt(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = ECG.A0H();
        C273318u.A05(context, 98619);
        this.A02 = C273318u.A01(context, 98618);
        EF9 ef9 = new EF9();
        AbstractC22352AkD.A0J(context, 98616).get();
        ef9.A00 = new EFB(fbUserSession, context);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = ef9;
        C273318u.A05(context, 98620);
        C35391GrF c35391GrF = new C35391GrF();
        c35391GrF.A01 = fbUserSession;
        c35391GrF.A00 = context;
        c35391GrF.A02 = C273318u.A01(context, 98617);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c35391GrF;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0158  */
    @Override // com.google.common.base.Function
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C30244EEs apply(HMZ hmz) {
        ImmutableList immutableListM411of;
        int i;
        Integer numValueOf;
        EnumC30391EKz enumC30391EKz;
        int i2;
        C24750yX.A0G(hmz, 0);
        EFU efuAsf = hmz.Asf();
        EEv eEv = efuAsf.A03;
        int i3 = efuAsf.A00;
        int i4 = efuAsf.A01;
        String str = efuAsf.A07;
        String strA10 = efuAsf.A04;
        boolean z = efuAsf.A09;
        if (strA10 != null) {
            immutableListM411of = ImmutableList.m411of((Object) strA10);
        } else {
            InterfaceC36382HQh interfaceC36382HQh = EEv.A07;
            strA10 = (eEv.A03(interfaceC36382HQh) == C51b.A0N || eEv.A03(interfaceC36382HQh) == C51b.A0O) ? ECH.A10(null, ECH.A0R(this.A03).A02(this.A01)) : (String) eEv.A03(C30249EEy.A00);
            immutableListM411of = null;
        }
        C51b c51b = (C51b) eEv.A03(EEv.A07);
        ThreadSummary threadSummary = (ThreadSummary) eEv.A03(C30247EEw.A00);
        if (strA10 != null ? c51b == null : c51b != C51b.A03) {
            return null;
        }
        Number number = (Number) eEv.A03(C30250EEz.A00);
        if (strA10 == null) {
            strA10 = "";
        }
        Long lValueOf = threadSummary != null ? Long.valueOf(threadSummary.A06) : null;
        InterfaceC36423HSd interfaceC36423HSd = eEv.A00;
        DataSourceIdentifier dataSourceIdentifier = (DataSourceIdentifier) eEv.A03(EF1.A00);
        RankingLoggingItem rankingLoggingItem = (RankingLoggingItem) eEv.A03(EF3.A00);
        Context context = this.A00;
        C273318u.A05(context, 66955);
        EFJ efj = !C18N.A1X(C1CO.A0A(this.A01), 36313403027102869L) ? null : (EFJ) eEv.A03((EFG) C273318u.A05(context, 98556));
        EnumC32528FOe enumC32528FOe = (EnumC32528FOe) eEv.A03(EF6.A00);
        EnumC32531FOh enumC32531FOh = (EnumC32531FOh) eEv.A03(EF4.A00);
        int iIntValue = number != null ? number.intValue() : -1;
        String str2 = (String) eEv.A03(EF5.A00);
        Boolean bool = true;
        boolean zEquals = bool.equals(eEv.A03(this.A04));
        boolean z2 = eEv.A03((InterfaceC36382HQh) this.A02.get()) != null;
        FO0 fo0 = efuAsf.A02;
        if (fo0 != null) {
            long j = fo0.mValue;
            i = Long.valueOf(j) != null ? (int) j : 0;
        }
        String str3 = efuAsf.A05;
        String str4 = efuAsf.A06;
        EFE efe = EFE.A00;
        if (eEv.A03(efe) != null) {
            Object objA03 = eEv.A03(efe);
            C24750yX.A0F(objA03);
            C1CQ c1cq = ((User) objA03).A0e;
            if (c1cq == null) {
                i2 = 5;
                numValueOf = Integer.valueOf(i2);
            } else {
                int iOrdinal = c1cq.ordinal();
                if (iOrdinal != 1) {
                    i2 = 2;
                    if (iOrdinal == 2) {
                        i2 = 1;
                    } else if (iOrdinal != 3) {
                        i2 = 4;
                        if (iOrdinal == 4) {
                            i2 = 3;
                        } else if (iOrdinal != 5) {
                        }
                    }
                } else {
                    i2 = 0;
                }
                numValueOf = Integer.valueOf(i2);
            }
        } else {
            numValueOf = null;
        }
        User user = (User) eEv.A03(efe);
        Integer num = (user == null || (enumC30391EKz = user.A0d) == null) ? null : enumC30391EKz.mValue;
        if (str == null) {
            User user2 = (User) eEv.A03(efe);
            str = user2 != null ? user2.A1E : null;
        }
        return new C30244EEs(efj, rankingLoggingItem, dataSourceIdentifier, c51b, interfaceC36423HSd, enumC32531FOh, enumC32528FOe, immutableListM411of, numValueOf, num, lValueOf, strA10, str2, null, str3, str4, str, efuAsf.A08, i3, i4, iIntValue, i, zEquals, false, z2, z);
    }
}
