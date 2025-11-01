package p000X;

import android.net.Uri;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import java.util.Map;

/* renamed from: X.D3x */
/* loaded from: classes6.dex */
public final class C27781D3x {
    public static final C27781D3x A00 = new C27781D3x();

    public final CommunityMessagingInviteLinkData A00(CCR ccr) {
        Integer num;
        Uri uriA04;
        Uri uriA042;
        int i;
        Integer num2 = C0RG.A00(3)[ccr.mResultSet.getInteger(0, 23)];
        C2N6.A07(num2, "communityJoinRequestStatus");
        Integer num3 = C0RG.A00(3)[ccr.mResultSet.getInteger(0, 24)];
        C2N6.A07(num3, "communityParticipationControlRequestStatus");
        String strA0s = AbstractC93754aD.A0s(ccr.mResultSet.getNullableLong(0, 21));
        CommunityMessagingFbGroupType communityMessagingFbGroupTypeA00 = AbstractC22720AqQ.A00(ccr.mResultSet.getNullableInteger(0, 18));
        if (communityMessagingFbGroupTypeA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String string = ccr.mResultSet.getString(0, 0);
        C2N6.A07(string, "linkHash");
        FLX[] flxArrValues = FLX.values();
        Integer nullableInteger = ccr.mResultSet.getNullableInteger(0, 20);
        if (nullableInteger == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FLX flx = flxArrValues[nullableInteger.intValue()];
        C2N6.A07(flx, "linkJoinType");
        int integer = ccr.mResultSet.getInteger(0, 9);
        String strA0n = AbstractC22357AkI.A0n(ccr, 0);
        C2N6.A07(strA0n, "title");
        Integer nullableInteger2 = ccr.mResultSet.getNullableInteger(0, 25);
        Integer[] numArrA00 = C0RG.A00(3);
        int length = numArrA00.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                num = numArrA00[i2];
                switch (num.intValue()) {
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = 2;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (nullableInteger2 == null || i != nullableInteger2.intValue()) {
                    i2++;
                }
            } else {
                num = null;
            }
        }
        Long nullableLong = ccr.mResultSet.getNullableLong(0, 19);
        boolean z = ccr.mResultSet.getBoolean(0, 13);
        boolean z2 = ccr.mResultSet.getBoolean(0, 11);
        String strA0y = AbstractC22357AkI.A0y(ccr, 0);
        boolean z3 = ccr.mResultSet.getBoolean(0, 10);
        boolean zA1Y = AbstractC22361AkM.A1Y(ccr.mResultSet, 0, 22);
        String strA0u = AbstractC22357AkI.A0u(ccr, 0);
        String strA0r = AbstractC22357AkI.A0r(ccr, 0);
        if ((strA0r == null && (strA0r = AbstractC22357AkI.A0s(ccr, 0)) == null) || AbstractC18130li.A0Q(strA0r)) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(strA0r);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        String strA0z = AbstractC22357AkI.A0z(ccr, 0);
        if ((strA0z == null && (strA0z = AbstractC22357AkI.A10(ccr, 0)) == null) || AbstractC18130li.A0Q(strA0z)) {
            uriA042 = null;
        } else {
            try {
                uriA042 = C0C4.A04(strA0z);
            } catch (SecurityException | UnsupportedOperationException unused2) {
                uriA042 = null;
            }
        }
        Long nullableLong2 = ccr.mResultSet.getNullableLong(0, 12);
        boolean zA1Y2 = AbstractC22361AkM.A1Y(ccr.mResultSet, 0, 2);
        Integer nullableInteger3 = ccr.mResultSet.getNullableInteger(0, 29);
        return new CommunityMessagingInviteLinkData(uriA04, uriA042, flx, AbstractC181028fT.A00(ccr.mResultSet.getNullableInteger(0, 36)), communityMessagingFbGroupTypeA00, nullableInteger3 == null ? null : (C2MT) ((Map) C2MT.A00.getValue()).get(nullableInteger3), num2, num3, num, nullableLong2, null, nullableLong, null, ccr.mResultSet.getNullableLong(0, 30), strA0y, strA0s, strA0u, string, strA0n, integer, z, zA1Y, z2, z3, zA1Y2);
    }
}
