package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0G6;
import p000X.C0G7;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18O;
import p000X.C18U;
import p000X.C22412AlC;
import p000X.C22613AoX;
import p000X.C23924BRb;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27829D8l;
import p000X.C28984Dka;
import p000X.C29009Dkz;
import p000X.C463822g;
import p000X.C5L7;
import p000X.CZ3;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;

/* loaded from: classes6.dex */
public final class AiBotImmersiveRepository {
    public FbUserSession A00;
    public C18U A01;
    public C273418w A02;
    public C273418w A03;
    public CZ3 A04;
    public AiBotImmersivePreviewFetchService A05;
    public String A06;
    public Map A07;
    public Set A08;
    public Set A09;
    public InterfaceC880948m A0A;
    public C0WC A0B;
    public C0WF A0C;

    /* JADX WARN: Removed duplicated region for block: B:41:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C23924BRb c23924BRb, AiBotImmersiveRepository aiBotImmersiveRepository, InterfaceC09350Kg interfaceC09350Kg) throws NumberFormatException {
        C29009Dkz c29009DkzA01;
        if (C29009Dkz.A03(28, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(aiBotImmersiveRepository, interfaceC09350Kg, 28);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String str = c23924BRb.A0D;
            if (str == null) {
                throw AnonymousClass001.A0L("activityId is null");
            }
            long j = Long.parseLong(str);
            SettableFuture settableFutureA03 = ((C463822g) C273418w.A0D(aiBotImmersiveRepository.A02)).A03(ImmutableList.copyOf((Collection) c23924BRb.A0S), AbstractC22352AkD.A0l(j), c23924BRb.A0H);
            c29009DkzA01.A00 = 1;
            objA00 = C5L7.A00(settableFutureA03, c29009DkzA01);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Number number = (Number) objA00;
        C24750yX.A0F(number);
        return ThreadKey.A03(number.longValue());
    }

    public static final List A01(AiBotImmersiveRepository aiBotImmersiveRepository, List list) {
        Set set = aiBotImmersiveRepository.A08;
        set.addAll(C27829D8l.A00(((FbUserSessionImpl) aiBotImmersiveRepository.A00).A00));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (!AbstractC12100Xa.A15(set, ((C23924BRb) obj).A0I)) {
                arrayListA0t.add(obj);
            }
        }
        return AbstractC12100Xa.A0m(arrayListA0t);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(Context context, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        AiBotImmersiveRepository aiBotImmersiveRepository;
        if (C22613AoX.A03(22, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 22);
            }
        }
        Object obj = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (this.A08.add(str)) {
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = this.A05;
                FbUserSession fbUserSession = this.A00;
                C22613AoX.A01(this, str, c22613AoXA00, 1);
                if (aiBotImmersivePreviewFetchService.A09(context, fbUserSession, str, c22613AoXA00) == c0ay) {
                    return c0ay;
                }
                aiBotImmersiveRepository = this;
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        str = (String) c22613AoXA00.A02;
        aiBotImmersiveRepository = (AiBotImmersiveRepository) c22613AoXA00.A01;
        C0AX.A01(obj);
        C27829D8l.A00.A01(str, ((FbUserSessionImpl) aiBotImmersiveRepository.A00).A00);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C28984Dka c28984Dka;
        boolean z3 = z;
        boolean z4 = z2;
        boolean z5 = false;
        AiBotImmersiveRepository aiBotImmersiveRepository = this;
        if (interfaceC09350Kg instanceof C28984Dka) {
            c28984Dka = (C28984Dka) interfaceC09350Kg;
            int i = c28984Dka.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28984Dka.label = i - Integer.MIN_VALUE;
            } else {
                c28984Dka = new C28984Dka(aiBotImmersiveRepository, interfaceC09350Kg);
            }
        }
        Object obj = c28984Dka.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c28984Dka.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            InterfaceC880948m interfaceC880948m = aiBotImmersiveRepository.A0A;
            if (interfaceC880948m != null) {
                c28984Dka.L$0 = aiBotImmersiveRepository;
                c28984Dka.Z$0 = z3;
                c28984Dka.Z$1 = false;
                c28984Dka.Z$2 = z4;
                c28984Dka.label = 1;
                if (interfaceC880948m.Bcs(c28984Dka) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            z4 = c28984Dka.Z$2;
            z5 = c28984Dka.Z$1;
            z3 = c28984Dka.Z$0;
            aiBotImmersiveRepository = (AiBotImmersiveRepository) c28984Dka.L$0;
            C0AX.A01(obj);
        }
        aiBotImmersiveRepository.A06 = C18O.A0e();
        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository.A05;
        Context context = FbInjector.A02;
        C24750yX.A0C(context);
        FbUserSession fbUserSession = aiBotImmersiveRepository.A00;
        String str = aiBotImmersiveRepository.A06;
        AbstractC93764aE.A13(context, fbUserSession, str);
        C0G7 c0g7A00 = C0G6.A00(new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(context, fbUserSession, aiBotImmersivePreviewFetchService, str, null, null, z4, z5, z3));
        C22412AlC c22412AlCA00 = C22412AlC.A00(aiBotImmersiveRepository, 20);
        c28984Dka.L$0 = null;
        c28984Dka.label = 2;
        if (c0g7A00.collect(c22412AlCA00, c28984Dka) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
