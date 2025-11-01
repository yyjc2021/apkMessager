package com.facebook.messaging.composer.avatar;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.avatar.stickerguide.lib.impl.StickerTypeaheadImpl;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.messenger.manager.MessengerRecommendationProvider;
import com.facebook.messaging.avatar.stickersuggestions.repository.StickerSuggestionsRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.ClearStickerSuggestionsEvent;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC09640Lv;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC167517se;
import p000X.AbstractC18140lj;
import p000X.AbstractC200879g0;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31971Xk;
import p000X.AbstractC36434HSp;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC63382tr;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass177;
import p000X.C03R;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Am;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C123945sU;
import p000X.C123965sZ;
import p000X.C137236bs;
import p000X.C141196j4;
import p000X.C152717Ci;
import p000X.C171717zs;
import p000X.C1718780j;
import p000X.C1718880k;
import p000X.C1718980n;
import p000X.C1719180r;
import p000X.C1719780x;
import p000X.C17700kr;
import p000X.C186318pn;
import p000X.C186468q3;
import p000X.C186498q8;
import p000X.C186568qF;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C207319sg;
import p000X.C209329xN;
import p000X.C209549xp;
import p000X.C22451Alr;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29026Dlo;
import p000X.C40595JKl;
import p000X.C42911uX;
import p000X.C4D0;
import p000X.C62112rg;
import p000X.C80q;
import p000X.C8q5;
import p000X.EBB;
import p000X.EnumC123975sa;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC164777mk;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class StickerSuggestionsController {
    public static final C186318pn A0Q;
    public StickerTypeaheadImpl A00;
    public C186318pn A01;
    public C171717zs A02;
    public EBB A03;
    public ThreadKey A04;
    public String A05;
    public String A06;
    public WeakReference A07;
    public List A08;
    public C4D0 A09;
    public boolean A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public final FbUserSession A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C0K4 A0K;
    public final InterfaceC12030Wt A0L;
    public final InterfaceC12030Wt A0M;
    public final AtomicBoolean A0N;
    public final AbstractC63382tr A0O;
    public volatile String A0P;

    static {
        C17700kr c17700kr = C17700kr.A00;
        A0Q = new C186318pn(c17700kr, c17700kr);
    }

    public StickerSuggestionsController(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0E = fbUserSession;
        this.A0I = C273318u.A00(67870);
        this.A0F = C273518x.A00(115600);
        this.A0G = C273518x.A00(115582);
        this.A0H = AbstractC29061Hl.A02(fbUserSession, 82589);
        this.A0K = AnonymousClass016.A00(C0RG.A0C, new C186568qF(this, 40));
        this.A0O = AbstractC43031uk.A04(true);
        Integer num = C0RG.A00;
        this.A09 = AbstractC43061un.A02(AbstractC43031uk.A02(num));
        this.A0N = new AtomicBoolean(false);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 66722);
        this.A06 = "";
        this.A01 = A0Q;
        this.A08 = C17700kr.A00;
        this.A05 = "";
        this.A0B = "";
        this.A0P = "";
        this.A0M = C0Am.A00(num, 0, 0);
        this.A0L = C0Am.A00(num, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b3 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(StickerSuggestionsController stickerSuggestionsController, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C186468q3 c186468q3;
        ThreadKey threadKey;
        Object objA03;
        Object obj;
        Object obj2;
        if (C186468q3.A00(1, interfaceC09350Kg)) {
            c186468q3 = (C186468q3) interfaceC09350Kg;
            int i = c186468q3.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186468q3.A00 = i - Integer.MIN_VALUE;
            } else {
                c186468q3 = new C186468q3(stickerSuggestionsController, interfaceC09350Kg, 1);
            }
        }
        Object objValueOf = c186468q3.A04;
        Object obj3 = C0AY.A02;
        int i2 = c186468q3.A00;
        if (i2 == 0) {
            if (objValueOf instanceof C0AK) {
                C0AX.A01(objValueOf);
            }
            threadKey = stickerSuggestionsController.A04;
            if (threadKey != null) {
                if (stickerSuggestionsController.A0C) {
                    obj = str;
                    if (threadKey.A15()) {
                        StickerSuggestionsRepository stickerSuggestionsRepository = (StickerSuggestionsRepository) stickerSuggestionsController.A0H.A00.get();
                        C17700kr c17700kr = C17700kr.A00;
                        c186468q3.A01 = stickerSuggestionsController;
                        c186468q3.A02 = str;
                        c186468q3.A03 = threadKey;
                        c186468q3.A00 = 1;
                        objValueOf = Boolean.valueOf(((InterfaceC164777mk) stickerSuggestionsRepository.A02.getValue()).A8B(c17700kr));
                        obj2 = str;
                        if (objValueOf == obj3) {
                            return obj3;
                        }
                        obj = obj2;
                        if (((Boolean) objValueOf).booleanValue()) {
                        }
                        if (objA03 == obj3) {
                        }
                    }
                    InterfaceC12030Wt interfaceC12030Wt = stickerSuggestionsController.A0M;
                    c186468q3.A01 = null;
                    c186468q3.A02 = null;
                    c186468q3.A03 = null;
                    c186468q3.A00 = 3;
                    objA03 = interfaceC12030Wt.emit(obj, c186468q3);
                    if (objA03 == obj3) {
                    }
                } else {
                    c186468q3.A00 = 4;
                    objA03 = stickerSuggestionsController.A03(threadKey, c186468q3);
                    if (objA03 == obj3) {
                    }
                }
            }
        } else if (i2 == 1) {
            threadKey = (ThreadKey) c186468q3.A03;
            Object obj4 = c186468q3.A02;
            stickerSuggestionsController = (StickerSuggestionsController) c186468q3.A01;
            C0AX.A01(objValueOf);
            obj2 = obj4;
            obj = obj2;
            if (((Boolean) objValueOf).booleanValue()) {
                StickerSuggestionsRepository stickerSuggestionsRepository2 = (StickerSuggestionsRepository) C273418w.A0D(stickerSuggestionsController.A0H);
                C17700kr c17700kr2 = C17700kr.A00;
                c186468q3.A01 = null;
                c186468q3.A02 = null;
                c186468q3.A03 = null;
                c186468q3.A00 = 2;
                objA03 = stickerSuggestionsRepository2.A00(threadKey, c17700kr2, c186468q3);
            } else {
                InterfaceC12030Wt interfaceC12030Wt2 = stickerSuggestionsController.A0M;
                c186468q3.A01 = null;
                c186468q3.A02 = null;
                c186468q3.A03 = null;
                c186468q3.A00 = 3;
                objA03 = interfaceC12030Wt2.emit(obj, c186468q3);
            }
            if (objA03 == obj3) {
                return obj3;
            }
        } else {
            if (i2 != 2 && i2 != 3 && i2 != 4) {
                throw AnonymousClass001.A0N();
            }
            if (objValueOf instanceof C0AK) {
                C0AX.A01(objValueOf);
            }
        }
        return C0Es.A00;
    }

    public static final void A01(StickerSuggestionsController stickerSuggestionsController) {
        C137236bs c137236bs;
        if (((List) stickerSuggestionsController.A01.A01).isEmpty()) {
            return;
        }
        stickerSuggestionsController.A01 = A0Q;
        WeakReference weakReference = stickerSuggestionsController.A07;
        if (weakReference != null && (c137236bs = (C137236bs) weakReference.get()) != null) {
            AbstractC167517se.A02(c137236bs, new ClearStickerSuggestionsEvent());
        }
        EBB ebb = stickerSuggestionsController.A03;
        if (ebb != null) {
            ebb.D9Y(AbstractC76793hO.A00(68));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x030a  */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.facebook.avatar.stickerguide.lib.impl.StickerTypeaheadImpl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(StickerTypeaheadImpl stickerTypeaheadImpl, ThreadKey threadKey, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C186468q3 c186468q3;
        StickerSuggestionsController stickerSuggestionsController;
        C80q c80q;
        ?? A1S;
        String str3 = str2;
        ThreadKey threadKey2 = threadKey;
        if (C186468q3.A00(2, interfaceC09350Kg)) {
            c186468q3 = (C186468q3) interfaceC09350Kg;
            int i = c186468q3.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186468q3.A00 = i - Integer.MIN_VALUE;
            } else {
                c186468q3 = new C186468q3(this, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c186468q3.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c186468q3.A00;
        if (i2 == 0) {
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
            try {
                Locale.US.toString();
                String strA0z = threadKey2.A0z();
                c186468q3.A01 = this;
                c186468q3.A02 = str3;
                c186468q3.A03 = threadKey2;
                c186468q3.A00 = 1;
                objA00 = stickerTypeaheadImpl.A00(str, strA0z, c186468q3);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                stickerSuggestionsController = this;
            } catch (Exception e) {
                e = e;
                stickerSuggestionsController = this;
                C18960nH.A0H("StickerSuggestionsController", AbstractC165597oP.A00(329), e);
                c80q = new C80q(new AbstractC200879g0() { // from class: X.9Bg
                    {
                        this.A00 = "Failed to get inference from Mantle";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                });
                if (c80q.A00 == null) {
                }
                return C0Es.A00;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            threadKey2 = (ThreadKey) c186468q3.A03;
            str3 = (String) c186468q3.A02;
            stickerSuggestionsController = (StickerSuggestionsController) c186468q3.A01;
            try {
                if (objA00 instanceof C0AK) {
                    C0AX.A01(objA00);
                }
            } catch (Exception e2) {
                e = e2;
                C18960nH.A0H("StickerSuggestionsController", AbstractC165597oP.A00(329), e);
                c80q = new C80q(new AbstractC200879g0() { // from class: X.9Bg
                    {
                        this.A00 = "Failed to get inference from Mantle";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                });
                if (c80q.A00 == null) {
                }
                return C0Es.A00;
            }
        }
        c80q = (C80q) objA00;
        if (c80q.A00 == null) {
            List list = c80q.A02;
            List<Sticker> listA01 = ((StickerSuggestionsRepository) stickerSuggestionsController.A0H.A00.get()).A01(threadKey2, list);
            String str4 = stickerSuggestionsController.A0B;
            C0M4 c0m4 = stickerSuggestionsController.A0F.A00;
            C1719780x c1719780x = (C1719780x) c0m4.get();
            String strA00 = c1719780x.A00;
            if (strA00 == null) {
                strA00 = c1719780x.A00();
            }
            if (!(C24750yX.areEqual(str4, strA00) ? C24750yX.areEqual(listA01, stickerSuggestionsController.A01.A01) : false)) {
                stickerSuggestionsController.A08 = list;
                String strA0i = C18P.A0i();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    if (C18O.A1W(((C209549xp) obj).A00, C0RG.A15)) {
                        arrayListA0t.add(obj);
                    }
                }
                ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    arrayListA1S.add(((C209549xp) it.next()).A01);
                }
                if (arrayListA1S.isEmpty()) {
                    A1S = AnonymousClass177.A1S(list);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        A1S.add(((C209549xp) it2.next()).A01);
                    }
                } else {
                    A1S = C17700kr.A00;
                }
                if (A1S.isEmpty()) {
                    boolean z = arrayListA1S.isEmpty() ? false : true;
                    if (z) {
                        ThreadKey threadKey3 = stickerSuggestionsController.A04;
                        if (!(threadKey3 != null ? threadKey3.A15() : false)) {
                            C0M4 c0m42 = stickerSuggestionsController.A0G.A00;
                            C207319sg c207319sg = (C207319sg) c0m42.get();
                            C24750yX.A0G(str3, 2);
                            C40595JKl c40595JKl = (C40595JKl) C273418w.A0D(c207319sg.A02);
                            String str5 = ((C209329xN) C273418w.A0D(c207319sg.A00)).A02;
                            String strA002 = ((C1719780x) C273418w.A0D(c207319sg.A01)).A00();
                            InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(c40595JKl.A00);
                            String strA003 = C18M.A00(1017);
                            C1OD c1od = C1OD.A02;
                            C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA03, c1od, strA003);
                            if (c62112rgA00.isSampled()) {
                                AbstractC09640Lv c152717Ci = new C152717Ci();
                                c152717Ci.A06(AbstractC165597oP.A00(107), C18N.A0l(A1S.size()));
                                c152717Ci.A07("referrer_surface", "message_thread");
                                c152717Ci.A07("lexicon_version", str3);
                                ArrayList arrayListA1S2 = AnonymousClass177.A1S(A1S);
                                Iterator it3 = A1S.iterator();
                                while (it3.hasNext()) {
                                    C18N.A1R(arrayListA1S2, Long.parseLong(AnonymousClass001.A0h(it3)));
                                }
                                c152717Ci.A08("non_avatar_sticker_ids", arrayListA1S2);
                                c152717Ci.A07("recommendation_type", "raw");
                                c152717Ci.A07(AbstractC36434HSp.A00(3), strA002);
                                c152717Ci.A07("composer_session_id", str5);
                                c152717Ci.A08("intent", arrayListA1S);
                                c62112rgA00.A7h(c152717Ci, "event_data");
                                c62112rgA00.A7f(AbstractC36434HSp.A00(5), strA0i);
                                c62112rgA00.A7f("product", "typeahead");
                                c62112rgA00.Beo();
                            }
                            C207319sg c207319sg2 = (C207319sg) c0m42.get();
                            C40595JKl c40595JKl2 = (C40595JKl) C273418w.A0D(c207319sg2.A02);
                            String str6 = ((C209329xN) C273418w.A0D(c207319sg2.A00)).A02;
                            String strA004 = ((C1719780x) C273418w.A0D(c207319sg2.A01)).A00();
                            C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(c40595JKl2.A00), strA003);
                            if (c62112rgA0K.isSampled()) {
                                ArrayList arrayListA1S3 = AnonymousClass177.A1S(listA01);
                                for (Sticker sticker : listA01) {
                                    String strA005 = sticker.A00();
                                    if (strA005 == null) {
                                        strA005 = sticker.A0D;
                                    }
                                    arrayListA1S3.add(strA005);
                                }
                                AbstractC09640Lv c152717Ci2 = new C152717Ci();
                                c152717Ci2.A06(AbstractC165597oP.A00(107), C18N.A0l(arrayListA1S3.size()));
                                c152717Ci2.A07("referrer_surface", "message_thread");
                                c152717Ci2.A07("lexicon_version", str3);
                                ArrayList arrayListA1S4 = AnonymousClass177.A1S(arrayListA1S3);
                                Iterator it4 = arrayListA1S3.iterator();
                                while (it4.hasNext()) {
                                    C18N.A1R(arrayListA1S4, Long.parseLong(AnonymousClass001.A0h(it4)));
                                }
                                c152717Ci2.A08("non_avatar_sticker_ids", arrayListA1S4);
                                c152717Ci2.A07("recommendation_type", "filtered");
                                c152717Ci2.A07(AbstractC36434HSp.A00(3), strA004);
                                c152717Ci2.A07("composer_session_id", str6);
                                c152717Ci2.A08("intent", arrayListA1S);
                                c62112rgA0K.A7h(c152717Ci2, "event_data");
                                c62112rgA0K.A7f(AbstractC36434HSp.A00(5), strA0i);
                                c62112rgA0K.A7f("product", "typeahead");
                                c62112rgA0K.Beo();
                            }
                        }
                    }
                    stickerSuggestionsController.A05 = strA0i;
                    stickerSuggestionsController.A0B = ((C1719780x) c0m4.get()).A00();
                    AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                    C29026Dlo c29026Dlo = new C29026Dlo(stickerSuggestionsController, list, listA01, strA0i, null, 8);
                    c186468q3.A01 = null;
                    c186468q3.A02 = null;
                    c186468q3.A03 = null;
                    c186468q3.A00 = 2;
                    if (AbstractC42681u7.A00(c186468q3, abstractC63382trA00, c29026Dlo) == c0ay) {
                        return c0ay;
                    }
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b3  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        StickerSuggestionsController stickerSuggestionsController;
        StickerSuggestionsController stickerSuggestionsController2;
        ?? r4 = 11;
        if (C22451Alr.A01(11, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(this, interfaceC09350Kg, 11);
            }
        }
        Object objATc = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        List list = null;
        try {
        } catch (Exception e) {
            C18960nH.A0H("StickerSuggestionsController", "Failed to initialize Mantle", e);
            stickerSuggestionsController = r4;
        }
        if (i2 == 0) {
            C0AX.A01(objATc);
            if (!this.A0N.getAndSet(true) && !this.A0C) {
                StickerSuggestionsRepository stickerSuggestionsRepository = (StickerSuggestionsRepository) C273418w.A0D(this.A0H);
                c22451Alr.A01 = this;
                c22451Alr.A00 = 1;
                objATc = ((InterfaceC164777mk) stickerSuggestionsRepository.A02.getValue()).ATc(c22451Alr, threadKey.A15());
                if (objATc == c0ay) {
                    return c0ay;
                }
                stickerSuggestionsController2 = this;
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            StickerSuggestionsController stickerSuggestionsController3 = (StickerSuggestionsController) c22451Alr.A01;
            C0AX.A01(objATc);
            r4 = stickerSuggestionsController3;
            list = (List) objATc;
            stickerSuggestionsController = r4;
            stickerSuggestionsController.A0C = list != null;
            stickerSuggestionsController.A0N.set(false);
            return C0Es.A00;
        }
        StickerSuggestionsController stickerSuggestionsController4 = (StickerSuggestionsController) c22451Alr.A01;
        C0AX.A01(objATc);
        stickerSuggestionsController2 = stickerSuggestionsController4;
        C03R c03r = (C03R) objATc;
        int iA01 = AnonymousClass001.A01(c03r.first);
        String str = (String) c03r.second;
        stickerSuggestionsController2.A06 = String.valueOf(iA01);
        C1718780j c1718780j = (C1718780j) C273418w.A0D(stickerSuggestionsController2.A0J);
        C273418w.A0G(stickerSuggestionsController2.A0I);
        boolean zA1X = C18N.A1X(C1CO.A08(), 2342163348615545086L);
        C24750yX.A0G(str, 1);
        C273418w.A0G(c1718780j.A03);
        boolean zA1X2 = C18N.A1X(C1CO.A0B(c1718780j.A00, 0), 36320335104458993L);
        String strA0k = C18O.A0k(C273418w.A09(c1718780j.A03), 36883285057930680L);
        long jA0B = C18N.A0B(C273418w.A09(c1718780j.A03), 36601810081028035L);
        long jA0B2 = C18N.A0B(C273418w.A09(c1718780j.A03), 36601810081093572L);
        C1718880k c1718880k = new C1718880k();
        c1718880k.A03 = zA1X2;
        c1718880k.A02 = strA0k;
        c1718880k.A01 = jA0B2;
        c1718880k.A00 = jA0B;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C123945sU c123945sU = (C123945sU) C273418w.A0D(c1718780j.A01);
        C24750yX.A0G(c123945sU, 1);
        MessengerRecommendationProvider messengerRecommendationProvider = new MessengerRecommendationProvider();
        messengerRecommendationProvider.A02 = c123945sU;
        messengerRecommendationProvider.A07 = zA1X;
        messengerRecommendationProvider.A00 = iA01;
        C123965sZ c123965sZ = MantleDataValue.Companion;
        messengerRecommendationProvider.A01 = new MantleDataValue(EnumC123975sa.A0A, AbstractC10760Rg.A0V("lexicon_", iA01));
        messengerRecommendationProvider.A04 = AbstractC18140lj.A0Y(AbstractC18140lj.A0Y("{\"nodes\":{\"0\":{\"nodeType\":109,\"parents\":[],\"staticParams\":{}},\"1\":{\"nodeType\":111,\"parents\":[0,2,3],\"staticParams\":{\"35\":{\"int_val\":3}}},\"2\":{\"nodeType\":15,\"parents\":[0],\"staticParams\":{\"1\":{\"str_val\":\"blocklist\"},\"2\":{\"str_val\":\"##model_name##\"},\"3\":{\"int_val\":##lexicon_version##},\"26\":{\"int_val\":1},\"34\":{\"int_val\":1}}},\"3\":{\"nodeType\":15,\"parents\":[0],\"staticParams\":{ \"11\":{\"boolean_val\":true}, \"1\":{\"str_val\":\"lexicon\"},\"2\":{\"str_val\":\"##model_name##\"},\"3\":{\"int_val\":##lexicon_version##},\"26\":{\"int_val\":1},\"34\":{\"int_val\":6}}}}}", "##lexicon_version##", String.valueOf(messengerRecommendationProvider.A00)), "##model_name##", str);
        messengerRecommendationProvider.A05 = "{\"nodes\":{\"0\":{\"nodeType\":109,\"parents\":[],\"staticParams\":{}},\"1\":{\"nodeType\":111,\"parents\":[0],\"staticParams\":{\"35\":{\"int_val\":3}}} }}";
        messengerRecommendationProvider.A03 = AbstractC10760Rg.A0V("msgr_sticker_typeahead_v", messengerRecommendationProvider.A00);
        messengerRecommendationProvider.A06 = new C42911uX();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c1718780j.A02);
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(quickPerformanceLoggerA0C, 3);
        StickerTypeaheadImpl stickerTypeaheadImpl = new StickerTypeaheadImpl();
        stickerTypeaheadImpl.A03 = messengerRecommendationProvider;
        stickerTypeaheadImpl.A01 = c1718880k;
        stickerTypeaheadImpl.A07 = new C42911uX();
        C1718980n c1718980n = new C1718980n();
        stickerTypeaheadImpl.A04 = c1718980n;
        stickerTypeaheadImpl.A00 = new C80q(c17700kr);
        C1719180r c1719180r = new C1719180r();
        c1719180r.A00 = quickPerformanceLoggerA0C;
        stickerTypeaheadImpl.A02 = c1719180r;
        stickerTypeaheadImpl.A05 = new AtomicBoolean(false);
        stickerTypeaheadImpl.A06 = new AtomicBoolean(false);
        c1718980n.A00.addAll(c17700kr);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        stickerSuggestionsController2.A00 = stickerTypeaheadImpl;
        c22451Alr.A01 = stickerSuggestionsController2;
        c22451Alr.A00 = 2;
        objATc = stickerTypeaheadImpl.A01(c22451Alr);
        r4 = stickerSuggestionsController2;
        if (objATc == c0ay) {
            return c0ay;
        }
        list = (List) objATc;
        stickerSuggestionsController = r4;
        stickerSuggestionsController.A0C = list != null;
        stickerSuggestionsController.A0N.set(false);
        return C0Es.A00;
    }

    @NeverInline
    public void A04() {
        AbstractC42831uN.A04(null, this.A09);
        this.A04 = null;
        this.A03 = null;
        this.A0D = false;
        this.A0P = "";
        this.A07 = null;
        this.A0H.A00.get();
        C171717zs c171717zs = this.A02;
        if (c171717zs != null) {
            c171717zs.A00();
        }
    }

    public void A05(Context context, ThreadKey threadKey) {
        if (AbstractC42831uN.A05(this.A09)) {
            AbstractC42831uN.A04(null, this.A09);
        }
        this.A09 = AbstractC43061un.A02(this.A0O);
        C141196j4 c141196j4 = (C141196j4) this.A0K.getValue();
        AbstractC42681u7.A02(null, null, new StickerSuggestionsController$onStart$1(this, threadKey, null, c141196j4.A02 ? c141196j4.A01 : 0L), this.A09, 3);
        this.A0I.A00.get();
        if (((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36601814378158031L)) > 0) {
            C171717zs c171717zs = this.A02;
            if (c171717zs != null) {
                this.A0A = c171717zs.A01.A00();
            }
            if (this.A02 == null) {
                this.A0A = true;
                AbstractC42681u7.A02(null, null, new C8q5(this, null, 6), this.A09, 3);
            }
        }
        AbstractC42681u7.A02(null, null, new C186498q8(this, threadKey, context, (InterfaceC09350Kg) null, 4), this.A09, 3);
        A06(context, threadKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(Context context, ThreadKey threadKey) {
        this.A04 = threadKey;
        boolean z = false;
        if (ThreadKey.A0m(threadKey)) {
            this.A0I.A00.get();
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320339399622900L)) {
                if (!ThreadKey.A0i(threadKey) && !AbstractC31971Xk.A00(context)) {
                    z = true;
                }
            }
        }
        this.A0D = z;
    }

    public void A07(String str) {
        C24750yX.A0G(str, 0);
        if (!this.A0D || this.A0A) {
            return;
        }
        this.A0P = str;
        int length = str.length();
        if (length > ((C141196j4) this.A0K.getValue()).A00 || length == 0) {
            A01(this);
        } else {
            AbstractC42681u7.A02(null, null, new StickerSuggestionsController$handleTextChanged$1(this, str, null), this.A09, 3);
        }
    }
}
