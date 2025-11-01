package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.newfriendbump.dialog.NewFriendBumpDismissBottomSheet;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class Fff {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;

    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, int i) throws NumberFormatException {
        C28051Cd c28051Cd;
        C0X0 c0x0BH4;
        C24750yX.A0G(threadSummary, 2);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(((C32928FfJ) C273418w.A0D(this.A05)).A03);
        C28051Cd c28051Cd2 = C1DM.A3K;
        if (ECG.A1Z(fbSharedPreferencesA0B, c28051Cd2)) {
            GQW gqw = (GQW) C273418w.A0D(this.A06);
            C28051Cd c28051Cd3 = GQW.A08;
            FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(gqw.A02);
            c28051Cd = GQW.A06;
            if (!fbSharedPreferencesA0B2.Ac7(c28051Cd, false)) {
                int iAtr = C273418w.A0B(gqw.A02).Atr(GQW.A07, 0);
                C0M4 c0m4 = gqw.A04.A00;
                if (iAtr < C18N.A08(C1CO.A04(c0m4), 72622824619443368L) - 1 || !C18N.A1X(C1CO.A04(c0m4), 72341349642672960L)) {
                    if (ECG.A1Z(C273418w.A0B(((C32928FfJ) C273418w.A0D(this.A05)).A03), c28051Cd2)) {
                        GQW gqw2 = (GQW) C273418w.A0D(this.A06);
                        C28051Cd c28051Cd4 = GQW.A08;
                        int iAtr2 = C273418w.A0B(gqw2.A02).Atr(GQW.A07, 0);
                        FbSharedPreferences fbSharedPreferencesA0B3 = C273418w.A0B(gqw2.A02);
                        c28051Cd = GQW.A06;
                        boolean zAc7 = fbSharedPreferencesA0B3.Ac7(c28051Cd, false);
                        if (iAtr2 >= C18N.A08(C273418w.A09(gqw2.A03), 36594478571849981L) && !zAc7 && !C18N.A1X(AbstractC165617oR.A0Q(gqw2.A04), 72341349642672960L)) {
                            C32692FXd c32692FXd = (C32692FXd) C273418w.A0D(this.A04);
                            String strA0y = threadKeyA0b.A0y();
                            long j = i;
                            C273418w.A0G(c32692FXd.A01);
                            C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
                            if (C0JZ.A00(c56332fOA06)) {
                                ECJ.A0y(c56332fOA06, "new_friend_bump_opt_out_dialog_shown", strA0y, j);
                            }
                            C23061AwO c23061AwOA04 = ((C93784aG) AbstractC93744aC.A0f(c32692FXd.A00, 68401)).A04(context);
                            c23061AwOA04.A0M(2132029082);
                            c23061AwOA04.A05(2132029080);
                            c23061AwOA04.A0D(new GTT(fbUserSession, c32692FXd, strA0y, j), 2132029081);
                            c23061AwOA04.A0B(new GTN(), 2132029079);
                            c23061AwOA04.A06(new GTK(fbUserSession, c32692FXd, strA0y, j));
                            c23061AwOA04.A03();
                        }
                    }
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC93754aD.A0m(this.A01, fbUserSession, 65701);
                    if (!C18N.A1X(ECF.A0w(66945), 2378184358856563522L)) {
                        ((C34213GCu) C273418w.A0D(this.A02)).A01(fbUserSession, new EZ2(fbUserSession, threadSummary, this, i), threadKeyA0b);
                        return;
                    }
                    String strA01 = C2PO.A01(threadSummary);
                    if (strA01 != null) {
                        long j2 = Long.parseLong(strA01);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                        int iA03 = AbstractC62092re.A03(c1070751eA07, "expireNewFriendBump");
                        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35645Gwu(iA03, 3, j2, mailboxFeature, c1070751eA07), false), iA03);
                        c1070751eA07.addResultCallback(new C35684Gyh(fbUserSession, threadSummary, this, strA01, i, 3));
                        return;
                    }
                    return;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                if (fragmentActivity == null || (c0x0BH4 = fragmentActivity.BH4()) == null) {
                    return;
                } else {
                    new NewFriendBumpDismissBottomSheet().A0x(c0x0BH4, "new_friend_bump_dismiss_bottom_sheet");
                }
            }
        }
        AbstractC22359AkK.A1Q(C273418w.A0B(((GQW) C273418w.A0D(this.A06)).A02).edit(), c28051Cd);
    }
}
