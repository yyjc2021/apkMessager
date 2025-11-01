package p000X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LWF extends AbstractC36456HTr {
    public final FbUserSession A00;
    public final MSL A01;
    public final /* synthetic */ C5RF A02;

    public LWF(FbUserSession fbUserSession, MSL msl, C5RF c5rf) {
        this.A02 = c5rf;
        this.A00 = fbUserSession;
        this.A01 = msl;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000X.HTe, p000X.C4GX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C03(Activity activity) {
        C113995Wk c113995Wk;
        ThreadKey threadKey;
        WeakReference weakReference;
        C24750yX.A0G(activity, 0);
        C5RF c5rf = this.A02;
        FbUserSession fbUserSession = this.A00;
        MSL msl = this.A01;
        InterfaceC50553OYf interfaceC50553OYf = c5rf.A0C;
        if (interfaceC50553OYf.size() != 0) {
            MSL msl2 = c5rf.A01;
            if (msl2 != null) {
                boolean z = msl.A00 == msl2.A00;
                if (!z) {
                    c113995Wk = (C113995Wk) C273418w.A0D(c5rf.A0A);
                    threadKey = msl.A01;
                    if (!c113995Wk.A03(threadKey)) {
                        C24750yX.A0G(threadKey, 0);
                        if (interfaceC50553OYf.AA9().containsKey(threadKey.A0z())) {
                            c5rf.A0D.Cju(threadKey.A0z(), threadKey);
                            threadKey.A0z();
                        }
                        C5RF.A04(fbUserSession, msl, c5rf, null);
                        C46763MOt c46763MOtA00 = C5RF.A00(c5rf);
                        ThreadKey threadKey2 = msl.A01;
                        C2N6.A07(threadKey2, "threadKey");
                        C2N6.A07(threadKey2, "threadKey");
                        C48016Ms9 c48016Ms9 = c46763MOtA00.A00.A00;
                        C18N.A19();
                        C1YE c1ye = c48016Ms9.A01;
                        c1ye.A05(AbstractC93724aA.A00(173), "onBubbleDismissed");
                        c1ye.A00();
                    }
                } else if (msl2 != null && (weakReference = msl2.A02) != null && weakReference.get() == activity) {
                    if (activity.isChangingConfigurations()) {
                        MSL msl3 = c5rf.A01;
                        if (msl3 != null) {
                            msl3.A02 = null;
                        }
                    } else {
                        C5RF.A06(c5rf);
                        MSL msl4 = c5rf.A01;
                        if (msl4 != null) {
                            C5RF.A03(fbUserSession, msl4, c5rf);
                        }
                        c5rf.A01 = null;
                        c113995Wk = (C113995Wk) C273418w.A0D(c5rf.A0A);
                        threadKey = msl.A01;
                        if (!c113995Wk.A03(threadKey)) {
                        }
                    }
                }
            }
        }
        ((FbFragmentActivity) activity).Co8(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af A[Catch: all -> 0x00d7, TryCatch #4 {all -> 0x00d7, blocks: (B:18:0x00a9, B:20:0x00af, B:28:0x00cb, B:32:0x00d3, B:33:0x00d6, B:22:0x00ba, B:23:0x00c0, B:25:0x00c4, B:27:0x00c8, B:30:0x00d1), top: B:97:0x00a9, inners: #2 }] */
    @Override // p000X.HTe, p000X.C4GX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CVj(Activity activity) {
        C56332fO c56332fOA05;
        C48016Ms9 c48016Ms9;
        C1YE c1ye;
        InterfaceC50542OXs interfaceC50542OXs;
        Activity activity2;
        InterfaceC50542OXs interfaceC50542OXs2;
        InterfaceC50542OXs interfaceC50542OXs3;
        InterfaceC50542OXs interfaceC50542OXs4;
        C24750yX.A0G(activity, 0);
        C5RF c5rf = this.A02;
        FbUserSession fbUserSession = this.A00;
        MSL msl = this.A01;
        C5RF.A06(c5rf);
        msl.A02 = AbstractC93734aB.A1C(activity);
        MSL msl2 = c5rf.A01;
        if (msl2 == null) {
            ThreadKey threadKey = msl.A01;
            threadKey.A0z();
            C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(c5rf.A04);
            C24750yX.A0G(fbUserSession, 0);
            c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
            if (C0JZ.A00(c56332fOA05)) {
                c56332fOA05.A09(C112495Pa.A00(fbUserSession, threadKey, null), "thread");
                c56332fOA05.A0B(AbstractC93724aA.A00(307), 1L);
                C112495Pa.A04(c56332fOA05, c112495Pa, null, 1);
            }
            C5RF.A05(fbUserSession, c5rf, threadKey, "expand");
            if (activity instanceof C4CF) {
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(c5rf.A07);
                String strA0z = threadKey.A0z();
                C24750yX.A0C(strA0z);
                MessagingPerformanceLogger.A0J(messagingPerformanceLogger, strA0z, "bubbles");
            }
            C46763MOt c46763MOtA00 = C5RF.A00(c5rf);
            ThreadKey threadKey2 = msl.A01;
            C2N6.A07(threadKey2, "threadKey");
            WeakReference weakReference = msl.A02;
            C2N6.A07(threadKey2, "threadKey");
            c48016Ms9 = c46763MOtA00.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            c1ye = c48016Ms9.A01;
            c1ye.A05(AbstractC93724aA.A00(173), "onBubbleExpanded");
            try {
                if (C48016Ms9.A00(c48016Ms9)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.bubbles.bubblesstatelistener.threadlifecycle.ThreadLifecycleBubblesStateListener", "onBubbleExpanded");
                    ComponentCallbacks2 componentCallbacks2 = null;
                    if (weakReference != null) {
                        try {
                            try {
                                componentCallbacks2 = (Activity) weakReference.get();
                            } finally {
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if ((componentCallbacks2 instanceof InterfaceC50542OXs) && (interfaceC50542OXs = (InterfaceC50542OXs) componentCallbacks2) != null) {
                        interfaceC50542OXs.CZn();
                    }
                    C18P.A18(c1ye);
                }
            } finally {
            }
        } else if (msl.A00 == msl2.A00) {
            WeakReference weakReference2 = msl2.A02;
            if (weakReference2 == null) {
                msl.A01.A0z();
            } else if (weakReference2.get() == activity) {
                C5RF.A03(fbUserSession, msl, c5rf);
                ThreadKey threadKey3 = msl.A01;
                threadKey3.A0z();
                C112495Pa c112495Pa2 = (C112495Pa) C273418w.A0D(c5rf.A04);
                C24750yX.A0G(fbUserSession, 0);
                c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
                if (C0JZ.A00(c56332fOA05)) {
                }
                C5RF.A05(fbUserSession, c5rf, threadKey3, "expand");
                if (activity instanceof C4CF) {
                }
                C46763MOt c46763MOtA002 = C5RF.A00(c5rf);
                ThreadKey threadKey22 = msl.A01;
                C2N6.A07(threadKey22, "threadKey");
                WeakReference weakReference3 = msl.A02;
                C2N6.A07(threadKey22, "threadKey");
                c48016Ms9 = c46763MOtA002.A00.A00;
                AtomicInteger atomicIntegerA152 = C18N.A15();
                c1ye = c48016Ms9.A01;
                c1ye.A05(AbstractC93724aA.A00(173), "onBubbleExpanded");
                if (C48016Ms9.A00(c48016Ms9)) {
                }
            } else if (activity instanceof C4CF) {
                ThreadKey threadKey4 = msl.A01;
                threadKey4.A0z();
                ((C112495Pa) C273418w.A0D(c5rf.A04)).A05(fbUserSession, threadKey4, null);
            } else {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("navigate_to_%s", AnonymousClass001.A0X(activity));
                C24750yX.A0C(strLocaleSafe);
                ThreadKey threadKey5 = msl.A01;
                threadKey5.A0z();
                ((C112495Pa) C273418w.A0D(c5rf.A04)).A05(fbUserSession, threadKey5, strLocaleSafe);
            }
        } else {
            ThreadKey threadKey6 = msl2.A01;
            ThreadKey threadKey7 = msl.A01;
            threadKey6.A0z();
            threadKey7.A0z();
            C112495Pa c112495Pa3 = (C112495Pa) C273418w.A0D(c5rf.A04);
            C24750yX.A0G(fbUserSession, 0);
            C56332fO c56332fOA052 = C56332fO.A05(AbstractC93754aD.A0K());
            if (C0JZ.A00(c56332fOA052)) {
                c56332fOA052.A09(C112495Pa.A00(fbUserSession, threadKey7, null), "thread");
                c56332fOA052.A0D("threads", ImmutableList.m412of((Object) C112495Pa.A01(fbUserSession, threadKey7), (Object) C112495Pa.A01(fbUserSession, threadKey6)));
                c56332fOA052.A0B(AbstractC93724aA.A00(307), 2L);
                C112495Pa.A04(c56332fOA052, c112495Pa3, null, 11);
            }
            C5RF.A05(fbUserSession, c5rf, threadKey7, "switch");
            C46763MOt c46763MOtA003 = C5RF.A00(c5rf);
            ThreadKey threadKey8 = msl2.A01;
            C2N6.A07(threadKey8, "threadKey");
            WeakReference weakReference4 = msl2.A02;
            C2N6.A07(threadKey8, "threadKey");
            ThreadKey threadKey9 = msl.A01;
            C2N6.A07(threadKey9, "threadKey");
            WeakReference weakReference5 = msl.A02;
            C2N6.A07(threadKey9, "threadKey");
            C48016Ms9 c48016Ms92 = c46763MOtA003.A00.A00;
            AtomicInteger atomicIntegerA153 = C18N.A15();
            c1ye = c48016Ms92.A01;
            c1ye.A05(AbstractC93724aA.A00(173), "onBubbleSwitched");
            try {
                if (C48016Ms9.A00(c48016Ms92)) {
                    atomicIntegerA153.getAndIncrement();
                    c1ye.A04("messaging.bubbles.bubblesstatelistener.threadlifecycle.ThreadLifecycleBubblesStateListener", "onBubbleSwitched");
                    ComponentCallbacks2 componentCallbacks22 = null;
                    if (weakReference4 != null) {
                        try {
                            try {
                                componentCallbacks22 = (Activity) weakReference4.get();
                            } finally {
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    }
                    if ((componentCallbacks22 instanceof InterfaceC50542OXs) && (interfaceC50542OXs4 = (InterfaceC50542OXs) componentCallbacks22) != null) {
                        interfaceC50542OXs4.CZa();
                    }
                    ComponentCallbacks2 componentCallbacks23 = weakReference5 != null ? (Activity) weakReference5.get() : null;
                    if ((componentCallbacks23 instanceof InterfaceC50542OXs) && (interfaceC50542OXs3 = (InterfaceC50542OXs) componentCallbacks23) != null) {
                        interfaceC50542OXs3.CZn();
                    }
                    ComponentCallbacks2 componentCallbacks24 = weakReference5 != null ? (Activity) weakReference5.get() : null;
                    if ((componentCallbacks24 instanceof InterfaceC50542OXs) && (interfaceC50542OXs2 = (InterfaceC50542OXs) componentCallbacks24) != null) {
                        interfaceC50542OXs2.CZy();
                    }
                    C18P.A18(c1ye);
                }
                c1ye.A00();
                WeakReference weakReference6 = msl2.A02;
                if (weakReference6 != null && (activity2 = (Activity) weakReference6.get()) != null && (activity2 instanceof InterfaceC50415ORq)) {
                    activity2.finish();
                }
            } finally {
            }
        }
        ThreadKey threadKey10 = msl.A01;
        C24750yX.A0G(threadKey10, 1);
        MSL msl3 = new MSL();
        msl3.A00 = -1;
        msl3.A01 = threadKey10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        msl3.A00 = msl.A00;
        msl3.A02 = msl.A02;
        c5rf.A01 = msl3;
        c5rf.A0D.BUV(msl.A01.A0z());
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CWu(Activity activity) {
        WeakReference weakReference;
        C24750yX.A0G(activity, 0);
        C5RF c5rf = this.A02;
        FbUserSession fbUserSession = this.A00;
        MSL msl = this.A01;
        MSL msl2 = c5rf.A01;
        if (msl2 == null || (weakReference = msl2.A02) == null || weakReference.get() != activity || msl.A00 != msl2.A00) {
            return;
        }
        if (!activity.isChangingConfigurations()) {
            C5RF.A06(c5rf);
            c5rf.A02 = AbstractC93754aD.A0z(c5rf.A0B).schedule(new OBO(fbUserSession, c5rf), 2000L, TimeUnit.MILLISECONDS);
        } else {
            MSL msl3 = c5rf.A01;
            if (msl3 != null) {
                msl3.A02 = null;
            }
        }
    }
}
