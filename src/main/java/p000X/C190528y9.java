package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardUserInfo;
import com.facebook.messaging.rtc.incall.impl.widgets.overflow.ParticipantOverflowPill;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8y9 */
/* loaded from: classes5.dex */
public final class C190528y9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f581$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C190528y9(Object obj, int i) {
        super(1);
        this.f581$t = i;
        this.A00 = obj;
    }

    private final void A00(C80023nd c80023nd) {
        C24750yX.A0G(c80023nd, 0);
        A5X a5x = (A5X) this.A00;
        MutableLiveData mutableLiveData = a5x.A04;
        if ((mutableLiveData.getValue() instanceof C9RX) || (mutableLiveData.getValue() instanceof C9RU)) {
            Object objA00 = c80023nd.A00(State.class);
            if (objA00 == null) {
                throw AnonymousClass001.A0O();
            }
            if (((State) objA00).callState <= 2 || (mutableLiveData.getValue() instanceof C9RV)) {
                return;
            }
            C78333kU.A00.A03("MultiCallPresenter", "Ongoing call is ending without multi-call being answered. Hiding multi-call UI");
            C9RW c9rw = new C9RW();
            c9rw.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A5X.A02(a5x, c9rw);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        C34211GCr c34211GCr;
        C30246EEu c30246EEu;
        HR2 hr2;
        boolean zA00;
        Boolean bool;
        C189608wU c189608wUA0T;
        int i;
        C191128zA c191128zA;
        C189608wU c189608wUA0T2;
        C8US c191128zA2;
        CallModel callModelA01;
        A5X a5x;
        C9RW c9rw;
        C06A c06a;
        C1917691t c1917691t;
        int i2;
        C06A c06a2;
        C1917691t c1917691t2;
        C06A c06a3;
        C06A c06a4;
        U11 u11;
        C22446Alm c22446Alm;
        C185368ng c185368ng;
        C06A c06a5;
        C1917691t c1917691t3;
        Function0 function0;
        switch (this.f581$t) {
            case 0:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 1:
                function0 = ((C24740Bkf) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 2:
                C189608wU c189608wUA0T3 = AbstractC165617oR.A0T(obj);
                HT6 ht6 = new HT6(this.A00, 18);
                C02M.A05("SubscriptionInitializerV3.selectModel", -2073029809);
                try {
                    c189608wUA0T3.A04.put(C9v0.class, new C190548yB(ht6, 1));
                    i2 = 770134579;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th) {
                    th = th;
                    i = -1201700527;
                    C02M.A00(i);
                    throw th;
                }
            case 3:
                C189608wU c189608wUA0T4 = AbstractC165617oR.A0T(obj);
                Object obj2 = this.A00;
                C1917691t c1917691t4 = new C1917691t(obj2, 2);
                C02M.A05("SubscriptionInitializerV3.selectAction", 1471662560);
                try {
                    c06a5 = c189608wUA0T4.A02;
                    c06a5.put(C9Ha.class, c1917691t4);
                    C02M.A00(-1163777139);
                    c1917691t3 = new C1917691t(obj2, 3);
                    C02M.A05("SubscriptionInitializerV3.selectAction", -1806188802);
                } catch (Throwable th2) {
                    th = th2;
                    i = -228186619;
                }
                try {
                    c06a5.put(C194869Hb.class, c1917691t3);
                    i2 = -641240275;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th3) {
                    th = th3;
                    i = -1074915613;
                    C02M.A00(i);
                    throw th;
                }
            case 4:
                C189608wU c189608wUA0T5 = AbstractC165617oR.A0T(obj);
                C21849AbO c21849AbO = new C072509z() { // from class: X.AbO
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return Boolean.valueOf(((C189438w9) obj3).A00());
                    }
                };
                C22446Alm c22446Alm2 = new C22446Alm(this.A00, 10);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -657088369);
                try {
                    C189608wU.A01(c189608wUA0T5, AbstractC165637oT.A0u(C189438w9.class, c189608wUA0T5.A03), c21849AbO, new C187748sS(c22446Alm2, 8));
                    i2 = -1796582656;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th4) {
                    th = th4;
                    i = -865192555;
                    C02M.A00(i);
                    throw th;
                }
            case 5:
                C24750yX.A0G(obj, 0);
                ((Fragment) this.A00).getParentFragmentManager().A1P("profile_card_fragment", AbstractC071909t.A00(AbstractC93754aD.A1b("action", obj)));
                return C0Es.A00;
            case 6:
                ECS ecs = (ECS) obj;
                User user = (User) this.A00;
                if (user == null || ecs == null) {
                    return null;
                }
                return new ProfileCardUserInfo(user, ecs.mResultSet.getInteger(0, 1), ecs.mResultSet.getInteger(0, 2));
            case 7:
                HZS hzs = (HZS) obj;
                if (hzs != null) {
                    C197309Rd c197309Rd = (C197309Rd) this.A00;
                    if (!c197309Rd.A06) {
                        int[] iArrA01 = C91U.A01(hzs);
                        c197309Rd.A07 = iArrA01;
                        c197309Rd.A0a(new C91S(iArrA01));
                        c197309Rd.A06 = true;
                    }
                }
                return C0Es.A00;
            case 8:
                c189608wUA0T2 = AbstractC165617oR.A0T(obj);
                C02M.A05("SubscriptionInitializerV3.selectModel", 1373206438);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", -1539340823);
                    try {
                        c189608wUA0T2.A04.put(AbstractC191478zr.class, null);
                        C02M.A00(-1898714628);
                        C02M.A00(-686902809);
                        c191128zA2 = new C191128zA(((C197309Rd) this.A00).A05, 3);
                        if (c189608wUA0T2.A00 != null) {
                            throw AbstractC165607oQ.A10();
                        }
                        c189608wUA0T2.A00 = c191128zA2;
                        return C0Es.A00;
                    } catch (Throwable th5) {
                        C02M.A00(251442);
                        throw th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    i = 1149200574;
                    C02M.A00(i);
                    throw th;
                }
            case 9:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                Object objA00 = c80023nd.A00(AbstractC191478zr.class);
                if ((objA00 instanceof C185368ng) && (c185368ng = (C185368ng) objA00) != null) {
                    C197309Rd c197309Rd2 = (C197309Rd) this.A00;
                    InterfaceC78183kB interfaceC78183kBA0P = ((C27628Cyu) AbstractC29061Hl.A04(c197309Rd2.A00, c197309Rd2.A01, 69553)).A00.A0P(c185368ng.A00);
                    C24750yX.A0C(interfaceC78183kBA0P);
                    if (!c197309Rd2.A06) {
                        int dimensionPixelSize = AbstractC93744aC.A06(c197309Rd2.A03).getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
                        if (!AbstractC165607oQ.A1a(interfaceC78183kBA0P.BMX()) && interfaceC78183kBA0P.B2h() > 0) {
                            ImmutableList immutableListBMH = interfaceC78183kBA0P.BMH(dimensionPixelSize, dimensionPixelSize);
                            if (!immutableListBMH.isEmpty()) {
                                ((C36552HYf) C273418w.A0D(c197309Rd2.A02)).A00((Uri) AbstractC93744aC.A0g(immutableListBMH, 0), c197309Rd2.A01, (UserKey) AbstractC93744aC.A0g(interfaceC78183kBA0P.BMX(), 0), new C187098rB(c197309Rd2, 1), new C190528y9(c197309Rd2, 7));
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 10:
                InterfaceC21972AdV interfaceC21972AdV = ((ParticipantOverflowPill) this.A00).A02;
                if (interfaceC21972AdV != null) {
                    interfaceC21972AdV.CK6();
                }
                return C0Es.A00;
            case 11:
                HZS hzs2 = (HZS) obj;
                C24750yX.A0G(hzs2, 0);
                ((Function1) this.A00).invoke(C91U.A01(hzs2));
                return C0Es.A00;
            case 12:
                C189608wU c189608wUA0T6 = AbstractC165617oR.A0T(obj);
                C21850AbP c21850AbP = new C072509z() { // from class: X.AbP
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return ((CallModel) obj3).remoteParticipants;
                    }
                };
                Object obj3 = this.A00;
                C22446Alm c22446Alm3 = new C22446Alm(obj3, 20);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -48242141);
                try {
                    C187748sS c187748sS = new C187748sS(c22446Alm3, 18);
                    c06a3 = c189608wUA0T6.A03;
                    List list = (List) AbstractC165637oT.A0u(CallModel.class, c06a3);
                    C07260Aa.A04(c21850AbP, 1);
                    list.add(c21850AbP);
                    c06a4 = c189608wUA0T6.A05;
                    C07260Aa.A04(c21850AbP, 1);
                    c06a4.put(c21850AbP, c187748sS);
                    C02M.A00(-1003632730);
                    u11 = U11.A00;
                    c22446Alm = new C22446Alm(obj3, 21);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 1446427038);
                } catch (Throwable th7) {
                    th = th7;
                    i = -1078030888;
                }
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(ScreenShareModel.class, c06a3), u11, new C187748sS(c22446Alm, 19), c06a4);
                    i2 = 1343532589;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th8) {
                    th = th8;
                    i = 554922260;
                    C02M.A00(i);
                    throw th;
                }
            case 13:
                C189608wU c189608wUA0T7 = AbstractC165617oR.A0T(obj);
                C21851AbQ c21851AbQ = new C072509z() { // from class: X.AbQ
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj4) {
                        return Boolean.valueOf(((C189508wH) obj4).A01);
                    }
                };
                C22446Alm c22446Alm4 = new C22446Alm(this.A00, 22);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -127888688);
                try {
                    C189608wU.A01(c189608wUA0T7, AbstractC165637oT.A0u(C189508wH.class, c189608wUA0T7.A03), c21851AbQ, new C187748sS(c22446Alm4, 20));
                    i2 = -1589118738;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th9) {
                    th = th9;
                    i = -1848567451;
                    C02M.A00(i);
                    throw th;
                }
            case 14:
                c189608wUA0T2 = AbstractC165617oR.A0T(obj);
                C21852AbR c21852AbR = new C072509z() { // from class: X.AbR
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj4) {
                        return ((C189518wI) obj4).A02;
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -2118133620);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -825182243);
                } catch (Throwable th10) {
                    th = th10;
                    i = -1419578684;
                }
                try {
                    C06A c06a6 = c189608wUA0T2.A03;
                    List list2 = (List) AbstractC165637oT.A0u(C189518wI.class, c06a6);
                    C07260Aa.A04(c21852AbR, 1);
                    list2.add(c21852AbR);
                    C06A c06a7 = c189608wUA0T2.A05;
                    C07260Aa.A04(c21852AbR, 1);
                    c06a7.put(c21852AbR, null);
                    C02M.A00(-1414108511);
                    C02M.A00(-476213164);
                    AX7 ax7 = AX7.A00;
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1041021343);
                    try {
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1369037340);
                        try {
                            AbstractC165637oT.A1Q(AbstractC165637oT.A0u(C9v0.class, c06a6), ax7, null, c06a7);
                            C02M.A00(-1134170784);
                            C02M.A00(-721698945);
                            c191128zA2 = new C189358w1(this.A00, 9);
                            if (c189608wUA0T2.A00 != null) {
                                throw AbstractC165607oQ.A10();
                            }
                            c189608wUA0T2.A00 = c191128zA2;
                            return C0Es.A00;
                        } catch (Throwable th11) {
                            C02M.A00(948797052);
                            throw th11;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        i = 1725169816;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th13) {
                    C02M.A00(1021758711);
                    throw th13;
                }
            case 15:
                C189608wU c189608wUA0T8 = AbstractC165617oR.A0T(obj);
                C21853AbS c21853AbS = new C072509z() { // from class: X.AbS
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj4) {
                        return Integer.valueOf(((CallModel) obj4).connectionQuality);
                    }
                };
                HT6 ht62 = new HT6(this.A00, 25);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1661986787);
                try {
                    C189608wU.A01(c189608wUA0T8, AbstractC165637oT.A0u(CallModel.class, c189608wUA0T8.A03), c21853AbS, new C190548yB(ht62, 8));
                    i2 = 392625607;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th14) {
                    th = th14;
                    i = -2062603470;
                    C02M.A00(i);
                    throw th;
                }
            case 16:
                C189608wU c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                Object obj4 = this.A00;
                C1917691t c1917691t5 = new C1917691t(obj4, 5);
                C02M.A05("SubscriptionInitializerV3.selectAction", 569332501);
                try {
                    c06a2 = c189608wU.A02;
                    c06a2.put(C185458np.class, c1917691t5);
                    C02M.A00(-605979836);
                    c1917691t2 = new C1917691t(obj4, 6);
                    C02M.A05("SubscriptionInitializerV3.selectAction", 1184692274);
                } catch (Throwable th15) {
                    th = th15;
                    i = -1754585389;
                }
                try {
                    c06a2.put(C200029d4.class, c1917691t2);
                    i2 = 881761262;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th16) {
                    th = th16;
                    i = 967348204;
                    C02M.A00(i);
                    throw th;
                }
            case 17:
                C189608wU c189608wU2 = (C189608wU) obj;
                C24750yX.A0G(c189608wU2, 0);
                Object obj5 = this.A00;
                C1917691t c1917691t6 = new C1917691t(obj5, 7);
                C02M.A05("SubscriptionInitializerV3.selectAction", 893015008);
                try {
                    c06a = c189608wU2.A02;
                    c06a.put(C9Ha.class, c1917691t6);
                    C02M.A00(1083362036);
                    c1917691t = new C1917691t(obj5, 8);
                    C02M.A05("SubscriptionInitializerV3.selectAction", -1436723214);
                } catch (Throwable th17) {
                    th = th17;
                    i = -1299704802;
                }
                try {
                    c06a.put(C194869Hb.class, c1917691t);
                    i2 = 667647694;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th18) {
                    th = th18;
                    i = 413966819;
                    C02M.A00(i);
                    throw th;
                }
            case 18:
                int iA01 = AnonymousClass001.A01(obj);
                C186958qt c186958qt = (C186958qt) this.A00;
                if (!c186958qt.A0F) {
                    C273418w.A0C(c186958qt.A07).markerPoint(16260658, iA01, "on_engine_init_end");
                    c186958qt.A0F = true;
                }
                return C0Es.A00;
            case 19:
                Canvas canvas = (Canvas) obj;
                C24750yX.A0G(canvas, 0);
                super/*com.facebook.widget.text.BetterTextView*/.onDraw(canvas);
                return C0Es.A00;
            case 20:
                Canvas canvas2 = (Canvas) obj;
                C24750yX.A0G(canvas2, 0);
                super/*android.widget.TextView*/.onDraw(canvas2);
                return C0Es.A00;
            case 21:
                Canvas canvas3 = (Canvas) obj;
                C24750yX.A0G(canvas3, 0);
                super/*android.widget.TextView*/.onDraw(canvas3);
                return C0Es.A00;
            case 22:
                Canvas canvas4 = (Canvas) obj;
                C24750yX.A0G(canvas4, 0);
                super/*android.widget.TextView*/.onDraw(canvas4);
                return C0Es.A00;
            case 23:
                HZS hzs3 = (HZS) obj;
                C24750yX.A0G(hzs3, 0);
                int[] iArrA012 = C91U.A01(hzs3);
                C197609Tn c197609Tn = (C197609Tn) this.A00;
                ((View) c197609Tn.A09.getValue()).setBackground(AbstractC165637oT.A0D(c197609Tn, AbstractC12100Xa.A18(AbstractC061004r.A0A(iArrA012))));
                return C0Es.A00;
            case 24:
            case 25:
                ((AbstractC62992t9) this.A00).set(AnonymousClass001.A0K());
                return C0Es.A00;
            case 26:
                C80023nd c80023nd2 = (C80023nd) obj;
                C24750yX.A0G(c80023nd2, 0);
                Object objA002 = c80023nd2.A00(State.class);
                if (objA002 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (((State) objA002).callState == 2) {
                    AbstractC186988qx abstractC186988qx = c80023nd2.A00;
                    if (abstractC186988qx != null && (callModelA01 = C8QN.A01(abstractC186988qx)) != null) {
                        int i3 = callModelA01.inCallState;
                        a5x = (A5X) this.A00;
                        if (i3 != 2) {
                            Function0 function02 = a5x.A02;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            if (3 > i3 || i3 >= 8) {
                                A5X.A02(a5x, new C9RW(false));
                                C78333kU.A00.A03("MultiCallPresenter", AbstractC10760Rg.A0V("Unexpected in-call state ", i3));
                            } else {
                                c9rw = new C9RW(callModelA01.inviteRequestedVideo);
                            }
                        } else if (a5x.A00 == null) {
                            AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00(c80023nd2);
                            if (abstractC191478zrA00 instanceof C185368ng) {
                                C36571hz c36571hz = (C36571hz) C273418w.A0D(a5x.A08);
                                ThreadSummary threadSummary = ((C185368ng) abstractC191478zrA00).A00;
                                C51332Ox c51332OxA0J = c36571hz.A0J(threadSummary, true);
                                C53062Yh c53062YhA04 = ((C5TM) C273418w.A0D(a5x.A07)).A04(threadSummary);
                                if (c53062YhA04 == null) {
                                    c53062YhA04 = new C53062Yh(C18N.A0c(), "");
                                }
                                A5X.A00(new BTJ(c53062YhA04, c51332OxA0J, a5x.A09.A04), a5x);
                            }
                        }
                    }
                    return C0Es.A00;
                }
                a5x = (A5X) this.A00;
                Function0 function03 = a5x.A02;
                if (function03 != null) {
                    function03.invoke();
                }
                c9rw = new C9RW(false);
                A5X.A02(a5x, c9rw);
                return C0Es.A00;
            case 27:
                A00((C80023nd) obj);
                return C0Es.A00;
            case 28:
                c189608wUA0T = AbstractC165617oR.A0T(obj);
                C02M.A05("SubscriptionInitializerV3.selectModel", -1906031943);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", 1586304415);
                    try {
                        C06A c06a8 = c189608wUA0T.A04;
                        c06a8.put(State.class, null);
                        C02M.A00(-573408800);
                        C02M.A00(-554798544);
                        C02M.A05("SubscriptionInitializerV3.selectModel", -1829439586);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectModel", -1358598439);
                        } catch (Throwable th19) {
                            th = th19;
                            i = 2076048894;
                        }
                        try {
                            c06a8.put(CallModel.class, null);
                            C02M.A00(1257183368);
                            C02M.A00(200520414);
                            C02M.A05("SubscriptionInitializerV3.selectModel", 4803255);
                            try {
                                C02M.A05("SubscriptionInitializerV3.selectModel", -836541514);
                                try {
                                    c06a8.put(AbstractC191478zr.class, null);
                                    C02M.A00(1505547829);
                                    C02M.A00(-328803380);
                                    c191128zA = new C191128zA(((A5X) this.A00).A0A, 4);
                                    if (c189608wUA0T.A00 != null) {
                                        throw AbstractC165607oQ.A10();
                                    }
                                    c189608wUA0T.A00 = c191128zA;
                                    return C0Es.A00;
                                } catch (Throwable th20) {
                                    C02M.A00(-477754080);
                                    throw th20;
                                }
                            } catch (Throwable th21) {
                                th = th21;
                                i = -1152233717;
                                C02M.A00(i);
                                throw th;
                            }
                        } catch (Throwable th22) {
                            C02M.A00(1314371481);
                            throw th22;
                        }
                    } catch (Throwable th23) {
                        C02M.A00(1596138214);
                        throw th23;
                    }
                } catch (Throwable th24) {
                    th = th24;
                    i = 595237082;
                }
            case 29:
                c189608wUA0T2 = AbstractC165617oR.A0T(obj);
                C02M.A05("SubscriptionInitializerV3.selectModel", -1163702276);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", -605800997);
                    try {
                        c189608wUA0T2.A04.put(State.class, null);
                        C02M.A00(1695110292);
                        C02M.A00(-1454589255);
                        c191128zA2 = new C191128zA(((A5X) this.A00).A0B, 4);
                        if (c189608wUA0T2.A00 != null) {
                            throw AbstractC165607oQ.A10();
                        }
                        c189608wUA0T2.A00 = c191128zA2;
                        return C0Es.A00;
                    } catch (Throwable th25) {
                        C02M.A00(-229566553);
                        throw th25;
                    }
                } catch (Throwable th26) {
                    th = th26;
                    i = 980214356;
                    C02M.A00(i);
                    throw th;
                }
            case 30:
                C273418w.A0G((C273418w) this.A00);
                zA00 = false;
                return Boolean.valueOf(zA00);
            case 31:
                zA00 = ((C8IE) AbstractC165617oR.A0o(this.A00)).A00();
                return Boolean.valueOf(zA00);
            case 32:
                ((C40811JTm) this.A00).A00 = (String) obj;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(obj, 0);
                OrcaRsysSdk orcaRsysSdk = (OrcaRsysSdk) this.A00;
                Object obj6 = orcaRsysSdk.A0M.get(obj);
                return obj6 != null ? obj6 : orcaRsysSdk.A0L.get(obj);
            case 34:
                C24750yX.A0G(obj, 0);
                ((InterfaceC09350Kg) this.A00).resumeWith(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C90h c90h = (C90h) obj;
                C24750yX.A0G(c90h, 0);
                Map map = ((C175958Jf) this.A00).A08;
                if (map != null) {
                    c90h.D77(map);
                }
                c90h.AUm();
                return C0Es.A00;
            case 36:
                c189608wUA0T = AbstractC165617oR.A0T(obj);
                C21854AbT c21854AbT = new C072509z() { // from class: X.AbT
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj7) {
                        return Integer.valueOf(((State) obj7).callState);
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", 932448892);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1915440590);
                    try {
                        C06A c06a9 = c189608wUA0T.A03;
                        List list3 = (List) AbstractC165637oT.A0u(State.class, c06a9);
                        C07260Aa.A04(c21854AbT, 1);
                        list3.add(c21854AbT);
                        C06A c06a10 = c189608wUA0T.A05;
                        C07260Aa.A04(c21854AbT, 1);
                        c06a10.put(c21854AbT, null);
                        C02M.A00(-1060234423);
                        C02M.A00(990054985);
                        C30015E5e c30015E5e = new C072509z() { // from class: X.E5e
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj7) {
                                return AbstractC22363AkO.A0j(obj7);
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", 1019921076);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 2078118868);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a9), c30015E5e, null, c06a10);
                                C02M.A00(444353504);
                                C02M.A00(400310567);
                                c191128zA = new C191128zA(((M4AScreenTimeSyncAppJob) this.A00).A04, 5);
                                if (c189608wUA0T.A00 != null) {
                                    throw AbstractC165607oQ.A10();
                                }
                                c189608wUA0T.A00 = c191128zA;
                                return C0Es.A00;
                            } catch (Throwable th27) {
                                C02M.A00(-740207171);
                                throw th27;
                            }
                        } catch (Throwable th28) {
                            th = th28;
                            i = 1179441242;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th29) {
                        C02M.A00(647433814);
                        throw th29;
                    }
                } catch (Throwable th30) {
                    th = th30;
                    i = -1621995436;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) obj;
                C24750yX.A0G(interfaceC89114Dn, 0);
                if (interfaceC89114Dn.BeV() == C21n.A04) {
                    C30229EEa c30229EEa = (C30229EEa) this.A00;
                    FbUserSession fbUserSession = c30229EEa.A05;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Context contextRequireContext = c30229EEa.requireContext();
                    AbstractC272018e.A05(68036);
                    C41331rM.A08(fbUserSession, new GnC(contextRequireContext, fbUserSession, 0));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c30246EEu = (C30246EEu) obj;
                hr2 = (C35403GrT) this.A00;
                bool = (Boolean) c30246EEu.A08(hr2);
                zA00 = true;
                if (bool != null && bool.booleanValue()) {
                    zA00 = false;
                }
                return Boolean.valueOf(zA00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c30246EEu = (C30246EEu) obj;
                hr2 = (C35404GrU) this.A00;
                bool = (Boolean) c30246EEu.A08(hr2);
                zA00 = true;
                if (bool != null) {
                    zA00 = false;
                    break;
                }
                return Boolean.valueOf(zA00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25234Bsl c25234Bsl = (C25234Bsl) this.A00;
                C29T c29t = C25234Bsl.A06;
                C27289Cs3 c27289Cs3 = c25234Bsl.A02.A02;
                if (c27289Cs3 != null) {
                    C35347GqU c35347GqU = c27289Cs3.A02;
                    ((C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281)).A0I(FLC.A0D);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25234Bsl c25234Bsl2 = (C25234Bsl) this.A00;
                C29T c29t2 = C25234Bsl.A06;
                if (c25234Bsl2.A02.A02 != null) {
                    GK3 gk3 = (GK3) C272118f.A01(99235);
                    C273418w.A0C(gk3.A02).markerPoint(814293178, gk3.A00, "typing_indicator_appeared");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 45:
                C31976Ewg.A05((C31976Ewg) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
                c34211GCr = ((C31976Ewg) this.A00).A05;
                c34211GCr.A00();
                return C0Es.A00;
            case 46:
                C207679tO c207679tO = ((C31885EvC) this.A00).A01.A01;
                String strA0e = C18O.A0e();
                C35347GqU c35347GqU2 = c207679tO.A02;
                C30461EOj c30461EOj = c35347GqU2.A0D;
                if (c30461EOj != null) {
                    long j = c207679tO.A00;
                    EnumC681038m enumC681038m = c207679tO.A03;
                    C34211GCr c34211GCr2 = c207679tO.A01;
                    c30461EOj.A00(c34211GCr2, enumC681038m, strA0e, j);
                    c34211GCr2.A01(strA0e);
                    HRI hri = c35347GqU2.A0C;
                    if (hri != null) {
                        hri.Bot();
                    }
                }
                return C0Es.A00;
            case 47:
                c34211GCr = ((C31885EvC) this.A00).A01.A01.A01;
                c34211GCr.A00();
                return C0Es.A00;
            default:
                Bs7 bs7 = (Bs7) this.A00;
                bs7.A0C.invoke(bs7.A08);
                return C0Es.A00;
        }
    }
}
