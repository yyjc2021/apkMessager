package p000X;

import android.net.Uri;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.GrY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35408GrY implements HR2 {

    /* renamed from: $t */
    public final int f1908$t;
    public final Object A00;
    public final Object A01;

    public C35408GrY(Object obj, Object obj2, int i) {
        this.f1908$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        C24750yX.A0G(platformSearchUserData, 0);
        C273418w.A0G((C273418w) this.A00);
        PicSquare picSquare = ((PlatformSearchData) platformSearchUserData).A02;
        PicSquareUrlWithSize picSquareUrlWithSizeA00 = picSquare != null ? picSquare.A00(50) : null;
        Integer num = C0RG.A01;
        boolean z = platformSearchUserData.A08;
        C24750yX.A0G(num, 0);
        return AbstractC34256GFa.A01(platformSearchUserData.A05, ((PlatformSearchData) platformSearchUserData).A01.displayName, picSquareUrlWithSizeA00 != null ? picSquareUrlWithSizeA00.url : null, Fn0.A00(C0RG.A0C, Fn0.A00(num, 0L, z), platformSearchUserData.A07));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    @Override // p000X.HR2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        boolean z;
        boolean z2;
        EnumC32503FMv enumC32503FMv;
        C24750yX.A0G(threadSummary, 0);
        C273418w.A0G((C273418w) this.A00);
        EnumC28011By enumC28011By = threadSummary.A0c;
        boolean zA1W = C18O.A1W(enumC28011By, EnumC28011By.A0F);
        if (enumC28011By != EnumC28011By.A0E) {
            z = ECF.A1b(threadSummary);
        }
        if (!z) {
            ImmutableList immutableList = threadSummary.A1B;
            int size = immutableList.size();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            int i = 0;
            while (c4ggA0e.hasNext()) {
                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                if (threadParticipantA0j != null) {
                    C2NN.A02(threadParticipantA0j);
                    if (threadParticipantA0j.A05.A0A.A00 == null) {
                    }
                }
                i++;
            }
            if (i > 0) {
                C18960nH.A0P("SearchCacheItemConverterHelper_ThreadSummary_IncompleteParticipants", "Group ThreadSummary %s has %d/%d incomplete participant(s)", C18O.A1a(threadSummary.A0i, Integer.valueOf(i), size));
                if (!zA1W) {
                    return null;
                }
            } else if (!zA1W) {
                Uri uri = threadSummary.A0S;
                String string = uri != null ? uri.toString() : null;
                Uri uri2 = threadSummary.A0Q;
                String string2 = uri2 != null ? uri2.toString() : null;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) new C36721iF(GRd.A01, threadSummary.A1B));
                ThreadKey threadKey = threadSummary.A0i;
                String strA0g = C18O.A0g(threadKey);
                if (z) {
                    C24750yX.A0F(immutableListCopyOf);
                    String str = threadSummary.A1s;
                    boolean z3 = threadSummary.A29;
                    long j = threadSummary.A06;
                    C24750yX.A0G(immutableListCopyOf, 1);
                    return new C34181GBe(null, C2MG.A04, EnumC32503FMv.A05, C1CS.A04, immutableListCopyOf, strA0g, null, str, null, null, string, null, string2, null, null, 0L, j, 0L, 0L, 0L, z3, false, false, false, false, false, false, false);
                }
                if (threadKey.A15() || threadKey.A1E()) {
                    strA01 = string == null ? GRd.A01(threadSummary.A16) : null;
                    String strValueOf = String.valueOf(threadSummary.A1Y);
                    String strValueOf2 = String.valueOf(threadKey.A01);
                    boolean zA12 = threadKey.A12();
                    C24750yX.A0F(immutableListCopyOf);
                    String str2 = threadSummary.A1s;
                    boolean z4 = threadSummary.A29;
                    C18O.A1L(strValueOf, 0, immutableListCopyOf);
                    return new C34181GBe(null, C2MG.A04, zA12 ? EnumC32503FMv.A08 : EnumC32503FMv.A07, C1CS.A04, immutableListCopyOf, strValueOf, strValueOf2, str2, null, null, string, strA01, null, null, null, 0L, 0L, 0L, 0L, 0L, z4, false, false, false, false, false, false, false);
                }
                EnumC52332Tp enumC52332Tp = EnumC52332Tp.A0E;
                if (!C2TH.A04(threadSummary) && !threadKey.A18()) {
                    if (string == null && ThreadKey.A0r(threadKey)) {
                        strA01 = GRd.A01(threadSummary.A1A);
                    }
                    C24750yX.A0F(immutableListCopyOf);
                    String str3 = threadSummary.A1s;
                    boolean z5 = threadSummary.A29;
                    long jA0A = AbstractC93754aD.A0A(threadSummary.A1V);
                    C18O.A1K(strA0g, 0, immutableListCopyOf);
                    return new C34181GBe(enumC52332Tp, C2MG.A04, EnumC32503FMv.A09, C1CS.A04, immutableListCopyOf, strA0g, null, str3, null, null, string, strA01, null, null, null, 0L, 0L, 0L, 0L, jA0A, z5, false, false, false, false, false, false, false);
                }
                String str4 = threadSummary.A1k;
                EnumC52332Tp enumC52332Tp2 = threadSummary.A0U;
                if (enumC52332Tp2 == null) {
                    enumC52332Tp2 = enumC52332Tp;
                }
                boolean z6 = threadSummary.A2W;
                Integer num = threadSummary.A1T;
                if (num != null) {
                    z2 = num.intValue() != 0;
                }
                C24750yX.A0F(immutableListCopyOf);
                String str5 = threadSummary.A1s;
                boolean z7 = threadSummary.A29;
                Uri uri3 = threadSummary.A0R;
                strA01 = uri3 != null ? uri3.toString() : null;
                boolean zA1X = AbstractC22359AkK.A1X(threadSummary.A1M);
                C24750yX.A0G(immutableListCopyOf, 1);
                int iOrdinal = enumC52332Tp2.ordinal();
                if (iOrdinal == 17) {
                    enumC32503FMv = z6 ? EnumC32503FMv.A0B : EnumC32503FMv.A0H;
                } else if (iOrdinal == 18 || iOrdinal == 19) {
                    enumC32503FMv = EnumC32503FMv.A0E;
                } else {
                    C18P.A0O().DBI("SearchCacheItemType", AnonymousClass001.A0Z(enumC52332Tp2, "fromGraphQLMessengerGroupThreadSubType() does not support: ", AnonymousClass001.A0k()));
                    enumC32503FMv = EnumC32503FMv.A0J;
                }
                return new C34181GBe(enumC52332Tp2, C2MG.A04, enumC32503FMv, C1CS.A04, immutableListCopyOf, strA0g, null, str5, null, null, string, null, null, str4, strA01, 0L, 0L, 0L, 0L, 0L, z7, false, z6, z2, false, false, false, zA1X);
            }
        }
        String strA0g2 = C18O.A0g(threadSummary.A0i);
        String str6 = threadSummary.A1s;
        long j2 = threadSummary.A06;
        return new C34181GBe(null, C2MG.A04, threadSummary.A2W ? EnumC32503FMv.A04 : EnumC32503FMv.A0I, C1CS.A05, null, strA0g2, null, str6, null, null, AbstractC93754aD.A0s(threadSummary.A0S), null, null, null, null, 0L, j2, 0L, 0L, 0L, false, false, false, false, false, false, false, false);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    @Override // p000X.HR2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        int i;
        C273418w c273418w;
        EnumC32503FMv enumC32503FMv;
        switch (this.f1908$t) {
            case 0:
                i = 0;
                C24750yX.A0G(user, 0);
                c273418w = ((C30229EEa) this.A01).A17;
                C273418w.A0G(c273418w);
                break;
            case 1:
                i = 0;
                C24750yX.A0G(user, 0);
                Gr7 gr7 = (Gr7) this.A01;
                C273418w.A0G(gr7.A05);
                c273418w = gr7.A05;
                break;
            default:
                return null;
        }
        C273418w.A0G(c273418w);
        C273418w.A0G((C273418w) this.A00);
        String strA1H = ECF.A1H(user);
        if (user.A1i || user.A2B) {
            enumC32503FMv = EnumC32503FMv.A03;
        } else if (user.A0D()) {
            enumC32503FMv = EnumC32503FMv.A0D;
        } else if (user.A0B()) {
            enumC32503FMv = EnumC32503FMv.A02;
        } else {
            Integer num = user.A10;
            if (num == null) {
                enumC32503FMv = EnumC32503FMv.A0C;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    enumC32503FMv = EnumC32503FMv.A06;
                } else if (iIntValue == 2) {
                    enumC32503FMv = EnumC32503FMv.A0F;
                }
            }
        }
        Name name = user.A0a;
        String str = name.displayName;
        String str2 = name.firstName;
        String str3 = name.lastName;
        String strA06 = user.A06();
        C1CS c1cs = user.A0s;
        C24750yX.A0C(c1cs);
        Integer num2 = C0RG.A01;
        boolean z = user.A2G;
        C24750yX.A0G(num2, i);
        long jA00 = Fn0.A00(num2, 0L, z);
        boolean zA1X = AbstractC93744aC.A1X(user.A02(), C2MA.NOT_BLOCKED);
        return new C34181GBe(null, C2MG.A04, enumC32503FMv, c1cs, null, strA1H, null, str, str2, str3, strA06, null, null, null, null, jA00, 0L, user.A0N, user.A0O, 0L, i, zA1X, i, i, i, user.A08(), user.A09(), i);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return null;
    }
}
