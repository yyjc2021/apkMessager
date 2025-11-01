package com.facebook.messaging.notify.replyreminder.plugins.pushdatahandler.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl.C0168x2c063126;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl.C0169x862769ae;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl.MessengerE2EEMessageReminderProcessorImplementation;
import com.facebook.push.constants.PushProperty;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC272018e;
import p000X.AbstractC32610FRi;
import p000X.AbstractC38141kx;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.C0CT;
import p000X.C0FA;
import p000X.C1073052h;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C32726FaB;
import p000X.C33661FtP;
import p000X.C4GJ;
import p000X.C4H2;
import p000X.C5JT;
import p000X.C5Y9;
import p000X.ECI;
import p000X.EnumC126405xC;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessengerE2eeMessageReminderPushDataHandlerImpl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:130:0x0111 A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #4 {all -> 0x0176, blocks: (B:89:0x0074, B:91:0x0078, B:111:0x00e1, B:127:0x0108, B:124:0x00fc, B:141:0x016c, B:142:0x016f, B:128:0x010b, B:130:0x0111, B:134:0x015a, B:138:0x0161, B:131:0x0119, B:133:0x0127, B:136:0x015f, B:92:0x0084, B:94:0x0088, B:96:0x008e, B:110:0x00c3, B:113:0x00e7, B:114:0x00eb, B:112:0x00e4, B:97:0x0093, B:99:0x0099, B:101:0x009d, B:102:0x00a2, B:108:0x00bb, B:105:0x00a8, B:107:0x00b8, B:118:0x00f1, B:119:0x00f4, B:121:0x00f6, B:122:0x00fa), top: B:152:0x0074, inners: #0, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        FbUserSession fbUserSession = this.A01;
        C33661FtP c33661FtP = (C33661FtP) C1Y5.A00("com_facebook_messaging_notify_replyreminder_plugins_interfaces_replyreminderprocessor_MessengerE2EEMessageReminderProcessorInterfaceSpec", "All", new Object[]{fbUserSession});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A03, abstractC38141kx);
        String strA00 = C18M.A00(237);
        long jA03 = C0FA.A03(abstractC38141kx.A0G(strA00), Long.MAX_VALUE);
        if (C18N.A1X(C1073052h.A00((C1073052h) C273418w.A0D(this.A02)), 36323367352094907L)) {
            jA03 = C0FA.A03(abstractC38141kxA0h != null ? abstractC38141kxA0h.A0G(strA00) : null, Long.MAX_VALUE);
        }
        String strA0J = C0FA.A0J(abstractC38141kxA0h != null ? abstractC38141kxA0h.A0G("s_s_m") : null, null);
        Context context = this.A00;
        C32726FaB c32726FaB = c33661FtP.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c32726FaB.A03;
        c1ye.A05("messaging.notify.replyreminder.replyreminderprocessor.MessengerE2EEMessageReminderProcessorInterfaceSpec", "processNotification");
        try {
            if (c32726FaB.A04 != null) {
                if (c32726FaB.A04 != C1Y5.A03) {
                }
                c1ye.A00();
                return EnumC126405xC.A08;
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = c32726FaB.A03;
            c1ye2.A02("messaging.notify.replyreminder.replyreminderprocessor.impl.MessengerE2EEMessageReminderProcessorImplementation");
            try {
                try {
                    C4H2 c4h2 = c32726FaB.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.NotifyReplyreminderReplyreminderprocessorKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        int i3 = AbstractC32610FRi.A00;
                        if (i3 != i2 || (bool = AbstractC32610FRi.A01) == null) {
                            if (AbstractC32610FRi.A01 == null || i3 != i2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A03("messaging.notify.replyreminder.replyreminderprocessor.NotifyReplyreminderReplyreminderprocessorKillSwitch");
                                try {
                                    try {
                                        AbstractC32610FRi.A01 = true;
                                        AbstractC32610FRi.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye2.A01();
                                }
                            }
                            zBooleanValue = AbstractC32610FRi.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession2 = c32726FaB.A00;
                        C24750yX.A0G(fbUserSession2, 1);
                        MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation = new MessengerE2EEMessageReminderProcessorImplementation();
                        messengerE2EEMessageReminderProcessorImplementation.A00 = fbUserSession2;
                        messengerE2EEMessageReminderProcessorImplementation.A02 = C273518x.A00(100661);
                        messengerE2EEMessageReminderProcessorImplementation.A01 = C273318u.A00(100664);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c32726FaB.A02 = messengerE2EEMessageReminderProcessorImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c32726FaB.A04 = obj;
                    C18P.A17(c1ye2);
                    if (c32726FaB.A04 != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.notify.replyreminder.replyreminderprocessor.impl.MessengerE2EEMessageReminderProcessorImplementation", "processNotification");
                        try {
                            try {
                                MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation2 = c32726FaB.A02;
                                C24750yX.A0G(context, 0);
                                C24750yX.A0G(fbUserSession, 1);
                                String str = pushProperty.A0H;
                                if (str != null) {
                                    AbstractC42681u7.A02(null, new C0168x2c063126(CoroutineExceptionHandler.Key), new C0169x862769ae(context, (C5JT) AbstractC272018e.A05(100515), messengerE2EEMessageReminderProcessorImplementation2, pushProperty, new C5Y9((C4GJ) C1C7.A02(null, fbUserSession, 16585)), strA0J, str, ECI.A17(), null, jA03), AbstractC93754aD.A10(), 2);
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    c1ye.A00();
                    return EnumC126405xC.A08;
                } catch (Exception e3) {
                    c32726FaB.A04 = C1Y5.A03;
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }
}
