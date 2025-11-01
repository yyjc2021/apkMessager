package p000X;

import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gwu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35645Gwu implements MailboxCallback {

    /* renamed from: $t */
    public final int f1963$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public C35645Gwu(int i, int i2, long j, Object obj, Object obj2) {
        this.f1963$t = i2;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012d  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object next;
        int iB7P;
        Integer nullableInteger;
        G2G g2g;
        List listA0w;
        Object[] array;
        Integer numA0e;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str;
        String str2;
        int i;
        switch (this.f1963$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 6);
                str = "MCAMailboxAIBots";
                str2 = "AIBotProfile";
                i = 0;
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                ECV ecvA02 = ECV.A02(this, 55);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, "MCAMailboxCommunity", "UpdateCommunityNotificationSetting", ecvA02);
                return;
            case 2:
                C32279F9e c32279F9e = ((C200669fY) obj).A02;
                MigColorScheme migColorScheme = (MigColorScheme) this.A03;
                long j = this.A01;
                int i2 = this.A00;
                if (c32279F9e == null) {
                    g2g = new G2G();
                    g2g.A02 = migColorScheme.B7P();
                    g2g.A00 = migColorScheme.BHB();
                    g2g.A01 = migColorScheme.BHB();
                } else {
                    Iterator it = AbstractC066207a.A09(0, C18N.A04(c32279F9e)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            int iA01 = AnonymousClass001.A01(next);
                            if (c32279F9e.mResultSet.getLong(iA01, 7) != j || c32279F9e.mResultSet.getInteger(iA01, 8) != i2) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    int iA03 = C18P.A03((Number) next);
                    Integer nullableInteger2 = c32279F9e.mResultSet.getNullableInteger(iA03, 21);
                    int iIntValue = nullableInteger2 != null ? nullableInteger2.intValue() : migColorScheme.BHB();
                    Integer nullableInteger3 = c32279F9e.mResultSet.getNullableInteger(iA03, 31);
                    int iIntValue2 = nullableInteger3 != null ? nullableInteger3.intValue() : migColorScheme.BHB();
                    String string = c32279F9e.mResultSet.getString(iA03, 34);
                    if (string == null || (listA0w = C18O.A0w(string, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null || (array = listA0w.toArray(new String[0])) == null) {
                        iB7P = migColorScheme.B7P();
                        nullableInteger = c32279F9e.mResultSet.getNullableInteger(iA03, 22);
                        if (nullableInteger != null) {
                            iB7P = nullableInteger.intValue();
                        }
                        g2g = new G2G();
                        g2g.A02 = iB7P;
                        g2g.A00 = iIntValue2;
                        g2g.A01 = iIntValue;
                    } else {
                        String str3 = (String) (array.length == 0 ? null : array[0]);
                        if (str3 != null && (numA0e = AbstractC18180ln.A0e(str3)) != null) {
                            iB7P = numA0e.intValue();
                        }
                        nullableInteger = c32279F9e.mResultSet.getNullableInteger(iA03, 22);
                        if (nullableInteger != null) {
                        }
                        g2g = new G2G();
                        g2g.A02 = iB7P;
                        g2g.A00 = iIntValue2;
                        g2g.A01 = iIntValue;
                    }
                }
                AbstractC22352AkD.A1V(this.A02, new MediaViewerTheme(g2g));
                return;
            case 3:
                Mailbox mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                String strA1G = ECF.A1G(C877146l.A00, 10);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 14);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                MailboxSDKJNI.dispatchVJOO(99, this.A01, mailbox2, notificationScopeA00);
                return;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 2);
                str = "MCAMailboxSearch";
                str2 = "GetClientThreadPkForResultId";
                i = 0;
                L7B l7b2 = C1070651d.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, dbConnectionResolutionCallbackA02);
    }
}
