package com.facebook.messaging.msys.advancedcrypto.threadsettings;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22362AkN;
import p000X.AbstractC31971Xk;
import p000X.AbstractC40721qH;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC63382tr;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C1289265n;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C206749rI;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29049DmB;
import p000X.C29050DmC;
import p000X.C29051DmD;
import p000X.C29053DmF;
import p000X.C30341Nf;
import p000X.EnumC28021Bz;
import p000X.GPT;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class AdvancedCryptoThreadOpener {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;

    /* JADX WARN: Removed duplicated region for block: B:52:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, AdvancedCryptoThreadOpener advancedCryptoThreadOpener, EnumC28021Bz enumC28021Bz, ImmutableSet immutableSet, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22712AqD c22712AqD;
        Object obj = context;
        Object obj2 = enumC28021Bz;
        AdvancedCryptoThreadOpener advancedCryptoThreadOpener2 = advancedCryptoThreadOpener;
        if (C22712AqD.A02(21, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(advancedCryptoThreadOpener, interfaceC09350Kg, 21);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (EndToEnd.A05()) {
                C273418w.A0C(advancedCryptoThreadOpener.A05).markerStart(60503831);
            }
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C29053DmF c29053DmFA01 = C29053DmF.A01(advancedCryptoThreadOpener, immutableSet, str, null, 33);
            C22712AqD.A00(advancedCryptoThreadOpener, obj, obj2, c22712AqD, 1);
            objA00 = AbstractC42681u7.A00(c22712AqD, abstractC63382trA14, c29053DmFA01);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                advancedCryptoThreadOpener2 = (AdvancedCryptoThreadOpener) c22712AqD.A01;
                C0AX.A01(objA00);
                if (EndToEnd.A05()) {
                    C273418w.A0C(advancedCryptoThreadOpener2.A05).markerEnd(60503831, (short) 2);
                }
                return C0Es.A00;
            }
            obj2 = c22712AqD.A03;
            obj = c22712AqD.A02;
            advancedCryptoThreadOpener2 = (AdvancedCryptoThreadOpener) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        ThreadSummary threadSummary = (ThreadSummary) objA00;
        if (threadSummary == null) {
            C18960nH.A0G("ACTOpener", "Failed to find or create advanced crypto thread!");
            return C0Es.A00;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (threadKeyA0b.A11()) {
            C206749rI c206749rI = (C206749rI) C273418w.A0D(advancedCryptoThreadOpener2.A02);
            C24750yX.A0G(C0RG.A00, 0);
            if (c206749rI.A00 == 0) {
                C0M4 c0m4 = c206749rI.A01.A00;
                c206749rI.A00 = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(60500052);
                AbstractC22355AkG.A1T(AbstractC22355AkG.A0b(c0m4), C24750yX.A04("THREAD_SETTINGS"), c206749rI.A00, false);
            }
        }
        AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
        C29049DmB c29049DmB = new C29049DmB(obj, advancedCryptoThreadOpener2, obj2, threadKeyA0b, null, 5);
        c22712AqD.A01 = advancedCryptoThreadOpener2;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 2;
        if (AbstractC42681u7.A00(c22712AqD, abstractC63382trA00, c29049DmB) == c0ay) {
            return c0ay;
        }
        if (EndToEnd.A05()) {
        }
        return C0Es.A00;
    }

    public static final void A01(Context context, ThreadKey threadKey, AdvancedCryptoThreadOpener advancedCryptoThreadOpener, EnumC28021Bz enumC28021Bz) {
        Intent intentA00;
        boolean zA1U = C18O.A1U(Build.VERSION.SDK_INT, 29);
        if (AbstractC31971Xk.A00(context)) {
            C1289265n c1289265n = (C1289265n) C273418w.A0D(advancedCryptoThreadOpener.A08);
            FbUserSession fbUserSession = advancedCryptoThreadOpener.A01;
            C18O.A1K(fbUserSession, 0, threadKey);
            c1289265n.A02.A03(fbUserSession, threadKey, null, enumC28021Bz, "open_advanced_crypto_thread", false, false);
            return;
        }
        if (zA1U && AbstractC40721qH.A00(context)) {
            C273418w.A0G(advancedCryptoThreadOpener.A04);
            intentA00 = GPT.A01(advancedCryptoThreadOpener.A01, threadKey);
        } else {
            C1289265n c1289265n2 = (C1289265n) C273418w.A0D(advancedCryptoThreadOpener.A08);
            C18O.A1K(advancedCryptoThreadOpener.A01, 0, threadKey);
            intentA00 = C1289265n.A00(threadKey, null, null, enumC28021Bz, c1289265n2, "open_advanced_crypto_thread", false);
        }
        try {
            AbstractC22362AkN.A15(context, intentA00, advancedCryptoThreadOpener.A06);
        } catch (NullPointerException e) {
            e.getMessage();
        }
    }

    public static final void A02(Context context, AdvancedCryptoThreadOpener advancedCryptoThreadOpener, EnumC28021Bz enumC28021Bz, ImmutableList immutableList, String str, int i) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (str != null && str.length() > i) {
            sbA0k.append(C24750yX.A05(str, 0, i));
        }
        AbstractC42681u7.A02(null, null, new C29051DmD(sbA0k, advancedCryptoThreadOpener, context, enumC28021Bz, immutableList, str, null, 5), AbstractC93754aD.A10(), 3);
    }

    public final Object A03(Context context, EnumC28021Bz enumC28021Bz, ImmutableList immutableList, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        Object objA00;
        String strA0r;
        C273418w.A0G(this.A09);
        if (C30341Nf.A00()) {
            if (str == null || immutableList.size() <= 2 || (strA0r = AbstractC93744aC.A0r(str)) == null) {
                ImmutableSet immutableSetA08 = ImmutableSet.A08(immutableList);
                C24750yX.A0C(immutableSetA08);
                objA00 = A00(context, this, enumC28021Bz, immutableSetA08, null, interfaceC09350Kg);
            } else {
                objA00 = AbstractC42681u7.A00(interfaceC09350Kg, AbstractC22353AkE.A14(), new C29050DmC(context, enumC28021Bz, immutableList, this, strA0r, null, 10));
                if (objA00 != C0AY.A02) {
                    objA00 = C0Es.A00;
                }
            }
            if (objA00 == C0AY.A02) {
                return objA00;
            }
        }
        return C0Es.A00;
    }

    @NeverInline
    public final void A04(Context context, EnumC28021Bz enumC28021Bz, User user) {
        C24750yX.A0I(context, user);
        AbstractC42681u7.A02(null, null, new C29049DmB(context, this, user, enumC28021Bz, null, 6), AbstractC93754aD.A10(), 3);
    }
}
