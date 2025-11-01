package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.SwitchPreferenceCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.channelinvitebutton.ChannelInviteButtonImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.messaging.threadview.notificationbanner.view.ThreadViewAggregatedNotificationView;
import com.facebook.messaging.threadview.notificationbanner.view.ThreadViewMultiLineNotificationView;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public final class TXt implements View.OnClickListener {

    /* renamed from: $t */
    public final int f3341$t;
    public final Object A00;

    public TXt(C56319S0n c56319S0n, int i) {
        this.f3341$t = i;
        switch (i) {
            case 3:
            case 4:
            case 5:
                this.A00 = c56319S0n;
                break;
            default:
                this.A00 = c56319S0n;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        C56319S0n c56319S0n;
        String strA00;
        int iA05;
        int i;
        CheckBoxPreference checkBoxPreference;
        switch (this.f3341$t) {
            case 0:
                iA05 = C0DX.A05(1840152192);
                Preference preference = (Preference) this.A00;
                if (preference instanceof SwitchPreferenceCompat) {
                    SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) preference;
                    Preference.A02(switchPreferenceCompat);
                    if (((AccessibilityManager) switchPreferenceCompat.A0b.getSystemService("accessibility")).isEnabled()) {
                        SwitchPreferenceCompat.A00(view.findViewById(R.id._name_removed__res_0x7f0b1626), switchPreferenceCompat);
                        checkBoxPreference = switchPreferenceCompat;
                        checkBoxPreference.A0S(view.findViewById(android.R.id.summary));
                    }
                    i = 549793157;
                } else if (preference instanceof SwitchPreference) {
                    SwitchPreference switchPreference = (SwitchPreference) preference;
                    Preference.A02(switchPreference);
                    if (((AccessibilityManager) switchPreference.A0b.getSystemService("accessibility")).isEnabled()) {
                        SwitchPreference.A00(view.findViewById(android.R.id.switch_widget), switchPreference);
                        checkBoxPreference = switchPreference;
                        checkBoxPreference.A0S(view.findViewById(android.R.id.summary));
                    }
                    i = 549793157;
                } else {
                    if (preference instanceof CheckBoxPreference) {
                        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) preference;
                        Preference.A02(checkBoxPreference2);
                        if (((AccessibilityManager) checkBoxPreference2.A0b.getSystemService("accessibility")).isEnabled()) {
                            CheckBoxPreference.A00(view.findViewById(android.R.id.checkbox), checkBoxPreference2);
                            checkBoxPreference = checkBoxPreference2;
                            checkBoxPreference.A0S(view.findViewById(android.R.id.summary));
                        }
                    } else {
                        Preference.A02(preference);
                    }
                    i = 549793157;
                }
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-428634490);
                VoiceClipKeyboardView voiceClipKeyboardView = (VoiceClipKeyboardView) this.A00;
                TAR tar = voiceClipKeyboardView.A07;
                if (tar != null) {
                    tar.A00.A04.AHf(new C39007Ief(voiceClipKeyboardView, 1), new String[]{AnonymousClass000.A00(17)});
                }
                i = 298613191;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(79770572);
                Intent intentA00 = C122035or.A00();
                C58538TMj c58538TMj = (C58538TMj) this.A00;
                ((C06I) C273418w.A0D(c58538TMj.A04)).A06().A0B(c58538TMj.A00, intentA00);
                C48c c48cEdit = c58538TMj.A07.edit();
                c48cEdit.putBoolean(C1DM.A0Y, true);
                c48cEdit.commit();
                c58538TMj.A0A = false;
                i = -1017605874;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                c56319S0n = (C56319S0n) this.A00;
                C1SJ c1sj = (C1SJ) c56319S0n.A0n.get();
                FbUserSession fbUserSession = c56319S0n.A0L;
                AbstractC56224RyX.A0p(c1sj, fbUserSession, c56319S0n, "tap_omni_picker_head");
                C5PQ c5pq = c56319S0n.A1N;
                if (AbstractC56225RyY.A1V(fbUserSession) && AbstractC56224RyX.A1S()) {
                    C5PQ.A01(c5pq);
                    C186048pM.A02(EnumC186058pN.OMNI_PICKER, null, 7);
                }
                if (!C56319S0n.A11(SUL.OMNI_PICKER, c56319S0n)) {
                    C56319S0n.A0b(c56319S0n);
                    return;
                } else {
                    strA00 = "toggle_omni_picker_static_bubble";
                    break;
                }
                break;
            case 4:
                c56319S0n = (C56319S0n) this.A00;
                C1SJ c1sj2 = (C1SJ) c56319S0n.A0n.get();
                FbUserSession fbUserSession2 = c56319S0n.A0L;
                AbstractC56224RyX.A0p(c1sj2, fbUserSession2, c56319S0n, "tap_montage_chat_head");
                ImmutableList immutableListA00 = S1B.A00(c56319S0n.A1Z);
                if (!immutableListA00.isEmpty()) {
                    C5PQ c5pq2 = c56319S0n.A1N;
                    if (AbstractC56225RyY.A1V(fbUserSession2) && AbstractC56224RyX.A1S()) {
                        C5PQ.A01(c5pq2);
                        C186048pM.A02(EnumC186058pN.MONTAGE_VIEWER, null, 7);
                    }
                    FWf fWf = (FWf) c56319S0n.A0l.get();
                    if (immutableListA00.isEmpty()) {
                        C18P.A0O().DBR("ChatHeadMontageUtils", "Attempting to open montage viewer with no data");
                        return;
                    } else {
                        ((GK6) AbstractC93744aC.A0f(fWf.A01, 99217)).A00(fbUserSession2, new C30616EWi(fWf, fbUserSession2, 7), immutableListA00);
                        return;
                    }
                }
                if (!C56319S0n.A11(SUL.MONTAGE, c56319S0n)) {
                    c56319S0n.A1J();
                    return;
                } else {
                    strA00 = "toggle_montage_static_bubble";
                    break;
                }
                break;
            case 5:
                c56319S0n = (C56319S0n) this.A00;
                C1SJ c1sj3 = (C1SJ) c56319S0n.A0n.get();
                FbUserSession fbUserSession3 = c56319S0n.A0L;
                AbstractC56224RyX.A0p(c1sj3, fbUserSession3, c56319S0n, "tap_dive_head");
                C5PQ c5pq3 = c56319S0n.A1N;
                if (AbstractC56225RyY.A1V(fbUserSession3) && AbstractC56224RyX.A1S()) {
                    C5PQ.A01(c5pq3);
                    C186048pM.A02(EnumC186058pN.INBOX, null, 7);
                }
                if (!C56319S0n.A11(SUL.INBOX_HEAD, c56319S0n)) {
                    c56319S0n.A1X("dive_head_icon_click", C0RG.A00);
                    return;
                } else {
                    strA00 = ECE.A00(718);
                    break;
                }
            case 6:
                iA05 = C0DX.A05(-1311101609);
                C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                int i2 = C56319S0n.A1m;
                if (!c56319S0n2.A19.A04.isEmpty()) {
                    EGS egsA03 = c56319S0n2.A19.A03(0);
                    C0CO.A02(egsA03);
                    ThreadKey threadKey = egsA03.A03;
                    EGS egsA04 = c56319S0n2.A19.A04(threadKey);
                    int i3 = egsA04 != null ? egsA04.A00 : 0;
                    C1SJ c1sj4 = (C1SJ) c56319S0n2.A0n.get();
                    FbUserSession fbUserSession4 = c56319S0n2.A0L;
                    AbstractC56224RyX.A0p(c1sj4, fbUserSession4, c56319S0n2, "tap_chat_head");
                    ((C186078pP) c56319S0n2.A0d.get()).A01(fbUserSession4, c56319S0n2.A0S, threadKey, "bubble_click", c56319S0n2.A1g);
                    C56319S0n.A0m(c56319S0n2, threadKey, EnumC28021Bz.A0Y, egsA03.A09, "bubble_click", i3, false);
                    i = -1633411468;
                } else {
                    i = 26797692;
                }
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(-537591692);
                C58327TAb c58327TAb = ((ChatHeadsFullView) this.A00).A07;
                if (c58327TAb != null) {
                    c58327TAb.A00.A17("click_popupspace");
                }
                i = -1863587772;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(-1072201279);
                ChannelInviteButtonImplementation channelInviteButtonImplementation = (ChannelInviteButtonImplementation) this.A00;
                FbUserSession fbUserSession5 = channelInviteButtonImplementation.A02;
                C24750yX.A0F(view);
                String strA0i = C18P.A0i();
                C273418w.A0G(channelInviteButtonImplementation.A03);
                Context context = channelInviteButtonImplementation.A00;
                C0X0 c0x0 = channelInviteButtonImplementation.A01;
                ThreadKey threadKey2 = channelInviteButtonImplementation.A04;
                ThreadSummary threadSummary = channelInviteButtonImplementation.A05;
                DAA.A00(context, c0x0, Pj8.A0u, fbUserSession5, threadKey2, threadSummary, strA0i, "thread_view", C18M.A00(58));
                C273418w.A0G(channelInviteButtonImplementation.A03);
                DAA.A03(fbUserSession5, AbstractC44921yC.A00(view), CLR.A0F, threadKey2, threadSummary != null ? Long.valueOf(threadSummary.A06).toString() : null, strA0i);
                i = 1458016821;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(1315012287);
                M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) this.A00;
                M4MessageReactionsReactorsFragment.A0A(m4MessageReactionsReactorsFragment);
                m4MessageReactionsReactorsFragment.A0z();
                i = 2054238961;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(2138210461);
                GenAiSearchSuggestedRow genAiSearchSuggestedRow = (GenAiSearchSuggestedRow) this.A00;
                if (genAiSearchSuggestedRow.A0G != C0RG.A0C) {
                    i = 1942672828;
                } else {
                    genAiSearchSuggestedRow.A0J = true;
                    C42018Jtu c42018Jtu = genAiSearchSuggestedRow.A0E;
                    C42018Jtu.A02(c42018Jtu);
                    C42018Jtu.A05(c42018Jtu, true, false);
                    JZB jzb = (JZB) C273418w.A0D(genAiSearchSuggestedRow.A06);
                    ThreadKey threadKey3 = genAiSearchSuggestedRow.A07;
                    C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(jzb.A03);
                    if (!C41620Jka.A01(c41620Jka)) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), AbstractC36434HSp.A00(353));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("creation_session_id", c41620Jka.A03);
                            c62112rgA0A.A5q(CO5.A0N, "send_source");
                            c62112rgA0A.A6X("thread_id", Long.valueOf(C41620Jka.A00(threadKey3, c41620Jka)));
                            c62112rgA0A.A5q(AbstractC202359ip.A00(threadKey3, false), "thread_type");
                            c62112rgA0A.Beo();
                        }
                    }
                    i = -1876045343;
                }
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-396921475);
                C6WX c6wx = ((ThreadViewAggregatedNotificationView) this.A00).A05;
                if (c6wx != null) {
                    c6wx.A00();
                }
                i = 1295296525;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(1552335038);
                C6WX c6wx2 = ((ThreadViewAggregatedNotificationView) this.A00).A05;
                if (c6wx2 != null) {
                    c6wx2.A01();
                }
                i = -559147611;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(-1144980672);
                C6WX c6wx3 = ((ThreadViewMultiLineNotificationView) this.A00).A04;
                if (c6wx3 != null) {
                    c6wx3.A00();
                }
                i = -1761101271;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(1239454974);
                C6WX c6wx4 = ((ThreadViewMultiLineNotificationView) this.A00).A04;
                if (c6wx4 != null) {
                    c6wx4.A01();
                }
                i = -1088283844;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(1725243809);
                i = 1992844985;
                C0DX.A0B(i, iA05);
                return;
        }
        c56319S0n.A17(strA00);
    }

    public TXt(Object obj, int i) {
        this.f3341$t = i;
        this.A00 = obj;
    }
}
