package com.facebook.mantle.messenger.manager;

import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.messenger.MessengerMantle;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C123945sU;
import p000X.C1719280s;
import p000X.C17700kr;
import p000X.C186468q3;
import p000X.C18N;
import p000X.C198649Zy;
import p000X.C209549xp;
import p000X.C22613AoX;
import p000X.C24750yX;
import p000X.C48M;
import p000X.C5L7;
import p000X.EnumC123975sa;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC22281Aj1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MessengerRecommendationProvider implements InterfaceC22281Aj1 {
    public int A00;
    public MantleDataValue A01;
    public C123945sU A02;
    public String A03;
    public String A04;
    public String A05;
    public C48M A06;
    public boolean A07;
    public MessengerMantle A08;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final C209549xp A00(String str) {
        Integer num;
        C24750yX.A0G(str, 0);
        List listA0M = AbstractC18130li.A0M(str, new char[]{':'}, 2);
        if (listA0M.size() == 2) {
            String strA0w = C18N.A0w(listA0M, 0);
            switch (strA0w.hashCode()) {
                case 49:
                    if (strA0w.equals(ConstantsKt.CAMERA_ID_BACK)) {
                        num = C0RG.A00;
                        break;
                    }
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    if (strA0w.equals("2")) {
                        num = C0RG.A01;
                        break;
                    }
                    break;
                case 51:
                    if (strA0w.equals("3")) {
                        num = C0RG.A0C;
                        break;
                    }
                    break;
                case 52:
                    if (strA0w.equals("4")) {
                        num = C0RG.A0N;
                        break;
                    }
                    break;
                case 53:
                    if (strA0w.equals("5")) {
                        num = C0RG.A0Y;
                        break;
                    }
                    break;
                case 54:
                    if (strA0w.equals("6")) {
                        num = C0RG.A0j;
                        break;
                    }
                    break;
                case 55:
                    if (strA0w.equals("7")) {
                        num = C0RG.A0u;
                        break;
                    }
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    if (strA0w.equals("8")) {
                        num = C0RG.A15;
                        break;
                    }
                    break;
                case 57:
                    if (strA0w.equals("9")) {
                        num = C0RG.A1G;
                        break;
                    }
                    break;
            }
            String strA0w2 = C18N.A0w(listA0M, 1);
            C24750yX.A0G(num, 1);
            C24750yX.A0G(strA0w2, 2);
            C209549xp c209549xp = new C209549xp();
            c209549xp.A00 = num;
            c209549xp.A01 = strA0w2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c209549xp;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00d6: INVOKE (r7 I:X.48M), (r6 I:java.lang.Object) INTERFACE call: X.48M.DGa(java.lang.Object):void A[MD:(java.lang.Object):void (m)], block:B:54:0x00d6 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0AY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC22281Aj1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object BFq(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C186468q3 c186468q3;
        C48M c48mDGa;
        C48M c48m;
        MessengerRecommendationProvider messengerRecommendationProvider;
        ImmutableMap immutableMap;
        MantleDataValue mantleDataValue;
        if (C186468q3.A00(0, interfaceC09350Kg)) {
            c186468q3 = (C186468q3) interfaceC09350Kg;
            int i = c186468q3.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186468q3.A00 = i - Integer.MIN_VALUE;
            } else {
                c186468q3 = new C186468q3(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c186468q3.A04;
        Object objA0t = C0AY.A02;
        int i2 = c186468q3.A00;
        try {
            if (i2 == 0) {
                if (objA00 instanceof C0AK) {
                    C0AX.A01(objA00);
                }
                c48m = this.A06;
                c186468q3.A01 = this;
                c186468q3.A02 = str;
                c186468q3.A03 = c48m;
                c186468q3.A00 = 1;
                if (c48m.Bej(c186468q3) != objA0t) {
                    messengerRecommendationProvider = this;
                }
                return objA0t;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c48m = (C48M) c186468q3.A01;
                if (objA00 instanceof C0AK) {
                    C0AX.A01(objA00);
                }
                immutableMap = (ImmutableMap) objA00;
                c48m.DGa(null);
                if (immutableMap == null) {
                    C24750yX.A0F(immutableMap);
                }
                mantleDataValue = (MantleDataValue) immutableMap.get("lexicon_matching_avatars");
                if (mantleDataValue != null) {
                    Object objM410of = mantleDataValue.value;
                    if (objM410of == null || mantleDataValue.type != EnumC123975sa.A09) {
                        objM410of = ImmutableList.m410of();
                    }
                    List list = (List) objM410of;
                    if (list != null) {
                        objA0t = AnonymousClass001.A0t();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C209549xp c209549xpA00 = A00(AnonymousClass001.A0h(it));
                            if (c209549xpA00 != null) {
                                objA0t.add(c209549xpA00);
                            }
                        }
                        return objA0t;
                    }
                }
                return C17700kr.A00;
            }
            c48m = (C48M) c186468q3.A03;
            str = (String) c186468q3.A02;
            messengerRecommendationProvider = (MessengerRecommendationProvider) c186468q3.A01;
            C0AX.A01(objA00);
            MessengerMantle messengerMantle = messengerRecommendationProvider.A08;
            if (messengerMantle == null) {
                throw new C198649Zy();
            }
            ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(messengerRecommendationProvider.A03, messengerRecommendationProvider.A05, C1719280s.A00(messengerRecommendationProvider.A01, str, messengerRecommendationProvider.A07, false));
            C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
            c186468q3.A01 = c48m;
            c186468q3.A02 = null;
            c186468q3.A03 = null;
            c186468q3.A00 = 2;
            objA00 = C5L7.A00(listenableFutureRunMantleWithConfigStr, c186468q3);
            if (objA00 == objA0t) {
                return objA0t;
            }
            immutableMap = (ImmutableMap) objA00;
            c48m.DGa(null);
            if (immutableMap == null) {
            }
            mantleDataValue = (MantleDataValue) immutableMap.get("lexicon_matching_avatars");
            if (mantleDataValue != null) {
            }
            return C17700kr.A00;
        } catch (Throwable th) {
            c48mDGa.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        if (p000X.C5L7.A00(r0, r6) == r5) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    @Override // p000X.InterfaceC22281Aj1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object BTr(String str, InterfaceC09350Kg interfaceC09350Kg) throws C198649Zy {
        C22613AoX c22613AoX;
        MessengerRecommendationProvider messengerRecommendationProvider;
        MessengerMantle messengerMantle;
        if (C22613AoX.A03(14, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(this, interfaceC09350Kg, 14);
            }
        }
        Object objA00 = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ListenableFuture listenableFutureA00 = this.A02.A00();
            c22613AoX.A01 = this;
            c22613AoX.A02 = str;
            c22613AoX.A00 = 1;
            objA00 = C5L7.A00(listenableFutureA00, c22613AoX);
            if (objA00 != c0ay) {
                messengerRecommendationProvider = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            messengerMantle = (MessengerMantle) c22613AoX.A02;
            messengerRecommendationProvider = (MessengerRecommendationProvider) c22613AoX.A01;
            C0AX.A01(objA00);
            messengerRecommendationProvider.A08 = messengerMantle;
            return C17700kr.A00;
        }
        str = (String) c22613AoX.A02;
        messengerRecommendationProvider = (MessengerRecommendationProvider) c22613AoX.A01;
        C0AX.A01(objA00);
        messengerMantle = (MessengerMantle) objA00;
        if (messengerMantle == null) {
            throw new C198649Zy();
        }
        ListenableFuture listenableFutureRunMantleWithConfigStr = messengerMantle.runMantleWithConfigStr(AbstractC10760Rg.A0Z(messengerRecommendationProvider.A03, "_init"), messengerRecommendationProvider.A04, C1719280s.A00(messengerRecommendationProvider.A01, str, messengerRecommendationProvider.A07, true));
        C24750yX.A0C(listenableFutureRunMantleWithConfigStr);
        c22613AoX.A01 = messengerRecommendationProvider;
        c22613AoX.A02 = messengerMantle;
        c22613AoX.A00 = 2;
    }
}
