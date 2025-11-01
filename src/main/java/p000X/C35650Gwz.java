package p000X;

import android.net.Uri;
import com.facebook.aibots.mca.MailboxAIBotsJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.encryptedbackupsminos.mca.MailboxEncryptedBackupsMinosJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.simplejni.NativeHolder;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Set;

/* renamed from: X.Gwz */
/* loaded from: classes7.dex */
public final class C35650Gwz implements MailboxCallback {

    /* renamed from: $t */
    public final int f1968$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C35650Gwz(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1968$t = i;
        this.A00 = obj2;
        this.A03 = str;
        this.A02 = obj;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:234:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0264  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Object objDispatchOOOO;
        Number number;
        Number number2;
        ThreadKey threadKeyA01;
        C0M4 c0m4;
        ImmutableList immutableListA03;
        Uri uriA00;
        List listA0w;
        List listA0w2;
        long jLongValue;
        Long nullableLong;
        switch (this.f1968$t) {
            case 0:
                objDispatchOOOO = MailboxAIBotsJNI.dispatchOOOO(18, obj, this.A03, ECr.A00(this, 0));
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0x = ECF.A0x(null);
                PrivacyContext privacyContext = (PrivacyContext) this.A02;
                ECV ecvA02 = ECV.A02(this, 66);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxCommunity", "GetThreadsActivityStatusTtrc", ecvA02);
                return;
            case 2:
                objDispatchOOOO = MailboxEncryptedBackupsMinosJNI.dispatchOOOO(0, obj, this.A03, ECr.A00(this, 1));
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                if (bool != null && bool.booleanValue()) {
                    G5p.A00((FbUserSession) this.A00, (G7g) this.A01, (G5p) this.A02, this.A03, true);
                    return;
                } else {
                    ((G5p) this.A02).A0B = true;
                    C18960nH.A0E("RealTimeSearchResource", "Error issuing search query");
                    return;
                }
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (number = (Number) mailboxNullable.value) == null || number.longValue() <= 0) {
                    GQK.A01((GQK) this.A02, (FLV) this.A00, this.A03, null);
                    return;
                }
                return;
            case 5:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) <= 0) {
                    return;
                }
                Object obj2 = this.A02;
                String str = this.A03;
                Object obj3 = this.A00;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                if (ecsA0n.mResultSet.getInteger(0, 2) == 2) {
                    PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
                    C24750yX.A0C(privacyContextNewPrivacyContextNative);
                    C195009Hp c195009Hp = new C195009Hp(2);
                    c195009Hp.A01 = 2;
                    c195009Hp.A03 = AbstractC22357AkI.A0q(ecsA0n, 0);
                    c195009Hp.A00 = ecsA0n.mResultSet.getNullableBoolean(0, 3);
                    ((C1070651d) AbstractC29061Hl.A06(anonymousClass473, 99116)).A02(privacyContextNewPrivacyContextNative, null, str, 1).addResultCallback(new C30265EFs(6, anonymousClass473, c195009Hp, obj3, obj2));
                    return;
                }
                return;
            case 6:
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) obj;
                Set set = (Set) this.A02;
                mailboxObservableImpl.addResultCallback(new GxG(mailboxObservableImpl, set, this.A00, this.A01, this.A03, 5));
                set.add(mailboxObservableImpl);
                return;
            case 7:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 == null || (number2 = (Number) mailboxNullable2.value) == null) {
                    return;
                }
                long jLongValue2 = number2.longValue();
                C34358GJt.A00((FbUserSession) this.A00, (C34358GJt) this.A02, (BroadcastFlowMnetItem) this.A01, String.valueOf(jLongValue2), this.A03, jLongValue2);
                return;
            default:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable3, 0);
                Object obj4 = mailboxNullable3.value;
                if (obj4 == null) {
                    C273418w.A06(((C52X) this.A02).A01).DBI(C52X.__redex_internal_original_name, "Failed to load recent threads from MSYS!");
                    return;
                }
                ECS ecs = (ECS) obj4;
                if (ecs != null) {
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C52X c52x = (C52X) this.A02;
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                    String str2 = this.A03;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    int iA04 = C18N.A04(ecs);
                    for (int i = 0; i < iA04; i++) {
                        C2MQ c2mq = new C2MQ();
                        Long nullableLong2 = ecs.mResultSet.getNullableLong(i, 0);
                        if (nullableLong2 != null) {
                            long jLongValue3 = nullableLong2.longValue();
                            int integer = ecs.mResultSet.getInteger(i, 1);
                            Long nullableLong3 = ecs.mResultSet.getNullableLong(i, 38);
                            boolean zA1Y = C18O.A1Y(ecs.mResultSet.getNullableBoolean(i, 31), true);
                            Long nullableLong4 = ecs.mResultSet.getNullableLong(i, 4);
                            if (integer == -2) {
                                threadKeyA01 = ThreadKey.A01(jLongValue3);
                            } else if (integer != -1) {
                                if (integer == 1) {
                                    threadKeyA01 = ECI.A0P(fbUserSession, jLongValue3);
                                } else if (integer == 2) {
                                    threadKeyA01 = ThreadKey.A0A(jLongValue3);
                                } else if (integer == 18) {
                                    threadKeyA01 = ThreadKey.A05(jLongValue3);
                                } else if (integer == 201) {
                                    threadKeyA01 = ThreadKey.A0K(jLongValue3, AbstractC76803hP.A01(fbUserSession));
                                }
                            } else if (!zA1Y) {
                                threadKeyA01 = ThreadKey.A02(jLongValue3);
                            }
                            C24750yX.A0F(threadKeyA01);
                            int iA00 = ECS.A00(ecs, i, 1);
                            if (iA00 != -2) {
                                C2LD c2ldA00 = null;
                                if (iA00 == -1 || iA00 == 1) {
                                    Long nullableLong5 = ThreadKey.A0q(threadKeyA01) ? ecs.mResultSet.getNullableLong(i, 0) : ecs.mResultSet.getNullableLong(i, 30);
                                    if (nullableLong5 != null) {
                                        jLongValue = nullableLong5.longValue();
                                        Integer nullableInteger = ecs.mResultSet.getNullableInteger(i, 34);
                                        if (nullableInteger == null || (c2ldA00 = C2MH.A00(nullableInteger)) == null) {
                                            c2ldA00 = C2LD.A0L;
                                        }
                                        c0m4 = c52x.A03.A00;
                                        immutableListA03 = ((C34232GDu) c0m4.get()).A01(c2ldA00, ecs.mResultSet.getNullableInteger(i, 12), String.valueOf(jLongValue), ecs.mResultSet.getString(i, 29));
                                    }
                                } else if (iA00 == 2) {
                                    c0m4 = c52x.A03.A00;
                                    immutableListA03 = ((C34232GDu) c0m4.get()).A03(ecs.mResultSet.getString(i, 27), ecs.mResultSet.getString(i, 24), ecs.mResultSet.getString(i, 26), ecs.mResultSet.getString(i, 25), ecs.mResultSet.getString(i, 29), ecs.mResultSet.getString(i, 28));
                                } else if (iA00 == 18) {
                                    c0m4 = c52x.A03.A00;
                                    immutableListA03 = ((C34232GDu) c0m4.get()).A02(ecs.mResultSet.getString(i, 27), ecs.mResultSet.getString(i, 29));
                                } else if (iA00 == 201 && (nullableLong = ecs.mResultSet.getNullableLong(i, 0)) != null) {
                                    jLongValue = nullableLong.longValue();
                                    c0m4 = c52x.A03.A00;
                                    immutableListA03 = ((C34232GDu) c0m4.get()).A01(c2ldA00, ecs.mResultSet.getNullableInteger(i, 12), String.valueOf(jLongValue), ecs.mResultSet.getString(i, 29));
                                }
                                if (immutableListA03 != null) {
                                    c2mq.A02(threadKeyA01);
                                    c2mq.A1s = AbstractC22357AkI.A0o(ecs, i);
                                    c2mq.A21 = ecs.mResultSet.getString(i, 17);
                                    c2mq.A2L = zA1Y;
                                    if (!zA1Y) {
                                        nullableLong2 = null;
                                    }
                                    c2mq.A1Z = nullableLong2;
                                    c2mq.A1B = immutableListA03;
                                    c2mq.A29 = true;
                                    if (integer == -2) {
                                        String string = ecs.mResultSet.getString(i, 5);
                                        if (string == null || (listA0w = C18O.A0w(string, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null || listA0w.size() != 1) {
                                            uriA00 = null;
                                        } else {
                                            C34232GDu c34232GDu = (C34232GDu) c0m4.get();
                                            String strA16 = AbstractC93734aB.A16(ecs, i, 5);
                                            uriA00 = c34232GDu.A00(ecs.mResultSet.getNullableLong(i, 7), (strA16 == null || (listA0w2 = C18O.A0w(strA16, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null) ? null : (String) AbstractC12100Xa.A0V(listA0w2), AbstractC22357AkI.A0s(ecs, i));
                                        }
                                    } else {
                                        uriA00 = ((C34232GDu) c0m4.get()).A00(ecs.mResultSet.getNullableLong(i, 7), AbstractC22357AkI.A0r(ecs, i), AbstractC22357AkI.A0s(ecs, i));
                                    }
                                    c2mq.A0S = uriA00;
                                    c2mq.A0Q = ((C34232GDu) c0m4.get()).A00(ecs.mResultSet.getNullableLong(i, 10), AbstractC22357AkI.A0u(ecs, i), AbstractC22357AkI.A0v(ecs, i));
                                    c2mq.A0c = integer == 18 ? EnumC28011By.A0E : EnumC28011By.A0M;
                                    c2mq.A0g = nullableLong4 != null ? ThreadKey.A05(nullableLong4.longValue()) : null;
                                    c2mq.A0N = ecs.mResultSet.getLong(i, 11);
                                    c2mq.A1Y = nullableLong3;
                                    builderA0x.add((Object) ECF.A0q(c2mq));
                                }
                            }
                        }
                    }
                    abstractC62992t9.set(((C32971FgN) C273418w.A0D(c52x.A02)).A01(FOT.A0A, EL0.A09, builderA0x.build(), null, null, (C18N.A04(ecs) <= 0 || ecs.mResultSet.getString(0, 15) == null) ? "" : AbstractC93734aB.A16(ecs, 0, 15), str2));
                    return;
                }
                return;
        }
        MailboxObservableImpl mailboxObservableImpl2 = (MailboxObservableImpl) this.A01;
        AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A02;
        abstractC89134Dp.A01((NativeHolder) objDispatchOOOO);
        mailboxObservableImpl2.setResult(abstractC89134Dp);
    }
}
