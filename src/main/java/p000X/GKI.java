package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import java.util.HashSet;
import java.util.Random;

/* loaded from: classes7.dex */
public final class GKI {
    public final C0M4 A05 = C271918d.A00(100494);
    public final C0M4 A03 = C271818c.A00(98432);
    public final C0M4 A01 = C271818c.A00(98400);
    public final C0M4 A04 = C271918d.A00(131137);
    public final C0M4 A00 = C271818c.A00(49307);
    public final C0M4 A02 = C271818c.A00(16791);

    /* JADX WARN: Removed duplicated region for block: B:28:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Intent A00(Integer num, String str, String str2, boolean z) throws NumberFormatException {
        ThreadKey threadKeyA0A;
        if (z) {
            long j = Long.parseLong(str);
            if (num == null) {
                threadKeyA0A = ThreadKey.A0A(j);
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    threadKeyA0A = ThreadKey.A08(j);
                } else if (iIntValue == 2) {
                    threadKeyA0A = ThreadKey.A07(j);
                }
            }
        } else {
            threadKeyA0A = AbstractC76803hP.A0A(str, str2);
        }
        return ((C122035or) this.A00.get()).A05(threadKeyA0A, EnumC28021Bz.A02);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00be A[PHI: r11
      0x00be: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:77:0x00bc, B:61:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Context context, Intent intent, FbUserSession fbUserSession, EnumC32451FKt enumC32451FKt, Integer num, String str, String str2, String str3, String str4, boolean z) throws NumberFormatException {
        String str5 = str4;
        String str6 = str3;
        EnumC32451FKt enumC32451FKt2 = enumC32451FKt;
        Intent intentA00 = intent;
        C51672Qp c51672Qp = (C51672Qp) this.A02.get();
        c51672Qp.A01 = str5;
        c51672Qp.A00 = str;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        String str7 = fbUserSessionImpl.A00;
        if (fbUserSessionImpl.A04 || str7.equals(str)) {
            if (intent == null) {
                intentA00 = (AbstractC29281Ij.A0A(str2) || Long.parseLong(str2) <= 0) ? ((C34155G9s) this.A01.get()).A00() : A00(num, str2, str, z);
            }
            AbstractC10200Or.A09(context, intentA00);
            return;
        }
        if (intent != null) {
            C072409y c072409yA0d = ECI.A0d(context, intentA00);
            c072409yA0d.A0A();
            ((GDO) this.A05.get()).A00(c072409yA0d.A01(context, ((Random) this.A04.get()).nextInt(), 134217728));
        } else if (!AbstractC29281Ij.A0A(str2) && Long.parseLong(str2) > 0) {
            intentA00 = A00(num, str2, str, z);
            C072409y c072409yA0d2 = ECI.A0d(context, intentA00);
            c072409yA0d2.A0A();
            ((GDO) this.A05.get()).A00(c072409yA0d2.A01(context, ((Random) this.A04.get()).nextInt(), 134217728));
        }
        MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) this.A03.get()).AX5(str);
        if (messengerAccountInfoAX5 != null) {
            str6 = messengerAccountInfoAX5.A05;
            enumC32451FKt2 = !messengerAccountInfoAX5.A0D ? messengerAccountInfoAX5.A0E ? EnumC32451FKt.A04 : EnumC32451FKt.A05 : EnumC32451FKt.A03;
        } else if (enumC32451FKt == null) {
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (str6 == null) {
            str6 = "";
        }
        C2N6.A07(str, "userId");
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = new MessengerAccountSwitchUiInfo(enumC32451FKt2, str6, messengerAccountInfoAX5 != null ? messengerAccountInfoAX5.A06 : null, str, ECJ.A0m(enumC32451FKt2, "targetAccountType", hashSetA0x, hashSetA0x));
        GDO gdo = (GDO) this.A05.get();
        if (str4 == null) {
            str5 = "";
        }
        gdo.A01(context, fbUserSession, messengerAccountSwitchUiInfo, str, str5);
    }
}
