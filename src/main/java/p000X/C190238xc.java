package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand.RaiseHandImplementation;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.rsys.raisehands.gen.RaiseHandModel;
import com.facebook.rsys.raisehands.gen.RaiseHandsApi;
import com.facebook.rsys.raisehands.gen.RaisedHandsQueuerModel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8xc */
/* loaded from: classes5.dex */
public final class C190238xc {
    public RaiseHandModel A00;
    public List A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final CopyOnWriteArraySet A0A;
    public final C4BO A0B;
    public final C4H8 A0C;

    public C190238xc(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A0A = new CopyOnWriteArraySet();
        this.A01 = C17700kr.A00;
        this.A09 = C273518x.A00(66855);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 69439);
        this.A08 = AbstractC165607oQ.A0T(fbUserSession);
        this.A07 = C273518x.A00(81989);
        this.A05 = C273518x.A00(81988);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A0C = new C90k(this, 3);
        this.A0B = new C188518uc(this, 9);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C190238xc c190238xc, AbstractC186988qx abstractC186988qx) {
        Long l;
        Long l2;
        C8MC c8mcA0p;
        C273418w c273418w = c190238xc.A07;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c273418w);
        C273418w c273418w2 = c190238xc.A05;
        C0M4 c0m4A0I2 = AbstractC165607oQ.A0I(c273418w2);
        RaiseHandModel raiseHandModel = (RaiseHandModel) AbstractC186988qx.A04(RaiseHandModel.CONVERTER, abstractC186988qx);
        if (raiseHandModel != null) {
            ArrayList arrayList = raiseHandModel.raisedHandsQueue;
            C24750yX.A0B(arrayList);
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                RaisedHandsQueuerModel raisedHandsQueuerModel = (RaisedHandsQueuerModel) it.next();
                String str = raisedHandsQueuerModel.userId;
                C24750yX.A0B(str);
                arrayListA1R.add(new C46114Lqg(raisedHandsQueuerModel.startTime, str, raisedHandsQueuerModel.isNewState));
            }
            c190238xc.A02 = raiseHandModel.isEnabled;
            boolean zAreEqual = C24750yX.areEqual(c190238xc.A01, arrayListA1R);
            c0m4A0I.get();
            arrayListA1R.size();
            c0m4A0I2.get();
            arrayListA1R.size();
            c190238xc.A01 = arrayListA1R;
            CopyOnWriteArraySet copyOnWriteArraySet = c190238xc.A0A;
            Iterator itA0z = C18N.A0z(copyOnWriteArraySet);
            while (itA0z.hasNext()) {
                AbstractC1929398j abstractC1929398j = (AbstractC1929398j) itA0z.next();
                boolean z = c190238xc.A02;
                if (abstractC1929398j instanceof C9RM) {
                    C9RM c9rm = (C9RM) abstractC1929398j;
                    if (3 - c9rm.f695$t == 0 && !z) {
                        ((EGE) ((RaiseHandImplementation) c9rm.A00).A08.getValue()).A02();
                    }
                } else {
                    C8GI.A0E(((C91j) abstractC1929398j).A00);
                }
            }
            if (c190238xc.A02) {
                for (C46114Lqg c46114Lqg : c190238xc.A01) {
                    if (c46114Lqg.A02) {
                        String str2 = c46114Lqg.A01;
                        Iterator itA0z2 = C18N.A0z(copyOnWriteArraySet);
                        while (itA0z2.hasNext()) {
                            AbstractC1929398j abstractC1929398j2 = (AbstractC1929398j) itA0z2.next();
                            if (abstractC1929398j2 instanceof C9RM) {
                                C9RM c9rm2 = (C9RM) abstractC1929398j2;
                                if (3 - c9rm2.f695$t == 0) {
                                    C24750yX.A0G(str2, 0);
                                    RaiseHandImplementation raiseHandImplementation = (RaiseHandImplementation) c9rm2.A00;
                                    if (((C190238xc) C273418w.A0D(raiseHandImplementation.A03)).A02 && (c8mcA0p = AbstractC165637oT.A0p(raiseHandImplementation.A04, str2)) != null) {
                                        if (!C24750yX.areEqual(((FbUserSessionImpl) raiseHandImplementation.A01).A00, str2) || str2.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                                            AbstractC93754aD.A0I(raiseHandImplementation.A06).post(new RunnableC21622ATu(raiseHandImplementation, c8mcA0p, str2));
                                        } else {
                                            AbstractC165637oT.A0n().A04(AbstractC165627oS.A0l(raiseHandImplementation.A05).A01, "RAISE_HAND_TOP_NOTIFICATION_SHOWN", "CALL_UI");
                                            C8KB c8kb = ((AbstractC199529br) raiseHandImplementation).A00;
                                            if (c8kb != null) {
                                                C8KB.A02(c8kb, C9Z8.A10, C18N.A0t(raiseHandImplementation.A00, 2132032203), str2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                RaiseHandModel raiseHandModel2 = c190238xc.A00;
                if (raiseHandModel2 != null) {
                    boolean z2 = true;
                    if (raiseHandModel2.lowerHandReminderState != 1) {
                        z2 = true;
                        if (raiseHandModel.lowerHandReminderState == 1 && C18N.A1X(C273418w.A09(c190238xc.A09), 36314575555600960L)) {
                            Iterator itA0z3 = C18N.A0z(copyOnWriteArraySet);
                            while (itA0z3.hasNext()) {
                                AbstractC1929398j abstractC1929398j3 = (AbstractC1929398j) itA0z3.next();
                                if (abstractC1929398j3 instanceof C9RM) {
                                    C9RM c9rm3 = (C9RM) abstractC1929398j3;
                                    if (3 - c9rm3.f695$t == 0) {
                                        RaiseHandImplementation raiseHandImplementation2 = (RaiseHandImplementation) c9rm3.A00;
                                        C209419xX c209419xX = (C209419xX) C273418w.A0D(raiseHandImplementation2.A02);
                                        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c209419xX.A02);
                                        long jGenerateNewFlowId = userFlowLoggerA0O.generateNewFlowId(989469975);
                                        C18O.A1I(userFlowLoggerA0O, "lower_hand_reminder", jGenerateNewFlowId, true);
                                        c209419xX.A04 = Long.valueOf(jGenerateNewFlowId);
                                        C8KB c8kb2 = ((AbstractC199529br) raiseHandImplementation2).A00;
                                        if (c8kb2 != null) {
                                            C9Z8 c9z8 = C9Z8.A0b;
                                            Context context = raiseHandImplementation2.A00;
                                            c8kb2.A03(new C194939Hi(null, null, null, EnumC45771zl.SIZE_32, new C209299xJ(A8B.A00(raiseHandImplementation2, 61), C18N.A0t(context, 2132032200)), null, c9z8, C18N.A0t(context, 2132032201), null, C17700kr.A00, 0, 0, 10000L, false));
                                        }
                                    }
                                }
                            }
                            C0M4 c0m4 = c190238xc.A06.A00;
                            C209419xX c209419xX2 = (C209419xX) c0m4.get();
                            UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c209419xX2.A02);
                            long jGenerateNewFlowId2 = userFlowLoggerA0O2.generateNewFlowId(989469975);
                            C18O.A1I(userFlowLoggerA0O2, "lower_hand_reminder", jGenerateNewFlowId2, true);
                            c209419xX2.A04 = Long.valueOf(jGenerateNewFlowId2);
                            ((RaiseHandsApi) AbstractC272018e.A05(66762)).dismissLowerHandReminder();
                            C209419xX c209419xX3 = (C209419xX) c0m4.get();
                            Long l3 = c209419xX3.A04;
                            if (l3 != null) {
                                AbstractC93744aC.A0O(c209419xX3.A02).flowEndSuccess(l3.longValue());
                            }
                            c209419xX3.A04 = null;
                        }
                    }
                    if (!zAreEqual) {
                        Iterator itA0z4 = C18N.A0z(copyOnWriteArraySet);
                        while (itA0z4.hasNext()) {
                            ((AbstractC1929398j) itA0z4.next()).A00();
                        }
                    }
                    RaiseHandModel raiseHandModel3 = c190238xc.A00;
                    if (raiseHandModel3 != null) {
                        boolean z3 = raiseHandModel3.isRaised;
                        if (z3) {
                            if (z3 == z2 && !raiseHandModel.isRaised) {
                                C209419xX c209419xX4 = (C209419xX) C273418w.A0D(c190238xc.A06);
                                if (!((C189728wg) C273418w.A0D(c209419xX4.A01)).A01(c209419xX4.A00) && (l = c209419xX4.A03) != null) {
                                    AbstractC93744aC.A0O(c209419xX4.A02).flowEndSuccess(l.longValue());
                                }
                                c209419xX4.A03 = null;
                                c273418w = c273418w2;
                                C273418w.A0G(c273418w);
                            }
                        } else if (raiseHandModel.isRaised) {
                            C209419xX c209419xX5 = (C209419xX) C273418w.A0D(c190238xc.A06);
                            if (((C189728wg) C273418w.A0D(c209419xX5.A01)).A01(c209419xX5.A00) && (l2 = c209419xX5.A05) != null) {
                                AbstractC93744aC.A0O(c209419xX5.A02).flowEndSuccess(l2.longValue());
                            }
                            C273418w.A0G(c273418w);
                        }
                    }
                }
            } else {
                c0m4A0I.get();
                c0m4A0I2.get();
            }
            c190238xc.A00 = raiseHandModel;
        }
    }

    public void A01(AbstractC1929398j abstractC1929398j) {
        C24750yX.A0G(abstractC1929398j, 0);
        CopyOnWriteArraySet copyOnWriteArraySet = this.A0A;
        if (copyOnWriteArraySet.isEmpty()) {
            C0M4 c0m4 = this.A08.A00;
            ((C40561pr) c0m4.get()).A03(this.A0B, C18N.A13(EnumC175668Hv.A0J));
            A00(this, AbstractC165627oS.A0s(c0m4));
            ((InterfaceC89804Gu) C273418w.A0D(this.A04)).A6Q(this.A0C);
        }
        copyOnWriteArraySet.add(abstractC1929398j);
    }

    public void A02(AbstractC1929398j abstractC1929398j) {
        C24750yX.A0G(abstractC1929398j, 0);
        CopyOnWriteArraySet copyOnWriteArraySet = this.A0A;
        copyOnWriteArraySet.remove(abstractC1929398j);
        if (copyOnWriteArraySet.isEmpty()) {
            ((InterfaceC89804Gu) C273418w.A0D(this.A04)).Coy(this.A0C);
            AbstractC165617oR.A0M(this.A08).A02(this.A0B);
        }
    }

    public void A03(boolean z) {
        ((RaiseHandsApi) AbstractC272018e.A05(66762)).setIsRaised(z);
    }
}
