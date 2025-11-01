package p000X;

import android.content.Context;
import android.util.Log;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.work.impl.WorkerWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.common.dextricks.DexStoreUtils;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsAutoRestoreStartupJob;
import com.facebook.messaging.encryptedbackups.appjob.InfiniteRetroactiveBackupsStartupJob;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.muteng.appjob.MutationEngineAppStartJob;
import com.facebook.messaging.muteng.engine.MutationEngineImpl;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.muteng.scheduler.DefaultMutationEngineScheduler;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8q5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8q5 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f429$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C8q5(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f429$t = i;
        this.A01 = obj;
    }

    public static Object A00(ECS ecs, C8q5 c8q5) {
        int iA04 = C18N.A04(ecs);
        int i = 0;
        while (true) {
            if (i >= iA04) {
                break;
            }
            String strA00 = AbstractC202559jC.A00(ecs.mResultSet.getInteger(i, 1));
            long j = ecs.mResultSet.getLong(i, 0);
            if (C24750yX.areEqual(strA00, "messenger_appealable_message_send") && j > 0) {
                C119805kq c119805kq = (C119805kq) c8q5.A01;
                FbUserSession fbUserSession = c119805kq.A01;
                C18P.A14(c119805kq.A02.A00, C28061Ce.A01.A03(C1DM.A5H, ((FbUserSessionImpl) fbUserSession).A02), true);
                break;
            }
            i++;
        }
        return C0Es.A00;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f429$t;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            case 16:
                i = 16;
                break;
            case 17:
                i = 17;
                break;
            case 18:
                i = 18;
                break;
            default:
                i = 19;
                break;
        }
        return new C8q5(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C8q5) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d2  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA00;
        Object c45053LMq;
        C171737zu c171737zu;
        EnumC105244wp enumC105244wp;
        C206829rR c206829rR;
        String string;
        Integer num;
        Long l;
        Long l2;
        DefaultMutationEngineScheduler defaultMutationEngineScheduler;
        InterfaceC17500kW c0os;
        int i;
        Object objA002 = obj;
        switch (this.f429$t) {
            case 0:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                C102364qE c102364qE = (C102364qE) this.A01;
                this.A00 = 1;
                objA00 = c102364qE.A00(this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.A01;
                this.A00 = 1;
                objA00 = triggerBasedInvalidationTracker.A05(this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 2:
                C0AY c0ay2 = C0AY.A02;
                int i4 = this.A00;
                try {
                    if (i4 == 0) {
                        C0AX.A01(objA002);
                        WorkerWrapper workerWrapper = (WorkerWrapper) this.A01;
                        C2tq c2tq = workerWrapper.A08;
                        C44832L7p c44832L7p = new C44832L7p(workerWrapper, null, 30);
                        this.A00 = 1;
                        objA002 = AbstractC42681u7.A00(this, c2tq, c44832L7p);
                        if (objA002 == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i4 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA002);
                    }
                    c45053LMq = (C9a3) objA002;
                } catch (AnonymousClass460 e) {
                    c45053LMq = new C187798sa(e.reason);
                } catch (CancellationException unused) {
                    c45053LMq = new C45053LMq(null, null, 1);
                } catch (Throwable th) {
                    String str = AbstractC88744Br.A00;
                    C101804pE.A01();
                    Log.e(str, "Unexpected error in WorkerWrapper", th);
                    c45053LMq = new C45053LMq(null, null, 1);
                }
                WorkerWrapper workerWrapper2 = (WorkerWrapper) this.A01;
                Object objA05 = workerWrapper2.A02.A05(new L7R(workerWrapper2, c45053LMq, 1));
                C24750yX.A0C(objA05);
                return objA05;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                C24750yX.A0G(DexStoreUtils.checkBPVariantFileExistInDM((Context) this.A01, "compose_thread_setting") ? C0RG.A01 : C0RG.A00, 0);
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objA002);
                    C0WC c0wc = ((AvatarConfigRepository) this.A01).A08;
                    C141296jK c141296jK = new C141296jK(null);
                    this.A00 = 1;
                    if (c0wc.emit(c141296jK, this) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA002);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA002);
                }
                InterfaceC12030Wt interfaceC12030Wt = ((AvatarConfigRepository) this.A01).A07;
                C82R c82r = C82R.A00;
                this.A00 = 2;
                objA00 = interfaceC12030Wt.emit(c82r, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                InterfaceC880948m interfaceC880948m = ((C183598kV) this.A01).A01;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                return C0Es.A00;
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                StickerSuggestionsController stickerSuggestionsController = (StickerSuggestionsController) this.A01;
                C171717zs c171717zs = (C171717zs) AbstractC29061Hl.A06(stickerSuggestionsController.A0E, 66721);
                stickerSuggestionsController.A02 = c171717zs;
                boolean zA1V = false;
                if (c171717zs != null && (c171737zu = c171717zs.A01) != null) {
                    zA1V = AbstractC165627oS.A1V(c171737zu.A00() ? 1 : 0);
                }
                stickerSuggestionsController.A0A = zA1V;
                return C0Es.A00;
            case 7:
                C0AY c0ay3 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(objA002);
                    EncryptedBackupsAutoRestoreStartupJob encryptedBackupsAutoRestoreStartupJob = (EncryptedBackupsAutoRestoreStartupJob) this.A01;
                    C0M4 c0m4 = encryptedBackupsAutoRestoreStartupJob.A02.A00;
                    C105174wg c105174wg = (C105174wg) c0m4.get();
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c105174wg.A01.A00.get();
                    C28061Ce c28061Ce = C1DM.A5X;
                    long jAtr = fbSharedPreferences.Atr(AbstractC462821t.A01((C462721s) c105174wg.A02.A00.get(), c28061Ce), 0);
                    C0M4 c0m42 = encryptedBackupsAutoRestoreStartupJob.A06.A00;
                    InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c0m42.get()).A06();
                    C1DO c1do = C1DO.A07;
                    C24750yX.A0D(c1do);
                    if (jAtr >= ((MobileConfigUnsafeContext) interfaceC90164IoA06).AxU(c1do, 36597201594683093L)) {
                        enumC105244wp = EnumC105244wp.A0S;
                    } else {
                        long jA00 = C273418w.A00(encryptedBackupsAutoRestoreStartupJob.A05);
                        C105174wg c105174wg2 = (C105174wg) c0m4.get();
                        if (jA00 - C18O.A06(C273418w.A0B(c105174wg2.A01), AbstractC462821t.A01((C462721s) C273418w.A0D(c105174wg2.A02), C1DM.A5W)) <= C18N.A0A(c1do, ((AnonymousClass223) c0m42.get()).A06(), 36597201594617556L) * 60 * 1000) {
                            enumC105244wp = EnumC105244wp.A0T;
                        } else if (((C105194wj) C273418w.A0D(encryptedBackupsAutoRestoreStartupJob.A07)).A00(encryptedBackupsAutoRestoreStartupJob.A00)) {
                            C0M4 c0m43 = encryptedBackupsAutoRestoreStartupJob.A09.A00;
                            Object value = ((C21y) c0m43.get()).A06().getValue();
                            if (!(value instanceof AnonymousClass222) && !(value instanceof C28106DMc)) {
                                C0M4 c0m44 = encryptedBackupsAutoRestoreStartupJob.A08.A00;
                                if (!((C22F) c0m44.get()).A0N()) {
                                    C22F c22f = (C22F) c0m44.get();
                                    enumC105244wp = C22F.A03(c22f).Atr(AbstractC462821t.A01(C22F.A01(c22f), C1DM.A6a), 0) <= 0 ? EnumC105244wp.A0O : EnumC105244wp.A04;
                                }
                                return C0Es.A00;
                            }
                            ((C21y) c0m43.get()).A05(AbstractC93724aA.A00(273));
                            enumC105244wp = EnumC105244wp.A0L;
                        } else {
                            enumC105244wp = EnumC105244wp.A0P;
                        }
                    }
                    objA002 = EnumC105244wp.A04;
                    if (enumC105244wp == objA002) {
                        C105174wg c105174wg3 = (C105174wg) c0m4.get();
                        C48c c48cA0A = C273418w.A0A(c105174wg3.A01);
                        c48cA0A.CkB(AbstractC462821t.A01((C462721s) C273418w.A0D(c105174wg3.A02), C1DM.A5W), C273418w.A00(c105174wg3.A00));
                        c48cA0A.commitImmediately();
                        C105174wg c105174wg4 = (C105174wg) c0m4.get();
                        C0M4 c0m45 = c105174wg4.A01.A00;
                        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m45);
                        C0M4 c0m46 = c105174wg4.A02.A00;
                        int iAtr = fbSharedPreferencesA0R.Atr(AbstractC462821t.A01((C462721s) c0m46.get(), c28061Ce), 0);
                        C48c c48cA0U = C18P.A0U(c0m45);
                        c48cA0U.Ck8(AbstractC462821t.A01((C462721s) c0m46.get(), c28061Ce), iAtr + 1);
                        c48cA0U.commitImmediately();
                        C206829rR c206829rR2 = (C206829rR) C273418w.A0D(encryptedBackupsAutoRestoreStartupJob.A03);
                        C0M4 c0m47 = c206829rR2.A01.A00;
                        long jGenerateNewFlowId = ((UserFlowLogger) c0m47.get()).generateNewFlowId(231356092);
                        Long lValueOf = Long.valueOf(jGenerateNewFlowId);
                        c206829rR2.A00 = lValueOf;
                        if (lValueOf != null) {
                            C18O.A1I((UserFlowLogger) c0m47.get(), "startup_job", jGenerateNewFlowId, false);
                        }
                        this.A00 = 1;
                        C21y c21y = (C21y) C273418w.A0D(encryptedBackupsAutoRestoreStartupJob.A09);
                        C21y.A04(c21y);
                        InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) c21y.A0G.getValue();
                        if (C24750yX.areEqual(interfaceC89114Dn, AnonymousClass222.A00) || C24750yX.areEqual(interfaceC89114Dn, C28107DMd.A00) || C24750yX.areEqual(interfaceC89114Dn, C28106DMc.A00)) {
                            objA002 = EnumC105244wp.A0M;
                        } else if ((interfaceC89114Dn instanceof C463522c) && AnonymousClass001.A1U(((C463522c) interfaceC89114Dn).A00)) {
                            objA002 = EnumC105244wp.A0Q;
                        } else if (((C462121l) C273418w.A0D(encryptedBackupsAutoRestoreStartupJob.A04)).A01() != C21n.A03) {
                            objA002 = EnumC105244wp.A0G;
                        } else if (!C18N.A1V(c1do, ((AnonymousClass223) c0m42.get()).A06(), 2342158735832197186L)) {
                            objA002 = EnumC105244wp.A0N;
                        }
                        if (objA002 == c0ay3) {
                            return c0ay3;
                        }
                    }
                    return C0Es.A00;
                }
                if (i6 != 1) {
                    if (i6 != 2) {
                        C0AX.A01(objA002);
                        if (objA002 == EnumC105244wp.A02) {
                            c206829rR = (C206829rR) C273418w.A0D(((EncryptedBackupsAutoRestoreStartupJob) this.A01).A03);
                            string = objA002.toString();
                            num = C0RG.A01;
                            C24750yX.A0G(string, 1);
                            C24750yX.A0G(num, 2);
                            l2 = c206829rR.A00;
                            if (l2 != null) {
                                long jLongValue = l2.longValue();
                                C0M4 c0m48 = c206829rR.A01.A00;
                                ((UserFlowLogger) c0m48.get()).flowMarkPoint(jLongValue, string);
                                ((UserFlowLogger) c0m48.get()).flowAnnotateWithCrucialData(jLongValue, "RESTORE_TYPE", num.intValue() != 0 ? "AUTO_BACKUP" : "BLOCK_STORE");
                                ((UserFlowLogger) c0m48.get()).flowEndSuccess(jLongValue);
                                c206829rR.A00 = null;
                            }
                            return C0Es.A00;
                        }
                        C206829rR c206829rR3 = (C206829rR) C273418w.A0D(((EncryptedBackupsAutoRestoreStartupJob) this.A01).A03);
                        C24750yX.A0G(objA002, 1);
                        l = c206829rR3.A00;
                        if (l != null) {
                            long jLongValue2 = l.longValue();
                            C0M4 c0m49 = c206829rR3.A01.A00;
                            UserFlowLogger userFlowLogger = (UserFlowLogger) c0m49.get();
                            String string2 = objA002.toString();
                            userFlowLogger.flowMarkPoint(jLongValue2, string2);
                            ((UserFlowLogger) c0m49.get()).flowEndFail(jLongValue2, string2, null);
                            c206829rR3.A00 = null;
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA002);
                    if (objA002 != EnumC105244wp.A03) {
                        c206829rR = (C206829rR) C273418w.A0D(((EncryptedBackupsAutoRestoreStartupJob) this.A01).A03);
                        string = objA002.toString();
                        num = C0RG.A00;
                        C24750yX.A0G(string, 1);
                        C24750yX.A0G(num, 2);
                        l2 = c206829rR.A00;
                        if (l2 != null) {
                        }
                        return C0Es.A00;
                    }
                    if (objA002 != EnumC105244wp.A0J) {
                        EncryptedBackupsAutoRestoreStartupJob encryptedBackupsAutoRestoreStartupJob2 = (EncryptedBackupsAutoRestoreStartupJob) this.A01;
                        C206829rR c206829rR4 = (C206829rR) C273418w.A0D(encryptedBackupsAutoRestoreStartupJob2.A03);
                        String string3 = objA002.toString();
                        C24750yX.A0G(string3, 0);
                        Long l3 = c206829rR4.A00;
                        if (l3 != null) {
                            AbstractC93744aC.A0O(c206829rR4.A01).flowMarkPoint(l3.longValue(), string3);
                        }
                        this.A00 = 3;
                        objA002 = encryptedBackupsAutoRestoreStartupJob2.A00(this);
                        if (objA002 == c0ay3) {
                            return c0ay3;
                        }
                        if (objA002 == EnumC105244wp.A02) {
                        }
                    }
                    C206829rR c206829rR32 = (C206829rR) C273418w.A0D(((EncryptedBackupsAutoRestoreStartupJob) this.A01).A03);
                    C24750yX.A0G(objA002, 1);
                    l = c206829rR32.A00;
                    if (l != null) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                if (objA002 == EnumC105244wp.A04) {
                    EncryptedBackupsAutoRestoreStartupJob encryptedBackupsAutoRestoreStartupJob3 = (EncryptedBackupsAutoRestoreStartupJob) this.A01;
                    this.A00 = 2;
                    objA002 = encryptedBackupsAutoRestoreStartupJob3.A01(this);
                    if (objA002 == c0ay3) {
                        return c0ay3;
                    }
                    if (objA002 != EnumC105244wp.A03) {
                    }
                }
                C206829rR c206829rR322 = (C206829rR) C273418w.A0D(((EncryptedBackupsAutoRestoreStartupJob) this.A01).A03);
                C24750yX.A0G(objA002, 1);
                l = c206829rR322.A00;
                if (l != null) {
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                InfiniteRetroactiveBackupsStartupJob infiniteRetroactiveBackupsStartupJob = (InfiniteRetroactiveBackupsStartupJob) this.A01;
                this.A00 = 1;
                objA00 = infiniteRetroactiveBackupsStartupJob.A00(this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 9:
                C0AY c0ay4 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA002);
                    C22I c22iA06 = ((C22A) ((EbIrbBackupProgressApi) this.A01).A03.A00.get()).A06();
                    this.A00 = 1;
                    objA002 = CompletableFutureExtensionsKt.A01(c22iA06, this);
                    if (objA002 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                }
                CP8 cp8 = (CP8) objA002;
                if (cp8 instanceof C93844aN) {
                    int iIntValue = ((Number) ((C93844aN) cp8).A00).intValue();
                    EbIrbBackupProgressApi ebIrbBackupProgressApi = (EbIrbBackupProgressApi) this.A01;
                    if (EbIrbBackupProgressApi.A00(ebIrbBackupProgressApi) < iIntValue) {
                        ebIrbBackupProgressApi.A05(iIntValue);
                    }
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1282161z c1282161z = (C1282161z) this.A01;
                ThreadKey threadKey = c1282161z.A02;
                linkedHashMap.put("client_context_id", String.valueOf(threadKey.A0x()));
                C0G7 c0g7A00 = AbstractC81153pm.A00(new C22496Ama(49, AbstractC33121bL.A08(threadKey), c1282161z, linkedHashMap), C5U8.A00);
                C187378rg c187378rg = new C187378rg(c1282161z, 3);
                this.A00 = 1;
                objA00 = c0g7A00.collect(c187378rg, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                MutationEngineImpl mutationEngineImpl = (MutationEngineImpl) ((MutationEngineAppStartJob) this.A01).A00.A00.get();
                this.A00 = 1;
                objA00 = mutationEngineImpl.A01(this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                DefaultMutationEngineQueue defaultMutationEngineQueue = (DefaultMutationEngineQueue) this.A01;
                this.A00 = 1;
                objA00 = defaultMutationEngineQueue.A03(this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                defaultMutationEngineScheduler = (DefaultMutationEngineScheduler) this.A01;
                this.A00 = 1;
                c0os = defaultMutationEngineScheduler.A01.A03;
                i = StringTreeSet.OFFSET_BASE_ENCODING;
                objA00 = c0os.collect(new C22412AlC(defaultMutationEngineScheduler, i), this);
                if (objA00 != c0ay) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                defaultMutationEngineScheduler = (DefaultMutationEngineScheduler) this.A01;
                this.A00 = 1;
                DefaultMutationEngineQueue defaultMutationEngineQueue2 = defaultMutationEngineScheduler.A01;
                c0os = new C0OS(new C8q5(defaultMutationEngineQueue2, null, 12), defaultMutationEngineQueue2.A05);
                i = 128;
                objA00 = c0os.collect(new C22412AlC(defaultMutationEngineScheduler, i), this);
                if (objA00 != c0ay) {
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 15:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                C6V3 c6v3 = (C6V3) this.A01;
                Set set = C6V3.A0N;
                C0WC c0wc2 = ((C50962Nh) c6v3.A0F.A00.get()).A00;
                C187378rg c187378rg2 = new C187378rg(c6v3, 4);
                this.A00 = 1;
                objA00 = c0wc2.collect(new C187218rP(c187378rg2, c6v3, 4), this);
                if (objA00 != c0ay) {
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 16:
                C0AY c0ay5 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(objA002);
                    C119805kq c119805kq = (C119805kq) this.A01;
                    FbUserSession fbUserSession = c119805kq.A01;
                    C48c c48cEdit = ((FbSharedPreferences) c119805kq.A02.A00.get()).edit();
                    c48cEdit.Co4(C28061Ce.A01.A03(C1DM.A5H, ((FbUserSessionImpl) fbUserSession).A02));
                    c48cEdit.commit();
                    MailboxFutureImpl mailboxFutureImplA00 = ((C123625ru) AbstractC29061Hl.A06(fbUserSession, 98356)).A00(((C48272Au) C272118f.A01(68574)).A00("631623624109513"));
                    this.A00 = 1;
                    objA002 = C2C2.A00(mailboxFutureImplA00, this);
                    if (objA002 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                }
                ECS ecs = (ECS) ((MailboxNullable) objA002).value;
                if (ecs != null && ecs.mResultSet.getCount() > 0) {
                    return A00(ecs, this);
                }
                return C0Es.A00;
            case 17:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                InterfaceC880948m interfaceC880948m2 = (InterfaceC880948m) this.A01;
                this.A00 = 1;
                objA00 = interfaceC880948m2.Bcs(this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 18:
                C0AY c0ay6 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objA002);
                    C1282061y c1282061y = (C1282061y) this.A01;
                    C0WF c0wf = c1282061y.A01.A05;
                    C187378rg c187378rg3 = new C187378rg(c1282061y, 7);
                    this.A00 = 1;
                    if (c0wf.collect(c187378rg3, this) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                }
                throw new C20440pp();
            default:
                C0AY c0ay7 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(objA002);
                    C130036Ac c130036Ac = (C130036Ac) this.A01;
                    C0WC c0wc3 = c130036Ac.A01;
                    C187378rg c187378rg4 = new C187378rg(c130036Ac, 8);
                    this.A00 = 1;
                    if (c0wc3.collect(c187378rg4, this) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                }
                throw new C20440pp();
        }
    }
}
