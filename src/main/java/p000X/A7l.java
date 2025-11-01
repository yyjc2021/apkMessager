package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.messaging.creatormessaging.nux.receiver.bottomsheet.CreatorMessagingRequestNuxBottomsheet;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.magicwords.plugins.production.adminmessagewithlink.MagicWordsAdminMessageWithLink;
import com.facebook.messaging.magicwords.plugins.production.threadsettings.ThreadSettingsMagicWordsRow;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.activity.ReachabilitySettingsActivity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.customreactions.fragment.CustomReactionFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A7l implements View.OnClickListener {

    /* renamed from: $t */
    public final int f726$t;
    public final Object A00;
    public final Object A01;

    public A7l(Object obj, Object obj2, int i) {
        this.f726$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        String strA0r;
        boolean z;
        switch (this.f726$t) {
            case 0:
                iA05 = C0DX.A05(27556662);
                AbstractC76803hP.A06().A0A((Context) this.A01, (C0X0) this.A00, new MSGBloksBottomSheetBehavior(true, true, true), null, AbstractC165607oQ.A0D("com.bloks.www.biim.appointment.legal_disclaimer").A00(), 40, 75);
                i = 707604396;
                break;
            case 1:
                iA05 = C0DX.A05(-568503707);
                InterfaceC22212Ahp interfaceC22212Ahp = (InterfaceC22212Ahp) this.A00;
                C142566lf c142566lf = (C142566lf) this.A01;
                int i2 = c142566lf.A01;
                HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
                C24750yX.A0C(heterogeneousMapA00);
                interfaceC22212Ahp.Br6(heterogeneousMapA00, i2);
                i = 695142660;
                break;
            case 2:
                iA05 = C0DX.A05(1886670533);
                C193589Bq c193589Bq = (C193589Bq) this.A01;
                c193589Bq.getParentFragmentManager().A1P("BIZ_RTC_AFTER_HOURS_ON_CANCEL", Bundle.EMPTY);
                A2P a2p = (A2P) this.A00;
                ThreadKey threadKey = c193589Bq.A01;
                String strA0r2 = threadKey != null ? AbstractC165617oR.A0r(threadKey.A02) : null;
                String str = "";
                if (strA0r2 == null) {
                    strA0r2 = "";
                }
                String str2 = c193589Bq.A03;
                if (threadKey != null && (strA0r = AbstractC165617oR.A0r(threadKey.A05)) != null) {
                    str = strA0r;
                }
                a2p.A03(strA0r2, str2, str);
                i = -1411569384;
                break;
            case 3:
                iA05 = C0DX.A05(-970842050);
                ((A18) this.A01).A02.A00((C9YV) this.A00);
                i = 90553436;
                break;
            case 4:
                iA05 = C0DX.A05(608038987);
                C9AU c9au = (C9AU) this.A01;
                List list = C44C.A0J;
                QuickReplyItem quickReplyItem = c9au.A02;
                if (quickReplyItem != null && c9au.A03 != null) {
                    C95K c95k = (C95K) this.A00;
                    C24750yX.A0F(quickReplyItem);
                    ThreadKey threadKey2 = c9au.A03;
                    C24750yX.A0F(threadKey2);
                    boolean zA0V = C24750yX.A0V(quickReplyItem, threadKey2);
                    C181748gx c181748gx = c95k.A00;
                    C181748gx.A02(c181748gx, new RunnableC21562ARm(c181748gx, new RunnableC21603ATb(c181748gx, quickReplyItem, threadKey2)), zA0V);
                }
                i = -2021120693;
                break;
            case 5:
                iA05 = C0DX.A05(1868069661);
                CreatorMessagingRequestNuxBottomsheet creatorMessagingRequestNuxBottomsheet = (CreatorMessagingRequestNuxBottomsheet) this.A01;
                CreatorMessagingRequestNuxBottomsheet.A06(creatorMessagingRequestNuxBottomsheet, C0RG.A0j);
                Context context = (Context) this.A00;
                Intent intent = new Intent(context, (Class<?>) ReachabilitySettingsActivity.class);
                intent.putExtra("entry_point", C9ZN.UPSELL);
                boolean zA1O = C18P.A1O();
                if (C18N.A1X(C1CO.A08(), 36326622936718519L) && zA1O) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    if (AbstractC93734aB.A1D(0).nextClearBit(0) < 0) {
                        throw AbstractC165607oQ.A0z();
                    }
                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21105A8m.A00);
                    }
                    new C48944Ndo(true, "com.bloks.www.screen_query.creator_messaging.BloksMessageAccessControlScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context, new LFO(null, null, null, null, null, false), AbstractC40364JBh.A00(context, null, true));
                } else {
                    AbstractC10200Or.A09(context, intent);
                }
                creatorMessagingRequestNuxBottomsheet.A0z();
                i = 1552095126;
                break;
            case 6:
                iA05 = C0DX.A05(1527112914);
                InterfaceC165037nE interfaceC165037nE = (InterfaceC165037nE) this.A00;
                ThreadKey threadKey3 = (ThreadKey) this.A01;
                C24750yX.A0G(threadKey3, 0);
                interfaceC165037nE.Cfe(AbstractC33136FkZ.A00(new LiveLocationParams(threadKey3, "banner")));
                i = -1412095874;
                break;
            case 7:
                iA05 = C0DX.A05(1755641078);
                MagicWordsAdminMessageWithLink magicWordsAdminMessageWithLink = (MagicWordsAdminMessageWithLink) this.A01;
                FbUserSession fbUserSession = magicWordsAdminMessageWithLink.A00;
                C24750yX.A0F(view);
                ThreadKey threadKey4 = (ThreadKey) this.A00;
                C190488y4 c190488y4 = (C190488y4) C273418w.A0D(magicWordsAdminMessageWithLink.A01);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    AbstractC26433CdO.A00(interfaceC875145mA00, threadKey4, "admin text");
                    c190488y4.A04(fbUserSession, threadKey4, "admin text");
                }
                i = -1553100138;
                break;
            case 8:
                iA05 = C0DX.A05(1254827653);
                ThreadSettingsMagicWordsRow threadSettingsMagicWordsRow = (ThreadSettingsMagicWordsRow) this.A01;
                FbUserSession fbUserSession2 = threadSettingsMagicWordsRow.A00;
                C24750yX.A0F(view);
                ThreadSummary threadSummary = (ThreadSummary) this.A00;
                C190488y4 c190488y42 = (C190488y4) C273418w.A0D(threadSettingsMagicWordsRow.A01);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA002.Baj()) {
                    ThreadKey threadKey5 = threadSummary.A0i;
                    C24750yX.A0C(threadKey5);
                    AbstractC26433CdO.A00(interfaceC875145mA002, threadKey5, "thread details");
                    c190488y42.A04(fbUserSession2, threadKey5, "thread details");
                }
                i = 135813989;
                break;
            case 9:
                iA05 = C0DX.A05(-957576986);
                Long lA03 = C6EI.A03(((C131016Ek) ((InterfaceC21908AcS) this.A00)).A00);
                if (lA03 == null) {
                    i = -1934866802;
                    break;
                } else {
                    long jLongValue = lA03.longValue();
                    AMO amo = (AMO) this.A01;
                    C0X0 c0x0BjJ = amo.A02.BjJ();
                    if (c0x0BjJ != null) {
                        AiSingleSubscriptionBottomSheetDialogFragment.A03.A00(c0x0BjJ, amo.A00.A0w(), jLongValue);
                        i = 1305139012;
                        break;
                    } else {
                        i = -509227181;
                        break;
                    }
                }
            case 10:
                iA05 = C0DX.A05(155789038);
                C24750yX.A0F(view);
                ThreadSummary threadSummary2 = (ThreadSummary) this.A01;
                Context context2 = (Context) this.A00;
                if (threadSummary2 != null) {
                    InterfaceC875145m interfaceC875145mA003 = AbstractC44921yC.A00(view);
                    if (interfaceC875145mA003.Baj()) {
                        ((InputMethodManager) AbstractC165627oS.A12(context2, 131209)).hideSoftInputFromWindow(view.getWindowToken(), 0);
                        CuZ cuZ = B48.A05;
                        ThreadKey threadKey6 = threadSummary2.A0i;
                        C24750yX.A0C(threadKey6);
                        cuZ.A00(interfaceC875145mA003, threadKey6);
                    }
                }
                i = -1334366968;
                break;
            case 11:
                iA05 = C0DX.A05(1745902388);
                ((InterfaceC21988Adl) this.A00).CL9((GroupPollingInfoProperties) this.A01);
                i = -1505545492;
                break;
            case 12:
                iA05 = C0DX.A05(372234057);
                C273418w.A0G(((AnonymousClass994) this.A01).A0E);
                new C14530dk().Bd4(((C41681s6) this.A00).A0C, AbstractC93734aB.A0H(AbstractC22351AkC.A00(7)));
                i = -1694188508;
                break;
            case 13:
                iA05 = C0DX.A05(-419685015);
                A5t.A00("VOICEMAIL_RECORD_BUTTON_CLICKED");
                C193629Bu c193629Bu = (C193629Bu) this.A01;
                C201229gi c201229gi = c193629Bu.A03;
                if (c201229gi != null) {
                    c201229gi.A00();
                }
                C208889wJ c208889wJ = c193629Bu.A05;
                if (c208889wJ != null) {
                    C8G2.A02(c208889wJ.A01);
                }
                if (((C9I5) this.A00).A03) {
                    A5t.A01("VOICEMAIL_TYPE", "video");
                    A5t.A00("VIDEO_RECORDING_UI_OPENED");
                    C193629Bu.A07(c193629Bu);
                } else {
                    boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(((C205969pr) AbstractC272018e.A05(66862)).A00), 36326416777895009L);
                    A5t.A01("VOICEMAIL_TYPE", "audio");
                    if (zA1X) {
                        A5t.A00("AUDIO_RECORDING_COMPOSER_BOTTOM_SHEET_UI_OPENED");
                        z = true;
                    } else {
                        A5t.A00("AUDIO_RECORDING_UI_OPENED");
                        z = false;
                    }
                    C193629Bu.A08(c193629Bu, z);
                }
                i = -637900311;
                break;
            case 14:
                iA05 = C0DX.A05(-1843662208);
                ((C197389Rl) this.A01).A0d((Integer) this.A00);
                i = -976945409;
                break;
            case 15:
                iA05 = C0DX.A05(985657708);
                C187228rQ.A00(C41681s6.A00((C41681s6) this.A00), AbstractC93734aB.A0G("https://www.messenger.com/help/1423542538801707"), (FbUserSession) this.A01, null, AbstractC165627oS.A0c(), EnumC93794aH.A0y, null, null);
                i = 464252013;
                break;
            case 16:
                iA05 = C0DX.A05(-386339502);
                InterfaceC22212Ahp interfaceC22212Ahp2 = (InterfaceC22212Ahp) this.A00;
                C142566lf c142566lf2 = (C142566lf) this.A01;
                int i3 = c142566lf2.A01;
                String str3 = c142566lf2.A0J;
                C24750yX.A0C(str3);
                Long l = c142566lf2.A0E;
                HeterogeneousMap heterogeneousMapA002 = c142566lf2.A00();
                C24750yX.A0C(heterogeneousMapA002);
                interfaceC22212Ahp2.AOv(heterogeneousMapA002, l, str3, i3);
                i = 50318356;
                break;
            case 17:
                iA05 = C0DX.A05(-845530732);
                InterfaceC22212Ahp interfaceC22212Ahp3 = (InterfaceC22212Ahp) this.A00;
                C142566lf c142566lf3 = (C142566lf) this.A01;
                int i4 = c142566lf3.A01;
                HeterogeneousMap heterogeneousMapA003 = c142566lf3.A00();
                C24750yX.A0C(heterogeneousMapA003);
                interfaceC22212Ahp3.Br9(heterogeneousMapA003, i4);
                i = 869679700;
                break;
            case 18:
                iA05 = C0DX.A05(-812347916);
                C8tQ.A00((FbUserSession) this.A00, (C8tQ) this.A01);
                i = -1452210594;
                break;
            default:
                iA05 = C0DX.A05(-321482630);
                if (!((CustomReactionFragment) this.A01).A1R().A0U) {
                    BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02((View) this.A00);
                    C24750yX.A0C(bottomSheetBehaviorA02);
                    bottomSheetBehaviorA02.A0B(5);
                }
                i = 1067090188;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
