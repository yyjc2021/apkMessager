package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.messaging.blocking.AdManageBlockingParam;
import com.facebook.messaging.blocking.ManageBlockingParam;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.threadview.DownloadAttachmentDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.google.common.base.Joiner;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.SortedSet;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6ZU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ZU extends C94E implements InterfaceC22325Ajm {
    public final /* synthetic */ C6SR A00;

    public C6ZU(C6TQ c6tq, C6SR c6sr) {
        this.A00 = c6sr;
        super.A00 = c6tq;
    }

    @Override // p000X.InterfaceC22326Ajn
    public void Bpn(Parcelable parcelable, MotionEvent motionEvent, View view, InterfaceC22329Ajq interfaceC22329Ajq) {
        C6SR c6sr = this.A00;
        if (C6SR.A14(c6sr)) {
            return;
        }
        C6SR.A12(parcelable, motionEvent, view, interfaceC22329Ajq, c6sr);
    }

    @Override // p000X.InterfaceC21944Ad3
    public void Bps(InterfaceC22234AiC interfaceC22234AiC) {
        C136146Zv c136146Zv;
        String str;
        String str2;
        String strJoin;
        Bundle bundleExtra;
        Bundle bundle;
        String string;
        Object obj;
        LBG lbg;
        final String str3;
        Message messageAz3 = interfaceC22234AiC.Az3();
        int iIntValue = interfaceC22234AiC.AdL().intValue();
        if (iIntValue != 7) {
            if (iIntValue == 6 || iIntValue == 8) {
                C6SR c6sr = this.A00;
                ImmutableSet immutableSet = C6SR.A4C;
                C136146Zv c136146Zv2 = (C136146Zv) c6sr.A2z.get();
                FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr);
                ThreadSummary threadSummaryA0k = AbstractC93734aB.A0k(c6sr);
                boolean zA0Q = C24750yX.A0Q(0, fbUserSessionA0M, messageAz3);
                ContentAppAttribution contentAppAttribution = messageAz3.A0A;
                if (contentAppAttribution == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Integer num = C0RG.A01;
                ThreadKey threadKey = messageAz3.A0V;
                String str4 = messageAz3.A1f;
                String str5 = contentAppAttribution.A04;
                C24750yX.A0B(str5);
                String str6 = contentAppAttribution.A07;
                if (str6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str7 = contentAppAttribution.A0A;
                ImmutableMap immutableMap = contentAppAttribution.A03;
                C24750yX.A0B(immutableMap);
                if (threadSummaryA0k == null || immutableMap.isEmpty()) {
                    strJoin = "";
                } else {
                    C1F6 c1f6 = new C1F6();
                    C4GG c4ggA0e = C18N.A0e(threadSummaryA0k.A1B);
                    while (c4ggA0e.hasNext()) {
                        ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                        C24750yX.A0F(threadParticipantA0j);
                        String str8 = C2NN.A00(threadParticipantA0j).f3830id;
                        if (str8 != null) {
                            c1f6.A08(str8);
                        }
                    }
                    ImmutableSet immutableSetBuild = c1f6.build();
                    C1F6 c1f62 = new C1F6();
                    for (Object obj2 : immutableMap.keySet()) {
                        if (immutableSetBuild.contains(obj2) && (obj = immutableMap.get(obj2)) != null) {
                            c1f62.A08(obj);
                        }
                    }
                    strJoin = new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(c1f62.build());
                    C24750yX.A0C(strJoin);
                }
                C0M4 c0m4 = c136146Zv2.A04.A00;
                MVO mvo = (MVO) c0m4.get();
                FbSharedPreferences fbSharedPreferences = mvo.A04;
                Integer num2 = (strJoin.length() == 0 || fbSharedPreferences.Ac7(C1DM.A4D, false)) ? C0RG.A0C : mvo.A02.now() - C18O.A06(fbSharedPreferences, C1DM.A48) >= ((long) mvo.A04.Atr(C1DM.A4C, 0)) * 86400000 ? C0RG.A00 : num;
                Intent intentA00 = C136146Zv.A00(fbUserSessionA0M, c136146Zv2, threadKey, num, str5, str6, str7, strJoin);
                Intent intentA002 = C136146Zv.A00(fbUserSessionA0M, c136146Zv2, threadKey, num, str5, str6, str7, "");
                if (intentA00 == null || intentA002 == null) {
                    c136146Zv2.A04(str5, str6);
                    return;
                }
                if (intentA002.hasExtra("al_applink_data") && intentA002.getBundleExtra("al_applink_data") != null && (bundleExtra = intentA002.getBundleExtra("al_applink_data")) != null && (bundle = bundleExtra.getBundle(Location.EXTRAS)) != null && (string = bundle.getString("com.facebook.orca.extra.PARTICIPANTS")) != null && string.length() != 0) {
                    throw C18N.A0k();
                }
                if (threadKey != null) {
                    int iIntValue2 = num2.intValue();
                    if (iIntValue2 != 0) {
                        if (iIntValue2 != zA0Q) {
                            C136146Zv.A01(intentA00, c6sr, c136146Zv2, threadKey);
                            return;
                        } else {
                            C136146Zv.A01(intentA002, c6sr, c136146Zv2, threadKey);
                            return;
                        }
                    }
                    DialogInterfaceOnClickListenerC21084A6i dialogInterfaceOnClickListenerC21084A6i = new DialogInterfaceOnClickListenerC21084A6i(0, intentA00, threadKey, c6sr, c136146Zv2);
                    DialogInterfaceOnClickListenerC21084A6i dialogInterfaceOnClickListenerC21084A6i2 = new DialogInterfaceOnClickListenerC21084A6i(0, intentA002, threadKey, c6sr, c136146Zv2);
                    MVO mvo2 = (MVO) c0m4.get();
                    C23061AwO c23061AwOA04 = new C93784aG().A04(c6sr.requireContext());
                    c23061AwOA04.A0M(2132025993);
                    Resources resources = mvo2.A01;
                    C0DK c0dk = new C0DK(resources);
                    c0dk.A03(resources.getString(2132025991));
                    c0dk.A06(new URLSpan("https://www.facebook.com/help/messenger-app/677222715664928/"), AbstractC22351AkC.A00(46), resources.getString(2132025992), 33);
                    c23061AwOA04.A0J(c0dk.A00());
                    c23061AwOA04.A0A(new NQb(dialogInterfaceOnClickListenerC21084A6i, mvo2, str5, str4));
                    c23061AwOA04.A0B(new NQg(dialogInterfaceOnClickListenerC21084A6i2, fbUserSessionA0M, mvo2, str5, str4), 2132021611);
                    TextView textView = (TextView) c23061AwOA04.A03().findViewById(R.id._name_removed__res_0x7f0b0de4);
                    if (textView != null) {
                        textView.setLinkTextColor(mvo2.A00.getColor(C01872._name_removed__res_0x7f1802a5));
                        textView.setMovementMethod(mvo2.A06);
                    }
                    C136166Zx.A01(mvo2.A03, "view_participants_dialog", str5, str4);
                    AbstractC93754aD.A1A(mvo2.A02, mvo2.A04.edit(), C1DM.A48);
                    return;
                }
                return;
            }
            C6SR c6sr2 = this.A00;
            ImmutableSet immutableSet2 = C6SR.A4C;
            C137266bz c137266bz = (C137266bz) c6sr2.A2c.get();
            FbUserSession fbUserSessionA0M2 = AbstractC93734aB.A0M(c6sr2);
            Context context = c6sr2.getContext();
            ThreadKey threadKey2 = c6sr2.A0g;
            User user = C6SR.A03(c6sr2).A04;
            ThreadSummary threadSummaryA0k2 = AbstractC93734aB.A0k(c6sr2);
            C0X0 childFragmentManager = c6sr2.getChildFragmentManager();
            if (c137266bz.A02 != null) {
                Integer numAdL = interfaceC22234AiC.AdL();
                if (numAdL == C0RG.A0N) {
                    int iOrdinal = ((MediaResource) C18N.A0p(C4IA.A01(interfaceC22234AiC.Az3()))).A0P.ordinal();
                    if (iOrdinal == 9) {
                        ComposerKeyboardManager.A02(c137266bz.A02.A0A, null, "gallery", null);
                        return;
                    } else {
                        if (iOrdinal == 12) {
                            c137266bz.A02.A0A.A08("voice_clip", "upload_audio_interstitial");
                            return;
                        }
                        return;
                    }
                }
                Integer num3 = C0RG.A00;
                if (numAdL != num3) {
                    if (numAdL == C0RG.A01) {
                        CallToAction callToActionAZr = interfaceC22234AiC.AZr();
                        if (callToActionAZr != null) {
                            GJL gjl = new GJL();
                            Uri uriAs8 = interfaceC22234AiC.As8();
                            Preconditions.checkNotNull(uriAs8);
                            gjl.A0D = uriAs8.toString();
                            gjl.A0E = interfaceC22234AiC.getIdentifier();
                            gjl.A03 = EnumC32459FLb.A04;
                            gjl.A06 = interfaceC22234AiC.Az3().A0V;
                            ((C34411GQb) c137266bz.A06.get()).A03(fbUserSessionA0M2, new CallToActionContextParams(gjl), callToActionAZr);
                            return;
                        }
                    } else {
                        if (numAdL != C0RG.A0C) {
                            if (numAdL == C0RG.A0Y) {
                                Message messageAz32 = interfaceC22234AiC.Az3();
                                ContentAppAttribution contentAppAttribution2 = messageAz32.A0A;
                                if (contentAppAttribution2 != null) {
                                    String str9 = contentAppAttribution2.A04;
                                    if (Platform.stringIsNullOrEmpty(str9)) {
                                        return;
                                    }
                                    GamesStartConfig gamesStartConfig = new GamesStartConfig(null, messageAz32.A0V, null, null, null, null, null, null, null, null, null, null, str9, null, AbstractC47194Me2.A00(C0RG.A0j), null, messageAz32.A1f, null, null, null, null, true, false);
                                    HRU hru = (HRU) C28231Dh.A01(c137266bz.A00, 101016);
                                    Context context2 = c137266bz.A02.getContext();
                                    Preconditions.checkNotNull(context2);
                                    hru.DCE(context2, gamesStartConfig);
                                    return;
                                }
                                return;
                            }
                            if (numAdL == C0RG.A02 || numAdL == C0RG.A03) {
                                ABI abi = (ABI) interfaceC22234AiC;
                                CurrencyAmount currencyAmount = new CurrencyAmount(abi.A03, abi.A00);
                                Integer numAdL2 = interfaceC22234AiC.AdL();
                                C201149gV c201149gV = (C201149gV) AbstractC272018e.A07(context, 68615);
                                int iIntValue3 = numAdL2.intValue();
                                if (iIntValue3 == 10) {
                                    lbg = LBG.A0G;
                                } else if (iIntValue3 != 11) {
                                    return;
                                } else {
                                    lbg = LBG.A0F;
                                }
                                c201149gV.A00(context, childFragmentManager, fbUserSessionA0M2, threadKey2, threadSummaryA0k2, currencyAmount, lbg, user, num3);
                                return;
                            }
                            if (numAdL == C0RG.A1O) {
                                final JUE jue = (JUE) C1C7.A03(c137266bz.A01, fbUserSessionA0M2, 115199);
                                final Context context3 = c137266bz.A02.getContext();
                                Preconditions.checkNotNull(context3);
                                ThreadKey threadKey3 = interfaceC22234AiC.Az3().A0V;
                                Preconditions.checkNotNull(threadKey3);
                                final long j = threadKey3.A02;
                                User userA00 = jue.A06.A00(C18N.A0a(String.valueOf(j)));
                                if (userA00 == null || (str3 = userA00.A0a.displayName) == null) {
                                    str3 = "";
                                }
                                jue.A03.get();
                                FbUserSession fbUserSession = jue.A01;
                                C24750yX.A0G(fbUserSession, 0);
                                if (C272118f.A01(131141) == C02P.A0X && AbstractC112195Nk.A00(fbUserSession).Ac4(54324687687385134L)) {
                                    ((JY4) C28231Dh.A01(context3, 99545)).A02(fbUserSession, new Function0() { // from class: X.KbO
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            JUE jue2 = jue;
                                            JUE.A00(context3, jue2, str3, j);
                                            return null;
                                        }
                                    });
                                    return;
                                } else {
                                    JUE.A00(context3, jue, str3, j);
                                    return;
                                }
                            }
                            return;
                        }
                        Message messageAz33 = interfaceC22234AiC.Az3();
                        if (messageAz33 == null) {
                            return;
                        }
                        ContentAppAttribution contentAppAttribution3 = messageAz33.A0A;
                        Preconditions.checkNotNull(contentAppAttribution3);
                        c136146Zv = (C136146Zv) c137266bz.A03.get();
                        str = contentAppAttribution3.A04;
                        str2 = contentAppAttribution3.A07;
                        Preconditions.checkNotNull(str2);
                    }
                }
                UserKey userKeyA0a = C18N.A0a(interfaceC22234AiC.getIdentifier());
                C1289265n c1289265n = (C1289265n) c137266bz.A05.get();
                C51S c51s = (C51S) c137266bz.A04.get();
                C24750yX.A0G(userKeyA0a, 0);
                ThreadKey threadKeyA00 = C51S.A00(c51s, userKeyA0a);
                Preconditions.checkNotNull(threadKeyA00);
                c1289265n.A06(threadKeyA00, AbstractC202209iZ.A00(interfaceC22234AiC.AdL()));
                return;
            }
            return;
        }
        C6SR c6sr3 = this.A00;
        ImmutableSet immutableSet3 = C6SR.A4C;
        c6sr3.A0a.A1c();
        ContentAppAttribution contentAppAttribution4 = messageAz3.A0A;
        AnonymousClass066.A00(contentAppAttribution4);
        c136146Zv = (C136146Zv) c6sr3.A2z.get();
        str = contentAppAttribution4.A04;
        str2 = contentAppAttribution4.A07;
        c136146Zv.A04(str, str2);
    }

    @Override // p000X.InterfaceC21985Adi
    public void Bq3() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        Iterator it = c6sr.A13.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC164597mS) it.next()).Bq3();
        }
    }

    @Override // p000X.InterfaceC22326Ajn
    public void Buu(MotionEvent motionEvent, View view, C181488gO c181488gO) throws Resources.NotFoundException {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A0q.CAT(motionEvent, view, c181488gO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22326Ajn
    public void C1S(InterfaceC22329Ajq interfaceC22329Ajq) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        C6SR c6sr = this.A00;
        if (C6SR.A14(c6sr)) {
            return;
        }
        C6TQ c6tq = c6sr.A0q;
        Capabilities capabilities = c6sr.A1M;
        C24750yX.A0G(capabilities, 2);
        C6UQ c6uq = c6tq.A0E;
        Message messageB38 = interfaceC22329Ajq.B38();
        if (messageB38 == null || messageB38.A1f == null || !(interfaceC22329Ajq instanceof C181488gO) || C4IA.A03(messageB38)) {
            return;
        }
        FbUserSession fbUserSession = c6uq.A00;
        if (capabilities.A00(18) || capabilities.A00(139)) {
            C4IH c4ih = (C4IH) c6uq.A06.get();
            InterfaceC1519378y interfaceC1519378y = c6uq.A0Q;
            if (c4ih.A03(C5T5.A02(InterfaceC1519378y.A00(interfaceC1519378y))) || AbstractC209759yW.A00(fbUserSession, InterfaceC1519378y.A00(interfaceC1519378y)) || C2TH.A0C(InterfaceC1519378y.A00(interfaceC1519378y))) {
                return;
            }
            if (interfaceC22329Ajq.BBO() == EnumC181448gJ.A0G) {
                Message message = ((C181488gO) interfaceC22329Ajq).A03;
                AbstractC272018e.A05(147969);
                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y = c118265hNBG0.A0y()) != null && (c118285hPA11 = c118275hOA0y.A11()) != null && C6UQ.A0V.contains(c118285hPA11.A0t(3575610))) {
                    return;
                }
            }
            ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y);
            C209159wu c209159wu = new C209159wu(messageB38, threadSummaryA00, new C177528Vl(threadSummaryA00, capabilities, messageB38.A0l, messageB38.A00().A01).BOB(((C179038bH) C1C7.A04(fbUserSession, 115225)).A00), c6uq, (C179028bG) C1C7.A04(fbUserSession, 67001), interfaceC22329Ajq, capabilities);
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) interfaceC1519378y.AiQ().A06.A01(ThreadThemeInfo.class);
            if (threadThemeInfo != null) {
                ImmutableList immutableList = threadThemeInfo.A0e;
                if (!immutableList.isEmpty()) {
                    c209159wu.A00(((ThreadThemeReactionAssetInfo) immutableList.get(0)).A04);
                    return;
                }
            }
            ((InterfaceC22346Ak7) C1C7.A04(fbUserSession, 66588)).B8q(new C187998sv(c209159wu, 1));
        }
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9P(Message message, C181488gO c181488gO) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A2b.get();
        FbUserSession fbUserSession = c6sr.A0F;
        if (fbUserSession == null) {
            AnonymousClass066.A00(fbUserSession);
            throw C0RU.createAndThrow();
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322224889875190L) || (c6sr.A1M.A00(136) && c6sr.A3Q.A03)) {
            if (c181488gO == null || !C2TH.A0C(c181488gO.A05) || c181488gO.A04.A02(AbstractC165597oP.A00(27))) {
                c6sr.A3e.add(message);
                c6sr.A0H.A01(new Runnable() { // from class: X.AQb
                    public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$25$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C6SR c6sr2 = this.A00.A00;
                        ImmutableSet immutableSet2 = C6SR.A4C;
                        C6SR.A0M((Message) c6sr2.A3e.first(), c6sr2);
                    }
                }, "ivm_debouncer_task_key");
            }
        }
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9R(Message message) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C134986Uu.A00(c6sr.A2F, "Enter full screen");
        c6sr.A0e = message;
        AbstractC93734aB.A0I(c6sr.A3I).post(new RunnableC21526AQc(this));
        C6TQ c6tq = c6sr.A0q;
        EnumC105054wK enumC105054wK = EnumC105054wK.A0T;
        C6VJ c6vj = c6tq.A0J;
        c6vj.A00.Cgg(enumC105054wK, C6VJ.A00(c6vj), c6vj.A01);
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9S() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C134986Uu.A00(c6sr.A2F, "Exit full screen");
        c6sr.A0e = null;
        AbstractC93734aB.A0I(c6sr.A3I).post(new RunnableC21527AQd(this));
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9T(Message message) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        EnumEntries enumEntries = EnumC105054wK.A02;
        c6sr.A3c.remove(message.A1q);
        C6VJ c6vj = c6sr.A0q.A0J;
        c6vj.A00.Csa(C6VJ.A00(c6vj));
        c6sr.A0f = null;
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9V(Message message) {
        C142326lE c142326lEA05;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A2b.get();
        if (C18N.A1X(C1CO.A0A(AbstractC93734aB.A0M(c6sr)), 36322224889875190L) || (c6sr.A1M.A00(136) && c6sr.A3Q.A03)) {
            SortedSet sortedSet = c6sr.A3e;
            sortedSet.remove(message);
            Message message2 = c6sr.A0f;
            if (message2 != null && message2.equals(message) && (c142326lEA05 = C6SR.A05(message, c6sr)) != null) {
                EnumC105054wK enumC105054wK = EnumC105054wK.A1R;
                C138126dU c138126dU = c142326lEA05.A02;
                if (c138126dU != null) {
                    c138126dU.A0Y(enumC105054wK);
                }
                c6sr.A0f = null;
            }
            if (sortedSet.isEmpty()) {
                return;
            }
            C6SR.A0M((Message) sortedSet.first(), c6sr);
        }
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9W(Message message, EnumC105054wK enumC105054wK) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        if (enumC105054wK != EnumC105054wK.A2Y) {
            c6sr.A3c.remove(message.A1q);
        }
        C6VJ c6vj = c6sr.A0q.A0J;
        c6vj.A00.Csa(C6VJ.A00(c6vj));
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9X(Message message) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A3c.add(message.A1q);
        C6TQ c6tq = c6sr.A0q;
        EnumC105054wK enumC105054wK = EnumC105054wK.A24;
        C6VJ c6vj = c6tq.A0J;
        c6vj.A00.Cgg(enumC105054wK, C6VJ.A00(c6vj), c6vj.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    @Override // p000X.InterfaceC22325Ajm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C9f(Message message) {
        String str;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6UB c6ub = c6sr.A0q.A0B;
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null) {
            str = null;
        } else {
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
            if (instantGameInfoProperties != null) {
                str = instantGameInfoProperties.A0A;
            }
        }
        ((HRU) AbstractC93744aC.A0c(c6ub.A00, 1, 101016)).DCE(c6ub.A02.getContext(), new GamesStartConfig(new C52V(new C58955Tfe(c6ub)), c6ub.A03.BIw(), null, null, null, null, null, null, null, null, null, null, str, null, AbstractC47194Me2.A00(C0RG.A01), null, message.A1f, null, null, null, null, true, false));
    }

    @Override // p000X.InterfaceC22325Ajm
    public void C9g(Message message) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6UB c6ub = c6sr.A0q.A0B;
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null) {
            throw AnonymousClass001.A0O();
        }
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
        if (genericAdminMessageExtensibleData == null) {
            genericAdminMessageExtensibleData = null;
        }
        InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
        if (instantGameInfoProperties == null) {
            return;
        }
        String strA00 = AbstractC47194Me2.A00(C0RG.A0C);
        GamesStartConfig gamesStartConfig = new GamesStartConfig(new C52V(new C58956Tff(c6ub)), message.A0V, null, null, null, null, null, null, null, null, null, null, null, null, strA00, null, message.A1f, null, null, null, null, true, false);
        C84753wp c84753wp = (C84753wp) AbstractC93744aC.A0c(c6ub.A00, 1, 101007);
        Context context = c6ub.A02.getContext();
        String str = instantGameInfoProperties.A05;
        if (str == null) {
            str = "";
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c84753wp.A00(context, uriA04, gamesStartConfig);
    }

    @Override // p000X.InterfaceC22326Ajn
    public boolean CDR(MotionEvent motionEvent, View view, InterfaceC22329Ajq interfaceC22329Ajq) {
        C6SR c6sr = this.A00;
        C6SR.A14(c6sr);
        if (C6SR.A14(c6sr)) {
            return false;
        }
        return C6SR.A12(null, motionEvent, view, interfaceC22329Ajq, c6sr);
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.9qC] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.GSX, java.lang.Object] */
    @Override // p000X.InterfaceC22325Ajm
    public void CDh(ManageBlockingParam manageBlockingParam) throws NumberFormatException {
        ?? r1;
        String str;
        C6SR c6sr = this.A00;
        C6TQ c6tq = c6sr.A0q;
        FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr);
        C24750yX.A0G(fbUserSessionA0M, 1);
        final C6UF c6uf = c6tq.A0F;
        Bundle bundleA0G = C18N.A0G();
        InterfaceC1519378y interfaceC1519378y = c6uf.A0E;
        UserKey userKeyA0R = ThreadKey.A0R(interfaceC1519378y.BIw());
        bundleA0G.putParcelable("manageBlockParam", manageBlockingParam);
        User userBED = interfaceC1519378y.BED();
        String strA00 = userBED == null ? "" : userBED.A0a.A00();
        Context context = c6uf.A0C.getContext();
        String strA0f = C18O.A0f(context, strA00, 2132025084);
        if (manageBlockingParam instanceof AdManageBlockingParam) {
            AdManageBlockingParam adManageBlockingParam = (AdManageBlockingParam) manageBlockingParam;
            C0X0 childFragmentManager = c6uf.A0D.getChildFragmentManager();
            C0M4 c0m4 = c6uf.A08;
            ((G4z) c0m4.get()).A00 = new Object() { // from class: X.9qC
            };
            G4z g4z = (G4z) c0m4.get();
            Context context2 = c6uf.A0C.getContext();
            C24750yX.A0G(adManageBlockingParam, 1);
            C1518378o c1518378o = new C1518378o();
            c1518378o.A02 = "";
            c1518378o.A01 = adManageBlockingParam;
            c1518378o.A04 = true;
            String str2 = adManageBlockingParam.A03;
            if (str2 != null && str2.length() != 0) {
                GSX gsx = new GSX();
                gsx.A02 = 0;
                gsx.A03 = 2132026095;
                C1518378o.A01(gsx, c1518378o, "hide ad");
            }
            String str3 = adManageBlockingParam.A06;
            if (str3 != null && str3.length() != 0) {
                GSX gsx2 = new GSX();
                gsx2.A02 = 1;
                gsx2.A03 = 2132026096;
                C1518378o.A01(gsx2, c1518378o, "report ad");
            }
            String str4 = adManageBlockingParam.A05;
            if (str4 != null && str4.length() != 0) {
                GSX gsx3 = new GSX();
                gsx3.A02 = 2;
                gsx3.A03 = 2132026098;
                C1518378o.A01(gsx3, c1518378o, "why am i seeing this?");
            }
            String str5 = adManageBlockingParam.A02;
            if (str5 != null && str5.length() != 0) {
                GSX gsx4 = new GSX();
                gsx4.A02 = 3;
                gsx4.A03 = 2132026332;
                C1518378o.A01(gsx4, c1518378o, "What are sponsored messages?");
            }
            C4EB c4eb = g4z.A01;
            if (!c4eb.BaV()) {
                c4eb.Cm1();
            }
            MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
            menuDialogFragmentA06.A02 = new C35102Gkc(context2, childFragmentManager, fbUserSessionA0M, adManageBlockingParam, g4z);
            menuDialogFragmentA06.A0x(childFragmentManager, "sponsored_messages_manage_menu_dialog");
            return;
        }
        if (manageBlockingParam instanceof NotificationMessageManageParam) {
            c6uf.A0A.A00(context, c6uf.A0D.getChildFragmentManager(), fbUserSessionA0M, (NotificationMessageManageParam) manageBlockingParam, interfaceC1519378y.BIw(), InterfaceC1519378y.A00(interfaceC1519378y), false, null);
            return;
        }
        C200269do c200269do = (C200269do) c6uf.A09.get();
        ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(interfaceC1519378y);
        c6uf.A04.get();
        User userA0O = AbstractC93764aE.A0O(userKeyA0R, fbUserSessionA0M);
        boolean z = false;
        if (userA0O != null && userA0O.A0Z != null) {
            z = true;
        }
        C1518378o c1518378o2 = new C1518378o();
        c1518378o2.A00 = 2132025816;
        GSX gsx5 = new GSX();
        gsx5.A02 = 3;
        gsx5.A03 = 2132034222;
        C1518378o.A01(gsx5, c1518378o2, "block messages");
        if (z) {
            if (threadSummaryA00 != null) {
                if (!c200269do.A02.A02(threadSummaryA00.A0i).A02()) {
                    GSX gsx6 = new GSX();
                    r1.A02 = 1;
                    r1.A03 = 2132025691;
                    str = "unmute";
                    r1 = gsx6;
                } else {
                    Object obj = new Object();
                    r1.A02 = 0;
                    r1.A03 = 2132025685;
                    str = "mute";
                    r1 = obj;
                }
                C1518378o.A01(r1, c1518378o2, str);
                GSX gsx7 = new GSX();
                gsx7.A02 = 5;
                gsx7.A05 = strA0f;
                C1518378o.A01(gsx7, c1518378o2, ECE.A00(645));
            }
        } else if (threadSummaryA00 != null) {
            GSX gsx72 = new GSX();
            gsx72.A02 = 5;
            gsx72.A05 = strA0f;
            C1518378o.A01(gsx72, c1518378o2, ECE.A00(645));
        }
        c1518378o2.A01 = bundleA0G;
        MenuDialogFragment.A06(new MenuDialogParams(c1518378o2)).A0x(c6uf.A0D.getChildFragmentManager(), "manage_message_menu_dialog");
        c6uf.A06.get();
    }

    @Override // p000X.InterfaceC22325Ajm
    public void CFn(C197449Rs c197449Rs) throws NumberFormatException {
        C145666r4 c145666r4;
        EnumC143056mU enumC143056mU;
        String str;
        C34365GKb c34365GKbA02;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        FXI fxi = (FXI) c6sr.A2u.get();
        c6sr.requireContext();
        FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr);
        ThreadKey threadKey = c6sr.A0g;
        AnonymousClass066.A00(threadKey);
        C0X0 childFragmentManager = c6sr.getChildFragmentManager();
        C24750yX.A0H(fbUserSessionA0M, 1, threadKey);
        C24750yX.A0G(childFragmentManager, 4);
        if (((C34581eE) C273418w.A0D(fxi.A01)).A00()) {
            MontageCard montageCard = c197449Rs.A02;
            if (montageCard != null) {
                String str2 = montageCard.A0J;
                if (str2 == null || !str2.equalsIgnoreCase("ARCHIVED")) {
                    c34365GKbA02 = ((C145666r4) C273418w.A0D(fxi.A02)).A02(fbUserSessionA0M, EnumC143056mU.A0O);
                    c34365GKbA02.A0L = ImmutableList.m411of((Object) MontageBucketPreview.A0H.A01(montageCard, c197449Rs.A04, 1, false, c197449Rs.A06));
                    c34365GKbA02.A05 = threadKey;
                    MontageCard montageCard2 = c197449Rs.A02;
                    c34365GKbA02.A0J = montageCard2 != null ? montageCard2.A0G : null;
                    c34365GKbA02.A0F = montageCard2 != null ? montageCard2.A0K : null;
                } else {
                    c34365GKbA02 = ((C145666r4) C273418w.A0D(fxi.A02)).A02(fbUserSessionA0M, EnumC143056mU.A0I);
                    c34365GKbA02.A06 = montageCard;
                    c34365GKbA02.A05 = threadKey;
                }
                c34365GKbA02.A02(childFragmentManager);
                return;
            }
            c145666r4 = (C145666r4) C273418w.A0D(fxi.A02);
            enumC143056mU = EnumC143056mU.A0O;
            str = "Item does not contain montage info";
        } else {
            c145666r4 = (C145666r4) C273418w.A0D(fxi.A02);
            enumC143056mU = EnumC143056mU.A0O;
            str = "Stories is disabled";
        }
        c145666r4.A03(fbUserSessionA0M, enumC143056mU, null, str);
    }

    @Override // p000X.InterfaceC22325Ajm
    public void CIl(OtherAttachmentData otherAttachmentData) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        ThreadKey threadKey = c6sr.A0g;
        C24750yX.A0G(threadKey, 0);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(ECE.A00(716), threadKey);
        bundleA0G.putParcelable(ECE.A00(433), otherAttachmentData);
        DownloadAttachmentDialogFragment downloadAttachmentDialogFragment = new DownloadAttachmentDialogFragment();
        downloadAttachmentDialogFragment.setArguments(bundleA0G);
        downloadAttachmentDialogFragment.A0x(c6sr.getChildFragmentManager(), "download_attachment_dialog");
    }

    @Override // p000X.InterfaceC22016AeE
    public void CJX(CurrencyAmount currencyAmount) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6UN c6un = c6sr.A0q.A0H;
        C201149gV c201149gV = (C201149gV) AbstractC272018e.A07(c6un.A01, 68615);
        FbUserSession fbUserSession = c6un.A02;
        Context context = c6un.A07.getContext();
        InterfaceC1519378y interfaceC1519378y = c6un.A09;
        ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
        C60U c60uAiQ = interfaceC1519378y.AiQ();
        User user = c60uAiQ.A05;
        c201149gV.A00(context, c6un.A08.getChildFragmentManager(), fbUserSession, threadKeyBIw, c60uAiQ.A03, currencyAmount, LBG.A0S, user, C0RG.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC30123E9j
    public void CPM(C181488gO c181488gO) throws NumberFormatException {
        ThreadKey threadKey;
        MessageRepliedTo messageRepliedTo;
        ImmutableList immutableList;
        Message message = c181488gO.A03;
        if (message == null || (threadKey = message.A0V) == null || (messageRepliedTo = message.A0G) == null) {
            return;
        }
        String str = messageRepliedTo.A09;
        if (AbstractC29281Ij.A0A(str)) {
            return;
        }
        String str2 = message.A1k;
        if (str2 != null) {
            C6SR c6sr = this.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C34365GKb c34365GKbA02 = ((C145666r4) c6sr.A2w.get()).A02(AbstractC93734aB.A0M(c6sr), EnumC143056mU.A0O);
            c34365GKbA02.A0E = str2;
            c34365GKbA02.A05 = threadKey;
            C34365GKb.A01(c6sr.requireContext(), c6sr.getChildFragmentManager(), c34365GKbA02, null);
            return;
        }
        C6SR c6sr2 = this.A00;
        ImmutableSet immutableSet2 = C6SR.A4C;
        ((C138236df) c6sr2.A0P.get()).A03(EnumC125845w6.A0F, message);
        View view = c6sr2.mView;
        long j = messageRepliedTo.A00;
        if (j != -1 && view != null) {
            C205939po c205939po = (C205939po) c6sr2.A2j.get();
            FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr2);
            C8YU c8yu = c181488gO.A04;
            C18O.A1N(fbUserSessionA0M, 0, c8yu);
            AbstractC272018e.A05(68020);
            C209849yf.A00(fbUserSessionA0M, new ACV(view, fbUserSessionA0M, message, c8yu, threadKey, c205939po, j), AbstractC93734aB.A1F(16421), (int) j);
            return;
        }
        Integer num = c181488gO.A0G;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 17) {
                Context context = c6sr2.getContext();
                String str3 = messageRepliedTo.A0B;
                if (context == null || str3 == null) {
                    return;
                }
                AbstractC26282Car.A00(context, threadKey, C18N.A0a(str3), C0RG.A0N);
                return;
            }
            if (iIntValue == 16) {
                if (view == null || AbstractC93734aB.A0M(c6sr2) == null || (immutableList = messageRepliedTo.A07) == null || immutableList.isEmpty()) {
                    return;
                }
                String str4 = ((Attachment) immutableList.get(0)).A0K;
                String str5 = ((Attachment) immutableList.get(0)).A0F;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (str5 == null || str == null) {
                    return;
                }
                Context context2 = view.getContext();
                C0X0 childFragmentManager = c6sr2.getChildFragmentManager();
                ThreadKey threadKey2 = c6sr2.A0g;
                FbUserSession fbUserSessionA0M2 = AbstractC93734aB.A0M(c6sr2);
                C24750yX.A0G(context2, 0);
                C24750yX.A0H(interfaceC875145mA00, 1, str4);
                C18O.A1P(childFragmentManager, 5, fbUserSessionA0M2);
                if (threadKey2 != null) {
                    CUF cuf = (CUF) C1C7.A05(fbUserSessionA0M2, 83176);
                    C36194HIw c36194HIw = new C36194HIw(threadKey2, interfaceC875145mA00, context2, childFragmentManager, fbUserSessionA0M2, str5, str, 1);
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(cuf.A00, 82862);
                    long j2 = Long.parseLong(str4);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Rz1(24, j2, mailboxFeature, mailboxFutureImplA04), false);
                    mailboxFutureImplA04.addResultCallback(C273418w.A0E(cuf.A03), new C187358rd(c36194HIw, 21));
                    return;
                }
                return;
            }
        }
        ImmutableList immutableList2 = messageRepliedTo.A07;
        if (immutableList2 == null || immutableList2.isEmpty() || !((C178388a4) c6sr2.A0Q.get()).A02(c181488gO)) {
            C6SR.A0P(new MessageDeepLinkInfo(null, null, str, "", AnonymousClass001.A0x(), 1L, -1L, true), c6sr2, true);
        }
    }

    @Override // p000X.InterfaceC30123E9j
    public void CPN(C181488gO c181488gO) {
        String strA01;
        C6SR c6sr = this.A00;
        if (C6SR.A14(c6sr)) {
            return;
        }
        C114775aW c114775aW = (C114775aW) c6sr.A2r.get();
        AbstractC93734aB.A1P(c6sr);
        c114775aW.A0C(AbstractC76793hO.A00(25));
        C138236df c138236df = (C138236df) c6sr.A0P.get();
        AbstractC93734aB.A1P(c6sr);
        Message message = c181488gO.A03;
        EnumC125845w6 enumC125845w6 = EnumC125845w6.A0A;
        C24750yX.A0G(message, 1);
        C138236df.A00(C83W.SWIPE, enumC125845w6, null, message, c138236df);
        c6sr.A0a.A1r(message);
        if (!AbstractC182408iA.A05(message) || (strA01 = AbstractC182408iA.A01(c6sr.requireContext())) == null) {
            return;
        }
        c6sr.A0a.A1m(C2ON.A0Q, Collections.singletonList(new BTO(C0RG.A0j, strA01)));
    }

    @Override // p000X.InterfaceC21994Adr
    public void CQn(Message message) {
        AbstractC62992t9 fj2;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6TQ c6tq = c6sr.A0q;
        Capabilities capabilities = c6sr.A1M;
        C24750yX.A0G(capabilities, 1);
        C134776Tz c134776Tz = c6tq.A07;
        if (c134776Tz.A0W.getChildFragmentManager().A0a("resend_dialog") == null) {
            c134776Tz.A0A.get();
            SeN seN = (SeN) C1C7.A04(c134776Tz.A06, 164045);
            String str = message.A1f;
            if (str == null) {
                Throwable thA0T = AnonymousClass001.A0T("Cannot query for message without id");
                fj2 = new FJ2();
                fj2.setException(thA0T);
            } else {
                ThreadKey threadKey = message.A0V;
                if (threadKey != null) {
                    C1070751e c1070751eA02 = ((C37771kB) AbstractC29061Hl.A06(seN.A00, 98354)).A02(Long.valueOf(threadKey.A0x()), str);
                    C26G c26g = C26G.A01;
                    fj2 = C2AA.A00(new C35924H7o(new ECX(6), 2), new C2C3(c1070751eA02.Cwv(c26g)), c26g);
                } else {
                    Throwable thA0T2 = AnonymousClass001.A0T("Cannot query for message without thread key");
                    fj2 = new FJ2();
                    fj2.setException(thA0T2);
                }
            }
            C1E6.A0C(c134776Tz.A0O, new H8K(3, capabilities, message, c134776Tz), fj2);
        }
    }

    @Override // p000X.InterfaceC22325Ajm
    public void CUS() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C6TQ c6tq = c6sr.A0q;
        FbUserSession fbUserSessionA0M = AbstractC93734aB.A0M(c6sr);
        C24750yX.A0G(fbUserSessionA0M, 0);
        C6UF c6uf = c6tq.A0F;
        InterfaceC1519378y interfaceC1519378y = c6uf.A0E;
        User user = interfaceC1519378y.AiQ().A05;
        if (user == null || !user.A0D()) {
            return;
        }
        ThreadKey threadKeyBIw = interfaceC1519378y.BIw();
        if (threadKeyBIw != null) {
            c6uf.A07.get();
            new C34447GSv(fbUserSessionA0M, c6uf.A00).A0I(user.A17, 46, threadKeyBIw.A0w());
        }
        AbstractC57641SsI.A00(c6uf.A0D.getChildFragmentManager(), interfaceC1519378y.BJ8(), user);
    }

    @Override // p000X.InterfaceC22325Ajm
    public void Cdc(C142326lE c142326lE) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A3a.remove(c142326lE);
    }

    @Override // p000X.InterfaceC22325Ajm
    public void Cdd(C142326lE c142326lE) {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A3a.add(c142326lE);
    }
}
