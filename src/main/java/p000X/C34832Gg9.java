package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.accountswitch.protocol.GetUnseenCountsNotificationResult;
import com.facebook.messaging.accountswitch.protocol.SwitchAccountFetchResult;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gg9 */
/* loaded from: classes7.dex */
public final class C34832Gg9 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "SwitchAccountsServiceHandler";
    public FbUserSession A00;
    public C1UK A01;
    public C273418w A02;
    public C273418w A03;
    public C56Z A04;
    public InterfaceC36412HRm A05;
    public C34892Gh7 A06;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        C24750yX.A0G(c1nl, 0);
        String str = c1nl.A06;
        FbUserSession fbUserSession = c1nl.A01;
        if (!C24750yX.areEqual(str, "update_unseen_counts")) {
            throw AbstractC10760Rg.A04(AbstractC44809L6o.A00(283), str);
        }
        if (fbUserSession == null) {
            throw AbstractC10760Rg.A04("FbUserSession is null for operation: ", str);
        }
        ViewerContext viewerContextB4H = ((AnonymousClass497) C272118f.A01(65648)).B4H();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str2 = ((FbUserSessionImpl) fbUserSession).A02;
        String str3 = viewerContextB4H != null ? viewerContextB4H.mUserId : null;
        Iterator itA14 = ECH.A14(this.A05);
        while (itA14.hasNext()) {
            MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) itA14.next();
            String str4 = messengerAccountInfo.A0A;
            if (!C24750yX.areEqual(str4, str2)) {
                String str5 = messengerAccountInfo.A09;
                if (str5 != null) {
                    if (str4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                } else if (viewerContextB4H != null && C18N.A1X(C273418w.A09(this.A03), 36310787392931194L) && C24750yX.areEqual(str4, str3)) {
                    if (str4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    str5 = viewerContextB4H.mAuthToken;
                    C24750yX.A0C(str5);
                }
                long j = messengerAccountInfo.A02;
                C24750yX.A0G(str5, 2);
                FWQ fwq = new FWQ();
                fwq.A02 = str4;
                fwq.A01 = str5;
                fwq.A00 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(fwq);
            }
        }
        if (arrayListA0t.isEmpty()) {
            return OperationResult.A07(AnonymousClass001.A0t());
        }
        C863740i c863740i = new C863740i();
        if (viewerContextB4H != null) {
            c863740i.A07 = viewerContextB4H.mAuthToken;
        }
        FU8 fu8 = (FU8) this.A01.A04(CallerContext.A09(getClass(), __redex_internal_original_name), this.A06, c863740i, arrayListA0t);
        if (fu8 == null) {
            throw AnonymousClass001.A0O();
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ImmutableMap.Builder builderA15 = ECF.A15();
        for (C32771FbI c32771FbI : fu8.A01) {
            InterfaceC36412HRm interfaceC36412HRm = this.A05;
            String str6 = c32771FbI.A04;
            MessengerAccountInfo messengerAccountInfoAX5 = interfaceC36412HRm.AX5(str6);
            if (messengerAccountInfoAX5 != null) {
                if (c32771FbI.A05) {
                    builderA15.put(str6, Integer.valueOf(c32771FbI.A00));
                    long j2 = messengerAccountInfoAX5.A02;
                    long j3 = c32771FbI.A02;
                    if (j2 != j3 && j3 > j2) {
                        String str7 = messengerAccountInfoAX5.A0A;
                        String str8 = messengerAccountInfoAX5.A05;
                        String str9 = messengerAccountInfoAX5.A07;
                        long j4 = messengerAccountInfoAX5.A01;
                        String str10 = messengerAccountInfoAX5.A09;
                        MessengerAccountType messengerAccountType = messengerAccountInfoAX5.A03;
                        boolean z = messengerAccountInfoAX5.A0D;
                        boolean z2 = messengerAccountInfoAX5.A0E;
                        boolean z3 = messengerAccountInfoAX5.A0F;
                        boolean z4 = messengerAccountInfoAX5.A0G;
                        boolean z5 = messengerAccountInfoAX5.A0C;
                        interfaceC36412HRm.Ctb(new MessengerAccountInfo(messengerAccountType, messengerAccountInfoAX5.A04, str8, messengerAccountInfoAX5.A06, str9, messengerAccountInfoAX5.A08, str10, str7, messengerAccountInfoAX5.A00, j4, j3, messengerAccountInfoAX5.A0B, z5, z, z2, z3, z4));
                    }
                    String str11 = c32771FbI.A03;
                    if (str11 != null) {
                        int i = c32771FbI.A01;
                        GetUnseenCountsNotificationResult getUnseenCountsNotificationResult = new GetUnseenCountsNotificationResult();
                        getUnseenCountsNotificationResult.A02 = str6;
                        getUnseenCountsNotificationResult.A01 = str11;
                        getUnseenCountsNotificationResult.A00 = i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t2.add(getUnseenCountsNotificationResult);
                    }
                } else {
                    String str12 = messengerAccountInfoAX5.A0A;
                    String str13 = messengerAccountInfoAX5.A05;
                    String str14 = messengerAccountInfoAX5.A07;
                    long j5 = messengerAccountInfoAX5.A01;
                    long j6 = messengerAccountInfoAX5.A02;
                    MessengerAccountType messengerAccountType2 = messengerAccountInfoAX5.A03;
                    boolean z6 = messengerAccountInfoAX5.A0D;
                    boolean z7 = messengerAccountInfoAX5.A0E;
                    boolean z8 = messengerAccountInfoAX5.A0F;
                    boolean z9 = messengerAccountInfoAX5.A0G;
                    boolean z10 = messengerAccountInfoAX5.A0C;
                    interfaceC36412HRm.Ctb(new MessengerAccountInfo(messengerAccountType2, messengerAccountInfoAX5.A04, str13, messengerAccountInfoAX5.A06, str14, messengerAccountInfoAX5.A08, null, str12, messengerAccountInfoAX5.A00, j5, j6, messengerAccountInfoAX5.A0B, z10, z6, z7, z8, z9));
                }
            }
        }
        C56Z c56z = this.A04;
        ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA15);
        C48c c48cEdit = C56Z.A00(c56z).edit();
        int iA01 = c56z.A01();
        c48cEdit.Cph(C30721Ph.A0H);
        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMapA0R.entrySet());
        int i2 = 0;
        while (c4ggA0e.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
            C24750yX.A0F(entryA13);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Number number = (Number) entryA13.getValue();
            C24750yX.A0F(strA0j);
            C28051Cd c28051CdA00 = AbstractC1083156q.A00(strA0j, true);
            C24750yX.A0F(number);
            int iIntValue = number.intValue();
            c48cEdit.Ck8(c28051CdA00, iIntValue);
            i2 += iIntValue;
            C1ZI c1zi = c56z.A02;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Badging - MessengerUnseenCountsStorageHandler - saveUnseenCount: ");
            sbA0k.append(strA0j);
            c1zi.Bes(AnonymousClass001.A0Z(number, " - ", sbA0k));
        }
        c48cEdit.commit();
        FbUserSession fbUserSessionA03 = C1BN.A03();
        if (iA01 != i2) {
            C273418w.A0G(c56z.A00);
            if (!C1068550a.A00(fbUserSessionA03)) {
                ((GC1) C273418w.A0D(c56z.A01)).A01("switch_account", i2);
            }
        }
        C273418w.A0G(this.A02);
        if (C1068550a.A00(this.A00)) {
            c56z.A03(fu8.A00);
        }
        int i3 = fu8.A00;
        SwitchAccountFetchResult switchAccountFetchResult = new SwitchAccountFetchResult();
        switchAccountFetchResult.A00 = i3;
        switchAccountFetchResult.A01 = arrayListA0t2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return OperationResult.A01(switchAccountFetchResult);
    }
}
