package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.channelhealth.mca.MailboxChannelHealthJNI;
import com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingWorker;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.xapp.messaging.reactions.reactors.model.MessageReactor;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L7P implements MailboxCallback {

    /* renamed from: $t */
    public final int f2632$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public L7P(Object obj, Object obj2, int i) {
        this.f2632$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:419:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i2;
        Object objA0R;
        L7S l7sA00;
        String strA00;
        String str;
        int i3;
        Executor executorA0E;
        Runnable runnableC50123ODj;
        Sticker stickerA00;
        boolean zA1U;
        OTz oTz;
        switch (this.f2632$t) {
            case 0:
                i = 2;
                MailboxChannelHealthJNI.dispatchVO(i, obj);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 1:
                i = 3;
                MailboxChannelHealthJNI.dispatchVO(i, obj);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 2:
                i = 4;
                MailboxChannelHealthJNI.dispatchVO(i, obj);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 16);
                strA00 = "MCAMailboxGlobalDeleteSettings";
                str = "DisableGlobalDeleteReceiverMitigationNux";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, l7sA00);
                return;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 24);
                strA00 = AbstractC56223RyW.A00(72);
                str = "LatestUnseenJewelNotificationTimestamp";
                i2 = 0;
                i3 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, l7sA00);
                return;
            case 5:
                AbstractC47179Mdl.A00(C44L.A00(((M4APsiIndexingWorker) this.A01).A00), (FbUserSession) this.A00);
                return;
            case 6:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    int iA04 = C18N.A04(ecsA0e);
                    if ((Integer.valueOf(iA04) == null || iA04 != 0) && C18N.A1X(C1CO.A08(), 36322126105430610L)) {
                        ((OTw) this.A00).DFw(AbstractC464322m.A05, C0RG.A06, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null) {
                    C46892MUz c46892MUz = (C46892MUz) this.A01;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                    Number number = (Number) mailboxNullable.value;
                    if (number != null) {
                        AbstractC45281yp.A00(new C49633Nrt(2, number.longValue(), anonymousClass473, c46892MUz), (C4GJ) AbstractC165617oR.A0m(c46892MUz.A02, anonymousClass473, 16585));
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((C48254My6) this.A01).A00.A00((MutableLiveData) this.A00, obj);
                return;
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                Boolean bool = (Boolean) obj;
                oTz = (OTz) this.A00;
                C24750yX.A0F(bool);
                zA1U = bool.booleanValue();
                if (zA1U) {
                    oTz.C4s();
                    return;
                }
                return;
            case 13:
            case 14:
                zA1U = AnonymousClass001.A1U(obj);
                oTz = (OTz) this.A00;
                if (zA1U) {
                }
                break;
            case 15:
                Object obj2 = this.A00;
                L7B l7b = C46261LvD.A00;
                C46261LvD c46261LvD = new C46261LvD(new C2SA((Mailbox) obj));
                int iA00 = AbstractC47243Meq.A00(C0RG.A00) | AbstractC47243Meq.A00(C0RG.A01) | AbstractC47243Meq.A00(C0RG.A0C) | AbstractC47243Meq.A00(C0RG.A0N);
                L8H l8h = new L8H(obj2, 22);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46261LvD);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, l8h);
                if (interfaceExecutorC879147rA0I.CtE(new EEI(iA00, 1, c46261LvD, mailboxFutureImplA06))) {
                    return;
                }
                mailboxFutureImplA06.A08();
                return;
            case 16:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                executorA0E = C273418w.A0E(AbstractC48532N8z.A00);
                runnableC50123ODj = new RunnableC50123ODj((C4GJ) this.A00, (LBO) this.A01, zA1U2);
                executorA0E.execute(runnableC50123ODj);
                return;
            case 17:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                executorA0E = C273418w.A0E(N90.A00);
                runnableC50123ODj = new RunnableC50124ODk((C4GJ) this.A00, (LBO) this.A01, zA1U3);
                executorA0E.execute(runnableC50123ODj);
                return;
            case 18:
                boolean zA1U4 = AnonymousClass001.A1U(obj);
                executorA0E = C273418w.A0E(N91.A00);
                runnableC50123ODj = new RunnableC50127ODn((C4GJ) this.A00, (LBO) this.A01, zA1U4);
                executorA0E.execute(runnableC50123ODj);
                return;
            case 19:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 58);
                strA00 = "MCAMailboxReactionV2";
                str = "ClearReactionsV2DetailsAndRange";
                i3 = 1;
                L7B l7b2 = C46268LvK.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, l7sA00);
                return;
            case 20:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null || C18N.A04(ecsA0e2) != 1) {
                    return;
                }
                long j = ecsA0e2.mResultSet.getLong(0, 0);
                String string = ecsA0e2.mResultSet.getString(0, 1);
                long jA02 = ECS.A02(ecsA0e2, 0);
                C22775ArS c22775ArS = (C22775ArS) this.A00;
                if (c22775ArS.A00 != j || !C24750yX.areEqual(c22775ArS.A02, string)) {
                    C18960nH.A0G("SeenCountsV2Fetcher", "DB returned seen count for a different message than requested");
                    return;
                }
                LBZ lbz = (LBZ) this.A01;
                synchronized (lbz) {
                    if (C24750yX.areEqual(lbz.A00, c22775ArS)) {
                        Long lValueOf = Long.valueOf(jA02);
                        lbz.A01 = lValueOf;
                        ((OV1) c22775ArS.A01).CSm(new C6CQ(lValueOf, string, j));
                        return;
                    }
                    return;
                }
            case 21:
                ECS ecsA0e3 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e3 != null) {
                    C46117Lql c46117Lql = (C46117Lql) this.A00;
                    C45040LLi c45040LLi = (C45040LLi) this.A01;
                    C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecsA0e3));
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator it = c066307bA09.iterator();
                    while (it.hasNext()) {
                        int iA03 = AbstractC22352AkD.A03(it);
                        String string2 = ecsA0e3.mResultSet.getString(iA03, 9);
                        String strA0r = AbstractC22357AkI.A0r(ecsA0e3, iA03);
                        String string3 = ecsA0e3.mResultSet.getString(iA03, 6);
                        Long nullableLong = ecsA0e3.mResultSet.getNullableLong(iA03, 7);
                        if (string2 != null && strA0r != null && string3 != null && nullableLong != null) {
                            long jLongValue = nullableLong.longValue();
                            long j2 = ecsA0e3.mResultSet.getLong(iA03, 0);
                            long j3 = ecsA0e3.mResultSet.getLong(iA03, 3);
                            long jA022 = ECS.A02(ecsA0e3, iA03);
                            String strA0q = AbstractC22357AkI.A0q(ecsA0e3, iA03);
                            C2N6.A07(strA0q, "fullName");
                            MessageReactor messageReactor = new MessageReactor();
                            C2N6.A07(strA0q, "fullName");
                            messageReactor.A04 = strA0q;
                            messageReactor.A05 = string3;
                            messageReactor.A06 = strA0r;
                            messageReactor.A00 = jLongValue;
                            messageReactor.A07 = string2;
                            messageReactor.A01 = j3;
                            messageReactor.A02 = jA022;
                            messageReactor.A03 = j2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) messageReactor);
                        }
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    SHZ shz = new SHZ(immutableListA01, c46117Lql.A02 ? 0 : ECH.A00(immutableListA01.isEmpty() ? 1 : 0));
                    if (shz.equals(c45040LLi.A01.getValue())) {
                        return;
                    }
                    ((C22G) C273418w.A0D(c45040LLi.A03)).A00(c45040LLi, shz);
                    return;
                }
                return;
            case 22:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                C46294Lvm c46294Lvm = (C46294Lvm) mailboxNullable2.value;
                if (c46294Lvm == null || C18N.A04(c46294Lvm) <= 0) {
                    c46294Lvm = null;
                }
                C71L c71l = (C71L) this.A01;
                C0C9 c0c9 = (C0C9) C273418w.A0D(c71l.A0A);
                if (c46294Lvm != null && C18N.A04(c46294Lvm) > 0) {
                    StickerCapabilities stickerCapabilitiesA00 = AbstractC1718680i.A00();
                    int iA042 = C18N.A04(c46294Lvm);
                    for (int i4 = 0; i4 < iA042; i4++) {
                        if (!c46294Lvm.mResultSet.getBoolean(i4, 23) && c46294Lvm.mResultSet.getString(i4, 6) != null) {
                            C40884JWn c40884JWn = (C40884JWn) AbstractC12100Xa.A0a(c71l.A05, (c46294Lvm.mResultSet.getInteger(i4, 0) / 100) - 1);
                            if (c40884JWn != null && (stickerA00 = c40884JWn.A00()) != null) {
                                c40884JWn.A00 = C71L.A01(c0c9, c46294Lvm, stickerA00, stickerCapabilitiesA00, c71l, i4);
                                c40884JWn.A02 = true;
                            }
                        }
                    }
                }
                ((AbstractC62992t9) this.A00).set(C71L.A02(c71l.A05));
                return;
        }
    }
}
