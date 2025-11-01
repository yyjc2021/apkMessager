package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.ECv */
/* loaded from: classes7.dex */
public final class C30202ECv implements C4LW {

    /* renamed from: $t */
    public final int f1611$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C30202ECv(Object obj, Object obj2, int i) {
        this.f1611$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f1611$t) {
            case 1:
                InterfaceC36287HMn interfaceC36287HMn = (InterfaceC36287HMn) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (!AbstractC165637oT.A1W(mainLooper)) {
                    new Handler(mainLooper).post(new RunnableC35969H9p(interfaceC36287HMn));
                    break;
                } else {
                    interfaceC36287HMn.CQJ(null);
                    break;
                }
            case 4:
                C5XH c5xh = (C5XH) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                boolean zA1P = AnonymousClass001.A1P(c5xh.A00, 2);
                c5xh.A00 = 0;
                if (zA1P) {
                    c5xh.A00(fbUserSession);
                    break;
                }
                break;
            case 5:
                C24750yX.A0G(th, 0);
                ((C104594vA) this.A01).A02.A00();
                ((InterfaceC36354HPf) this.A00).C4j(th);
                break;
            case 6:
                ((C4LW) this.A01).onFailure(th);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        int intValue;
        String strA0j;
        String strA0t;
        Boolean boolA0n;
        HT4 ht4A0J2;
        C45658Lhs c45658Lhs;
        HT4 ht42;
        HT4 ht43;
        HT4 ht44;
        Object obj2;
        switch (this.f1611$t) {
            case 0:
                Iterator itA10 = AbstractC22353AkE.A10(this.A00);
                while (itA10.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itA10);
                    C100264mA c100264mA = (C100264mA) this.A01;
                    AbstractC22359AkK.A1Q(C273418w.A0A(c100264mA.A02), C100264mA.A00(c100264mA, strA0h));
                }
                break;
            case 1:
                final ThreadSummary threadSummary = (ThreadSummary) obj;
                final InterfaceC36287HMn interfaceC36287HMn = (InterfaceC36287HMn) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (!C24750yX.areEqual(mainLooper.getThread(), Thread.currentThread())) {
                    new Handler(mainLooper).post(new Runnable() { // from class: X.6js
                        public static final String __redex_internal_original_name = "OpFetchThreadSummaryBuilder$callbackOrNull$1$onSuccess$$inlined$onMainThread$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC36287HMn.CQJ(threadSummary);
                        }
                    });
                    break;
                } else {
                    interfaceC36287HMn.CQJ(threadSummary);
                    break;
                }
            case 2:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (ht42 = (HT4) abstractC1519679d.A03) != null && (ht43 = (HT4) ht42.A0L(-708702006, C105424xE.class, -1333263428)) != null && (ht44 = (HT4) ht43.A0O(C105434xF.class, -912611195)) != null) {
                    C105214wm c105214wm = (C105214wm) this.A00;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    boolean booleanValue = ht44.getBooleanValue(2087901169);
                    ImmutableList immutableListA0c = ht44.A0c(1735260672, C105444xG.class, -1599145459);
                    C24750yX.A0C(immutableListA0c);
                    ArrayList arrayList = new ArrayList();
                    Iterator<E> it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        String strA0t2 = AbstractC93734aB.A0V(it).A0t(339103435);
                        if (strA0t2 != null) {
                            arrayList.add(strA0t2);
                        }
                    }
                    Set setA0x = AbstractC12100Xa.A0x(arrayList);
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                    if (!fbUserSessionImpl.A04) {
                        boolean zIsEmpty = setA0x.isEmpty();
                        C0M4 c0m4 = c105214wm.A00.A00;
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                        if (!zIsEmpty) {
                            C48c c48cEdit = fbSharedPreferences.edit();
                            String str = fbUserSessionImpl.A02;
                            C28081Cg c28081Cg = C28061Ce.A01;
                            C28061Ce c28061Ce = AbstractC28041Cc.A0A;
                            c48cEdit.CkF(c28081Cg.A03(c28061Ce.A06("supervision_target_user_ids"), str), AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", setA0x, null, -1));
                            c48cEdit.commit();
                            int i = booleanValue ? 2 : 1;
                            C48c c48cA0U = C18P.A0U(c0m4);
                            c48cA0U.Ck8(AbstractC93744aC.A0N(c28081Cg, c28061Ce, "supervision_target_user_type", str), i);
                            c48cA0U.commit();
                            break;
                        } else {
                            C48c c48cEdit2 = fbSharedPreferences.edit();
                            String str2 = fbUserSessionImpl.A02;
                            C28081Cg c28081Cg2 = C28061Ce.A01;
                            C28061Ce c28061Ce2 = AbstractC28041Cc.A0A;
                            c48cEdit2.Co4(c28081Cg2.A03(c28061Ce2.A06("supervision_target_user_ids"), str2));
                            ((FbSharedPreferences) c0m4.get()).edit().Co4(c28081Cg2.A03(c28061Ce2.A06("supervision_target_user_type"), str2));
                            break;
                        }
                    }
                }
                break;
            case 3:
                Sticker sticker = (Sticker) obj;
                C24750yX.A0G(sticker, 0);
                C64S.A08((C64S) this.A01, sticker);
                break;
            case 4:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null && (obj2 = abstractC1519679d2.A03) != null) {
                    HT4 ht45 = (HT4) obj2;
                    if (ht45.A0O(C5XJ.class, 1131958201) != null && ((C5XJ) ht45.A0O(C5XJ.class, 1131958201)).A0w() != null && ((C5XJ) ht45.A0O(C5XJ.class, 1131958201)).A0w().A0N(C5XL.class, 1483952527) != null) {
                        C24750yX.A0C(((HT4) ((C5XJ) ht45.A0O(C5XJ.class, 1131958201)).A0w().A0N(C5XL.class, 1483952527)).A0c(-64262029, C5XM.class, -713739870));
                        C0M4 c0m42 = ((C5XH) this.A00).A05;
                        ((C1080755n) c0m42.get()).A02 = false;
                        C4GG c4ggA0h = AbstractC93754aD.A0h((HT4) ((C5XJ) ht45.A0O(C5XJ.class, 1131958201)).A0w().A0N(C5XL.class, 1483952527), C5XM.class, -64262029, -713739870);
                        while (c4ggA0h.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                            if (ht4A0V.A0m() != null && ht4A0V.hasFieldValue(-1305806265)) {
                                ((C1080755n) c0m42.get()).A05((FbUserSession) this.A01, ht4A0V.A0m(), ht4A0V.getIntValue(-1305806265));
                            }
                        }
                    }
                }
                C5XH c5xh = (C5XH) this.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                boolean zA1P = AnonymousClass001.A1P(c5xh.A00, 2);
                c5xh.A00 = 0;
                if (zA1P) {
                    c5xh.A00(fbUserSession2);
                    break;
                }
                break;
            case 5:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                C104594vA c104594vA = (C104594vA) this.A01;
                c104594vA.A02.A00();
                if (abstractC1519679d3 != null && (ht4 = (HT4) abstractC1519679d3.A03) != null && (ht4A0J = C18N.A0J(ht4, C31465En4.class, -668688542, 2038523788)) != null) {
                    HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0J, C31473EnE.class, -1191312915, -1217116971);
                    InterfaceC36354HPf interfaceC36354HPf = (InterfaceC36354HPf) this.A00;
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0K, C31472EnD.class, -1791517806, -1626665709);
                    ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x);
                    Iterator<E> it2 = immutableListA0x.iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                        String strA0t3 = ht4A0V2.A0t(1053318137);
                        String strA0t4 = ht4A0V2.A0t(-947395312);
                        String strA0v = ht4A0V2.A0v(GraphQLStringDefUtil.A00(), "GraphQLDigitalContentItemCategory", -2029982654);
                        C0NH c0nhA06 = C273418w.A06(c104594vA.A00);
                        C24750yX.A0G(c0nhA06, 1);
                        HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0V2, C31471EnC.class, -971953924, 1541749909, -388079410);
                        JSONObject jSONObjectA01 = null;
                        if (ht4A0O != null && (ht4A0J2 = C18N.A0J(ht4A0O, C31470EnB.class, 1113511120, -1696474978)) != null && (c45658Lhs = (C45658Lhs) AbstractC165607oQ.A0H(ht4A0J2, C45658Lhs.class, 913316724, 1888968256)) != null) {
                            jSONObjectA01 = N6A.A01(c0nhA06, c45658Lhs);
                        }
                        arrayListA1S.add(new BTM(jSONObjectA01, strA0t3, strA0v, strA0t4, 9));
                    }
                    ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0K, C31469EnA.class, -1308756887, -2024429958);
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0x2);
                    Iterator<E> it3 = immutableListA0x2.iterator();
                    while (it3.hasNext()) {
                        HT4 ht4A0V3 = AbstractC93734aB.A0V(it3);
                        HT4 ht4A0J3 = C18N.A0J(ht4A0V3, C31468En9.class, 204466727, -1309021715);
                        HT4 ht4A0K2 = ht4A0J3 != null ? AbstractC165647oU.A0K(ht4A0J3, C31466En5.class, 1158606070, 823746188) : null;
                        int intValue2 = ht4A0V3.getIntValue(1635686852);
                        String strA0t5 = ht4A0V3.A0t(-947395312);
                        String strA0p = ht4A0V3.A0p();
                        if (ht4A0K2 != null) {
                            intValue = ht4A0K2.getIntValue(3059181);
                            strA0j = ht4A0K2.A0j();
                            strA0t = ht4A0K2.A0t(-1857640538);
                            boolA0n = AbstractC22355AkG.A0n(ht4A0K2, -258359883);
                        } else {
                            intValue = 0;
                            strA0j = null;
                            strA0t = null;
                            boolA0n = null;
                        }
                        C31735Era c31735Era = new C31735Era();
                        c31735Era.A01 = intValue2;
                        c31735Era.A04 = strA0t5;
                        c31735Era.A05 = strA0p;
                        c31735Era.A00 = intValue;
                        c31735Era.A03 = strA0j;
                        c31735Era.A07 = strA0t;
                        c31735Era.A02 = boolA0n;
                        c31735Era.A06 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1S2.add(c31735Era);
                    }
                    interfaceC36354HPf.CYJ(arrayListA1S, arrayListA1S2);
                    break;
                } else {
                    onFailure(ECF.A1I("Empty GraphQL results"));
                    break;
                }
            default:
                ((C4LW) this.A01).onSuccess(((OperationResult) obj).A09());
                break;
        }
    }
}
