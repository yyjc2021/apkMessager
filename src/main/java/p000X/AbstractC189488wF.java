package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.rpstore.threadinfo.ThreadInfoMiddlewareV2;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p104rp.platform.statemanagement.localmediashare.model.C0246x1233ab50;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsParticipantModel;
import com.facebook.rsys.screenshare.gen.PeerScreenShareStates;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC189488wF {
    public final C79993na A00;
    public final C80113nm A01;

    public AbstractC189488wF(C79993na c79993na, C80113nm c80113nm) {
        this.A01 = c80113nm;
        this.A00 = c79993na;
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac A[EDGE_INSN: B:32:0x00ac->B:33:0x00c2 BREAK  A[LOOP:0: B:26:0x008a->B:343:?]] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x004b A[EDGE_INSN: B:368:0x004b->B:9:0x004b BREAK  A[LOOP:8: B:305:0x07b4->B:325:0x0822], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A03(Object obj, Function1 function1) {
        InterfaceC880948m interfaceC880948m;
        Object next;
        ThreadKey threadKey;
        C42701u9 c42701u9A02;
        ScreenShareModel screenShareModel;
        Set set;
        Set set2;
        PeerScreenShareStates peerScreenShareStates;
        List list;
        C78333kU c78333kU;
        String strA0b;
        Throwable th;
        String str;
        C8CP c8cp;
        List list2;
        Object next2;
        String str2;
        C8CP c8cp2;
        List list3;
        C8CP c8cp3;
        long jA00;
        UserFlowLogger userFlowLoggerA0O;
        String str3;
        String str4;
        Handler handler;
        Runnable kv9;
        String str5;
        TriState triStateValueOf;
        if (this instanceof C92C) {
            C92C c92c = (C92C) this;
            boolean zA0Q = C24750yX.A0Q(0, function1, obj);
            C80113nm c80113nm = ((AbstractC189488wF) c92c).A01;
            String str6 = ((FbUserSessionImpl) ((FbUserSession) c80113nm.A00())).A02;
            if (obj instanceof AbstractC186988qx) {
                AbstractC186988qx abstractC186988qx = (AbstractC186988qx) obj;
                if (C8QV.A00(abstractC186988qx).callState == 4) {
                    C36556HYj c36556HYj = c92c.A06;
                    ((Handler) c36556HYj.A0E.getValue()).post(new RunnableC36755Hcl(c36556HYj));
                    c80113nm.A00.invoke(new C185278nW(false));
                } else {
                    Context context = c92c.A02;
                    C24750yX.A0B(context);
                    AbstractC93754aD.A13(context);
                    CallModel callModelA01 = AbstractC186988qx.A01(abstractC186988qx);
                    if (callModelA01 == null || callModelA01.inCallState != 7) {
                        triStateValueOf = TriState.UNSET;
                    } else if (c92c.A01 != null) {
                        C273418w.A0G(c92c.A04);
                        Map mapA0E = c92c.A01;
                        if (mapA0E == null) {
                            mapA0E = C05A.A0E();
                        }
                        Map mapA0E2 = callModelA01.userCapabilities;
                        if (mapA0E2 == null) {
                            mapA0E2 = C05A.A0E();
                        }
                        if (mapA0E.size() != mapA0E2.size()) {
                            c92c.A01 = callModelA01.userCapabilities;
                            triStateValueOf = TriState.valueOf(((C177098Ra) C273418w.A0D(c92c.A04)).A01(callModelA01, EnumC177128Rd.LOCAL_MEDIA_SHARE));
                            break;
                        }
                        Iterator itA12 = AnonymousClass001.A12(mapA0E);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            Object key = entryA13.getKey();
                            byte[] bArr = (byte[]) entryA13.getValue();
                            byte[] bArr2 = (byte[]) mapA0E2.get(key);
                            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                                c92c.A01 = callModelA01.userCapabilities;
                                triStateValueOf = TriState.valueOf(((C177098Ra) C273418w.A0D(c92c.A04)).A01(callModelA01, EnumC177128Rd.LOCAL_MEDIA_SHARE));
                                break;
                            }
                        }
                        c92c.A01 = callModelA01.userCapabilities;
                        triStateValueOf = c92c.A00;
                    }
                    c92c.A00 = triStateValueOf;
                    if (triStateValueOf.isSet() && triStateValueOf.asBoolean()) {
                        c92c.A06.A02(null);
                    }
                }
            } else if (!(obj instanceof C185258nU)) {
                if (obj instanceof C185268nV) {
                    C36556HYj c36556HYj2 = c92c.A06;
                    handler = (Handler) c36556HYj2.A0E.getValue();
                    kv9 = new RunnableC42958KSk(c36556HYj2);
                } else if (obj instanceof C185278nW) {
                    if (AbstractC185248nT.A01(c80113nm)) {
                        EnumC78313kS enumC78313kS = EnumC78313kS.A12;
                        String str7 = c80113nm.A04;
                        CallModel callModelA0i = AbstractC165637oT.A0i(c80113nm);
                        str5 = callModelA0i != null ? callModelA0i.sharedCallId : null;
                        C03R c03rA17 = C18N.A17("is_initiator_self", ((C185278nW) obj).A00 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                        FbUserSession fbUserSession = (FbUserSession) c80113nm.A00();
                        C1DO c1do = C1DO.A0A;
                        C24750yX.A0D(c1do);
                        AbstractC78323kT.A00(enumC78313kS, null, str7, str5, AbstractC93754aD.A0y("is_view_only", AbstractC189458wB.A00(fbUserSession, c1do) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT, c03rA17));
                    }
                    c92c.A07.clear();
                    c92c.A08.clear();
                } else if (obj instanceof C185288nX) {
                    if (!AbstractC185248nT.A01(c80113nm)) {
                        C36556HYj c36556HYj3 = c92c.A06;
                        c36556HYj3.A02(new C22409Al9(19, c36556HYj3, false));
                    }
                    List list4 = ((C185288nX) obj).A00;
                    int size = list4.size();
                    C36556HYj c36556HYj4 = c92c.A06;
                    if (c36556HYj4.A03.compareTo(C0RG.A0C) >= 0) {
                        ((Handler) c36556HYj4.A0E.getValue()).post(new KVA(c36556HYj4, size));
                    }
                    CallModel callModelA0i2 = AbstractC165637oT.A0i(c80113nm);
                    str5 = callModelA0i2 != null ? callModelA0i2.sharedCallId : null;
                    String str8 = c80113nm.A04;
                    Context context2 = c92c.A02;
                    C24750yX.A0B(context2);
                    AnonymousClass473 anonymousClass473A00 = c80113nm.A00();
                    Function1 function12 = c80113nm.A00;
                    Map map = c92c.A08;
                    Map map2 = c92c.A07;
                    AtomicInteger atomicInteger = c92c.A09;
                    C207739tU c207739tU = (C207739tU) C273418w.A0D(c92c.A03);
                    C24750yX.A0G(str8, zA0Q ? 1 : 0);
                    AbstractC93764aE.A14(function12, atomicInteger, map2);
                    AbstractC165617oR.A1W(map, 8, c207739tU);
                    AbstractC93734aB.A1F(16436).execute(new RunnableC43182KaQ(context2, c207739tU, c36556HYj4, anonymousClass473A00, str8, str5, str6, list4, map, map2, atomicInteger, function12));
                } else {
                    if (obj instanceof C185298nY) {
                        c92c.A06.A02(new C22477AmH(23, c92c, obj));
                        return C0Es.A00;
                    }
                    if (obj instanceof C185308nZ) {
                        if (((C185308nZ) obj).A01) {
                            c92c.A06.A02(new C22477AmH(24, c92c, obj));
                        }
                    } else if (obj instanceof C185318na) {
                        C36556HYj c36556HYj5 = c92c.A06;
                        if (c36556HYj5.A03.compareTo(C0RG.A0C) >= 0) {
                            handler = (Handler) c36556HYj5.A0E.getValue();
                            kv9 = new RunnableC42960KSm(c36556HYj5);
                        }
                    } else if (obj instanceof C185328nb) {
                        C36556HYj c36556HYj6 = c92c.A06;
                        C23943BRu c23943BRu = ((C185328nb) obj).A01;
                        C24750yX.A0G(c23943BRu, 0);
                        if (c36556HYj6.A03.compareTo(C0RG.A0C) >= 0) {
                            handler = (Handler) c36556HYj6.A0E.getValue();
                            kv9 = new KV9(c23943BRu, c36556HYj6);
                        }
                    }
                }
                handler.post(kv9);
            } else if (!AbstractC185248nT.A01(c80113nm)) {
                EnumC78313kS enumC78313kS2 = EnumC78313kS.A15;
                String str9 = c80113nm.A04;
                CallModel callModelA0i3 = AbstractC165637oT.A0i(c80113nm);
                str5 = callModelA0i3 != null ? callModelA0i3.sharedCallId : null;
                C03R c03rA172 = C18N.A17("is_initiator_self", ((C185258nU) obj).A00 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                FbUserSession fbUserSession2 = (FbUserSession) c80113nm.A00();
                C1DO c1do2 = C1DO.A0A;
                C24750yX.A0D(c1do2);
                AbstractC78323kT.A00(enumC78313kS2, null, str9, str5, AbstractC93754aD.A0y("is_view_only", AbstractC189458wB.A00(fbUserSession2, c1do2) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT, c03rA172));
            }
        } else {
            if (this instanceof C92A) {
                C92A c92a = (C92A) this;
                C24750yX.A0I(function1, obj);
                C80113nm c80113nm2 = c92a.A03;
                C9v0 c9v0A00 = AbstractC185248nT.A00(AbstractC165607oQ.A0u(c80113nm2));
                Object objInvoke = function1.invoke(obj);
                C9v0 c9v0A002 = AbstractC185248nT.A00(AbstractC165607oQ.A0u(c80113nm2));
                if (c9v0A00.A01() != c9v0A002.A01() && (c9v0A002 instanceof C8CP)) {
                    A0W a0w = (A0W) C273418w.A0D(c92a.A00);
                    AbstractC93744aC.A0O(a0w.A00).flowStart(A0W.A00(a0w, ((C8CP) c9v0A002).A02), "self", false);
                }
                if ((obj instanceof C185278nW) && (c9v0A00 instanceof C8CP)) {
                    CallModel callModelA0i4 = AbstractC165637oT.A0i(c80113nm2);
                    if (callModelA0i4 == null || (str4 = callModelA0i4.sharedCallId) == null) {
                        str4 = XplatRemoteAsset.UNKNOWN;
                    }
                    A0W a0w2 = (A0W) C273418w.A0D(c92a.A00);
                    int iA01 = c9v0A002.A01();
                    String str10 = c80113nm2.A04;
                    C24750yX.A0G(str10, 2);
                    long jA002 = A0W.A00(a0w2, iA01);
                    C0M4 c0m4 = a0w2.A00.A00;
                    ((UserFlowLogger) c0m4.get()).flowAnnotate(jA002, "local_call_id", str10);
                    ((UserFlowLogger) c0m4.get()).flowAnnotate(jA002, "shared_call_id", str4);
                    ((UserFlowLogger) c0m4.get()).flowEndSuccess(jA002);
                }
                if (obj instanceof C185308nZ) {
                    A0W a0w3 = (A0W) C273418w.A0D(c92a.A00);
                    int iA012 = c9v0A002.A01();
                    boolean z = ((C185308nZ) obj).A01;
                    jA00 = A0W.A00(a0w3, iA012);
                    userFlowLoggerA0O = AbstractC93744aC.A0O(a0w3.A00);
                    str3 = z ? "self_carousel_swipe" : "peer_carousel_swipe";
                } else if (obj instanceof C185288nX) {
                    A0W a0w4 = (A0W) C273418w.A0D(c92a.A00);
                    jA00 = A0W.A00(a0w4, c9v0A002.A01());
                    userFlowLoggerA0O = AbstractC93744aC.A0O(a0w4.A00);
                    str3 = "self_shared_images";
                } else {
                    if (!(obj instanceof C185458np)) {
                        return objInvoke;
                    }
                    A0W a0w5 = (A0W) C273418w.A0D(c92a.A00);
                    jA00 = A0W.A00(a0w5, c9v0A002.A01());
                    userFlowLoggerA0O = AbstractC93744aC.A0O(a0w5.A00);
                    str3 = "peer_shared_images";
                }
                userFlowLoggerA0O.flowMarkPoint(jA00, str3);
                return objInvoke;
            }
            if (this instanceof AnonymousClass929) {
                AnonymousClass929 anonymousClass929 = (AnonymousClass929) this;
                boolean zA0V = C24750yX.A0V(function1, obj);
                C80113nm c80113nm3 = anonymousClass929.A05;
                C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c80113nm3);
                Object objInvoke2 = function1.invoke(obj);
                C80023nd c80023ndA0u2 = AbstractC165607oQ.A0u(c80113nm3);
                FbUserSession fbUserSession3 = anonymousClass929.A03;
                C9v0 c9v0A003 = AbstractC185248nT.A00(c80023ndA0u);
                if (!(c9v0A003 instanceof C8CP) || (c8cp3 = (C8CP) c9v0A003) == null || (list = c8cp3.A03) == null) {
                    list = C17700kr.A00;
                }
                C9v0 c9v0A004 = AbstractC185248nT.A00(c80023ndA0u2);
                if ((c9v0A004 instanceof C8CP) && (c8cp2 = (C8CP) c9v0A004) != null && (list3 = c8cp2.A03) != null) {
                    ArrayList<C38289IEz> arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : list) {
                        if (!C24750yX.areEqual(((C38289IEz) obj2).A06, anonymousClass929.A02.getValue())) {
                            arrayListA0t.add(obj2);
                        }
                    }
                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                    for (C38289IEz c38289IEz : arrayListA0t) {
                        arrayListA1R.add(new C23943BRu(c38289IEz.A00, c38289IEz.A06));
                    }
                    Set setA0x = AbstractC12100Xa.A0x(arrayListA1R);
                    ArrayList<C38289IEz> arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj3 : list3) {
                        C38289IEz c38289IEz2 = (C38289IEz) obj3;
                        if (!C24750yX.areEqual(c38289IEz2.A06, anonymousClass929.A02.getValue()) && !setA0x.contains(new C23943BRu(c38289IEz2.A00, c38289IEz2.A06))) {
                            arrayListA0t2.add(obj3);
                        }
                    }
                    for (C38289IEz c38289IEz3 : arrayListA0t2) {
                        C23943BRu c23943BRu2 = new C23943BRu(c38289IEz3.A00, c38289IEz3.A06);
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        long jAxI = mobileConfigUnsafeContext.AxI(36606629034794986L);
                        int iAxI = (int) mobileConfigUnsafeContext.AxI(36606629034860523L);
                        Integer num = C0RG.A00;
                        anonymousClass929.A01.put(c23943BRu2, AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C0246x1233ab50(fbUserSession3, c23943BRu2, c80113nm3, anonymousClass929, null, iAxI, jAxI), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 2));
                    }
                }
                if (obj instanceof C185468nq) {
                    C23943BRu c23943BRu3 = ((C185468nq) obj).A00;
                    if (C24750yX.areEqual(c23943BRu3.A02, anonymousClass929.A02.getValue())) {
                        return objInvoke2;
                    }
                    C207739tU c207739tU2 = (C207739tU) C273418w.A0D(anonymousClass929.A00);
                    String str11 = c80113nm3.A04;
                    C24750yX.A0G(str11, zA0V ? 1 : 0);
                    int andIncrement = c207739tU2.A03.getAndIncrement();
                    c207739tU2.A02.put(C18N.A17(str11, c23943BRu3), Integer.valueOf(andIncrement));
                    c207739tU2.A01.markerStart(592456016, andIncrement);
                    return objInvoke2;
                }
                if (!(obj instanceof C185328nb)) {
                    return objInvoke2;
                }
                C185328nb c185328nb = (C185328nb) obj;
                C9v0 c9v0A005 = AbstractC185248nT.A00(c80023ndA0u2);
                if (!(c9v0A005 instanceof C8CP) || (c8cp = (C8CP) c9v0A005) == null || (list2 = c8cp.A03) == null) {
                    c78333kU = C78333kU.A00;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("error getting updateCarouselItem for UpdateImageAction = ");
                    sbA0k.append(c185328nb);
                    sbA0k.append(" lmsMediaId == ");
                    strA0b = AnonymousClass001.A0b(c185328nb.A01, sbA0k);
                    th = null;
                    str = "LmsAnalyticsMiddlewareProvider";
                } else {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        C38289IEz c38289IEz4 = (C38289IEz) next2;
                        String str12 = c38289IEz4.A06;
                        C23943BRu c23943BRu4 = c185328nb.A01;
                        if (C24750yX.areEqual(str12, c23943BRu4.A02) && c38289IEz4.A00 == c23943BRu4.A00) {
                            break;
                        }
                    }
                    C38289IEz c38289IEz5 = (C38289IEz) next2;
                    if (c38289IEz5 != null) {
                        InterfaceC880948m interfaceC880948m2 = (InterfaceC880948m) anonymousClass929.A01.remove(new C23943BRu(c38289IEz5.A00, c38289IEz5.A06));
                        if (interfaceC880948m2 != null) {
                            interfaceC880948m2.ADv(null);
                        }
                        C23943BRu c23943BRu5 = new C23943BRu(c38289IEz5.A00, c38289IEz5.A06);
                        C207739tU c207739tU3 = (C207739tU) C273418w.A0D(anonymousClass929.A00);
                        String str13 = c80113nm3.A04;
                        CallModel callModelA0i5 = AbstractC165637oT.A0i(c80113nm3);
                        if (callModelA0i5 == null || (str2 = callModelA0i5.sharedCallId) == null) {
                            str2 = XplatRemoteAsset.UNKNOWN;
                        }
                        long jA0A = AbstractC93754aD.A0A(c185328nb.A02);
                        C24750yX.A0G(str13, zA0V ? 1 : 0);
                        ConcurrentHashMap concurrentHashMap = c207739tU3.A02;
                        Number number = (Number) concurrentHashMap.remove(C18N.A17(str13, c23943BRu5));
                        if (number != null) {
                            QuickPerformanceLogger quickPerformanceLogger = c207739tU3.A01;
                            int iIntValue = number.intValue();
                            quickPerformanceLogger.markerAnnotate(592456016, iIntValue, "lms_media_id", c23943BRu5.toString());
                            quickPerformanceLogger.markerAnnotate(592456016, iIntValue, "local_call_id", str13);
                            quickPerformanceLogger.markerAnnotate(592456016, iIntValue, "shared_call_id", str2);
                            quickPerformanceLogger.markerAnnotate(592456016, iIntValue, AnonymousClass000.A00(77), String.valueOf(jA0A));
                            quickPerformanceLogger.markerEnd(592456016, iIntValue, (short) 2);
                            return objInvoke2;
                        }
                        c78333kU = C78333kU.A00;
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("error getting QPL instancekey for image end.  lmsMediaId == ");
                        sbA0k2.append(c23943BRu5);
                        strA0b = AnonymousClass001.A0Z(concurrentHashMap, ", map: ", sbA0k2);
                        th = null;
                        str = "RpAnalytics";
                    }
                }
                c78333kU.A05(str, strA0b, th);
                return objInvoke2;
            }
            if (this instanceof AnonymousClass926) {
                AnonymousClass926 anonymousClass926 = (AnonymousClass926) this;
                C24750yX.A0I(function1, obj);
                if (obj instanceof AbstractC186988qx) {
                    try {
                        screenShareModel = (ScreenShareModel) AbstractC186988qx.A04(ScreenShareModel.CONVERTER, (AbstractC186988qx) obj);
                    } catch (UnsatisfiedLinkError unused) {
                        screenShareModel = null;
                    }
                    if (screenShareModel != null) {
                        C80113nm c80113nm4 = anonymousClass926.A00;
                        ScreenShareModel screenShareModel2 = (ScreenShareModel) AbstractC165607oQ.A0u(c80113nm4).A00(ScreenShareModel.class);
                        if (screenShareModel2 == null || (peerScreenShareStates = screenShareModel2.peerStates) == null || (set = peerScreenShareStates.screenSharingPeers) == null) {
                            set = C18170lm.A00;
                        }
                        PeerScreenShareStates peerScreenShareStates2 = screenShareModel.peerStates;
                        if (peerScreenShareStates2 == null || (set2 = peerScreenShareStates2.screenSharingPeers) == null) {
                            set2 = C18170lm.A00;
                        }
                        if (!C24750yX.areEqual(set, set2)) {
                            Set setA0y = AbstractC12100Xa.A0y(set, set2);
                            Set setA02 = AbstractC061104s.A02(setA0y, set2);
                            Set setA022 = AbstractC061104s.A02(setA0y, set);
                            Iterator it2 = setA02.iterator();
                            while (it2.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it2);
                                Function1 function13 = c80113nm4.A00;
                                C24750yX.A0F(strA0h);
                                function13.invoke(new C9Ha(strA0h));
                            }
                            Iterator it3 = setA022.iterator();
                            while (it3.hasNext()) {
                                String strA0h2 = AnonymousClass001.A0h(it3);
                                Function1 function14 = c80113nm4.A00;
                                C24750yX.A0F(strA0h2);
                                function14.invoke(new C194869Hb(strA0h2));
                            }
                        }
                    }
                }
            } else if (this instanceof AnonymousClass928) {
                AnonymousClass928 anonymousClass928 = (AnonymousClass928) this;
                C24750yX.A0I(function1, obj);
                if (obj instanceof C185208nP) {
                    InterfaceC880948m interfaceC880948m3 = anonymousClass928.A00;
                    c42701u9A02 = null;
                    if (interfaceC880948m3 != null) {
                        interfaceC880948m3.ADv(null);
                    }
                } else if (obj instanceof AbstractC186988qx) {
                    FbUserSession fbUserSession4 = anonymousClass928.A01;
                    C80113nm c80113nm5 = ((AbstractC189488wF) anonymousClass928).A01;
                    CallModel callModelA012 = C8QN.A01((AbstractC186988qx) obj);
                    if (callModelA012 != null && AbstractC176898Pp.A01(callModelA012, AbstractC165637oT.A0i(c80113nm5))) {
                        AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00(AbstractC165607oQ.A0u(c80113nm5));
                        if ((abstractC191478zrA00 instanceof C191258zO) || (abstractC191478zrA00 instanceof C1920393g)) {
                            function1.invoke(new C4M8(new C8Ps(abstractC191478zrA00.A00)));
                        }
                        C78333kU.A00.A04(AbstractC22351AkC.A00(417), "Fetching thread summary", null);
                        InterfaceC880948m interfaceC880948m4 = anonymousClass928.A00;
                        if (interfaceC880948m4 != null) {
                            interfaceC880948m4.ADv(null);
                        }
                        c42701u9A02 = AbstractC42681u7.A02(null, null, new C22684Apk(fbUserSession4, anonymousClass928, c80113nm5, callModelA012, (InterfaceC09350Kg) null, 26, 42), (C4D0) anonymousClass928.A04.getValue(), 3);
                    }
                }
                anonymousClass928.A00 = c42701u9A02;
            } else if (this instanceof C92B) {
                C92B c92b = (C92B) this;
                boolean zA0V2 = C24750yX.A0V(function1, obj);
                if (!c92b.A00) {
                    Context contextA00 = FbInjector.A00();
                    C80113nm c80113nm6 = ((AbstractC189488wF) c92b).A01;
                    ThreadKey threadKey2 = AbstractC176918Pr.A00(AbstractC165607oQ.A0u(c80113nm6)).A00;
                    if (threadKey2 != null) {
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadKey2);
                        AUK auk = new AUK(contextA00, AbstractC29061Hl.A02(c80113nm6.A00(), 66056), immutableListM411of);
                        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                        c1i7.A01 = auk;
                        c1i7.A03(C18M.A00(744));
                        c1i7.A04 = immutableListM411of.toString();
                        c1i7.A02("Foreground");
                        c92b.A01.A03(c1i7.A01(), "KeepExisting");
                        c92b.A00 = zA0V2;
                    }
                }
            } else if (this instanceof ThreadInfoMiddlewareV2) {
                ThreadInfoMiddlewareV2 threadInfoMiddlewareV2 = (ThreadInfoMiddlewareV2) this;
                boolean zA0U = C24750yX.A0U(function1, obj);
                if (obj instanceof C185208nP) {
                    InterfaceC880948m interfaceC880948m5 = threadInfoMiddlewareV2.A00;
                    if (interfaceC880948m5 != null) {
                        interfaceC880948m5.ADv(null);
                    }
                    threadInfoMiddlewareV2.A00 = null;
                } else if (C4M8.A00(zA0U ? 1 : 0, obj)) {
                    AbstractC191478zr abstractC191478zr = (AbstractC191478zr) ((C4M8) obj).A00;
                    if ((abstractC191478zr instanceof C191258zO) && (threadKey = abstractC191478zr.A00) != null) {
                        Object objInvoke3 = function1.invoke(obj);
                        ThreadInfoMiddlewareV2.A02(threadInfoMiddlewareV2.A01, threadKey, threadInfoMiddlewareV2, ((AbstractC189488wF) threadInfoMiddlewareV2).A01, null);
                        return objInvoke3;
                    }
                } else if (obj instanceof AbstractC186988qx) {
                    FbUserSession fbUserSession5 = threadInfoMiddlewareV2.A01;
                    C80113nm c80113nm7 = ((AbstractC189488wF) threadInfoMiddlewareV2).A01;
                    CallModel callModelA013 = C8QN.A01((AbstractC186988qx) obj);
                    if (callModelA013 != null) {
                        AbstractC42681u7.A02(null, null, new C22715AqH(threadInfoMiddlewareV2, callModelA013, fbUserSession5, AbstractC165607oQ.A0u(c80113nm7).A00(CallModel.class), c80113nm7, function1, (InterfaceC09350Kg) null, 13), (C4D0) threadInfoMiddlewareV2.A03.getValue(), 3);
                    }
                }
            } else {
                AnonymousClass927 anonymousClass927 = (AnonymousClass927) this;
                C24750yX.A0I(function1, obj);
                if (obj instanceof AbstractC186988qx) {
                    AbstractC186988qx abstractC186988qx2 = (AbstractC186988qx) obj;
                    EmojiReactionsModel emojiReactionsModel = (EmojiReactionsModel) AbstractC186988qx.A04(EmojiReactionsModel.CONVERTER, abstractC186988qx2);
                    if (emojiReactionsModel != null && !emojiReactionsModel.equals(anonymousClass927.A00) && ((C189988xC) anonymousClass927.A03.getValue()).A01(abstractC186988qx2)) {
                        ArrayList arrayList = emojiReactionsModel.emojiParticipants;
                        C24750yX.A0B(arrayList);
                        Iterator it4 = arrayList.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                anonymousClass927.A00 = emojiReactionsModel;
                                break;
                            }
                            EmojiReactionsParticipantModel emojiReactionsParticipantModel = (EmojiReactionsParticipantModel) it4.next();
                            EmojiReactionsModel emojiReactionsModel2 = anonymousClass927.A00;
                            if (emojiReactionsModel2 == null) {
                                long jA003 = (emojiReactionsParticipantModel.emojiExpiryTime * 1000) - C273418w.A00(anonymousClass927.A02);
                                if (jA003 < 0) {
                                    break;
                                }
                                Function1 function15 = ((AbstractC189488wF) anonymousClass927).A01.A00;
                                String str14 = emojiReactionsParticipantModel.participantId;
                                C24750yX.A0B(str14);
                                function15.invoke(new BTR(new BTR(emojiReactionsParticipantModel.emoji.emojiId, 2), str14));
                                InterfaceC880948m interfaceC880948m6 = anonymousClass927.A01;
                                if (interfaceC880948m6 != null) {
                                    interfaceC880948m6.ADv(null);
                                }
                                anonymousClass927.A01 = AbstractC42681u7.A02(null, null, new C29047Dm9(anonymousClass927, emojiReactionsParticipantModel, null, 5, jA003), AbstractC93754aD.A10(), 3);
                            } else {
                                ArrayList arrayList2 = emojiReactionsModel2.emojiParticipants;
                                if (arrayList2 != null) {
                                    Iterator it5 = arrayList2.iterator();
                                    while (it5.hasNext()) {
                                        next = it5.next();
                                        if (C24750yX.areEqual(((EmojiReactionsParticipantModel) next).participantId, emojiReactionsParticipantModel.participantId)) {
                                            break;
                                        }
                                    }
                                    next = null;
                                    if (!C24750yX.areEqual(next, emojiReactionsParticipantModel)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    if (!C24750yX.areEqual(next, emojiReactionsParticipantModel)) {
                                    }
                                }
                            }
                        }
                    }
                } else if ((obj instanceof C185238nS) && (interfaceC880948m = anonymousClass927.A01) != null) {
                    interfaceC880948m.ADv(null);
                }
            }
        }
        return function1.invoke(obj);
    }

    public boolean A04() {
        C79993na c79993na;
        if (this instanceof C92B) {
            return false;
        }
        if (this instanceof C92C) {
            return this.A00.A03() || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325154057509035L);
        }
        if (this instanceof C92A) {
            c79993na = ((C92A) this).A02;
        } else {
            if (!(this instanceof AnonymousClass929)) {
                if (!(this instanceof AnonymousClass927)) {
                    return true;
                }
                C80113nm c80113nm = this.A01;
                if (c80113nm.A03 == null) {
                    c80113nm.A00();
                }
                return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325566374435462L);
            }
            c79993na = ((AnonymousClass929) this).A04;
        }
        return c79993na.A03();
    }
}
