package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class ECY implements MailboxCallback {

    /* renamed from: $t */
    public final int f1601$t;
    public final Object A00;
    public final Object A01;

    public ECY(ThreadKey threadKey, GTG gtg, int i) {
        this.f1601$t = i;
        this.A00 = gtg;
        this.A01 = threadKey;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        ECV ecv;
        String str;
        String str2;
        ECS ecs;
        ImmutableList.Builder builder;
        MontageBucketPreview montageBucketPreviewA03;
        InterfaceC88814Cc interfaceC88814Cc;
        ImmutableList immutableListM410of;
        C56582g3 c56582g3A04;
        HPT hpt;
        long jLongValue;
        C51b c51b;
        int iIntValue;
        GQY gqy;
        AbstractC62992t9 abstractC62992t9;
        Object objM410of;
        switch (this.f1601$t) {
            case 0:
                ((MailboxObservableImpl) this.A01).setResult(MailboxAdvancedCryptoTransportJNI.dispatchOO(16, obj));
                return;
            case 1:
                Object objDispatchOO = MailboxAdvancedCryptoTransportJNI.dispatchOO(17, obj);
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                if (objDispatchOO == null) {
                    objDispatchOO = null;
                }
                mailboxObservableImpl.setResult(ECF.A0x(objDispatchOO));
                return;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecv = new ECV(this, 24);
                str = "MCAMailboxCommunity";
                str2 = "FetchCommunitiesActivityStatus";
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecv);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecv = new ECV(this, 58);
                str = "MCAMailboxCommunity";
                str2 = "VerifyCommunityIdentifiersSynced";
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecv);
                return;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                int integer = (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) ? 2 : ecs.mResultSet.getInteger(0, 17);
                GBG gbg = (GBG) this.A01;
                gbg.A00 = integer;
                GBG.A00(gbg, mailboxNullable != null ? (C32266F8r) mailboxNullable.value : null);
                ((AbstractC62992t9) this.A00).set(Integer.valueOf(integer));
                gbg.A07 = AnonymousClass001.A0K();
                return;
            case 5:
                C56562g1 c56562g1 = (C56562g1) ((MailboxNullable) obj).value;
                if (c56562g1 != null) {
                    builder = ImmutableList.builder();
                    int count = c56562g1.mResultSet.getCount();
                    for (int i2 = 0; i2 < count; i2++) {
                        if (!c56562g1.mResultSet.getBoolean(i2, 44) && (montageBucketPreviewA03 = C56392fW.A00((C56392fW) this.A01).A03(c56562g1, i2)) != null) {
                            builder.add((Object) montageBucketPreviewA03);
                        }
                    }
                    interfaceC88814Cc = (InterfaceC88814Cc) this.A00;
                    immutableListM410of = builder.build();
                    C24750yX.A0C(immutableListM410of);
                    interfaceC88814Cc.CBv(immutableListM410of);
                    return;
                }
                interfaceC88814Cc = (InterfaceC88814Cc) this.A00;
                immutableListM410of = ImmutableList.m410of();
                C24750yX.A0C(immutableListM410of);
                interfaceC88814Cc.CBv(immutableListM410of);
                return;
            case 6:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                C56562g1 c56562g12 = (C56562g1) mailboxNullable2.value;
                if (c56562g12 != null) {
                    builder = ImmutableList.builder();
                    int count2 = c56562g12.mResultSet.getCount();
                    for (int i3 = 0; i3 < count2; i3++) {
                        if (!c56562g12.mResultSet.getBoolean(i3, 44) && (c56582g3A04 = C56392fW.A00((C56392fW) this.A01).A04(c56562g12, i3)) != null) {
                            builder.add((Object) c56582g3A04.A00());
                        }
                    }
                    interfaceC88814Cc = (InterfaceC88814Cc) this.A00;
                    immutableListM410of = builder.build();
                    C24750yX.A0C(immutableListM410of);
                    interfaceC88814Cc.CBv(immutableListM410of);
                    return;
                }
                interfaceC88814Cc = (InterfaceC88814Cc) this.A00;
                immutableListM410of = ImmutableList.m410of();
                C24750yX.A0C(immutableListM410of);
                interfaceC88814Cc.CBv(immutableListM410of);
                return;
            case 7:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) <= 0) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    objM410of = ImmutableList.m410of();
                } else {
                    long j = ecsA0n.mResultSet.getLong(0, 0);
                    ThreadKey threadKeyA01 = ecsA0n.mResultSet.getBoolean(0, 1) ? ThreadKey.A01(j) : ThreadKey.A0A(j);
                    C24750yX.A0F(threadKeyA01);
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    C2MQ c2mqA0U = ECG.A0U(threadKeyA01);
                    c2mqA0U.A0c = EnumC28011By.A0M;
                    c2mqA0U.A0D(((ImmutableList.Builder) this.A00).build());
                    objM410of = ImmutableList.m411of((Object) ECF.A0q(c2mqA0U));
                }
                abstractC62992t9.set(objM410of);
                return;
            case 8:
                C475527g c475527g = (C475527g) this.A00;
                ((HNC) this.A01).Bwj(C475527g.A01(c475527g, (InterfaceC90764Lk) c475527g.A06.get(), (MailboxNullable) obj));
                return;
            case 9:
                GTG gtg = (GTG) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A01;
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18960nH.A0E("MsysFacebookMutationService", "Failed to leave an open thread group.");
                C18N.A0I(gtg.A0A).DBJ("MsysLeaveGroup", "Failed to leave an open thread group.", 1);
                GTG.A0H(threadKey, "MsysLeaveGroup");
                return;
            case 10:
                GTG gtg2 = (GTG) this.A00;
                ThreadKey threadKey2 = (ThreadKey) this.A01;
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18N.A0I(gtg2.A0A).DBJ("MsysDeleteThread", "Failed to delete thread.", 1);
                GTG.A0H(threadKey2, "MsysDeleteThread");
                return;
            case 11:
                boolean zA1U = AnonymousClass001.A1U(obj);
                hpt = (HPT) this.A01;
                if (!zA1U) {
                    hpt.C4K();
                    return;
                }
                hpt.CXb();
                return;
            case 12:
                ECS ecsA0n2 = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n2 == null || C18N.A04(ecsA0n2) <= 0) {
                    ((HNE) this.A00).Bwj(C18N.A0c());
                    return;
                }
                C41331rM c41331rM = (C41331rM) this.A01;
                FbUserSession fbUserSessionA0K = C18P.A0K();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                int iA04 = C18N.A04(ecsA0n2);
                for (int i4 = 0; i4 < iA04; i4++) {
                    String strA16 = AbstractC93734aB.A16(ecsA0n2, i4, 0);
                    Integer nullableInteger = ecsA0n2.mResultSet.getNullableInteger(i4, 12);
                    Long nullableLong = ecsA0n2.mResultSet.getNullableLong(i4, 11);
                    String strA0t = AbstractC22357AkI.A0t(ecsA0n2, i4);
                    String strA0u = AbstractC22357AkI.A0u(ecsA0n2, i4);
                    Long nullableLong2 = ecsA0n2.mResultSet.getNullableLong(i4, 13);
                    if (nullableInteger != null && strA0t != null) {
                        if (nullableLong == null || !((iIntValue = nullableInteger.intValue()) == 16 || iIntValue == 15)) {
                            C24750yX.A0F(strA16);
                            jLongValue = Long.parseLong(strA16);
                        } else {
                            jLongValue = nullableLong.longValue();
                        }
                        ThreadSummary threadSummaryA00 = C41331rM.A00(nullableLong2, strA0t, strA0u, nullableInteger.intValue(), jLongValue, AbstractC76803hP.A01(fbUserSessionA0K));
                        G60 g60 = new G60();
                        g60.A00 = (int) AbstractC22358AkJ.A0A(ecsA0n2, i4);
                        if (C41331rM.A01(c41331rM).A0F(fbUserSessionA0K)) {
                            c51b = C51b.A0K;
                        } else {
                            ThreadKey threadKey3 = threadSummaryA00.A0i;
                            c51b = (threadKey3.A1L() || threadKey3.A11()) ? C51b.A0F : C51b.A07;
                        }
                        g60.A03 = c51b;
                        g60.A02 = threadSummaryA00;
                        C2N6.A07(threadSummaryA00, "threadSummary");
                        g60.A09 = ecsA0n2.mResultSet.getString(i4, 5);
                        g60.A08 = AbstractC93734aB.A16(ecsA0n2, i4, 5);
                        String strA0s = AbstractC22357AkI.A0s(ecsA0n2, i4);
                        C24750yX.A0C(AbstractC22357AkI.A0r(ecsA0n2, i4));
                        g60.A04 = C41331rM.A03(strA0s);
                        g60.A01 = AbstractC93734aB.A07(ECS.A02(ecsA0n2, i4));
                        g60.A0B = strA16;
                        g60.A0C = ecsA0n2.mResultSet.getString(i4, 7);
                        g60.A0D = AbstractC93734aB.A16(ecsA0n2, i4, 7);
                        g60.A0A = AbstractC22357AkI.A0q(ecsA0n2, i4);
                        g60.A06 = ecsA0n2.mResultSet.getNullableLong(i4, 14);
                        g60.A07 = ECG.A0o(ecsA0n2.mResultSet, i4, 3);
                        g60.A0E = true;
                        builder2.add((Object) new MessageSearchThreadModel(g60));
                    }
                }
                ((HNE) this.A00).Bwj(C1C4.A01(builder2));
                return;
            case 13:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                gqy = (GQY) this.A01;
                if (!zA1U2) {
                    GQY.A02(gqy, "makeAdmin");
                    C32145Ezl c32145Ezl = (C32145Ezl) C273418w.A0D(gqy.A02);
                    c32145Ezl.A04(AbstractC93744aC.A0O(c32145Ezl.A00), "Failed to promote participants as admin in ACT thread");
                    ((HPT) this.A00).C4K();
                    throw AnonymousClass001.A0T("Failed to promote participants as admin in ACT thread");
                }
                C32145Ezl c32145Ezl2 = (C32145Ezl) C273418w.A0D(gqy.A02);
                c32145Ezl2.A01(AbstractC93744aC.A0O(c32145Ezl2.A00));
                hpt = (HPT) this.A00;
                hpt.CXb();
                return;
            case 14:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                gqy = (GQY) this.A01;
                if (!zA1U3) {
                    GQY.A02(gqy, "removeAdmin");
                    C32145Ezl c32145Ezl3 = (C32145Ezl) C273418w.A0D(gqy.A02);
                    c32145Ezl3.A04(AbstractC93744aC.A0O(c32145Ezl3.A00), "Failed to demote participant from admin in ACT thread");
                    ((HPT) this.A00).C4K();
                    throw AnonymousClass001.A0T("Failed to demote participant from admin in ACT thread");
                }
                C32145Ezl c32145Ezl22 = (C32145Ezl) C273418w.A0D(gqy.A02);
                c32145Ezl22.A01(AbstractC93744aC.A0O(c32145Ezl22.A00));
                hpt = (HPT) this.A00;
                hpt.CXb();
                return;
            default:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable3, 0);
                F9W f9w = (F9W) mailboxNullable3.value;
                if (f9w != null) {
                    C2KY c2ky = (C2KY) this.A01;
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    if (C18N.A04(f9w) > 0) {
                        int iA042 = C18N.A04(f9w);
                        for (int i5 = 0; i5 < iA042; i5++) {
                            if (AbstractC22359AkK.A1Y(f9w.mResultSet.getNullableBoolean(i5, 13))) {
                                c2ky.A00 = ((C478028m) C272118f.A01(16755)).A06(c2ky.A01, f9w, i5);
                                objM410of = ECG.A0o(f9w.mResultSet, i5, 0);
                                abstractC62992t9.set(objM410of);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @NeverInline
    public ECY(Object obj, Object obj2, int i) {
        this.f1601$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
