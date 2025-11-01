package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ATW implements Runnable {
    public static final String __redex_internal_original_name = "EffectSharedStateImpl$handleEffectApplied$3";
    public final /* synthetic */ C9Y9 A00;
    public final /* synthetic */ C8HU A01;
    public final /* synthetic */ Integer A02;

    public ATW(C9Y9 c9y9, C8HU c8hu, Integer num) {
        this.A01 = c8hu;
        this.A00 = c9y9;
        this.A02 = num;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0116  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        EffectItem effectItem;
        EffectItem effectItem2;
        EffectItem effectItem3;
        InteractiveEffectMetadata interactiveEffectMetadata;
        EffectItem effectItem4;
        boolean zA0K;
        C8HU c8hu = this.A01;
        EffectItem effectItem5 = c8hu.A00;
        c8hu.A0D = effectItem5 != null ? AbstractC165627oS.A1V(effectItem5.A12 ? 1 : 0) : false;
        for (AbstractC1919993c abstractC1919993c : c8hu.A0S) {
            if (abstractC1919993c != null) {
                abstractC1919993c.A00();
                C9Y9 c9y9 = this.A00;
                if (c9y9 == C9Y9.A02) {
                    EffectItem effectItem6 = c8hu.A03;
                    Long lA0k = effectItem6 != null ? AbstractC165617oR.A0k(effectItem6) : null;
                    if (abstractC1919993c instanceof C193749Cl) {
                        C193749Cl c193749Cl = (C193749Cl) abstractC1919993c;
                        switch (c193749Cl.f665$t) {
                            case 2:
                                C91Z c91z = (C91Z) c193749Cl.A00;
                                boolean z = false;
                                c91z.A00 = 0;
                                EffectItem effectItem7 = AbstractC165627oS.A0O(c91z.A08).A00;
                                c91z.A05.post(new APM(c91z));
                                CallModel callModelA01 = C8QN.A01(AbstractC165637oT.A0k(c91z.A0A));
                                if (callModelA01 != null) {
                                    zA0K = C8R2.A0K(callModelA01);
                                    int i = callModelA01.inCallState;
                                    if (i == 1 || i == 4 || i == 2) {
                                    }
                                    if (effectItem7 != null && (!zA0K || !z)) {
                                        c91z.A03 = effectItem7.A0a;
                                        if (effectItem7.A0W != null) {
                                            c91z.A02 = effectItem7.A0O;
                                            c91z.A01 = effectItem7.A00;
                                            break;
                                        }
                                    }
                                } else {
                                    zA0K = false;
                                }
                                z = true;
                                if (effectItem7 != null) {
                                    c91z.A03 = effectItem7.A0a;
                                    if (effectItem7.A0W != null) {
                                    }
                                }
                                break;
                            case 3:
                                C273418w.A0G(((C208059uE) c193749Cl.A00).A05);
                                VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                                if (videoEffectCommunicationApiA00 != null) {
                                    videoEffectCommunicationApiA00.setGroupEffectStatus(lA0k, 5);
                                    break;
                                }
                                break;
                        }
                    } else if (abstractC1919993c instanceof C191398zc) {
                        C191398zc c191398zc = (C191398zc) abstractC1919993c;
                        switch (c191398zc.f604$t) {
                            case 0:
                                C175558Hj c175558Hj = (C175558Hj) c191398zc.A00;
                                EffectItem effectItem8 = c175558Hj.A00;
                                if ((effectItem8 != null && effectItem8.A05()) || c175558Hj.A04()) {
                                    for (C9a6 c9a6 : c175558Hj.A0C) {
                                        if (c9a6 instanceof C193729Cj) {
                                            C193729Cj c193729Cj = (C193729Cj) c9a6;
                                            if (c193729Cj.f664$t != 0) {
                                                InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = (InteractiveEffectNotificationFeature) c193729Cj.A00;
                                                C0M4 c0m4 = interactiveEffectNotificationFeature.A04.A00;
                                                if (((C175558Hj) c0m4.get()).A04()) {
                                                    C8HU c8huA0O = AbstractC165627oS.A0O(((C175558Hj) c0m4.get()).A09);
                                                    String str = (c8huA0O == null || (effectItem3 = c8huA0O.A00) == null || !effectItem3.A05() || (interactiveEffectMetadata = effectItem3.A0F) == null) ? null : interactiveEffectMetadata.A00;
                                                    String str2 = ((C175558Hj) c0m4.get()).A02;
                                                    if (str2 == null) {
                                                        C24750yX.A0O("_applierId");
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    FbUserSession fbUserSession = interactiveEffectNotificationFeature.A01;
                                                    if (C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, str2)) {
                                                        C8KB c8kb = ((AbstractC199529br) interactiveEffectNotificationFeature).A00;
                                                        if (c8kb != null) {
                                                            C9Z8 c9z8 = C9Z8.A1B;
                                                            String strA0l = AbstractC93744aC.A0l(interactiveEffectNotificationFeature.A00.getResources(), str, 2132032112);
                                                            C24750yX.A0C(strA0l);
                                                            C8KB.A00(c8kb, c9z8, strA0l);
                                                        }
                                                    } else {
                                                        AbstractC165617oR.A0L(interactiveEffectNotificationFeature.A05).A00(interactiveEffectNotificationFeature.A00, fbUserSession, C18N.A0a(str2)).A02(new C21194ABy(interactiveEffectNotificationFeature, str));
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else {
                                                EffectActivity effectActivity = (EffectActivity) c193729Cj.A00;
                                                if (!((C175558Hj) C1C7.A04(effectActivity.A01, 66439)).A04()) {
                                                    effectActivity.finish();
                                                }
                                            }
                                        } else {
                                            C191388zb c191388zb = (C191388zb) c9a6;
                                            if (1 - c191388zb.f603$t == 0) {
                                                C8JB c8jb = (C8JB) c191388zb.A00;
                                                C0M4 c0m42 = c8jb.A0a.A00;
                                                if (((C175558Hj) c0m42.get()).A04()) {
                                                    ImmutableList immutableListA0F = c8jb.A0F();
                                                    C8I3 c8i3 = C8I3.INTERACTIVE;
                                                    if (immutableListA0F.contains(c8i3) && c8jb.A0E() != c8i3) {
                                                        c8jb.A0J(c8i3);
                                                    }
                                                }
                                                if (c8jb.A02 == C8JC.A06 && ((C175558Hj) c0m42.get()).A04()) {
                                                    c8jb.A0I(C8JC.A08);
                                                }
                                            }
                                        }
                                    }
                                }
                                c175558Hj.A00 = AbstractC165627oS.A0O(c175558Hj.A09).A00;
                                break;
                            case 3:
                                A2B a2b = (A2B) c191398zc.A00;
                                C8HU c8hu2 = a2b.A02;
                                if (c8hu2 != null && (effectItem4 = c8hu2.A00) != null && effectItem4.A04()) {
                                    A2B.A01(a2b);
                                    break;
                                }
                                break;
                        }
                    }
                }
                if (c9y9 == C9Y9.A04) {
                    Integer num = this.A02;
                    if (abstractC1919993c instanceof C193749Cl) {
                        C193749Cl c193749Cl2 = (C193749Cl) abstractC1919993c;
                        if (7 - c193749Cl2.f665$t == 0) {
                            EffectImplementation effectImplementation = (EffectImplementation) c193749Cl2.A00;
                            C0M4 c0m43 = effectImplementation.A0A.A00;
                            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m43);
                            C28051Cd c28051Cd = AbstractC103204s7.A0H;
                            int iAtr = fbSharedPreferencesA0R.Atr(c28051Cd, 0);
                            C273418w.A0G(effectImplementation.A06);
                            AbstractC93764aE.A0i();
                            int iA08 = C18N.A08(C1CO.A08(), 36600693389530645L);
                            if (num == C0RG.A0u && AbstractC165627oS.A0O(effectImplementation.A09).A0E() && iAtr < iA08) {
                                C8KB c8kb2 = ((AbstractC199529br) effectImplementation).A00;
                                if (c8kb2 != null) {
                                    c8kb2.A03(new C194939Hi(null, null, EnumC34131dQ.A4r, EnumC45771zl.SIZE_32, null, null, C9Z8.A1C, C18N.A0t(effectImplementation.A01, 2132032447), null, C17700kr.A00, 0, C01903.gray_notification_circle_background, 3000L, false));
                                }
                                int iAtr2 = C18N.A0R(c0m43).Atr(c28051Cd, 0) + 1;
                                C48c c48cA0U = C18P.A0U(c0m43);
                                c48cA0U.Ck8(c28051Cd, iAtr2);
                                c48cA0U.commit();
                            }
                        }
                    }
                }
            }
        }
        ((C40561pr) AbstractC29061Hl.A06(c8hu.A0E, 68177)).A04(EnumC175668Hv.A08);
        if (this.A00 != C9Y9.A02 || (effectItem = c8hu.A00) == (effectItem2 = c8hu.A03)) {
            return;
        }
        if (effectItem == null || effectItem.A06()) {
            C8HU.A02(c8hu, effectItem2, null, "rtc_effect_changed", (String) AbstractC93754aD.A0l(66270));
        } else {
            C8HU.A02(c8hu, effectItem2, effectItem, "rtc_effect_changed", (String) AbstractC93754aD.A0l(66270));
        }
    }
}
