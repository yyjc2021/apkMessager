package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NM5 {
    public Context A00;
    public FbUserSession A01;
    public InterstitialTrigger A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public QuickPromotionDefinition.Creative A0B;
    public QuickPromotionDefinition A0C;
    public String A0D;

    private final C46874MTy A00() {
        C273418w.A0G(this.A08);
        FbUserSession fbUserSession = this.A01;
        QuickPromotionDefinition quickPromotionDefinition = this.A0C;
        String str = this.A0D;
        AbstractC93764aE.A13(fbUserSession, quickPromotionDefinition, str);
        AbstractC272018e.A05(131108);
        C121225nQ c121225nQ = new C121225nQ(fbUserSession, str);
        C48283Mya c48283Mya = (C48283Mya) AbstractC272018e.A05(131683);
        C119195jf c119195jf = new C119195jf(quickPromotionDefinition);
        C121295nX c121295nXA00 = c48283Mya.A00();
        C46874MTy c46874MTy = new C46874MTy();
        c46874MTy.A02 = c119195jf;
        c46874MTy.A03 = str;
        c46874MTy.A01 = c121225nQ;
        c46874MTy.A00 = c121295nXA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46874MTy;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(FbUserSession fbUserSession, EnumC46617MHz enumC46617MHz, QuickPromotionDefinition.Action action, Map map) throws NumberFormatException {
        C119195jf c119195jf;
        C121295nX c121295nX;
        String str;
        String str2;
        String str3;
        if (action != null && (str3 = action.url) != null && str3.length() != 0) {
            InterstitialTrigger interstitialTrigger = this.A02;
            String strA00 = AbstractC157667aQ.A00(interstitialTrigger != null ? interstitialTrigger.A01 : null, str3);
            C46861MTk c46861MTk = (C46861MTk) C273418w.A0D(this.A07);
            Uri uriA04 = strA00 != null ? C0C4.A04(strA00) : null;
            if (c46861MTk == null) {
                C32936FfS c32936FfS = (C32936FfS) AbstractC165627oS.A12(this.A00, 131688);
                if (uriA04 == null) {
                    throw AnonymousClass001.A0O();
                }
                c32936FfS.A00(uriA04, fbUserSession);
            } else if (uriA04 != null) {
                C24750yX.A0G(fbUserSession, 0);
                String strA03 = C24750yX.A03(uriA04);
                if (AbstractC17990lQ.A01(uriA04)) {
                    if (AbstractC18130li.A0V(strA03, AbstractC22351AkC.A00(21), false)) {
                        AbstractC44811L6q.A0z((C28291Dn) C273418w.A0D(c46861MTk.A02), AbstractC93724aA.A00(1039));
                    } else if (AbstractC18130li.A0V(strA03, "ai_summoning", false)) {
                        C18O.A0M().A0I(c46861MTk.A00, AnonymousClass001.A08("com.facebook.orca.ACTION_PREPEND_AI_SUMMONING_COMMAND"));
                    }
                } else if ((AnonymousClass001.A1Q(uriA04, "fb-messenger") || AnonymousClass001.A1Q(uriA04, "fb-messenger-secure")) && AnonymousClass000.A00(117).equals(uriA04.getAuthority())) {
                    HQV hqv = (HQV) C272118f.A01(101306);
                    Context context = c46861MTk.A00;
                    Intent intentAu1 = hqv.Au1(context, uriA04.toString());
                    if (intentAu1 == null) {
                        intentAu1 = AbstractC93734aB.A0D(uriA04);
                        intentAu1.addFlags(268435456);
                    }
                    if (!(context instanceof Activity)) {
                        intentAu1.addFlags(268435456);
                    }
                    AbstractC93754aD.A0c(c46861MTk.A03).A0F(ECE.A00(332)).A0B(context, intentAu1);
                } else if (!AbstractC17990lQ.A00(uriA04)) {
                    if (AbstractC18130li.A0V(strA03, "migration/terms", false)) {
                        AbstractC22359AkK.A0W().A0D(c46861MTk.A00, uriA04, fbUserSession, EnumC93794aH.A1V);
                    } else {
                        ((C140926iV) C273418w.A0D(c46861MTk.A01)).A0M(c46861MTk.A00, uriA04, fbUserSession, "MessengerQPActionHandlerDelegate.actionHandled");
                    }
                }
            }
        }
        int iOrdinal = enumC46617MHz.ordinal();
        if (iOrdinal != 0) {
            C46874MTy c46874MTyA00 = A00();
            C273418w.A0G(this.A09);
            C121225nQ c121225nQ = c46874MTyA00.A01;
            if (iOrdinal != 1) {
                EnumC124815uB enumC124815uB = EnumC124815uB.A03;
                c119195jf = c46874MTyA00.A02;
                c121225nQ.A02(enumC124815uB, c119195jf.A00._promotionId);
                c121295nX = c46874MTyA00.A00;
                str = c46874MTyA00.A03;
                C24750yX.A0G(str, 1);
                str2 = "dismiss";
            } else {
                EnumC124815uB enumC124815uB2 = EnumC124815uB.A06;
                c119195jf = c46874MTyA00.A02;
                c121225nQ.A02(enumC124815uB2, c119195jf.A00._promotionId);
                c121295nX = c46874MTyA00.A00;
                str = c46874MTyA00.A03;
                C24750yX.A0G(str, 1);
                str2 = "secondary";
            }
        } else {
            C46874MTy c46874MTyA002 = A00();
            C273418w.A0G(this.A09);
            C121225nQ c121225nQ2 = c46874MTyA002.A01;
            EnumC124815uB enumC124815uB3 = EnumC124815uB.A05;
            c119195jf = c46874MTyA002.A02;
            c121225nQ2.A02(enumC124815uB3, c119195jf.A00._promotionId);
            c121295nX = c46874MTyA002.A00;
            str = c46874MTyA002.A03;
            C24750yX.A0G(str, 1);
            str2 = "primary";
        }
        C121295nX.A00(c121295nX, c119195jf, str, str2, map);
        C273418w.A0G(this.A0A);
        if (AbstractC33474FqD.A00(action)) {
            A03();
        }
    }

    public static final void A02(NM5 nm5, String str, Map map) {
        AbstractC120575mF abstractC120575mF;
        EnumC61062pl enumC61062plAeh;
        C46874MTy c46874MTyA00 = nm5.A00();
        C273418w.A0G(nm5.A09);
        C121225nQ c121225nQ = c46874MTyA00.A01;
        C119195jf c119195jf = c46874MTyA00.A02;
        String str2 = c119195jf.A00._promotionId;
        C24750yX.A0G(str2, 0);
        C121225nQ.A00(c121225nQ);
        ((C124825uC) C273418w.A0D(c121225nQ.A01)).A04(EnumC124815uB.A04, str2);
        C121295nX c121295nX = c46874MTyA00.A00;
        String str3 = c46874MTyA00.A03;
        boolean zA1W = AbstractC93744aC.A1W(str3);
        C0Ma c0Ma = (C0Ma) c121295nX.A04.invoke(c121295nX.A00);
        if (C0JZ.A00(c0Ma)) {
            QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
            c0Ma.A0B("promotion_id", C18O.A0c(quickPromotionDefinition._promotionId));
            c0Ma.A0B("context_surface_id", C18O.A0c(str3));
            String str4 = quickPromotionDefinition.A03;
            if (str4 == null) {
                str4 = "";
            }
            c0Ma.A0C(AbstractC93724aA.A00(1481), str4);
            c0Ma.A00.A6Z("extra_client_data", map);
            c0Ma.Beo();
        }
        C118995iy c118995iy = (C118995iy) C273418w.A0D(nm5.A03);
        FbUserSession fbUserSession = nm5.A01;
        N1k n1kA00 = c118995iy.A00(fbUserSession);
        if (n1kA00 != null) {
            n1kA00.A01("IMPRESSION", str, null, C18N.A13(C18O.A0c(nm5.A0C._promotionId)), Long.parseLong(nm5.A0D));
        }
        String strA00 = AbstractC47352Mgg.A00(nm5.A02, nm5.A0C._promotionId);
        if (strA00 != null && strA00.length() != 0) {
            C18O.A1H(C273418w.A0A(nm5.A05), AbstractC121185nL.A01(strA00), C273418w.A0B(nm5.A05).Atr(AbstractC121185nL.A01(strA00), zA1W ? 1 : 0));
            C18P.A13(nm5.A04.A00, C273418w.A0A(nm5.A05), C18O.A0K(AbstractC121185nL.A06, Uri.encode(strA00)));
        }
        if (C18N.A1X(C1CO.A08(), 36310521104957872L) && (abstractC120575mF = (AbstractC120575mF) ((C58342jQ) C273418w.A0D(nm5.A06)).A0W(fbUserSession, AbstractC120575mF.class, nm5.A0D)) != null && (enumC61062plAeh = abstractC120575mF.Aeh()) != null) {
            ((C124835uD) C273418w.A0D(((MPO) AbstractC29061Hl.A06(fbUserSession, 131690)).A00)).A02(AbstractC93724aA.A00(1516), enumC61062plAeh.locationName);
        }
        C273418w.A0G(nm5.A0A);
    }

    public final void A03() {
        C18P.A13(this.A04.A00, C273418w.A0A(this.A05), C18O.A0K(AbstractC121185nL.A04, Uri.encode(this.A0D)));
        C124825uC c124825uC = (C124825uC) AbstractC29061Hl.A06(this.A01, 98887);
        QuickPromotionDefinition quickPromotionDefinition = this.A0C;
        EnumC124815uB enumC124815uB = EnumC124815uB.A02;
        C24750yX.A0G(quickPromotionDefinition, 0);
        c124825uC.A04(enumC124815uB, quickPromotionDefinition._promotionId);
        InterstitialTrigger interstitialTrigger = this.A02;
        if (interstitialTrigger != null) {
            C58342jQ c58342jQ = (C58342jQ) C273418w.A0D(this.A06);
            FbUserSession fbUserSession = this.A01;
            String str = this.A0D;
            AbstractC93754aD.A1N(fbUserSession, str, 1);
            C58342jQ.A01(c58342jQ).A00();
            try {
                C119105jB c119105jBA04 = C58342jQ.A04(fbUserSession, c58342jQ, interstitialTrigger, AbstractC120575mF.class, str);
                InterfaceC58382jU interfaceC58382jU = null;
                if (c119105jBA04 != null) {
                    InterfaceC58382jU interfaceC58382jUA00 = c119105jBA04.A00();
                    if (AbstractC120575mF.class.isInstance(interfaceC58382jUA00)) {
                        interfaceC58382jU = interfaceC58382jUA00;
                    }
                }
                C58342jQ.A0M(c58342jQ);
                AbstractC120575mF abstractC120575mF = (AbstractC120575mF) interfaceC58382jU;
                if (abstractC120575mF != null) {
                    C61002pe c61002pe = abstractC120575mF.A00;
                    C119145jF c119145jF = ((C119125jD) C273418w.A0D(c61002pe.A0C)).A00;
                    C121275nV c121275nV = (C121275nV) C273418w.A0D(c61002pe.A0H);
                    C24750yX.A0G(c121275nV, 1);
                    Integer numA00 = c121275nV.A00(new SingletonImmutableSet(interstitialTrigger));
                    synchronized (c119145jF) {
                        if (numA00 != null) {
                            c119145jF.A02.remove(numA00);
                        }
                    }
                }
            } catch (Throwable th) {
                C58342jQ.A0M(c58342jQ);
                throw th;
            }
        }
    }

    public final void A04(Map map) {
        A01(this.A01, EnumC46617MHz.A03, this.A0B.primaryAction, map);
        String strA00 = AbstractC47352Mgg.A00(this.A02, this.A0C._promotionId);
        if (strA00 == null || strA00.length() == 0) {
            return;
        }
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A05);
        C28051Cd c28051Cd = AbstractC121185nL.A08;
        C18O.A1H(C273418w.A0A(this.A05), C18O.A0K(c28051Cd, Uri.encode(strA00)), C18N.A05(fbSharedPreferencesA0B, C18O.A0K(c28051Cd, Uri.encode(strA00))));
    }

    public final void A05(Map map) {
        A01(this.A01, EnumC46617MHz.A04, this.A0B.secondaryAction, map);
        String strA00 = AbstractC47352Mgg.A00(this.A02, this.A0C._promotionId);
        if (strA00 == null || strA00.length() == 0) {
            return;
        }
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A05);
        C28051Cd c28051Cd = AbstractC121185nL.A09;
        C18O.A1H(C273418w.A0A(this.A05), C18O.A0K(c28051Cd, Uri.encode(strA00)), C18N.A05(fbSharedPreferencesA0B, C18O.A0K(c28051Cd, Uri.encode(strA00))));
    }

    public final void A06(Map map) {
        A01(this.A01, EnumC46617MHz.A02, this.A0B.dismissAction, map);
        String strA00 = AbstractC47352Mgg.A00(this.A02, this.A0C._promotionId);
        if (strA00 == null || strA00.length() == 0) {
            return;
        }
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A05);
        C28051Cd c28051Cd = AbstractC121185nL.A01;
        C18O.A1H(C273418w.A0A(this.A05), C18O.A0K(c28051Cd, Uri.encode(strA00)), C18N.A05(fbSharedPreferencesA0B, C18O.A0K(c28051Cd, Uri.encode(strA00))));
    }
}
