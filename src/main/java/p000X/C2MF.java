package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.user.model.UserKey;

/* renamed from: X.2MF, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2MF {
    public static C2MG A00(Integer num) {
        int iIntValue;
        if (num == null || (iIntValue = num.intValue()) == 0) {
            return C2MG.A04;
        }
        if (iIntValue == 1) {
            return C2MG.A05;
        }
        if (iIntValue == 2) {
            return C2MG.A02;
        }
        throw AnonymousClass001.A0L("mcd Admin Type can't map to correct Participant AdminType");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ThreadParticipant A01(ThreadKey threadKey, C112345Ob c112345Ob, int i) {
        C1CR c1crA00;
        C2MA c2ma;
        C2LD c2ldA00;
        Integer nullableInteger = c112345Ob.mResultSet.getNullableInteger(i, 12);
        if (nullableInteger == null || nullableInteger.intValue() != 2) {
            Integer nullableInteger2 = c112345Ob.mResultSet.getNullableInteger(i, 13);
            c1crA00 = C478028m.A00(nullableInteger2 != null ? nullableInteger2.intValue() : 0);
        } else {
            c1crA00 = C1CR.A08;
        }
        String string = c112345Ob.mResultSet.getString(i, 0);
        long jLongValue = c112345Ob.mResultSet.getNullableLong(i, 64) != null ? c112345Ob.mResultSet.getNullableLong(i, 64).longValue() : 0L;
        long jLongValue2 = c112345Ob.mResultSet.getNullableLong(i, 65) != null ? c112345Ob.mResultSet.getNullableLong(i, 65).longValue() : 0L;
        boolean z = false;
        int iIntValue = c112345Ob.mResultSet.getNullableInteger(i, 82) != null ? c112345Ob.mResultSet.getNullableInteger(i, 82).intValue() : 0;
        C79113lz c79113lz = new C79113lz();
        c79113lz.A0A = new UserKey(EnumC27841Bf.FACEBOOK, string);
        String string2 = c112345Ob.mResultSet.getString(i, 3);
        if (string2 == null) {
            string2 = "";
        }
        c79113lz.A0E = string2;
        c79113lz.A0D = c112345Ob.mResultSet.getString(i, 58);
        c79113lz.A0F = c112345Ob.mResultSet.getString(i, 57);
        c79113lz.A0C = C2LF.A00(c112345Ob.mResultSet.getNullableInteger(i, 14));
        Integer nullableInteger3 = c112345Ob.mResultSet.getNullableInteger(i, 8);
        if (nullableInteger3 == null) {
            c2ma = C2MA.NOT_BLOCKED;
        } else {
            int iIntValue2 = nullableInteger3.intValue();
            if (iIntValue2 == 1) {
                c2ma = C2MA.BLOCKED_ON_MESSENGER;
            } else if (iIntValue2 == 2) {
                c2ma = C2MA.FULLY_BLOCKED;
            }
        }
        c79113lz.A09 = c2ma;
        c79113lz.A08 = c1crA00;
        c79113lz.A07 = ThreadKey.A0c(threadKey) ? c112345Ob.mResultSet.getLong(i, 26) : -1L;
        c79113lz.A0M = c1crA00 == C1CR.A08;
        c79113lz.A04 = jLongValue;
        c79113lz.A03 = jLongValue2;
        c79113lz.A01(c112345Ob.mResultSet.getNullableInteger(i, 22));
        c79113lz.A02(c112345Ob.mResultSet.getNullableLong(i, 28));
        if (c112345Ob.mResultSet.getNullableInteger(i, 13) != null && c112345Ob.mResultSet.getNullableInteger(i, 13).intValue() == 22) {
            z = true;
        }
        c79113lz.A0P = z;
        c79113lz.A0J = c112345Ob.mResultSet.getString(i, 81);
        c79113lz.A02 = iIntValue;
        c79113lz.A0I = c112345Ob.mResultSet.getString(i, 83);
        ParticipantInfo participantInfoA00 = c79113lz.A00();
        C2ME c2me = new C2ME();
        c2me.A01(participantInfoA00);
        c2me.A02(A00(Integer.valueOf(c112345Ob.mResultSet.getInteger(i, 61))));
        c2me.A01 = c112345Ob.mResultSet.getLong(i, 21);
        c2me.A02 = c112345Ob.mResultSet.getLong(i, 19);
        c2me.A03 = c112345Ob.mResultSet.getLong(i, 19);
        c2me.A04 = c112345Ob.mResultSet.getLong(i, 56);
        c2me.A0H = c112345Ob.mResultSet.getBoolean(i, 62);
        c2me.A0C = c112345Ob.mResultSet.getString(i, 18);
        c2me.A04(A02(Integer.valueOf(c112345Ob.mResultSet.getInteger(i, 63))));
        Integer nullableInteger4 = c112345Ob.mResultSet.getNullableInteger(i, 24);
        if (nullableInteger4 == null || (c2ldA00 = C2MH.A00(nullableInteger4)) == null) {
            c2ldA00 = C2LD.A0L;
        }
        c2me.A03(c2ldA00);
        return new ThreadParticipant(c2me);
    }

    public static Integer A02(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                return C0RG.A01;
            }
            if (iIntValue == 2) {
                return C0RG.A0C;
            }
        }
        return C0RG.A00;
    }
}
