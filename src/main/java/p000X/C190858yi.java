package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.threadactionsystem.mca.MailboxThreadActionSystemJNI;
import com.facebook.threadbusiness.mca.MailboxThreadBusinessJNI;
import com.facebook.threadlimits.mca.MailboxThreadLimitsJNI;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.HashMap;

/* renamed from: X.8yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190858yi implements MailboxCallback {

    /* renamed from: $t */
    public final int f591$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C190858yi(int i, Object obj, Object obj2, Object obj3) {
        this.f591$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0120  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxCallback af1;
        switch (this.f591$t) {
            case 0:
                Long nullableLong = ((ECS) obj).mResultSet.getNullableLong(0, 11);
                C94T c94t = (C94T) this.A02;
                ThreadKey threadKey = (ThreadKey) this.A01;
                Context context = c94t.A00;
                HXU.A00(context);
                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                new BitSet(0);
                mapA0w.put("consumer_id", String.valueOf(threadKey.A05));
                long j = threadKey.A02;
                mapA0w.put("business_id", String.valueOf(j));
                if (nullableLong != null) {
                    mapA0w.put("ad_id", nullableLong);
                }
                AbstractC204359mu.A00(context, c49946O5fA0M, mapA0w3, mapA0w2, mapA0w);
                C1922094d c1922094d = (C1922094d) C273418w.A0D(c94t.A01);
                String strA0s = AbstractC93754aD.A0s(nullableLong);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c1922094d.A00), C18M.A00(912));
                if (c62112rgA0A.isSampled()) {
                    AbstractC93744aC.A1A(c62112rgA0A, j);
                    c62112rgA0A.A6X("ad_id", Long.valueOf((strA0s == null || strA0s.length() <= 0) ? -1L : Long.parseLong(strA0s)));
                    c62112rgA0A.A7f("action_name", "admin_message_ad_context_cta_click");
                    c62112rgA0A.Beo();
                }
                C183598kV c183598kV = (C183598kV) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 67361);
                C183598kV.A01(c183598kV, new C29673DwS(c183598kV, 13));
                break;
            case 1:
                if (!AnonymousClass001.A1U(obj)) {
                    MailboxCallback mailboxCallback = (MailboxCallback) this.A00;
                    if (mailboxCallback != null) {
                        mailboxCallback.onCompletion(C18N.A0g());
                        break;
                    }
                } else {
                    MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(((C1738789y) this.A02).A04);
                    long jA0x = ((ThreadKey) this.A01).A0x();
                    PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "557220298628848");
                    MailboxCallback mailboxCallback2 = (MailboxCallback) this.A00;
                    z = false;
                    interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    if (mailboxCallback2 != null) {
                        mailboxFutureImplA04.D4A(mailboxCallback2);
                    }
                    af1 = new AF1(1, jA0x, mailboxFeature, privacyContextNewPrivacyContextNative, mailboxFutureImplA04);
                    if (interfaceExecutorC879147rA0P.CtE(af1)) {
                        mailboxFutureImplA04.cancel(z);
                        break;
                    }
                }
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                z = false;
                C24750yX.A0G(mailboxNullable, 0);
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs != null) {
                    C9WP c9wp = (C9WP) this.A02;
                    C273418w c273418w = (C273418w) this.A00;
                    Object obj2 = this.A01;
                    if (C18N.A04(ecs) <= 0) {
                        C9Sv c9Sv = (C9Sv) C273418w.A0D(c273418w);
                        long j2 = c9wp.A02.A04;
                        C187678sK c187678sK = new C187678sK(obj2, c9wp, 13);
                        interfaceExecutorC879147rA0P = C18N.A0P(c9Sv, 0);
                        mailboxFutureImplA04 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187678sK);
                        af1 = new C59118TiV(c9Sv, mailboxFutureImplA04, 3, j2);
                        if (interfaceExecutorC879147rA0P.CtE(af1)) {
                        }
                    }
                }
                break;
            case 3:
                MailboxThreadActionSystemJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            case 4:
                MailboxThreadBusinessJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            case 5:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, new MailboxNullable(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxThreadLimits", "ActiveThreadLimits", new MailboxFeature.DbConnectionResolutionCallback() { // from class: X.5tq
                    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
                    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
                        CQLResultSet cQLResultSet = (CQLResultSet) MailboxThreadLimitsJNI.dispatchCqlOO(0, sqliteHolder);
                        return new MailboxNullable(cQLResultSet == null ? null : new C124635ts(cQLResultSet));
                    }
                });
                break;
            case 6:
            case 7:
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    EEN een = (EEN) AbstractC165617oR.A0o(this.A01);
                    Context applicationContext = ((Context) this.A00).getApplicationContext();
                    C24750yX.A0C(applicationContext);
                    een.A00(applicationContext, 2132021242);
                    break;
                }
                break;
            case 8:
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                if (ecs2 != null && C18N.A04(ecs2) > 0) {
                    A21 a21 = (A21) this.A02;
                    C273418w.A0E(a21.A00).execute(new AUX(a21, (Long) this.A01, ecs2.mResultSet.getString(0, 7)));
                    break;
                }
                break;
            case 9:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                Number number = (Number) mailboxNullable2.value;
                if (number != null) {
                    long jLongValue = number.longValue();
                    C56332fO c56332fO = (C56332fO) this.A00;
                    c56332fO.A0C("event_type", "translation");
                    c56332fO.A0C("thread_id", String.valueOf(jLongValue));
                    c56332fO.A0C(TraceFieldType.TransportType, "MI");
                    c56332fO.A0E(null);
                    AbstractC165637oT.A16(c56332fO, (ThreadKey) this.A02, null);
                    c56332fO.A0F((HashMap) this.A01);
                    c56332fO.Beo();
                    break;
                }
                break;
        }
    }
}
