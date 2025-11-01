package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.groups.plugins.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerBulkSendActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerHistoryFlowActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.plugins.ixt.evidencepicker.C0182x7b90e3e7;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.thread.settings.ThreadSettingsNamojiDataLoader;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.model.PresenceItem;
import com.facebook.presence.model.PresenceList;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.UserKey;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L8H implements MailboxCallback {

    /* renamed from: $t */
    public final int f2653$t;
    public final Object A00;

    @NeverInline
    public L8H(Object obj, int i) {
        this.f2653$t = i;
        this.A00 = obj;
    }

    public static void A00(MailboxObservable mailboxObservable, Object obj, int i) {
        mailboxObservable.addResultCallback(new L8H(obj, i));
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxObservableImpl mailboxObservableImpl;
        Object c122755qC;
        InterfaceC44543KyP interfaceC44543KyP;
        C36443HSz c36443HSzA0Y;
        Long nullableLong;
        Integer numValueOf;
        Object objA0y;
        ECS ecs;
        Integer numValueOf2;
        int iIntValue;
        ECS ecs2;
        String str;
        String str2;
        String str3;
        String str4;
        ECS ecs3;
        ECS ecs4;
        String string;
        switch (this.f2653$t) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((Ns6) this.A00).A03;
                c122755qC = null;
                if (cQLResultSet != null) {
                    c122755qC = new C122755qC(cQLResultSet);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c122755qC));
                return;
            case 1:
                CQLResultSet cQLResultSet2 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((C44867L9g) this.A00).A02;
                c122755qC = null;
                if (cQLResultSet2 != null) {
                    c122755qC = new C65X(cQLResultSet2);
                }
                mailboxObservableImpl.setResult(new MailboxNullable(c122755qC));
                return;
            case 2:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    int iA04 = C18N.A04(ecsA0e);
                    if (Integer.valueOf(iA04) == null || iA04 != 0) {
                        ((OTw) this.A00).DFw(AbstractC464322m.A06, C0RG.A04, null);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (AnonymousClass001.A1U(obj)) {
                    N15 n15 = (N15) this.A00;
                    if (n15.A00) {
                        return;
                    }
                    AbstractC45281yp.A00(n15.A09, AbstractC22356AkH.A0Z(n15.A05));
                    n15.A00 = true;
                    return;
                }
                return;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                N15 n152 = (N15) this.A00;
                if (n152.A00) {
                    Number number = (Number) mailboxNullable.value;
                    if (number == null || (numValueOf2 = Integer.valueOf(number.intValue())) == null || (iIntValue = numValueOf2.intValue()) < 0) {
                        if (n152.A00) {
                            AbstractC45281yp.A01(n152.A09, AbstractC22356AkH.A0Z(n152.A05));
                            n152.A00 = false;
                            return;
                        }
                        return;
                    }
                    if (iIntValue > 0) {
                        if (n152.A00) {
                            AbstractC45281yp.A01(n152.A09, AbstractC22356AkH.A0Z(n152.A05));
                            n152.A00 = false;
                        }
                        C273418w.A07(n152.A03).A06(new O8F(n152));
                        C28291Dn.A00(n152.A02).A02(AnonymousClass001.A08("com.facebook.orca.ACTION_USER_CONTROLS_HIDE_CONTACT_SUCCEEDED"));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                ShowMemberRequestsDataImplementation showMemberRequestsDataImplementation = (ShowMemberRequestsDataImplementation) this.A00;
                if (showMemberRequestsDataImplementation.A07.get()) {
                    Number numberA10 = (Number) mailboxNullable2.value;
                    if (numberA10 == null) {
                        numberA10 = AbstractC93734aB.A10();
                    }
                    int iIntValue2 = numberA10.intValue();
                    C34131G8i c34131G8i = showMemberRequestsDataImplementation.A05;
                    C46072LpZ c46072LpZ = new C46072LpZ();
                    c46072LpZ.A00 = iIntValue2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c34131G8i.A00(c46072LpZ, null);
                    return;
                }
                return;
            case 6:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || (ecs2 = (ECS) mailboxNullable3.value) == null || C18N.A04(ecs2) <= 0) {
                    return;
                }
                C48167Mv9 c48167Mv9 = (C48167Mv9) this.A00;
                long j = ecs2.mResultSet.getLong(0, 0);
                C28061Ce c28061Ce = C48167Mv9.A06;
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c48167Mv9.A01);
                C28081Cg c28081Cg = C28061Ce.A01;
                C28061Ce c28061Ce2 = C48167Mv9.A06;
                if (j > C18O.A06(fbSharedPreferencesA0B, AbstractC22356AkH.A0a(c28081Cg, c28061Ce2, c48167Mv9.A00))) {
                    C48c c48cA0A = C273418w.A0A(c48167Mv9.A01);
                    c48cA0A.CkB(AbstractC22356AkH.A0a(c28081Cg, c28061Ce2, c48167Mv9.A00), j);
                    c48cA0A.commit();
                    C1OF.A02(AnonymousClass001.A08(AbstractC93724aA.A00(319)), (C1OF) C273418w.A0D(c48167Mv9.A04));
                    return;
                }
                return;
            case 7:
                MRQ mrq = (MRQ) obj;
                C48038MsY c48038MsY = (C48038MsY) this.A00;
                boolean z = mrq.A01;
                List list = mrq.A00;
                if (z) {
                    interfaceC44543KyP = c48038MsY.A02;
                    c36443HSzA0Y = AbstractC22355AkG.A0k(list);
                } else {
                    interfaceC44543KyP = c48038MsY.A01;
                    c36443HSzA0Y = AbstractC44810L6p.A0Y();
                }
                MjK.A00.post(new RunnableC50120ODg(c48038MsY.A00, c36443HSzA0Y.A01(), interfaceC44543KyP));
                return;
            case 8:
                MU2 mu2 = (MU2) obj;
                if (mu2 == null || (str = mu2.A03) == null || (str2 = mu2.A02) == null || (str3 = mu2.A01) == null || (str4 = mu2.A00) == null) {
                    return;
                }
                C48199Mvo c48199Mvo = (C48199Mvo) this.A00;
                C24750yX.A0I(str, str2);
                MjL.A00.post(new OG8(c48199Mvo.A00, c48199Mvo.A01, c48199Mvo.A02, c48199Mvo.A03, c48199Mvo.A04, c48199Mvo.A07, c48199Mvo.A08, c48199Mvo.A06, c48199Mvo.A05, str, str2, str3, str4, c48199Mvo.A0A, c48199Mvo.A09, c48199Mvo.A0B));
                return;
            case 9:
                MRP mrp = (MRP) obj;
                C48191Mvf c48191Mvf = (C48191Mvf) this.A00;
                boolean z2 = mrp.A01;
                Number number2 = mrp.A00;
                if (!z2 || number2 == null) {
                    return;
                }
                ThreadKey threadKeyA02 = ThreadKey.A02(number2.longValue());
                Object obj2 = c48191Mvf.A00;
                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.bloks.messenger.hosting.screens.interfaces.BloksScreenNavigationCallback");
                AbstractC42681u7.A02(null, AbstractC43031uk.A01(), new C0182x7b90e3e7((InterfaceC36265HLr) obj2, c48191Mvf.A01, threadKeyA02, c48191Mvf.A02, c48191Mvf.A03, c48191Mvf.A07, c48191Mvf.A06, c48191Mvf.A05, c48191Mvf.A04, null, c48191Mvf.A08), AbstractC93754aD.A10(), 2);
                return;
            case 10:
                Boolean bool = (Boolean) obj;
                C48039MsZ c48039MsZ = (C48039MsZ) this.A00;
                if (bool == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC44543KyP interfaceC44543KyP2 = bool.booleanValue() ? c48039MsZ.A02 : c48039MsZ.A01;
                C36624HaZ c36624HaZ = c48039MsZ.A00;
                if (interfaceC44543KyP2 != null) {
                    AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP2);
                    return;
                }
                return;
            case 11:
                Mailbox mailbox = (Mailbox) obj;
                MessengerInternalBurnerActivity messengerInternalBurnerActivity = (MessengerInternalBurnerActivity) this.A00;
                C24750yX.A0F(mailbox);
                if (messengerInternalBurnerActivity instanceof MessengerInternalBurnerHistoryFlowActivity) {
                    C24750yX.A0G(mailbox, 0);
                    L7B l7b = C46262LvE.A00;
                    C46262LvE c46262LvE = new C46262LvE(new C2SA(mailbox));
                    String str5 = messengerInternalBurnerActivity.A05;
                    int i = messengerInternalBurnerActivity.A01;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46262LvE);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C35648Gwx(c46262LvE, mailboxFutureImplA04, str5, i, 0), false);
                } else if (messengerInternalBurnerActivity instanceof MessengerInternalBurnerBulkSendActivity) {
                    MessengerInternalBurnerBulkSendActivity messengerInternalBurnerBulkSendActivity = (MessengerInternalBurnerBulkSendActivity) messengerInternalBurnerActivity;
                    C24750yX.A0G(mailbox, 0);
                    C2SA c2sa = new C2SA(mailbox);
                    if (((MessengerInternalBurnerActivity) messengerInternalBurnerBulkSendActivity).A03.intValue() == 5) {
                        String str6 = ((MessengerInternalBurnerActivity) messengerInternalBurnerBulkSendActivity).A04;
                        Sticker sticker = (Sticker) ((C143066mV) C273418w.A0D(messengerInternalBurnerBulkSendActivity.A00)).A01(C273418w.A05(((MessengerInternalBurnerActivity) messengerInternalBurnerBulkSendActivity).A07), str6).get();
                        C24750yX.A0F(sticker);
                        C139276fd c139276fd = messengerInternalBurnerBulkSendActivity.A01;
                        Uri uriA04 = c139276fd.A04(sticker);
                        if (uriA04 == null && (uriA04 = c139276fd.A0A(sticker)) == null && (uriA04 = c139276fd.A08(sticker)) == null && (uriA04 = c139276fd.A05(sticker)) == null) {
                            C24750yX.A0G(sticker, 0);
                            uriA04 = sticker.A08;
                            String str7 = sticker.A0D;
                            if (C139276fd.A02(uriA04, str7) || uriA04 == null) {
                                uriA04 = sticker.A06;
                                if (C139276fd.A02(uriA04, str7)) {
                                    uriA04 = null;
                                }
                            }
                        }
                        MessengerInternalBurnerBulkSendActivity.A08(messengerInternalBurnerBulkSendActivity, c2sa, String.valueOf(uriA04), str6);
                    } else {
                        MessengerInternalBurnerBulkSendActivity.A08(messengerInternalBurnerBulkSendActivity, c2sa, null, null);
                    }
                } else {
                    C24750yX.A0G(mailbox, 0);
                    L7B l7b2 = C46262LvE.A00;
                    C46262LvE c46262LvE2 = new C46262LvE(new C2SA(mailbox));
                    int i2 = messengerInternalBurnerActivity.A01;
                    int i3 = messengerInternalBurnerActivity.A02;
                    boolean z3 = messengerInternalBurnerActivity.A06;
                    int iA00 = AbstractC47204MeD.A00(messengerInternalBurnerActivity.A03);
                    boolean zIsRunningEndToEndTest = EndToEnd.isRunningEndToEndTest();
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0I2 = C18O.A0I(c46262LvE2);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0I2);
                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0I2, new NsS(c46262LvE2, mailboxFutureImplA042, iA00, i2, i3, 1, z3, zIsRunningEndToEndTest), false);
                }
                messengerInternalBurnerActivity.runOnUiThread(new O8G(messengerInternalBurnerActivity));
                return;
            case 12:
                C2JS c2js = (C2JS) ((MailboxNullable) obj).value;
                Object objA0V = null;
                if (c2js != null && C18N.A04(c2js) == 1 && c2js.mResultSet.getInteger(0, 69) == 80) {
                    objA0V = AbstractC12100Xa.A0V(Q1R.A00(c2js, null));
                }
                ((AbstractC879847y) ((ECD) this.A00)).A0U(objA0V);
                return;
            case 13:
                C47939Mqq c47939Mqq = (C47939Mqq) obj;
                C24750yX.A0G(c47939Mqq, 0);
                C46282Lva c46282Lva = c47939Mqq.A00;
                if (c46282Lva == null || C18N.A04(c46282Lva) != 1) {
                    nullableLong = null;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(c46282Lva.mResultSet.getInteger(0, 1));
                    nullableLong = c46282Lva.mResultSet.getNullableLong(0, 2);
                }
                C2JS c2js2 = c47939Mqq.A01;
                ArrayList arrayListA00 = c2js2 != null ? Q1R.A00(c2js2, nullableLong) : null;
                C0LZ c0lz = (ECD) this.A00;
                MSS mss = new MSS();
                mss.A02 = arrayListA00;
                mss.A00 = numValueOf;
                mss.A01 = nullableLong;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((AbstractC879847y) c0lz).A0U(mss);
                return;
            case 14:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(((MXJ) this.A00).A02)).ACl("expiration_selection_update", 586024000);
                interfaceC09250JqACl.CxF(ECF.A1I("Set message expiration duration failed for Armadillo thread"));
                interfaceC09250JqACl.report();
                return;
            case 15:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) C273418w.A0D(((MXJ) this.A00).A02)).ACl("expiration_selection_update", 586024000);
                interfaceC09250JqACl2.CxF(ECF.A1I("Set message expiration duration failed for Armadillo thread"));
                interfaceC09250JqACl2.report();
                return;
            case 16:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                InterfaceC09250Jq interfaceC09250JqACl3 = ((C0NX) C273418w.A0D(((MXJ) this.A00).A02)).ACl("error_logging_trigger", 586024000);
                interfaceC09250JqACl3.CxF(ECF.A1I("Enable disappearing message logging failed"));
                interfaceC09250JqACl3.report();
                return;
            case 17:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable4, 0);
                ECS ecs5 = (ECS) mailboxNullable4.value;
                if (ecs5 != null) {
                    C2OI c2oi = (C2OI) this.A00;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList = new ArrayList();
                    int count = ecs5.mResultSet.getCount();
                    for (int i4 = 0; i4 < count; i4++) {
                        linkedHashMap.put(Long.valueOf(ecs5.mResultSet.getLong(i4, 0)), Integer.valueOf(ecs5.mResultSet.getInteger(i4, 1)));
                        Number number3 = (Number) c2oi.A00.get(Long.valueOf(ecs5.mResultSet.getLong(i4, 0)));
                        int integer = ecs5.mResultSet.getInteger(i4, 1);
                        if (number3 == null || number3.intValue() != integer) {
                            UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(ecs5.mResultSet.getLong(i4, 0)));
                            boolean z4 = ecs5.mResultSet.getInteger(i4, 1) == 2;
                            Long nullableLong2 = ecs5.mResultSet.getNullableLong(i4, 2);
                            arrayList.add(new PresenceItem(userKey, ecs5.mResultSet.getNullableLong(i4, 4), null, null, null, 8, nullableLong2 != null ? AbstractC93734aB.A07(nullableLong2.longValue()) : -1L, z4));
                        }
                    }
                    Iterator it = c2oi.A00.keySet().iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        if (!linkedHashMap.containsKey(Long.valueOf(jLongValue))) {
                            arrayList.add(new PresenceItem(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(jLongValue)), null, null, null, null, 8, -1L, false));
                        }
                    }
                    c2oi.A00 = linkedHashMap;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    ((C56H) c2oi.A03.A00.get()).A01(c2oi.A01, new PresenceList(ImmutableList.copyOf((Collection) arrayList)), "/t_m", null, false);
                    return;
                }
                return;
            case 18:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                final C65T c65t = (C65T) this.A00;
                C24750yX.A0F(mailboxNullable5);
                if (mailboxNullable5 == null || (ecs3 = (ECS) mailboxNullable5.value) == null || C18N.A04(ecs3) <= 0) {
                    return;
                }
                boolean z5 = ecs3.mResultSet.getBoolean(0, 0);
                if ((!z5 || C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990788803427L)) && c65t.A03.compareAndSet(!z5, z5)) {
                    C273418w.A07(c65t.A01).A06(new Runnable() { // from class: X.65q
                        public static final String __redex_internal_original_name = "BroadcastChannelsBadgeController$checkIfBadgeStateChanged$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C65T c65t2 = c65t;
                            c65t2.A05(new C42271tO(c65t2.A03.get() ? 1 : 0, "RED_WITH_TEXT"));
                        }
                    });
                    return;
                }
                return;
            case 19:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                objA0y = null;
                if (mailboxNullable6 != null && (ecs = (ECS) mailboxNullable6.value) != null && C18N.A04(ecs) != 0) {
                    objA0y = AbstractC93754aD.A0y("ENTITY_TYPE", String.valueOf(ecs.mResultSet.getInteger(0, 1)), C18N.A17("ENTITY_ID", String.valueOf(ecs.mResultSet.getLong(0, 0))));
                }
                ECF.A1Z(this.A00, objA0y);
                return;
            case 20:
                objA0y = AbstractC22359AkK.A0z(obj);
                if (objA0y == null) {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T("null RoomList result"));
                    return;
                }
                ECF.A1Z(this.A00, objA0y);
                return;
            case 21:
                objA0y = AbstractC22359AkK.A0z(obj);
                if (objA0y == null) {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T("null RoomParticipantList result"));
                    return;
                }
                ECF.A1Z(this.A00, objA0y);
                return;
            case 22:
                ((C49162Nhm) this.A00).A00.set(obj);
                return;
            case 23:
                Mailbox mailbox2 = (Mailbox) obj;
                if (C18N.A0B(C1CO.A08(), 36601784312403891L) != 0) {
                    MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                    C2VO c2vo = new C2VO(new C2SA(mailbox2));
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2vo.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    if (interfaceExecutorC879147rARm.CtE(new L7P(c2vo, mailboxFutureImplA043, 2))) {
                        return;
                    }
                    mailboxFutureImplA043.cancel(false);
                    return;
                }
                return;
            case 24:
                MailboxNullable mailboxNullable7 = (MailboxNullable) obj;
                ThreadSettingsNamojiDataLoader threadSettingsNamojiDataLoader = (ThreadSettingsNamojiDataLoader) this.A00;
                if (!threadSettingsNamojiDataLoader.A03.get() || (ecs4 = (ECS) mailboxNullable7.value) == null || (string = ecs4.mResultSet.getString(0, 1)) == null) {
                    return;
                }
                C34131G8i c34131G8i2 = threadSettingsNamojiDataLoader.A02;
                C5TQ c5tq = new C5TQ();
                c5tq.A00 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c34131G8i2.A00(c5tq, null);
                return;
            case 25:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n != null) {
                    final ArrayList arrayListA0t = AnonymousClass001.A0t();
                    int iA042 = C18N.A04(ecsA0n);
                    int iA09 = 0;
                    while (iA09 < iA042) {
                        long j2 = ecsA0n.mResultSet.getLong(iA09, 0);
                        boolean zA1P = AnonymousClass001.A1P(ecsA0n.mResultSet.getInteger(iA09, 1), 2);
                        Long nullableLong3 = ecsA0n.mResultSet.getNullableLong(iA09, 2);
                        long jA07 = nullableLong3 != null ? AbstractC93734aB.A07(nullableLong3.longValue()) : -1L;
                        long jA072 = AbstractC93734aB.A07(ecsA0n.mResultSet.getLong(iA09, 3));
                        Long nullableLong4 = ecsA0n.mResultSet.getNullableLong(iA09, 4);
                        String strA0r = AbstractC22357AkI.A0r(ecsA0n, iA09);
                        C46078Lpf c46078Lpf = new C46078Lpf();
                        c46078Lpf.A02 = j2;
                        c46078Lpf.A05 = zA1P;
                        c46078Lpf.A01 = jA07;
                        c46078Lpf.A00 = jA072;
                        c46078Lpf.A03 = nullableLong4;
                        c46078Lpf.A04 = strA0r;
                        iA09 = ECK.A09(c46078Lpf, arrayListA0t, iA09);
                    }
                    C1YL c1yl = ((MYL) this.A00).A0A;
                    if (c1yl != null) {
                        C02M.A05(".onPresenceUpdate", -1781220820);
                        try {
                            FbUserSession fbUserSession = C19p.A07;
                            final DefaultPresenceManager defaultPresenceManager = c1yl.A00;
                            final FbUserSession fbUserSessionA06 = C1BN.A06(DefaultPresenceManager.A00(defaultPresenceManager));
                            C1I7 c1i7 = (C1I7) AbstractC93744aC.A0a(67032);
                            c1i7.A03(C18M.A00(829));
                            c1i7.A03 = "Other";
                            c1i7.A02(DefaultPresenceManager.A04(defaultPresenceManager).A03() ? ServerW3CShippingAddressConstants.DEFAULT : "ForUiThread");
                            c1i7.A01 = new Runnable() { // from class: X.3ZI
                                public static final String __redex_internal_original_name = "DefaultPresenceManager$unifiedPresenceClientCallbacks$1$onPresenceUpdate$task$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultPresenceManager defaultPresenceManager2 = defaultPresenceManager;
                                    List<C46078Lpf> list2 = arrayListA0t;
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    for (C46078Lpf c46078Lpf2 : list2) {
                                        long j3 = c46078Lpf2.A02;
                                        boolean z6 = c46078Lpf2.A05;
                                        long j4 = c46078Lpf2.A01;
                                        Long l = c46078Lpf2.A03;
                                        String str8 = c46078Lpf2.A04;
                                        UserKey userKeyA00 = UserKey.A00(Long.valueOf(j3));
                                        C51262Oq c51262Oq = (C51262Oq) defaultPresenceManager2.A0x.get(userKeyA00);
                                        if (c51262Oq == null || c51262Oq.A08 != z6 || c51262Oq.A03 != j4) {
                                            arrayListA0t2.add(new PresenceItem(userKeyA00, l, null, null, str8, 0, j4, z6));
                                        }
                                    }
                                    ImmutableList immutableListA0d = C18N.A0d(arrayListA0t2);
                                    if (!list2.isEmpty()) {
                                        C1YI c1yi = defaultPresenceManager2.A0l.A00.A00;
                                        AtomicInteger atomicIntegerA15 = C18N.A15();
                                        C1YE c1ye = c1yi.A02;
                                        c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markMsysPresenceDataReceived");
                                        try {
                                            if (C1YI.A00(c1yi)) {
                                                C18N.A1G(c1ye, "markMsysPresenceDataReceived", atomicIntegerA15);
                                                try {
                                                    try {
                                                        C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                                                        synchronized (c31941XhA03) {
                                                            if (!c31941XhA03.A04) {
                                                                c31941XhA03.A04 = true;
                                                                C31941Xh.A01(c31941XhA03, "msys_presence_data_received", "msys_presence_data_received");
                                                            }
                                                        }
                                                        C18P.A18(c1ye);
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } catch (Throwable th) {
                                                    C18P.A18(c1ye);
                                                    throw th;
                                                }
                                            }
                                        } finally {
                                            c1ye.A00();
                                        }
                                    }
                                    FbUserSession fbUserSession2 = fbUserSessionA06;
                                    DefaultPresenceManager.A0E(fbUserSession2, defaultPresenceManager2, immutableListA0d, true);
                                    ((C83423u4) C273418w.A0D(defaultPresenceManager2.A0W)).A00(fbUserSession2, immutableListA0d, C0RG.A0N, null, C18N.A10());
                                }
                            };
                            ((C1IT) C273418w.A0D(defaultPresenceManager.A0N)).A03(c1i7.A01(), C18M.A00(65));
                            C02M.A00(-788550365);
                        } catch (Throwable th) {
                            C02M.A00(-1495484620);
                            throw th;
                        }
                    }
                }
                ((MYL) this.A00).A0C.set(false);
                return;
            case 26:
                CQLResultSet cQLResultSet3 = (CQLResultSet) obj;
                mailboxObservableImpl = (MailboxObservableImpl) ((Ns8) this.A00).A01;
                c122755qC = cQLResultSet3 == null ? null : new C46288Lvg(cQLResultSet3);
                mailboxObservableImpl.setResult(new MailboxNullable(c122755qC));
                return;
            case 27:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null) {
                    C45040LLi c45040LLi = (C45040LLi) this.A00;
                    C46117Lql c46117Lql = C18N.A04(ecsA0e2) > 0 ? new C46117Lql(Long.valueOf(ecsA0e2.mResultSet.getLong(0, 3)), AbstractC22357AkI.A0o(ecsA0e2, 0), 1, ecsA0e2.mResultSet.getBoolean(0, 0), ecsA0e2.mResultSet.getBoolean(0, 1)) : new C46117Lql(null, null, null, 15, 1, false, false);
                    C45040LLi.A00(c46117Lql, c45040LLi);
                    c45040LLi.A06 = c46117Lql;
                    return;
                }
                return;
            case 28:
                boolean zA1U = AnonymousClass001.A1U(obj);
                OV3 ov3 = (OV3) this.A00;
                if (ov3 != null) {
                    ov3.CGb(zA1U);
                    return;
                }
                return;
            default:
                ((OV3) this.A00).CGb(AnonymousClass001.A1U(obj));
                return;
        }
    }
}
