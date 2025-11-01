package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.46i */
/* loaded from: classes3.dex */
public final class C876846i implements CallerContextable {
    public static final CallerContext A0M = CallerContext.A08(C876846i.class, "notifications");
    public static final String __redex_internal_original_name = "MessagingNotificationUtil";
    public final Context A01;
    public final Resources A02;
    public final C1ZI A0J;
    public final C0M4 A06 = new C271818c(66011);
    public final C0M4 A0A = new C271918d(FbInjector.A00(), 99300);
    public final C51182Of A0K = (C51182Of) C272118f.A01(16782);
    public final C0M4 A07 = new C271918d(65947);
    public final C83343tv A0C = (C83343tv) C272118f.A01(32879);
    public final C4KU A04 = (C4KU) C272118f.A01(32821);
    public final C2DT A05 = (C2DT) C272118f.A01(32785);
    public final C53762aQ A0D = (C53762aQ) AbstractC272018e.A05(65553);
    public final C5EP A0L = (C5EP) C272118f.A01(49258);
    public final C02P A03 = (C02P) C272118f.A01(131141);
    public final C0M4 A0E = new C271818c(67425);
    public final C0M4 A08 = new C271818c(65727);
    public final C0M4 A0F = new C271818c(16414);
    public final C0M4 A0B = new C271818c(114927);
    public final C0M4 A0H = new C271918d(FbInjector.A00(), 98741);
    public final C0M4 A0G = new C271818c(16710);
    public final C0M4 A0I = new C271918d(FbInjector.A00(), 69044);
    public RunnableC126425xF A00 = null;
    public final C0M4 A09 = new C271818c(81983);

    public C876846i() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A02 = contextA00.getResources();
        this.A0J = ((C1ZH) C272118f.A01(16645)).A00("notification_instance");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0062 A[PHI: r8
      0x0062: PHI (r8v1 int) = (r8v0 int), (r8v3 int) binds: [B:33:0x000e, B:41:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4AG A00(C2CD c2cd, C4ZN c4zn, C876846i c876846i, InterfaceC78183kB interfaceC78183kB, int i, int i2, boolean z) {
        int iBJu;
        if (c2cd != null) {
            C2F8 c2f8A02 = C2F8.A02(c2cd);
            C4ZN c4zn2 = c4zn;
            if (c4zn == null) {
                int iMax = Math.max(i2, i);
                if (interfaceC78183kB == null) {
                    iBJu = 0;
                    C126515xW c126515xW = new C126515xW();
                    c126515xW.A01 = iMax;
                    c126515xW.A00 = i;
                    c126515xW.A02 = iBJu;
                    c126515xW.A03 = new L7M(AbstractC10760Rg.A0s("", "-", "-", iMax, i, iBJu));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4zn2 = c126515xW;
                } else {
                    i = interfaceC78183kB.BJY() == EnumC51172Oe.A0c ? -1 : 0;
                    interfaceC78183kB.BJY();
                    Uri uri = c2cd.A05;
                    Uri uri2 = C0CP.A00;
                    if ("res".equals(uri == null ? null : uri.getScheme())) {
                        iBJu = interfaceC78183kB.BJu();
                    }
                    C126515xW c126515xW2 = new C126515xW();
                    c126515xW2.A01 = iMax;
                    c126515xW2.A00 = i;
                    c126515xW2.A02 = iBJu;
                    c126515xW2.A03 = new L7M(AbstractC10760Rg.A0s("", "-", "-", iMax, i, iBJu));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4zn2 = c126515xW2;
                }
            }
            c2f8A02.A0C = c4zn2;
            C2CD c2cdA04 = c2f8A02.A04();
            C2DT c2dt = c876846i.A05;
            CallerContext callerContext = A0M;
            if (!z) {
                return c2dt.A09(c2cdA04, callerContext);
            }
            c2dt.A0B(c2cdA04, callerContext);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:
    
        if (r9 != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4AG A01(ParticipantInfo participantInfo, InterfaceC44449Kwr interfaceC44449Kwr, C876846i c876846i, boolean z) throws Resources.NotFoundException {
        C4AG c4agA00 = null;
        if (!C02P.A0D.equals(c876846i.A03) && participantInfo != null) {
            UserKey userKey = participantInfo.A0G;
            if (userKey.type == EnumC27841Bf.FACEBOOK) {
                Resources resources = c876846i.A02;
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_large_icon_height);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.notification_large_icon_width);
                c4agA00 = A00(C2CD.A00(c876846i.A0K.A03(C53512a1.A02(userKey), dimensionPixelSize2, dimensionPixelSize)), null, c876846i, null, dimensionPixelSize2, dimensionPixelSize, z);
                if (interfaceC44449Kwr != null) {
                    if (c4agA00 != null) {
                        c4agA00.DDv(new C36764Hcu(interfaceC44449Kwr, c876846i, 1), C1E5.A01);
                    }
                    interfaceC44449Kwr.Bru();
                    return c4agA00;
                }
                return c4agA00;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A02(FbUserSession fbUserSession, ParticipantInfo participantInfo, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC44449Kwr interfaceC44449Kwr, C876846i c876846i) throws Resources.NotFoundException {
        if ((threadKey == null && participantInfo != null) || (threadSummary == null && (threadSummary = c876846i.A06(fbUserSession, threadKey)) == null)) {
            A01(participantInfo, interfaceC44449Kwr, c876846i, false);
            return;
        }
        InterfaceC78183kB interfaceC78183kBA0P = ((C36571hz) C1C7.A04(((C19p) c876846i.A06.get()).A02(), 16670)).A0P(threadSummary);
        int iB2h = interfaceC78183kBA0P.B2h();
        Resources resources = c876846i.A02;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_large_icon_height);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.notification_large_icon_width);
        if (iB2h <= 1) {
            C4AG c4agA00 = A00(C2CD.A00(interfaceC78183kBA0P.B2h() > 0 ? (Uri) interfaceC78183kBA0P.BMH(dimensionPixelSize2, dimensionPixelSize).get(0) : interfaceC78183kBA0P.Anu(0, dimensionPixelSize2, dimensionPixelSize)), new C63H(), c876846i, interfaceC78183kBA0P, dimensionPixelSize2, dimensionPixelSize, false);
            if (c4agA00 != null) {
                c4agA00.DDv(new C36764Hcu(interfaceC44449Kwr, c876846i, 1), C1E5.A01);
                return;
            } else {
                interfaceC44449Kwr.Bru();
                return;
            }
        }
        C4AG[] c4agArr = new C4AG[interfaceC78183kBA0P.B2h()];
        ImmutableList immutableListBMH = interfaceC78183kBA0P.BMH(dimensionPixelSize2, dimensionPixelSize);
        for (int i = 0; i < immutableListBMH.size(); i++) {
            C4AG c4agA002 = A00(C2CD.A00((Uri) immutableListBMH.get(i)), null, c876846i, null, dimensionPixelSize2, dimensionPixelSize, false);
            if (c4agA002 != null) {
                c4agArr[i] = c4agA002;
            }
        }
        C112755Qd.A01(c4agArr).DDv(new C37846Hyl(fbUserSession, interfaceC44449Kwr, c876846i, dimensionPixelSize2), C1E5.A01);
    }

    public Bitmap A03(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl) {
        Drawable drawableA0B = ((C45761zk) this.A0G.get()).A0B(enumC34131dQ, enumC45771zl, ((MigColorScheme) this.A0I.get()).B7P());
        try {
            C2D2 c2d2A03 = this.A04.A03(drawableA0B.getIntrinsicWidth(), drawableA0B.getIntrinsicHeight());
            Canvas canvas = new Canvas();
            canvas.setBitmap((Bitmap) c2d2A03.A09());
            drawableA0B.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawableA0B.draw(canvas);
            return (Bitmap) c2d2A03.A09();
        } catch (AbstractC43269Kby | OutOfMemoryError e) {
            C18960nH.A0H(__redex_internal_original_name, "drawableToBitmap error", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MessagesCollection A04(FbUserSession fbUserSession, ThreadKey threadKey, int i) {
        boolean z;
        FetchThreadResult fetchThreadResult;
        int i2 = i;
        if (!AbstractC126385xA.A00()) {
            z = C02P.A0D.equals(this.A03);
        }
        if (z) {
            return null;
        }
        Bundle bundleA0G = C18N.A0G();
        if (i2 <= 20) {
            i2 = 20;
        }
        bundleA0G.putParcelable(C18M.A00(186), new FetchThreadParams(EnumC28211Dd.A03, null, ThreadCriteria.A02.A00(threadKey), null, i2, 0L, true, false, false, false, false));
        C1EZ c1ezA04 = ((BlueServiceOperationFactory) this.A07.get()).newInstance("fetch_thread", bundleA0G, CallerContext.A06(C876846i.class), fbUserSession).A04();
        if (((InterfaceC36387HQm) C1C7.A04(((C19p) this.A06.get()).A02(), 98369)).BYu()) {
            C18N.A0I(this.A08).DBR(__redex_internal_original_name, "waiting for blue service while holding messaging lock");
        }
        OperationResult operationResult = (OperationResult) AbstractC85763z2.A00(c1ezA04);
        if (operationResult == null || (fetchThreadResult = (FetchThreadResult) operationResult.A0A()) == null) {
            return null;
        }
        return fetchThreadResult.A03;
    }

    public ParticipantInfo A05(FbUserSession fbUserSession, Message message) {
        C1C7.A04(((C19p) this.A06.get()).A02(), 16774);
        return C2NJ.A00(message, A06(fbUserSession, message.A0V));
    }

    @Deprecated
    public ThreadSummary A06(FbUserSession fbUserSession, ThreadKey threadKey) {
        FetchThreadResult fetchThreadResult;
        if (threadKey == null || AbstractC126385xA.A00()) {
            return null;
        }
        this.A09.get();
        if (((Boolean) AbstractC272018e.A05(98344)).booleanValue() && (threadKey.A1L() || threadKey.A18())) {
            C4UA c4ua = (C4UA) this.A0H.get();
            C24750yX.A0G(fbUserSession, 0);
            if (((C2AO) C273418w.A0D(c4ua.A02)).A09()) {
                InterfaceC76673fl interfaceC76673fl = c4ua.A00.A00.A00;
                if (AbstractC272018e.A09(interfaceC76673fl, 98345) != null) {
                    try {
                        C58462jc c58462jc = (C58462jc) ((C34443GSd) C1C7.A03(interfaceC76673fl, fbUserSession, 100323)).A0B((ViewerContext) AbstractC272018e.A09(interfaceC76673fl, 98345), C4UA.A03, null, true, false, new SingletonImmutableSet(threadKey), 0).get(Long.valueOf(threadKey.A0w()));
                        if (c58462jc != null) {
                            return ((GT3) C273418w.A0D(c4ua.A01)).A0A(fbUserSession, c58462jc, threadKey, null, null);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return null;
        }
        if ((threadKey.A19() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341607340383529L)) || ((C54182bI) this.A0E.get()).A00(threadKey)) {
            C113085Ry c113085RyA02 = ((C5Rw) this.A0A.get()).A02(threadKey);
            c113085RyA02.A01 = CallerContext.A0B(__redex_internal_original_name);
            C48402Bh c48402BhA00 = c113085RyA02.A00();
            if (!((InterfaceC36387HQm) C1C7.A04(fbUserSession, 98369)).BYu()) {
                return (ThreadSummary) AbstractC85763z2.A00(c48402BhA00);
            }
            C18N.A0I(this.A08).DBR(__redex_internal_original_name, "waiting for blue service while holding messaging lock");
            return null;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(C18M.A00(186), new FetchThreadParams(EnumC28211Dd.A03, null, ThreadCriteria.A02.A00(threadKey), null, 0, 0L, true, false, false, false, false));
        C1EZ c1ezA04 = ((BlueServiceOperationFactory) this.A07.get()).newInstance("fetch_thread", bundleA0G, CallerContext.A06(C876846i.class), fbUserSession).A04();
        if (((InterfaceC36387HQm) C1C7.A04(fbUserSession, 98369)).BYu()) {
            C18N.A0I(this.A08).DBR(__redex_internal_original_name, "waiting for blue service while holding messaging lock");
        } else {
            OperationResult operationResult = (OperationResult) AbstractC85763z2.A00(c1ezA04);
            if (operationResult != null && (fetchThreadResult = (FetchThreadResult) operationResult.A0A()) != null) {
                return fetchThreadResult.A05;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A07(FbUserSession fbUserSession, NewMessageNotification newMessageNotification) {
        RunnableC126425xF runnableC126425xF;
        boolean z;
        RunnableC126425xF runnableC126425xF2 = this.A00;
        if (runnableC126425xF2 != null) {
            synchronized (runnableC126425xF2) {
                try {
                    List list = runnableC126425xF2.A00;
                    if (list != null) {
                        z = list.add(newMessageNotification);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z) {
                runnableC126425xF = new RunnableC126425xF(fbUserSession, this);
                this.A00 = runnableC126425xF;
                synchronized (runnableC126425xF) {
                    try {
                        List list2 = runnableC126425xF.A00;
                        if (list2 != null) {
                            list2.add(newMessageNotification);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ((ExecutorService) this.A0F.get()).execute(this.A00);
            }
        } else {
            runnableC126425xF = new RunnableC126425xF(fbUserSession, this);
            this.A00 = runnableC126425xF;
            synchronized (runnableC126425xF) {
            }
        }
    }

    public void A08(FbUserSession fbUserSession, InterfaceC164737mg interfaceC164737mg, InterfaceC44449Kwr interfaceC44449Kwr) {
        C02M.A05("NotifUtil.getThreadBitmapFresco", 809706508);
        try {
            Message messageAz3 = interfaceC164737mg.Az3();
            A02(fbUserSession, A05(fbUserSession, messageAz3), messageAz3.A0V, null, interfaceC44449Kwr, this);
            C02M.A00(-1821176190);
        } catch (Throwable th) {
            C02M.A00(-806562213);
            throw th;
        }
    }

    public void A09(InterfaceC44449Kwr interfaceC44449Kwr, String str) {
        C2CD c2cdA01 = C2CD.A01(str);
        Resources resources = this.A02;
        C4AG c4agA00 = A00(c2cdA01, null, this, null, resources.getDimensionPixelSize(R.dimen.notification_large_icon_width), resources.getDimensionPixelSize(R.dimen.notification_large_icon_height), false);
        if (c4agA00 != null) {
            c4agA00.DDv(new C36764Hcu(interfaceC44449Kwr, this, 1), C1E5.A01);
        } else {
            interfaceC44449Kwr.Bru();
        }
    }

    public void A0A(InterfaceC44449Kwr interfaceC44449Kwr, String str) throws Resources.NotFoundException {
        Resources resources = this.A02;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_large_icon_height);
        C4AG c4agA00 = A00(C2CD.A01(str), new C63H(), this, null, resources.getDimensionPixelSize(R.dimen.notification_large_icon_width), dimensionPixelSize, false);
        if (c4agA00 != null) {
            c4agA00.DDv(new C36764Hcu(interfaceC44449Kwr, this, 1), C1E5.A01);
        } else {
            interfaceC44449Kwr.Bru();
        }
    }

    public void A0B(InterfaceC44450Kws interfaceC44450Kws, List list, boolean z) throws Resources.NotFoundException {
        if (list.isEmpty()) {
            interfaceC44450Kws.Bw3(AnonymousClass001.A0t());
            return;
        }
        C4AG[] c4agArr = new C4AG[list.size()];
        Resources resources = this.A02;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_large_icon_height);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.notification_large_icon_width);
        for (int i = 0; i < list.size(); i++) {
            C4AG c4agA00 = A00(C2CD.A00(this.A0K.A03(C53512a1.A02((UserKey) list.get(i)), dimensionPixelSize2, dimensionPixelSize)), z ? new C63H() : null, this, null, dimensionPixelSize2, dimensionPixelSize, false);
            if (c4agA00 != null) {
                c4agArr[i] = c4agA00;
            }
        }
        C112755Qd.A01(c4agArr).DDv(new C36764Hcu(interfaceC44450Kws, this, 0), C1E5.A01);
    }
}
