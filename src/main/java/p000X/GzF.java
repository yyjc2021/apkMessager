package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msyssdk.sdk.ThreadIdentifier;
import com.facebook.rtc.plugins.msys.messenger.MessengerMailboxPlugin;
import com.facebook.rtc.tab.viewdata.calllogs.api.CallLog;
import com.facebook.systrace.Systrace;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GzF implements HQM {
    public C32247F7y A00;
    public final PrivacyContext A06;
    public final Context A04 = C18N.A0D();
    public final C273418w A01 = C273518x.A00(68564);
    public final C34146G9g A03 = (C34146G9g) C272118f.A01(100256);
    public final C273418w A02 = C273318u.A00(67697);
    public final InterfaceC76223ei A05 = new C30260EFn(this, 19);

    public GzF() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(172978608322674L));
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A06 = privacyContextNewPrivacyContextNative;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CallLog A00(FbUserSession fbUserSession, GzF gzF, Boolean bool, String str, String str2, String str3, int i, int i2, int i3, int i4, long j, long j2) throws NumberFormatException {
        ThreadIdentifier.InternalProperties sDKThreadIdentifierObject;
        ThreadKey threadKeyA0M;
        String str4 = str2;
        Integer num = C0RG.A0C;
        if (i2 != 2) {
            num = C0RG.A01;
            if (i3 != 1) {
                num = C0RG.A00;
            }
        }
        boolean zA1P = AnonymousClass001.A1P(i4, 2);
        if (i == -2) {
            C112785Qg c112785Qg = (C112785Qg) C273418w.A0D(gzF.A01);
            C24750yX.A0G(str, 1);
            C273418w.A0G(c112785Qg.A00);
            sDKThreadIdentifierObject = ThreadIdentifier.getSDKThreadIdentifierObject(str);
            if (sDKThreadIdentifierObject != null) {
                throw AnonymousClass001.A0L("Invalid thread identifier string.");
            }
            int i5 = sDKThreadIdentifierObject.mailboxType;
            if (i5 == 0) {
                threadKeyA0M = ECH.A0M(sDKThreadIdentifierObject.idValue);
            } else {
                if (i5 != 4096) {
                    throw AnonymousClass001.A0L("Invalid mailbox type found in ThreadIdentifier.");
                }
                int i6 = sDKThreadIdentifierObject.idType;
                if (i6 == 0) {
                    threadKeyA0M = ThreadKey.A0F(Long.parseLong(sDKThreadIdentifierObject.idValue));
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0L("Invalid id type found in ThreadIdentifier.");
                    }
                    threadKeyA0M = ThreadKey.A01(Long.parseLong(sDKThreadIdentifierObject.idValue));
                }
            }
        } else if (i == -1 || i == 1) {
            String str5 = ((FbUserSessionImpl) fbUserSession).A00;
            C112785Qg c112785Qg2 = (C112785Qg) C273418w.A0D(gzF.A01);
            long j3 = Long.parseLong(str5);
            C24750yX.A0G(str, 1);
            C273418w.A0G(c112785Qg2.A00);
            ThreadIdentifier.InternalProperties sDKThreadIdentifierObject2 = ThreadIdentifier.getSDKThreadIdentifierObject(str);
            if (sDKThreadIdentifierObject2 == null) {
                throw AnonymousClass001.A0L("Invalid thread identifier string.");
            }
            int i7 = sDKThreadIdentifierObject2.mailboxType;
            if (i7 == 0) {
                threadKeyA0M = ThreadKey.A0N(Long.parseLong(sDKThreadIdentifierObject2.idValue), j3);
            } else {
                if (i7 != 4096) {
                    throw AnonymousClass001.A0L("Invalid mailbox type found in ThreadIdentifier.");
                }
                int i8 = sDKThreadIdentifierObject2.idType;
                if (i8 == 0) {
                    threadKeyA0M = ThreadKey.A0G(Long.parseLong(sDKThreadIdentifierObject2.idValue));
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0L("Invalid id type found in ThreadIdentifier.");
                    }
                    threadKeyA0M = ThreadKey.A02(Long.parseLong(sDKThreadIdentifierObject2.idValue));
                }
            }
        } else {
            if (i != 2) {
                throw AnonymousClass001.A0O();
            }
            C112785Qg c112785Qg3 = (C112785Qg) C273418w.A0D(gzF.A01);
            C24750yX.A0G(str, 1);
            C273418w.A0G(c112785Qg3.A00);
            sDKThreadIdentifierObject = ThreadIdentifier.getSDKThreadIdentifierObject(str);
            if (sDKThreadIdentifierObject != null) {
            }
        }
        if (str2 == null) {
            str4 = "";
        }
        return new CallLog(threadKeyA0M, num, str4, str3, null, null, C17700kr.A00, j, j2, zA1P, AbstractC22359AkK.A1X(bool));
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00b4 A[Catch: all -> 0x00da, TRY_LEAVE, TryCatch #4 {all -> 0x00da, blocks: (B:78:0x002c, B:80:0x0030, B:100:0x0084, B:116:0x00ab, B:113:0x009f, B:128:0x00d6, B:129:0x00d9, B:117:0x00ae, B:119:0x00b4, B:121:0x00c4, B:125:0x00cb, B:120:0x00bc, B:123:0x00c9, B:81:0x003c, B:83:0x0040, B:85:0x0046, B:99:0x007b, B:101:0x0087, B:103:0x008e, B:102:0x008c, B:86:0x004b, B:88:0x0051, B:90:0x0055, B:91:0x005a, B:97:0x0073, B:94:0x0060, B:96:0x0070, B:107:0x0094, B:108:0x0097, B:110:0x0099, B:111:0x009d), top: B:140:0x002c, inners: #3, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, GzF gzF) {
        long j;
        int i;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gzF.A00 == null) {
            C33692Ftu c33692Ftu = (C33692Ftu) C1Y5.A00("com_facebook_rtc_plugins_interfaces_msys_MailboxPluginInterfaceSpec", "All", new Object[]{fbUserSession, gzF.A04});
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C32769FbG c32769FbG = c33692Ftu.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye2 = c32769FbG.A03;
            String strA00 = C18M.A00(194);
            c1ye2.A05("rtc.msys.MailboxPluginInterfaceSpec", strA00);
            Object objA04 = null;
            try {
                if (c32769FbG.A05 != null) {
                    if (c32769FbG.A05 != C1Y5.A03) {
                    }
                    c1ye2.A00();
                    C24750yX.A0K(objA04, "null cannot be cast to non-null type com.facebook.msys.mca.MailboxProvider");
                    gzF.A00 = new C32247F7y((C4GJ) objA04);
                    return;
                }
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye = c32769FbG.A03;
                    c1ye.A02("rtc.msys.messenger.MessengerMailboxPlugin");
                    try {
                        C4H2 c4h2 = c32769FbG.A02;
                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.rtc.plugins.msys.MsysKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            int i3 = FSA.A00;
                            if (i3 != i2 || (bool = FSA.A01) == null) {
                                if (FSA.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A03("rtc.msys.MsysKillSwitch");
                                    try {
                                        try {
                                            FSA.A01 = true;
                                            FSA.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye.A01();
                                    }
                                }
                                zBooleanValue = FSA.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        } else {
                            zBooleanValue = boolBZU.booleanValue();
                        }
                        if (zBooleanValue) {
                            Context context = c32769FbG.A00;
                            MessengerMailboxPlugin messengerMailboxPlugin = new MessengerMailboxPlugin();
                            messengerMailboxPlugin.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c32769FbG.A04 = messengerMailboxPlugin;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c32769FbG.A05 = obj;
                        C18P.A17(c1ye);
                        if (c32769FbG.A05 != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("rtc.msys.messenger.MessengerMailboxPlugin", strA00);
                            try {
                                try {
                                    objA04 = C1C7.A04(c32769FbG.A01, 16585);
                                    C18P.A18(c1ye2);
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye2.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        }
                        c1ye2.A00();
                        C24750yX.A0K(objA04, "null cannot be cast to non-null type com.facebook.msys.mca.MailboxProvider");
                        gzF.A00 = new C32247F7y((C4GJ) objA04);
                        return;
                    } catch (Exception e3) {
                        c32769FbG.A05 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
                C0CT.A00(j, i);
                throw th;
            } catch (Throwable th3) {
                c1ye2.A00();
                throw th3;
            }
        }
    }

    @Override // p000X.HQM
    public void ANX(FbUserSession fbUserSession, List list) {
        A01(fbUserSession, this);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((ThreadKey) obj).A15()) {
                arrayListA0t.add(obj);
            } else {
                arrayListA0t2.add(obj);
            }
        }
        C32247F7y c32247F7y = this.A00;
        if (c32247F7y != null) {
            ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(AbstractC93744aC.A0n(ECF.A0m(it)));
            }
            ECr eCrA00 = ECr.A00(this, 116);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c32247F7y.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA00);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new EDN(4, mailboxFutureImplA06, c32247F7y, arrayListA1S), false);
        }
        C32247F7y c32247F7y2 = this.A00;
        if (c32247F7y2 != null) {
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t2);
            Iterator it2 = arrayListA0t2.iterator();
            while (it2.hasNext()) {
                arrayListA1S2.add(AbstractC93744aC.A0n(ECF.A0m(it2)));
            }
            ECr eCrA002 = ECr.A00(this, 117);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c32247F7y2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, eCrA002);
            if (EDN.A00(interfaceExecutorC879147rARm2, mailboxFutureImplA062, c32247F7y2, arrayListA1S2, 3)) {
                return;
            }
            mailboxFutureImplA062.cancel(false);
        }
    }

    @Override // p000X.HQM
    public ListenableFuture BLz(FbUserSession fbUserSession, ThreadKey threadKey) {
        A01(fbUserSession, this);
        C479529d c479529d = new C479529d();
        C32247F7y c32247F7y = this.A00;
        if (c32247F7y != null) {
            long jA0x = threadKey.A0x();
            ECr eCr = new ECr(c479529d.A00(HLK.A00, false, false), 119);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c32247F7y, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCr);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, C35681Gye.A00(c32247F7y, mailboxFutureImplA06, 5, jA0x), false);
        }
        return c479529d.A00;
    }

    @Override // p000X.HQM
    public void BiH(FbUserSession fbUserSession, ThreadKey threadKey) {
        long jA0x;
        PrivacyContext privacyContext;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        int i;
        A01(fbUserSession, this);
        ECr eCrA00 = ECr.A00(this, 118);
        boolean zA15 = threadKey.A15();
        C32247F7y c32247F7y = this.A00;
        if (zA15) {
            if (c32247F7y == null) {
                return;
            }
            jA0x = threadKey.A0x();
            privacyContext = this.A06;
            z = false;
            interfaceExecutorC879147rARm = c32247F7y.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA00);
            i = 2;
        } else {
            if (c32247F7y == null) {
                return;
            }
            jA0x = threadKey.A0x();
            privacyContext = this.A06;
            z = false;
            interfaceExecutorC879147rARm = c32247F7y.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA00);
            i = 1;
        }
        if (interfaceExecutorC879147rARm.CtE(new C35646Gwv(i, jA0x, privacyContext, c32247F7y, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(z);
    }
}
