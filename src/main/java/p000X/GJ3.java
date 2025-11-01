package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJ3 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final FXL A06;
    public final GQF A07;

    public GJ3(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A03 = ECG.A0H();
        this.A05 = C273518x.A00(16755);
        this.A02 = C273518x.A00(99218);
        this.A04 = C273518x.A00(68565);
        C273318u.A05(context, 164202);
        FXL fxl = new FXL();
        fxl.A00 = context;
        fxl.A01 = fbUserSession;
        fxl.A02 = C273318u.A01(context, 164203);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = fxl;
        C273318u.A05(context, 164201);
        this.A07 = new GQF(fbUserSession, context);
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0008 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A00(GJ3 gj3, ImmutableList immutableList) {
        int iIntValue;
        C30246EEu c30246EEuA03;
        ThreadSummary threadSummaryA02;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C32836Fd3 c32836Fd3 = (C32836Fd3) c4ggA0e.next();
            FbUserSession fbUserSession = gj3.A01;
            String str = c32836Fd3.A0d;
            Integer num = c32836Fd3.A08;
            if (num != null && c32836Fd3.A01 < 0 && (iIntValue = num.intValue()) != 0) {
                switch (((C2M8) C273418w.A0D(gj3.A04)).A00(iIntValue).ordinal()) {
                    case 0:
                    case 21:
                    case 25:
                        User userA04 = ((C478028m) C273418w.A0D(gj3.A05)).A04(fbUserSession, c32836Fd3);
                        c30246EEuA03 = C30246EEu.A03(null, ClientDataSourceIdentifier.A0K, ECF.A0t(userA04), userA04);
                        builder.add((Object) c30246EEuA03);
                        break;
                    case 1:
                    case 2:
                    case 13:
                    case 16:
                    case 23:
                    case 24:
                        threadSummaryA02 = gj3.A07.A02(c32836Fd3);
                        if (threadSummaryA02 != null) {
                            break;
                        } else {
                            C51b c51bA01 = C1070551c.A01(threadSummaryA02);
                            ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0K;
                            ImmutableList immutableListM410of = ImmutableList.m410of();
                            String str2 = c32836Fd3.A0W;
                            Double d = c32836Fd3.A03;
                            c30246EEuA03 = C30246EEu.A00(new RankingLoggingItem(immutableListM410of, str2, (float) (d != null ? d.doubleValue() : 0.0d)), threadSummaryA02, clientDataSourceIdentifier, c51bA01);
                            builder.add((Object) c30246EEuA03);
                            break;
                        }
                    case 12:
                        if (!c32836Fd3.A0g) {
                            threadSummaryA02 = gj3.A07.A02(c32836Fd3);
                            if (threadSummaryA02 != null) {
                            }
                        } else if (str == null) {
                            break;
                        } else {
                            User userA042 = ((C478028m) C273418w.A0D(gj3.A05)).A04(fbUserSession, c32836Fd3);
                            c30246EEuA03 = C30246EEu.A03(null, ClientDataSourceIdentifier.A0K, ECF.A0t(userA042), userA042);
                            builder.add((Object) c30246EEuA03);
                            break;
                        }
                        break;
                }
            }
        }
        return C1C4.A01(builder);
    }
}
