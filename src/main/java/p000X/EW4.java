package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.feedplugins.groups.privateshare.PrivateGroupContentShareResult;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.cowatch.intent.model.CowatchShareModel;
import com.facebook.messaging.groups.create.CreateGroupFragmentDialog;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.p070ui.name.ThreadNameView;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.JoinableVideoChatAvailabilitySettings;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyRoomOptionsModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyTopicModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.CowatchShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowConfigModel;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowRealTimeFetchParam;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowUIConfigModel;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.view.rooms.SpeakeasyDeleteRoomDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EW4 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "BroadcastFlowFragment";
    public Intent A00;
    public MenuItem A01;
    public MenuItem A02;
    public MenuItem A03;
    public MenuItem A04;
    public Toolbar A05;
    public FbUserSession A06;
    public C41161r5 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public ThreadKey A0B;
    public C34701Gdt A0C;
    public C33916Fy5 A0D;
    public BroadcastFlowIntentModel A0E;
    public BroadcastFlowConfigModel A0F;
    public GQT A0G;
    public C35465Gsm A0H;
    public HPR A0I;
    public GQ0 A0J;
    public C32800FcC A0K;
    public Boolean A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public BroadcastFlowUIConfigModel A0P;
    public final MenuItem.OnActionExpandListener A0Q;
    public final View.OnClickListener A0R;
    public final InterfaceC44411KwF A0S;
    public final C0M4 A0T;
    public final C0M4 A0U;
    public final C0M4 A0V;
    public final C0M4 A0W;
    public final C0M4 A0X;
    public final C0M4 A0Y;
    public final C0M4 A0Z;
    public final C0M4 A0a;
    public final C0M4 A0b;
    public final C0M4 A0c;
    public final C0M4 A0d;
    public final C0M4 A0f;
    public final C0M4 A0h;
    public final C0M4 A0i;
    public final C0M4 A0j;
    public final C0M4 A0k;
    public final C33920Fy9 A0l;
    public final C33921FyA A0m;
    public final C33922FyB A0n;
    public final C33923FyC A0o;
    public final C33924FyD A0p;
    public final C34377GKq A0q;
    public final C0M4 A0r;
    public final C0M4 A0e = C271918d.A00(148003);
    public final C0M4 A0g = C271818c.A00(98400);

    public EW4() {
        new C27801Bb(this, 65619);
        this.A0k = C271918d.A00(99489);
        this.A0V = C271918d.A00(99842);
        this.A0b = C271918d.A00(99837);
        this.A0f = C271818c.A00(16710);
        this.A0Y = ECF.A0V(this, 66203);
        this.A0r = ECF.A0V(this, 66204);
        this.A0i = C271918d.A00(99937);
        this.A0X = ECF.A0V(this, 114961);
        this.A0c = ECF.A0V(this, 99994);
        this.A0j = C271818c.A00(68201);
        this.A0q = (C34377GKq) C272118f.A01(99834);
        this.A0h = C271818c.A00(115407);
        this.A0a = C271818c.A00(147787);
        this.A0W = C271818c.A00(131190);
        this.A0T = C271818c.A00(68618);
        this.A0d = C271818c.A00(99348);
        this.A0Z = ECG.A0C();
        this.A0U = C271918d.A00(99997);
        this.A0R = ViewOnClickListenerC34509Gah.A00(this, 5);
        this.A0S = new C34539GbC(this, 1);
        this.A0Q = new MenuItemOnActionExpandListenerC34473Ga1(this);
        this.A0l = new C33920Fy9(this);
        this.A0m = new C33921FyA(this);
        this.A0n = new C33922FyB(this);
        this.A0o = new C33923FyC(this);
        this.A0p = new C33924FyD(this);
    }

    public static int A01(EW4 ew4) {
        boolean zA0D = ew4.A0D();
        MigColorScheme migColorSchemeA04 = A04(ew4);
        return zA0D ? migColorSchemeA04.AlR() : migColorSchemeA04.BHB();
    }

    private ThreadKey A02() {
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0E;
        if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
            return ((ForwardIntentModel) broadcastFlowIntentModel).A00.A0V;
        }
        if (!(broadcastFlowIntentModel instanceof MediaShareIntentModel) || ((MediaShareIntentModel) broadcastFlowIntentModel).A03.isEmpty()) {
            return null;
        }
        return ((MediaResource) C18N.A0p(((MediaShareIntentModel) this.A0E).A03)).A0K;
    }

    public static final EnumC32463FLf A03(Intent intent, FbUserSession fbUserSession) {
        EnumC32463FLf enumC32463FLfBDW;
        C24750yX.A0I(intent, fbUserSession);
        intent.setExtrasClassLoader(BroadcastFlowIntentModel.class.getClassLoader());
        BroadcastFlowIntentModel broadcastFlowIntentModel = (BroadcastFlowIntentModel) intent.getParcelableExtra("extra_share_model");
        return (broadcastFlowIntentModel == null || (enumC32463FLfBDW = broadcastFlowIntentModel.BDW()) == null) ? AbstractC34268GFr.A00(intent.getExtras()) : enumC32463FLfBDW;
    }

    public static MigColorScheme A04(EW4 ew4) {
        return ECF.A0v(ew4.A0D() ? ew4.A0r : ew4.A0Y);
    }

    private void A05(CallLinkModel callLinkModel, int i) {
        String str = callLinkModel.A0G;
        String str2 = callLinkModel.A0A;
        AbstractC93754aD.A1N(str, str2, 1);
        SpeakeasyDeleteRoomDialogFragment speakeasyDeleteRoomDialogFragment = new SpeakeasyDeleteRoomDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("key_can_copy_link", true);
        bundleA0G.putString("key_room_link_url", str);
        bundleA0G.putString("key_room_id", str2);
        bundleA0G.putInt("key_discard_room_text", i);
        speakeasyDeleteRoomDialogFragment.setArguments(bundleA0G);
        speakeasyDeleteRoomDialogFragment.A1H(getChildFragmentManager(), "ROOM_DELETION_DIALOG_FRAGMENT", true);
        C0M4 c0m4 = this.A0A;
        if (c0m4 != null) {
            c0m4.get();
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "room_dialog_impression");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A5q(FOQ.A03, "sheet_type");
                c62112rgA0A.A5q(FNZ.A01, AbstractC44809L6o.A00(115));
                c62112rgA0A.Beo();
            }
        }
    }

    public static void A06(EW4 ew4) {
        HPR hpr = ew4.A0I;
        if (hpr != null) {
            hpr.close();
            return;
        }
        C41161r5 c41161r5 = ew4.A07;
        if (c41161r5.Baj()) {
            c41161r5.Coh(__redex_internal_original_name);
        }
    }

    public static void A07(EW4 ew4) {
        C0M4 c0m4 = ew4.A09;
        if (c0m4 != null) {
            C78643l3 c78643l3 = (C78643l3) c0m4.get();
            FNk fNk = FNk.START_GROUP_CREATION;
            c78643l3.A06(FOW.A01, FO5.NAVIGATION_BAR, fNk, ew4.A0B, null, null);
        }
    }

    public static void A08(EW4 ew4) {
        BroadcastFlowUIConfigModel broadcastFlowUIConfigModel = ew4.A0P;
        if (broadcastFlowUIConfigModel != null) {
            boolean z = broadcastFlowUIConfigModel.A00;
            A0B(ew4, !z);
            MenuItem menuItem = ew4.A04;
            Preconditions.checkNotNull(menuItem);
            menuItem.setVisible(false);
            ew4.A01.setVisible(z);
            ew4.A01.setEnabled(z);
        }
    }

    public static void A09(EW4 ew4, Integer num) {
        BroadcastFlowIntentModel broadcastFlowIntentModel = ew4.A0E;
        if (broadcastFlowIntentModel == null || !(broadcastFlowIntentModel instanceof ContactShareIntentModel)) {
            return;
        }
        ContactShareModel contactShareModel = ((ContactShareIntentModel) broadcastFlowIntentModel).A01;
        if (!contactShareModel.A07 || contactShareModel.A05 == null) {
            return;
        }
        ((D9J) AbstractC272018e.A05(82349)).A0B(num, contactShareModel.A00, contactShareModel.A08);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0A(EW4 ew4, boolean z) {
        boolean z2;
        if (AbstractC93734aB.A11() != C02P.A0Q) {
            G0H g0h = (G0H) AbstractC272018e.A05(99971);
            String strA00 = AbstractC33014Fhr.A00(C0RG.A08);
            FKD fkd = FKD.NAMED;
            EnumC36031h3 enumC36031h3 = EnumC36031h3.A0D;
            Preconditions.checkNotNull(strA00);
            CreateGroupFragmentParams createGroupFragmentParams = new CreateGroupFragmentParams(enumC36031h3, fkd, AbstractC93734aB.A0x(), AbstractC93734aB.A0x(), "messenger_broadcast_send_to_new_group", strA00, null, null, null, null, null, null, null, null, null, null);
            Context contextA05 = ECG.A05(ew4, ew4.A06);
            C0X0 c0x0 = ew4.mFragmentManager;
            C33919Fy8 c33919Fy8 = new C33919Fy8(ew4);
            if (AnonymousClass039.A00(contextA05, Activity.class) != null) {
                CreateGroupFragmentDialog createGroupFragmentDialog = new CreateGroupFragmentDialog();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("create_group_fragment_params", createGroupFragmentParams);
                createGroupFragmentDialog.setArguments(bundleA0G);
                createGroupFragmentDialog.A03 = c33919Fy8;
                EVq eVq = createGroupFragmentDialog.A01;
                if (eVq != null) {
                    eVq.A0I = c33919Fy8;
                }
                g0h.A00.A00(createGroupFragmentParams.A0C);
                if (C0A8.A01(c0x0)) {
                    String strA002 = AbstractC76793hO.A00(618);
                    Fragment fragmentA0a = c0x0.A0a(strA002);
                    C0A7 c0a7A0F = ECF.A0F(c0x0);
                    if (fragmentA0a != null) {
                        c0a7A0F.A0L(fragmentA0a);
                    }
                    createGroupFragmentDialog.A0s(c0a7A0F, strA002);
                    return;
                }
                return;
            }
            return;
        }
        HRX hrx = (HRX) AbstractC272018e.A05(99865);
        AbstractC272018e.A05(99862);
        C32941FfZ c32941FfZ = (C32941FfZ) AbstractC22356AkH.A0l(ew4, 99967);
        Context contextA052 = ECG.A05(ew4, ew4.A0G);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        if (ew4.A0E instanceof CowatchShareIntentModel) {
            z2 = ew4.A0C();
        }
        String str = ew4.A0O;
        String str2 = ew4.A0M;
        String str3 = c32941FfZ.A05;
        String str4 = c32941FfZ.A04.analyticsName;
        String str5 = ew4.A0N;
        C18Q.A0J(1, str, str2, str3, str4);
        int i = 2132027072;
        int i2 = 2132032848;
        if (z2) {
            i = 2132027071;
            i2 = 2132029488;
        }
        GLM glm = new GLM();
        glm.A03(FLD.A02);
        glm.A0K = true;
        glm.A09 = str;
        glm.A08 = str2;
        glm.A07 = str3;
        glm.A0A = str4;
        glm.A0B = str5;
        glm.A0S = true;
        glm.A0L = true;
        glm.A02(i);
        glm.A01(i2);
        glm.A0Q = z;
        AbstractC10200Or.A04(hrx.B3A(contextA052, new M4OmnipickerParam(glm), immutableListM410of), ew4, 1);
    }

    public static void A0B(EW4 ew4, boolean z) {
        if (ew4.A0E()) {
            ew4.A02.setVisible(z);
        }
        if (ew4.A04 != null) {
            C33925FyE c33925FyE = (C33925FyE) ew4.A0b.get();
            FbUserSession fbUserSession = ew4.A06;
            ECH.A1V(fbUserSession);
            if (((C34331dm) C273418w.A0D(c33925FyE.A00)).A03(fbUserSession, 39)) {
                ew4.A04.setVisible(!z);
            }
        }
    }

    private boolean A0C() {
        CowatchShareModel cowatchShareModel;
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0E;
        return (broadcastFlowIntentModel instanceof CowatchShareIntentModel) && (cowatchShareModel = ((CowatchShareIntentModel) broadcastFlowIntentModel).A00) != null && cowatchShareModel.A01 == C0RG.A01;
    }

    private boolean A0D() {
        SpeakeasyShareSheetModel speakeasyShareSheetModel;
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0E;
        String str = null;
        if (broadcastFlowIntentModel != null && (broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel) && (speakeasyShareSheetModel = ((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel).A00) != null) {
            str = speakeasyShareSheetModel.A0A;
        }
        return "rooms_lobby_invite".equals(str) || "rooms_incall_invite".equals(str) || "rooms_coplay_incall_invite".equals(str);
    }

    private boolean A0E() {
        C33925FyE c33925FyE = (C33925FyE) this.A0b.get();
        FbUserSession fbUserSessionA0L = ECF.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        if (!((C34331dm) C273418w.A0D(c33925FyE.A00)).A03(fbUserSessionA0L, 39) || this.A02 == null) {
            return false;
        }
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0E;
        if (broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel) {
            return false;
        }
        if ((broadcastFlowIntentModel instanceof CowatchShareIntentModel) && !A0C()) {
            return false;
        }
        this.A0j.get();
        return C18N.A1X(C1CO.A0B(ECF.A0L(this), 0), 2342166011493502679L);
    }

    private boolean A0F(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        return (broadcastFlowIntentModel instanceof InviteLinkShareIntentModel) && ((InviteLinkShareIntentModel) broadcastFlowIntentModel).A00.A04 == FLX.A05 && C18N.A1X(C53222Yx.A00((C53222Yx) this.A0T.get()), 36318990786378564L);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A18() {
        super.A18();
        if (this.A0K != null) {
            this.A0K = null;
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1E() {
        super.A1E();
        ((AbstractC63092tJ) this.A0d.get()).A0G("fragment on destroy");
        GJE gje = this.A0H.A0K.A0L;
        C51192Og c51192Og = gje.A04;
        for (ThreadKey threadKey : c51192Og.keySet()) {
            C4XH c4xh = (C4XH) c51192Og.get(threadKey);
            if (c4xh != null) {
                boolean zIsDone = c4xh.isDone();
                c4xh.cancel(true);
                if (!zIsDone) {
                    C24750yX.A0F(threadKey);
                    String str = (String) gje.A05.get(threadKey);
                    GJE.A01((C1CR) gje.A02.get(threadKey), threadKey, (ThreadSummary) gje.A06.get(threadKey), (BroadcastFlowMnetItem) gje.A03.get(threadKey), gje, (User) gje.A07.get(threadKey), str);
                }
            }
        }
        Gt4 gt4 = this.A0H.A0G;
        gt4.A01.Cp6(gt4.A03);
        C35482Gt3 c35482Gt3 = this.A0H.A0F;
        c35482Gt3.A0H.CpY(c35482Gt3.A0G);
        C35465Gsm c35465Gsm = this.A0H;
        c35465Gsm.A07.A00 = null;
        c35465Gsm.A09.A00 = null;
        C34701Gdt c34701Gdt = this.A0C;
        if (c34701Gdt != null) {
            c34701Gdt.AEA();
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1F() {
        super.A1F();
        C32800FcC c32800FcC = this.A0K;
        if (c32800FcC != null) {
            Preconditions.checkNotNull(this.A06);
            c32800FcC.A02.A05(Long.valueOf(C273418w.A01(c32800FcC.A01)));
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        this.A0J.A0C.A0t(z, false);
        C32800FcC c32800FcC = this.A0K;
        if (c32800FcC != null) {
            ELJ elj = c32800FcC.A05;
            if (z) {
                if (elj != null) {
                    elj.A01();
                }
            } else if (elj != null) {
                elj.A02();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(55:429|431|(3:433|(1:435)|436)(4:535|(2:537|40e)|541|(9:549|550|551|553|(1:555)(5:570|(1:576)|558|(1:560)(2:562|(1:569)(1:568))|561)|(1:557)|558|(0)(0)|561)(10:547|548|550|551|553|(0)(0)|(0)|558|(0)(0)|561))|437|(59:439|(1:445)|446|(1:448)|449|(3:451|(1:453)|454)(0)|456|(2:458|(1:488)(2:461|(1:463)))(0)|464|(1:(2:467|(2:470|(1:482)(2:472|(2:474|(2:476|(2:478|(2:483|(2:485|(0)))(0)))))))(0))|469|845|595|(1:597)|598|(2:600|(2:602|(2:603|(2:605|(2:855|853)(2:852|609))(1:850))))|610|(1:612)|613|(1:615)|616|(1:653)(2:620|(34:624|(2:640|(1:652)(2:642|(2:644|(0))))(2:630|(0))|(1:733)|734|(1:738)|739|(1:743)|744|(1:746)|747|849|748|749|750|751|752|753|754|755|756|757|758|759|760|761|762|847|763|764|765|766|767|768|(26:770|(2:773|771)|856|774|775|776|777|778|779|(1:781)(2:828|(1:830)(2:831|832))|782|(2:784|(1:786))(0)|787|(2:791|(3:797|(1:799)(1:827)|800))|801|(1:806)|807|(1:809)(1:826)|810|(2:814|(1:816)(1:825))|817|(1:819)|820|(1:822)|823|824)(2:833|857)))|654|(1:664)(1:658)|659|(34:661|(3:675|676|(3:678|(1:680)|(4:682|(1:684)|685|(2:719|726)(1:(3:688|(1:718)(2:691|(2:715|(2:717|719))(0))|726)(0)))(0))(0))(5:666|(2:668|(2:670|(4:672|(0)(0)|676|(0)(0)))(0))|674|676|(0)(0))|(2:731|733)|734|(2:736|738)|739|(2:741|743)|744|(0)|747|849|748|749|750|751|752|753|754|755|756|757|758|759|760|761|762|847|763|764|765|766|767|768|(0)(0))(34:720|(3:722|(1:724)|725)(0)|(0)|734|(0)|739|(0)|744|(0)|747|849|748|749|750|751|752|753|754|755|756|757|758|759|760|761|762|847|763|764|765|766|767|768|(0)(0))|727|(0)|734|(0)|739|(0)|744|(0)|747|849|748|749|750|751|752|753|754|755|756|757|758|759|760|761|762|847|763|764|765|766|767|768|(0)(0))(2:489|(1:491)(2:492|(1:494)(2:495|(50:497|(5:499|(1:501)|502|(1:514)|515)(0)|456|(0)(0)|464|(0)|469|845|595|(0)|598|(0)|610|(0)|613|(0)|616|(4:618|653|654|(5:656|664|659|(0)(0)|727)(0))(0)|(0)|734|(0)|739|(0)|744|(0)|747|849|748|749|750|751|752|753|754|755|756|757|758|759|760|761|762|847|763|764|765|766|767|768|(0)(0))(50:516|(2:518|(5:520|(1:522)|523|(5:525|(1:527)(1:533)|528|(1:530)|531)(1:534)|532)(0))|456|(0)(0)|464|(0)|469|845|595|(0)|598|(0)|610|(0)|613|(0)|616|(0)(0)|(0)|734|(0)|739|(0)|744|(0)|747|849|748|749|750|751|752|753|754|755|756|757|758|759|760|761|762|847|763|764|765|766|767|768|(0)(0)))))|455|456|(0)(0)|464|(0)|469|845|595|(0)|598|(0)|610|(0)|613|(0)|616|(0)(0)|(0)|734|(0)|739|(0)|744|(0)|747|849|748|749|750|751|752|753|754|755|756|757|758|759|760|761|762|847|763|764|765|766|767|768|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:728:0x083d, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:729:0x083e, code lost:
    
        p000X.C18960nH.A0J(p000X.EW4.__redex_internal_original_name, "error unmarshalling hostIntent", r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:453:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0503 A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:600:0x051e A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:612:0x057d A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:615:0x059e A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:618:0x05cb A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0623 A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0654 A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:661:0x06cc A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x06d9 A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:672:0x071f A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:675:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0734 A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:680:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x07fa A[Catch: Exception -> 0x083d, TryCatch #1 {Exception -> 0x083d, blocks: (B:595:0x04fb, B:597:0x0503, B:598:0x0514, B:600:0x051e, B:602:0x0533, B:603:0x053d, B:605:0x0543, B:607:0x0555, B:609:0x0566, B:610:0x0573, B:612:0x057d, B:613:0x0590, B:615:0x059e, B:616:0x05b4, B:618:0x05cb, B:620:0x05cf, B:622:0x05d4, B:624:0x05e5, B:626:0x05f6, B:628:0x05fa, B:630:0x0600, B:632:0x0606, B:640:0x0623, B:642:0x0629, B:644:0x062d, B:646:0x0633, B:648:0x0637, B:650:0x063d, B:654:0x0667, B:656:0x0679, B:658:0x0683, B:659:0x06b2, B:661:0x06cc, B:663:0x06d4, B:666:0x06ed, B:668:0x06f9, B:670:0x0705, B:672:0x071f, B:676:0x072e, B:678:0x0734, B:685:0x0756, B:688:0x0774, B:691:0x0784, B:694:0x079e, B:696:0x07a6, B:699:0x07af, B:701:0x07b7, B:703:0x07bf, B:705:0x07c7, B:707:0x07d3, B:710:0x07db, B:712:0x07e3, B:715:0x07ec, B:726:0x0832, B:727:0x0839, B:720:0x07fa, B:722:0x080c, B:725:0x081c, B:664:0x06d9, B:653:0x0654), top: B:845:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:724:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0f44 A[Catch: all -> 0x18fc, TryCatch #3 {all -> 0x18fc, blocks: (B:748:0x09ac, B:750:0x09bb, B:752:0x09ca, B:754:0x09db, B:756:0x09ec, B:758:0x0a57, B:760:0x0a90, B:762:0x0d04, B:766:0x0ec6, B:768:0x0f25, B:770:0x0f44, B:771:0x1015, B:773:0x101b, B:774:0x1041, B:776:0x119d, B:778:0x1228, B:833:0x18f2, B:836:0x18fb, B:835:0x18f8, B:763:0x0d3a, B:765:0x0dfa), top: B:849:0x09ac, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:786:0x14b8  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x18f2 A[Catch: all -> 0x18fc, TRY_ENTER, TryCatch #3 {all -> 0x18fc, blocks: (B:748:0x09ac, B:750:0x09bb, B:752:0x09ca, B:754:0x09db, B:756:0x09ec, B:758:0x0a57, B:760:0x0a90, B:762:0x0d04, B:766:0x0ec6, B:768:0x0f25, B:770:0x0f44, B:771:0x1015, B:773:0x101b, B:774:0x1041, B:776:0x119d, B:778:0x1228, B:833:0x18f2, B:836:0x18fb, B:835:0x18f8, B:763:0x0d3a, B:765:0x0dfa), top: B:849:0x09ac, inners: #2 }] */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        Integer num;
        String str;
        BroadcastFlowIntentModel broadcastFlowIntentModel;
        ImmutableList immutableList;
        ThreadKey threadKey;
        ImmutableList immutableList2;
        Parcelable parcelableExtra;
        ImmutableList immutableList3;
        GQT gqt;
        G6B g6bA00;
        C32980Fgb c32980Fgb;
        String string;
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA0y;
        String strA0t;
        BroadcastFlowIntentModel broadcastFlowIntentModel2;
        int i;
        BroadcastFlowIntentModel broadcastFlowIntentModel3;
        Context context;
        SpeakeasyShareSheetModel speakeasyShareSheetModel;
        boolean z;
        Window window;
        Parcelable parcelable;
        EnumC32463FLf enumC32463FLfA03;
        GE0 ge0;
        boolean zA05;
        C32890FeA c32890FeA;
        C34093G4m c34093G4m;
        GQT gqt2;
        G6C g6c;
        boolean z2;
        boolean z3;
        Integer num2;
        String str2;
        int iOrdinal;
        SpeakeasyShareSheetModel speakeasyShareSheetModel2;
        if (bundle != null) {
            String string2 = bundle.getString("session_id");
            if (string2 == null) {
                string2 = C18O.A0e();
            }
            this.A0O = string2;
            String string3 = bundle.getString("media_type");
            Preconditions.checkNotNull(string3, "mMessageMediaType: fields in the original instance cannot be null now");
            this.A0M = string3;
            this.A0N = bundle.getString("source_thread_id");
            Parcelable parcelable2 = bundle.getParcelable("fragment_host_intent");
            Preconditions.checkNotNull(parcelable2, "mHostIntent: fields in the original instance cannot be null now");
            this.A00 = (Intent) parcelable2;
            this.A0E = (BroadcastFlowIntentModel) bundle.getParcelable("extra_share_model");
            this.A0P = (BroadcastFlowUIConfigModel) bundle.getParcelable("extra_config_ui_model");
            parcelableExtra = bundle.getParcelable("extra_config_model");
        } else {
            Bundle bundle2 = this.mArguments;
            Preconditions.checkNotNull(bundle2);
            this.A0O = C18O.A0e();
            this.A0j.get();
            C1BN.A09();
            if (C18N.A1X(C1CO.A08(), 36315932762909136L)) {
                GLP glp = (GLP) C272118f.A01(99347);
                String str3 = this.A0O;
                synchronized (glp) {
                    glp.A00 = str3;
                }
            }
            Parcelable parcelable3 = bundle2.getParcelable("fragment_host_intent");
            Preconditions.checkNotNull(parcelable3);
            Intent intent = (Intent) parcelable3;
            this.A00 = intent;
            BroadcastFlowIntentModel broadcastFlowIntentModel4 = (BroadcastFlowIntentModel) intent.getParcelableExtra("extra_share_model");
            this.A0E = broadcastFlowIntentModel4;
            if (!(broadcastFlowIntentModel4 instanceof MediaShareIntentModel) || (immutableList3 = ((MediaShareIntentModel) broadcastFlowIntentModel4).A03) == null || immutableList3.isEmpty()) {
                num = C0RG.A0Y;
                switch (num.intValue()) {
                    case 0:
                        str = "PHOTO";
                        break;
                    case 1:
                        str = "VIDEO";
                        break;
                    case 2:
                        str = "AUDIO";
                        break;
                    case 3:
                        str = "FILE";
                        break;
                    case 4:
                        str = "OTHER";
                        break;
                    case 5:
                        str = "ENCRYPTED_PHOTO";
                        break;
                    case 6:
                        str = "ENCRYPTED_AUDIO";
                        break;
                    case 7:
                        str = "ENCRYPTED_VIDEO";
                        break;
                    case 8:
                        str = "ENT_PHOTO";
                        break;
                    default:
                        str = "ANIMATED_PHOTO";
                        break;
                }
                this.A0M = str;
                broadcastFlowIntentModel = this.A0E;
                String strA0g = null;
                if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
                    if ((broadcastFlowIntentModel instanceof MediaShareIntentModel) && (immutableList = ((MediaShareIntentModel) broadcastFlowIntentModel).A03) != null && !immutableList.isEmpty()) {
                        threadKey = ((MediaResource) C18N.A0p(immutableList)).A0K;
                    }
                    this.A0N = strA0g;
                    BroadcastFlowIntentModel broadcastFlowIntentModel5 = this.A0E;
                    this.A0B = broadcastFlowIntentModel5 instanceof ForwardIntentModel ? ((ForwardIntentModel) broadcastFlowIntentModel5).A00.A0V : (!(broadcastFlowIntentModel5 instanceof MediaShareIntentModel) || (immutableList2 = ((MediaShareIntentModel) broadcastFlowIntentModel5).A03) == null || immutableList2.isEmpty()) ? null : ((MediaResource) C18N.A0p(immutableList2)).A0K;
                    this.A0P = (BroadcastFlowUIConfigModel) this.A00.getParcelableExtra("extra_config_ui_model");
                    parcelableExtra = this.A00.getParcelableExtra("extra_config_model");
                } else {
                    threadKey = ((ForwardIntentModel) broadcastFlowIntentModel).A00.A0V;
                }
                if (threadKey != null) {
                    strA0g = C18O.A0g(threadKey);
                }
                this.A0N = strA0g;
                BroadcastFlowIntentModel broadcastFlowIntentModel52 = this.A0E;
                this.A0B = broadcastFlowIntentModel52 instanceof ForwardIntentModel ? ((ForwardIntentModel) broadcastFlowIntentModel52).A00.A0V : (!(broadcastFlowIntentModel52 instanceof MediaShareIntentModel) || (immutableList2 = ((MediaShareIntentModel) broadcastFlowIntentModel52).A03) == null || immutableList2.isEmpty()) ? null : ((MediaResource) C18N.A0p(immutableList2)).A0K;
                this.A0P = (BroadcastFlowUIConfigModel) this.A00.getParcelableExtra("extra_config_ui_model");
                parcelableExtra = this.A00.getParcelableExtra("extra_config_model");
            } else {
                switch (((MediaResource) C18N.A0p(immutableList3)).A0R.ordinal()) {
                    case 0:
                        num = C0RG.A00;
                        break;
                    case 1:
                        num = C0RG.A01;
                        break;
                    case 2:
                        num = C0RG.A0C;
                        break;
                    case 3:
                        num = C0RG.A0N;
                        break;
                    case 5:
                        num = C0RG.A0j;
                        break;
                    case 6:
                        num = C0RG.A0u;
                        break;
                    case 7:
                        num = C0RG.A15;
                        break;
                    case 8:
                        num = C0RG.A1G;
                        break;
                    case 10:
                        num = C0RG.A1O;
                        break;
                }
                switch (num.intValue()) {
                }
                this.A0M = str;
                broadcastFlowIntentModel = this.A0E;
                String strA0g2 = null;
                if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
                }
                if (threadKey != null) {
                }
                this.A0N = strA0g2;
                BroadcastFlowIntentModel broadcastFlowIntentModel522 = this.A0E;
                this.A0B = broadcastFlowIntentModel522 instanceof ForwardIntentModel ? ((ForwardIntentModel) broadcastFlowIntentModel522).A00.A0V : (!(broadcastFlowIntentModel522 instanceof MediaShareIntentModel) || (immutableList2 = ((MediaShareIntentModel) broadcastFlowIntentModel522).A03) == null || immutableList2.isEmpty()) ? null : ((MediaResource) C18N.A0p(immutableList2)).A0K;
                this.A0P = (BroadcastFlowUIConfigModel) this.A00.getParcelableExtra("extra_config_ui_model");
                parcelableExtra = this.A00.getParcelableExtra("extra_config_model");
            }
        }
        this.A0F = (BroadcastFlowConfigModel) parcelableExtra;
        EnumC32463FLf enumC32463FLfA032 = A03(this.A00, ECF.A0L(this));
        EnumC32463FLf enumC32463FLf = EnumC32463FLf.A05;
        this.A0L = Boolean.valueOf(C18O.A1W(enumC32463FLfA032, enumC32463FLf));
        C0M4 c0m4 = this.A0d;
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) c0m4.get();
        Preconditions.checkNotNull(this.A06);
        EnumC32463FLf enumC32463FLfA033 = A03(this.A00, ECF.A0L(this));
        abstractC63092tJ.A09(276898064);
        ECI.A1O(abstractC63092tJ);
        MarkerEditor markerEditorWithMarker = AbstractC63092tJ.A04(abstractC63092tJ).withMarker(276898064);
        C24750yX.A0C(markerEditorWithMarker);
        markerEditorWithMarker.annotate("surface", "broadcast_flow");
        markerEditorWithMarker.annotate("share_source", enumC32463FLfA033.analyticsName);
        markerEditorWithMarker.annotate("is_external_share_source", enumC32463FLfA033.isExternalShareSource);
        markerEditorWithMarker.markerEditingCompleted();
        abstractC63092tJ.A0Q("recent_section", 1, 1L);
        abstractC63092tJ.A0Q("suggested_section", 2, 1L);
        ((AbstractC63092tJ) c0m4.get()).A0V("bdf_session_id", this.A0O);
        AbstractC272018e.A05(147993);
        GQT gqt3 = this.A0G;
        G6B g6bA002 = GQT.A00(this, gqt3);
        g6bA002.A0a = this.A0M;
        g6bA002.A0Z = this.A0N;
        g6bA002.A05 = this.A0B;
        GQT.A01(g6bA002, gqt3);
        BroadcastFlowIntentModel broadcastFlowIntentModel6 = this.A0E;
        try {
            try {
                if (broadcastFlowIntentModel6 instanceof SpeakeasyRoomShareIntentModel) {
                    SpeakeasyShareSheetModel speakeasyShareSheetModel3 = ((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel6).A00;
                    C06D.A02(speakeasyShareSheetModel3);
                    this.A0k.get();
                    FbUserSession fbUserSessionA0L = ECF.A0L(this);
                    Context contextA05 = ECG.A05(this, fbUserSessionA0L);
                    C24750yX.A0G(fbUserSessionA0L, 1);
                    C34701Gdt c34701Gdt = new C34701Gdt();
                    c34701Gdt.A01 = fbUserSessionA0L;
                    c34701Gdt.A00 = contextA05;
                    c34701Gdt.A04 = C273318u.A01(contextA05, 99488);
                    c34701Gdt.A03 = AbstractC29061Hl.A00(contextA05, fbUserSessionA0L, 66145);
                    c34701Gdt.A05 = AbstractC165607oQ.A0K();
                    c34701Gdt.A07 = EDM.A00(c34701Gdt, 67);
                    c34701Gdt.A06 = new C30260EFn(c34701Gdt, 12);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0C = c34701Gdt;
                    String str4 = speakeasyShareSheetModel3.A0D;
                    c34701Gdt.DCN(str4);
                    this.A0C.A02 = new C34692Gdk(this, 13);
                    gqt = this.A0G;
                    g6bA00 = GQT.A00(this, gqt);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    BroadcastFlowIntentModel broadcastFlowIntentModel7 = this.A0E;
                    FOP fop = null;
                    if (broadcastFlowIntentModel7 != null && (broadcastFlowIntentModel7 instanceof SpeakeasyRoomShareIntentModel) && (speakeasyShareSheetModel2 = ((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel7).A00) != null) {
                        fop = speakeasyShareSheetModel2.A00;
                    }
                    HashSet hashSetA0m = ECJ.A0m(fop, "actionsSource", hashSetA0x, hashSetA0x);
                    String str5 = speakeasyShareSheetModel3.A0A;
                    boolean zEquals = "rooms_incall_invite".equals(str5);
                    boolean z4 = speakeasyShareSheetModel3.A0E;
                    CallLinkModel callLinkModel = speakeasyShareSheetModel3.A02;
                    string = callLinkModel != null ? callLinkModel.A0C : "";
                    C2N6.A07(string, "roomCreatorId");
                    String str6 = speakeasyShareSheetModel3.A0C;
                    String str7 = speakeasyShareSheetModel3.A0B;
                    if (str7.equals("create_mode")) {
                        boolean z5 = speakeasyShareSheetModel3.A09 == null;
                        boolean z6 = speakeasyShareSheetModel3.A0F;
                        ImmutableList immutableList4 = speakeasyShareSheetModel3.A05;
                        ImmutableMap immutableMap = speakeasyShareSheetModel3.A07;
                        C2N6.A07(immutableMap, "roomsInvitedNotJoinedUserActionsMap");
                        ImmutableList immutableList5 = speakeasyShareSheetModel3.A06;
                        C2N6.A07(str5, "entryPoint");
                        g6bA00.A0G = new C34416GQh(fop, speakeasyShareSheetModel3.A01, null, immutableList4, immutableList5, immutableMap, str5, string, str4, str6, hashSetA0m, z4, zEquals, false, true, z6, z5);
                        g6bA00.A0w = false;
                        g6bA00.A0f = str7;
                    }
                    GQT gqt4 = this.A0G;
                    G6B g6bA003 = GQT.A00(this, gqt4);
                    broadcastFlowIntentModel2 = this.A0E;
                    if (broadcastFlowIntentModel2 == null) {
                        EnumC32463FLf enumC32463FLfBDW = broadcastFlowIntentModel2.BDW();
                        if (enumC32463FLfBDW.isExternalShareSource || enumC32463FLfBDW == enumC32463FLf) {
                            i = 4;
                        } else {
                            i = 1;
                            if (enumC32463FLfBDW != EnumC32463FLf.A06) {
                                i = 3;
                            }
                        }
                    }
                    g6bA003.A01 = i;
                    C0M4 c0m42 = this.A0c;
                    GE0 ge02 = (GE0) c0m42.get();
                    broadcastFlowIntentModel3 = this.A0E;
                    FbUserSession fbUserSessionA0L2 = ECF.A0L(this);
                    boolean z7 = false;
                    if (broadcastFlowIntentModel3 != null) {
                        if (fbUserSessionA0L2 != null) {
                            if (C18N.A1V(C1DO.A0A, C273418w.A09(ge02.A0A), 36323779667972758L)) {
                                if (ge02.A02(broadcastFlowIntentModel3)) {
                                    z7 = true;
                                } else if (broadcastFlowIntentModel3 instanceof ForwardIntentModel) {
                                    Message message = ((ForwardIntentModel) broadcastFlowIntentModel3).A00;
                                    if (fbUserSessionA0L2 != null) {
                                        C4DA c4daA00 = C82883ss.A00((C82883ss) C273418w.A0D(ge02.A07), message);
                                        C24750yX.A0C(c4daA00);
                                        if (!C2A7.A0E(message)) {
                                            if (!C2A7.A0K(message) || message.A18.size() != 1) {
                                                if (c4daA00 == C4DA.AUDIO_CLIP) {
                                                    if (C18N.A1V(C1DO.A0A, C273418w.A09(ge02.A0A), 36323779667907221L)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    g6bA003.A0g = !z7;
                    GQT.A01(g6bA003, gqt4);
                    if (this.A00.hasExtra("post_owner_id")) {
                        String stringExtra = this.A00.getStringExtra("post_owner_id");
                        GQT gqt5 = this.A0G;
                        G6B g6bA004 = GQT.A00(this, gqt5);
                        g6bA004.A0b = stringExtra;
                        GQT.A01(g6bA004, gqt5);
                    }
                    if (this.A00.hasExtra("attribution_id_v2")) {
                        String stringExtra2 = this.A00.getStringExtra("attribution_id_v2");
                        GQT gqt6 = this.A0G;
                        G6B g6bA005 = GQT.A00(this, gqt6);
                        g6bA005.A0W = stringExtra2;
                        GQT.A01(g6bA005, gqt6);
                        if (stringExtra2 != null) {
                            Iterator it = AbstractC93744aC.A0x(stringExtra2, ";", 0).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    List listA0x = AbstractC93744aC.A0x(AnonymousClass001.A0h(it), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                    if (listA0x.size() > 2 && C24750yX.areEqual(C18N.A0w(listA0x, 1), AbstractC50862Ofx.A00(226))) {
                                        GQT gqt7 = this.A0G;
                                        G6B g6bA006 = GQT.A00(this, gqt7);
                                        g6bA006.A00 = 2007;
                                        GQT.A01(g6bA006, gqt7);
                                    }
                                }
                            }
                        }
                    }
                    if (this.A00.hasExtra("fb_sharing_logging_share_session_id")) {
                        String stringExtra3 = this.A00.getStringExtra("fb_sharing_logging_share_session_id");
                        GQT gqt8 = this.A0G;
                        G6B g6bA007 = GQT.A00(this, gqt8);
                        g6bA007.A0X = stringExtra3;
                        GQT.A01(g6bA007, gqt8);
                    }
                    enumC32463FLfA03 = A03(this.A00, ECF.A0L(this));
                    if (enumC32463FLfA03 == EnumC32463FLf.A0C) {
                        Intent intent2 = this.A00;
                        C24750yX.A0G(intent2, 0);
                        String stringExtra4 = intent2.getStringExtra("contact_destination_hash");
                        GQT gqt9 = this.A0G;
                        G6B g6bA008 = GQT.A00(this, gqt9);
                        g6bA008.A0Y = stringExtra4;
                        GQT.A01(g6bA008, gqt9);
                    }
                    GQT gqt10 = this.A0G;
                    G6B g6bA009 = GQT.A00(this, gqt10);
                    ge0 = (GE0) c0m42.get();
                    FbUserSession fbUserSession = this.A06;
                    BroadcastFlowIntentModel broadcastFlowIntentModel8 = this.A0E;
                    C24750yX.A0G(fbUserSession, 0);
                    if (enumC32463FLfA03 == EnumC32463FLf.A0A || !(broadcastFlowIntentModel8 instanceof ForwardIntentModel)) {
                        zA05 = C31351Sk.A05(C18N.A1X(C273418w.A09(ge0.A0A), 36317556260680363L));
                    } else {
                        ForwardIntentModel forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel8;
                        zA05 = false;
                        if (forwardIntentModel != null && C18N.A1X(C273418w.A09(ge0.A0A), 36317556261270189L)) {
                            if (!C18N.A1X(C273418w.A09(ge0.A0A), 2342160565475029678L) || (str2 = forwardIntentModel.A02) == null || str2.length() == 0) {
                                Message message2 = forwardIntentModel.A00;
                                if (message2.A09 != null) {
                                    zA05 = true;
                                } else {
                                    ParticipantInfo participantInfo = message2.A0L;
                                    if (participantInfo != null) {
                                        UserKey userKey = participantInfo.A0G;
                                        if (userKey.f3830id != null && (((num2 = message2.A1J) == null || num2.intValue() == 0) && C24750yX.areEqual(((UserKey) AbstractC93744aC.A0f(ge0.A01, 66272)).f3830id, userKey.f3830id))) {
                                        }
                                    }
                                }
                            } else {
                                Message message3 = forwardIntentModel.A00;
                                if (message3.A09 == null && (iOrdinal = C82883ss.A00((C82883ss) C273418w.A0D(ge0.A07), message3).ordinal()) != 6 && iOrdinal != 8 && iOrdinal != 5 && iOrdinal != 7) {
                                }
                            }
                            if (bundle != null && (parcelable = bundle.getParcelable("SEND_STATES")) != null) {
                                GQT gqt11 = this.A0G;
                                G6B g6bA0010 = GQT.A00(this, gqt11);
                                g6bA0010.A0I = (SendButtonStates) parcelable;
                                GQT.A01(g6bA0010, gqt11);
                            }
                            if (this.A00.getBooleanExtra("extra_sharable_link_options_config", false) && !A0F(this.A0E)) {
                                GQT gqt12 = this.A0G;
                                G6B g6bA0011 = GQT.A00(this, gqt12);
                                g6bA0011.A0l = true;
                                GQT.A01(g6bA0011, gqt12);
                            }
                            if (this.A00.getBooleanExtra("extra_share_to_facebook_options_config", false) && !A0F(this.A0E)) {
                                GQT gqt13 = this.A0G;
                                G6B g6bA0012 = GQT.A00(this, gqt13);
                                g6bA0012.A0m = true;
                                GQT.A01(g6bA0012, gqt13);
                            }
                            this.A0j.get();
                            if (C31351Sk.A05(C18N.A1X(C1CO.A0A(ECF.A0L(this)), 36319944262303582L))) {
                                GQT gqt14 = this.A0G;
                                G6B g6bA0013 = GQT.A00(this, gqt14);
                                g6bA0013.A0r = true;
                                GQT.A01(g6bA0013, gqt14);
                            }
                            Context context2 = getContext();
                            Preconditions.checkNotNull(context2);
                            C0X0 childFragmentManager = getChildFragmentManager();
                            GQT gqt15 = this.A0G;
                            Gse gse = new Gse(this);
                            C33917Fy6 c33917Fy6 = new C33917Fy6(this);
                            C33924FyD c33924FyD = this.A0p;
                            C33915Fy4 c33915Fy4 = new C33915Fy4(this);
                            FbUserSession fbUserSessionA0L3 = ECF.A0L(this);
                            String str8 = this.A0O;
                            AbstractC22360AkL.A0x(1, 2, context2, childFragmentManager, gqt15);
                            C18O.A1Q(c33924FyD, 6, fbUserSessionA0L3);
                            C24750yX.A0G(str8, 10);
                            C35465Gsm c35465Gsm = new C35465Gsm();
                            c35465Gsm.A00 = context2;
                            C4MP c4mp = (C4MP) AbstractC272018e.A05(702);
                            C4MP c4mp2 = (C4MP) AbstractC272018e.A05(704);
                            C4MP c4mp3 = (C4MP) AbstractC272018e.A05(705);
                            C4MP c4mp4 = (C4MP) AbstractC272018e.A05(700);
                            C4MP c4mp5 = (C4MP) AbstractC272018e.A05(703);
                            AbstractC272018e.A05(147982);
                            C4MP c4mp6 = (C4MP) AbstractC272018e.A05(701);
                            C4MP c4mp7 = (C4MP) AbstractC272018e.A05(706);
                            C4MP c4mp8 = (C4MP) AbstractC272018e.A05(709);
                            AbstractC272018e.A05(147990);
                            C4MP c4mp9 = (C4MP) AbstractC272018e.A07(context2, 710);
                            AbstractC272018e.A05(164160);
                            AbstractC272018e.A05(147991);
                            C4MP c4mp10 = (C4MP) AbstractC272018e.A07(context2, 707);
                            C4MP c4mp11 = (C4MP) AbstractC272018e.A07(context2, 708);
                            AbstractC272018e.A05(147978);
                            AbstractC272018e.A05(99333);
                            AbstractC272018e.A05(148015);
                            C51S c51s = (C51S) C28231Dh.A01(context2, 65901);
                            c35465Gsm.A01 = fbUserSessionA0L3;
                            AbstractC272018e.A0F(c4mp);
                            C35461Gsh c35461Gsh = new C35461Gsh();
                            c35461Gsh.A00 = context2;
                            AbstractC272018e.A0D();
                            c35465Gsm.A07 = c35461Gsh;
                            AbstractC272018e.A0F(c4mp2);
                            C35462Gsj c35462Gsj = new C35462Gsj();
                            c35462Gsj.A00 = childFragmentManager;
                            AbstractC272018e.A0D();
                            c35465Gsm.A09 = c35462Gsj;
                            AbstractC272018e.A0F(c4mp3);
                            C35464Gsl c35464Gsl = new C35464Gsl();
                            c35464Gsl.A00 = gqt15;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A0B = c35464Gsl;
                            AbstractC272018e.A0F(c4mp4);
                            C35460Gsf c35460Gsf = new C35460Gsf();
                            c35460Gsf.A00 = gse;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A05 = c35460Gsf;
                            AbstractC272018e.A0F(c4mp5);
                            Gsi gsi = new Gsi();
                            gsi.A00 = c35465Gsm;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A08 = gsi;
                            C35463Gsk c35463Gsk = new C35463Gsk();
                            c35463Gsk.A00 = context2;
                            c35463Gsk.A09 = c35465Gsm;
                            c35463Gsk.A08 = c35465Gsm;
                            c35463Gsk.A01 = fbUserSessionA0L3;
                            c35463Gsk.A07 = (G53) AbstractC272018e.A07(context2, 100989);
                            c35463Gsk.A05 = C273518x.A00(16398);
                            c35463Gsk.A03 = C273318u.A01(context2, 99994);
                            c35463Gsk.A04 = ECG.A0I();
                            c35463Gsk.A06 = (C34377GKq) C272118f.A01(99834);
                            c35463Gsk.A02 = C273318u.A00(99966);
                            c35463Gsk.A0A = EDM.A00(c35463Gsk, 73);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35465Gsm.A0A = c35463Gsk;
                            AbstractC272018e.A0F(c4mp6);
                            Gsg gsg = new Gsg();
                            gsg.A01 = c35465Gsm;
                            gsg.A03 = C18N.A0f();
                            gsg.A04 = C18N.A0f();
                            EDM edmA00 = EDM.A00(gsg, 72);
                            gsg.A02 = edmA00;
                            gsg.A00 = C273518x.A00(16398);
                            SettableFuture settableFuture = c35465Gsm.A0A.A07.A03;
                            C24750yX.A0B(settableFuture);
                            C273418w.A0J(gsg.A00, edmA00, settableFuture);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A06 = gsg;
                            AbstractC272018e.A0F(c4mp7);
                            C35470Gsr c35470Gsr = new C35470Gsr();
                            c35470Gsr.A05 = new C0SN(0);
                            c35470Gsr.A00 = C271818c.A00(16424);
                            c35470Gsr.A01 = c35465Gsm;
                            c35470Gsr.A03 = c35465Gsm;
                            c35470Gsr.A02 = c35465Gsm;
                            AbstractC272018e.A05(164276);
                            GT7 gt7 = new GT7();
                            gt7.A06 = C271818c.A00(65727);
                            gt7.A0B = C271818c.A00(99625);
                            gt7.A0I = C271818c.A00(131280);
                            gt7.A0K = C271818c.A00(99991);
                            gt7.A03 = C271818c.A00(49410);
                            gt7.A05 = C271818c.A00(67424);
                            gt7.A0F = C271818c.A00(68201);
                            gt7.A0M = C271818c.A00(32774);
                            gt7.A07 = C271818c.A00(66526);
                            gt7.A04 = C271818c.A00(16406);
                            AbstractC272018e.A05(147979);
                            C35481Gt2 c35481Gt2 = new C35481Gt2();
                            c35481Gt2.A00 = fbUserSessionA0L3;
                            c35481Gt2.A03 = C27791Ba.A00(context2, 69572);
                            c35481Gt2.A06 = (C82883ss) C272118f.A01(32873);
                            c35481Gt2.A05 = (C83343tv) C272118f.A01(32879);
                            c35481Gt2.A01 = AbstractC22354AkF.A0G();
                            c35481Gt2.A04 = C273518x.A00(100097);
                            c35481Gt2.A02 = C273518x.A00(66526);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt7.A0O = c35481Gt2;
                            AbstractC272018e.A05(148011);
                            C35476Gsx c35476Gsx = new C35476Gsx();
                            c35476Gsx.A00 = fbUserSessionA0L3;
                            c35476Gsx.A02 = (A6P) C28231Dh.A01(context2, 69572);
                            c35476Gsx.A03 = (C51X) C272118f.A01(68224);
                            c35476Gsx.A01 = (C33155Fks) AbstractC272018e.A05(99988);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A05(148000);
                            C35478Gsz c35478Gsz = new C35478Gsz();
                            c35478Gsz.A00 = fbUserSessionA0L3;
                            c35478Gsz.A01 = C27791Ba.A00(context2, 69572);
                            c35478Gsz.A02 = (C34349GJi) AbstractC272018e.A05(99989);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt7.A0P = c35478Gsz;
                            gt7.A0L = C271818c.A00(65723);
                            gt7.A0A = AbstractC22352AkD.A0J(context2, 100030);
                            gt7.A0G = AbstractC22352AkD.A0J(context2, 99947);
                            gt7.A09 = AbstractC22352AkD.A0J(context2, 99969);
                            gt7.A08 = AbstractC22352AkD.A0J(context2, 99964);
                            gt7.A0H = AbstractC22352AkD.A0J(context2, 99836);
                            gt7.A0E = AbstractC22352AkD.A0J(context2, 83128);
                            gt7.A0C = AbstractC22352AkD.A0J(context2, 66038);
                            gt7.A0J = AbstractC22352AkD.A0J(context2, 82912);
                            gt7.A0D = AbstractC22352AkD.A0J(context2, 66826);
                            gt7.A0N = (D9J) AbstractC272018e.A07(context2, 82349);
                            AbstractC272018e.A07(context2, 148012);
                            C35473Gsu c35473Gsu = new C35473Gsu();
                            c35473Gsu.A00 = fbUserSessionA0L3;
                            c35473Gsu.A01 = (A6P) C28231Dh.A01(context2, 69572);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A07(context2, 147997);
                            C35480Gt1 c35480Gt1 = new C35480Gt1();
                            c35480Gt1.A00 = context2;
                            c35480Gt1.A01 = fbUserSessionA0L3;
                            c35480Gt1.A02 = (A6P) C28231Dh.A01(context2, 69572);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A07(context2, 148016);
                            C35475Gsw c35475Gsw = new C35475Gsw();
                            c35475Gsw.A00 = fbUserSessionA0L3;
                            c35475Gsw.A01 = (A6P) C28231Dh.A01(context2, 69572);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Object objA07 = AbstractC272018e.A07(context2, 100016);
                            AbstractC272018e.A07(context2, 147985);
                            C35474Gsv c35474Gsv = new C35474Gsv();
                            c35474Gsv.A00 = fbUserSessionA0L3;
                            c35474Gsv.A01 = AbstractC93734aB.A1C(context2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A07(context2, 147989);
                            C35477Gsy c35477Gsy = new C35477Gsy();
                            c35477Gsy.A00 = context2;
                            c35477Gsy.A01 = fbUserSessionA0L3;
                            c35477Gsy.A02 = (A6P) C28231Dh.A01(context2, 69572);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A07(context2, 148014);
                            C35472Gst c35472Gst = new C35472Gst();
                            c35472Gst.A00 = fbUserSessionA0L3;
                            c35472Gst.A01 = (A6P) C28231Dh.A01(context2, 69572);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A07(context2, 148023);
                            C35471Gss c35471Gss = new C35471Gss();
                            c35471Gss.A00 = fbUserSessionA0L3;
                            c35471Gss.A01 = (A6P) C28231Dh.A01(context2, 69572);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gt7.A0Q = ImmutableList.m421of(c35473Gsu, c35481Gt2, c35480Gt1, c35478Gsz, c35476Gsx, c35475Gsw, objA07, c35474Gsv, c35477Gsy, c35472Gst, c35471Gss);
                            gt7.A00 = context2;
                            gt7.A02 = fbUserSessionA0L3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35470Gsr.A04 = gt7;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A0E = c35470Gsr;
                            AbstractC272018e.A0F(c4mp8);
                            C34341GIx c34341GIx = new C34341GIx();
                            C32176F4b c32176F4b = new C32176F4b(fbUserSessionA0L3, c34341GIx, 1);
                            c34341GIx.A03 = c32176F4b;
                            c34341GIx.A01 = C273318u.A01(context2, 99994);
                            c34341GIx.A00 = C273318u.A00(100990);
                            c34341GIx.A02 = C273518x.A00(16398);
                            HTL htlA0H = AbstractC22355AkG.A0H(115495);
                            c34341GIx.A04 = c35465Gsm;
                            ListenableFuture listenableFutureAu4 = c35465Gsm.Au4();
                            AbstractC272018e.A0F(htlA0H);
                            C32829Fcw c32829Fcw = new C32829Fcw();
                            c32829Fcw.A03 = C273518x.A00(16406);
                            c32829Fcw.A0A = C273318u.A00(99956);
                            c32829Fcw.A09 = C273318u.A00(99955);
                            c32829Fcw.A04 = C273318u.A00(99951);
                            c32829Fcw.A0B = C273318u.A00(99957);
                            c32829Fcw.A0C = C273318u.A00(99958);
                            c32829Fcw.A06 = C273318u.A00(99953);
                            c32829Fcw.A05 = C273318u.A00(99952);
                            c32829Fcw.A0E = C273318u.A00(99960);
                            c32829Fcw.A0F = C273318u.A00(99961);
                            c32829Fcw.A02 = C273318u.A01(context2, 99950);
                            c32829Fcw.A01 = C273318u.A00(99949);
                            c32829Fcw.A00 = C273318u.A00(99948);
                            c32829Fcw.A0D = C273318u.A01(context2, 99959);
                            c32829Fcw.A08 = C273318u.A00(99954);
                            c32829Fcw.A07 = C273318u.A01(context2, 99994);
                            c32829Fcw.A0H = C18N.A0f();
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            builderA0x.add(C273418w.A0D(c32829Fcw.A0A));
                            C273418w.A0G(c32829Fcw.A09);
                            C35494GtJ c35494GtJ = new C35494GtJ();
                            c35494GtJ.A00 = context2;
                            c35494GtJ.A01 = fbUserSessionA0L3;
                            c35494GtJ.A02 = C273518x.A00(99306);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) c35494GtJ);
                            builderA0x.add(C273418w.A0D(c32829Fcw.A04));
                            builderA0x.add(C273418w.A0D(c32829Fcw.A0B));
                            builderA0x.add(C273418w.A0D(c32829Fcw.A0C));
                            builderA0x.add(C273418w.A0D(c32829Fcw.A06));
                            C273418w.A0G(c32829Fcw.A0E);
                            C35493GtI c35493GtI = new C35493GtI();
                            c35493GtI.A00 = context2;
                            c35493GtI.A01 = fbUserSessionA0L3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) c35493GtI);
                            builderA0x.add(C273418w.A0D(c32829Fcw.A0D));
                            C273418w.A0G(c32829Fcw.A05);
                            C35484Gt8 c35484Gt8 = new C35484Gt8();
                            c35484Gt8.A00 = context2;
                            c35484Gt8.A01 = fbUserSessionA0L3;
                            c35484Gt8.A05 = C273518x.A00(32873);
                            c35484Gt8.A02 = C273518x.A00(32879);
                            c35484Gt8.A03 = C273518x.A00(98494);
                            c35484Gt8.A04 = C273318u.A00(99955);
                            c35484Gt8.A06 = C273318u.A01(context2, 99962);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) c35484Gt8);
                            builderA0x.add(C273418w.A0D(c32829Fcw.A0F));
                            builderA0x.add(C273418w.A0D(c32829Fcw.A02));
                            builderA0x.add(C273418w.A0D(c32829Fcw.A01));
                            builderA0x.add(C273418w.A0D(c32829Fcw.A08));
                            c32829Fcw.A0G = ECF.A14(builderA0x, (Gt9) C273418w.A0D(c32829Fcw.A00));
                            ECH.A0p(c32829Fcw.A03).execute(new HEG(fbUserSessionA0L3, c32829Fcw, listenableFutureAu4));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c34341GIx.A05 = c32829Fcw;
                            ((C34125G8b) C273418w.A0D(c34341GIx.A00)).A00(c32176F4b, listenableFutureAu4);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A0I = c34341GIx;
                            C35457Gsb c35457Gsb = new C35457Gsb();
                            c35457Gsb.A00 = context2;
                            c35457Gsb.A01 = fbUserSessionA0L3;
                            c35457Gsb.A04 = C273318u.A00(99332);
                            c35457Gsb.A03 = C273318u.A01(context2, 99994);
                            C273418w c273418wA00 = C273318u.A00(100990);
                            c35457Gsb.A02 = c273418wA00;
                            C32176F4b c32176F4b2 = new C32176F4b(c35465Gsm, c35457Gsb, 0);
                            c35457Gsb.A05 = c32176F4b2;
                            c35457Gsb.A08 = new EGU(context2, 22);
                            c35457Gsb.A07 = c35465Gsm;
                            ((C34125G8b) C273418w.A0D(c273418wA00)).A00(c32176F4b2, c35465Gsm.Au4());
                            c35457Gsb.A06 = c35465Gsm;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35465Gsm.A04 = c35457Gsb;
                            AbstractC272018e.A0F(c4mp9);
                            C24750yX.A0G(c51s, 5);
                            C35495GtK c35495GtK = new C35495GtK();
                            c35495GtK.A03 = new C34127G8d(c35495GtK);
                            c35495GtK.A00 = AbstractC29061Hl.A02(fbUserSessionA0L3, 67152);
                            context = c35465Gsm.A07.A00;
                            if (context == null) {
                                throw AnonymousClass001.A0O();
                            }
                            AbstractC272018e.A05(99309);
                            c35495GtK.A06 = new EGU(context, 24);
                            c35495GtK.A02 = c35465Gsm;
                            c35495GtK.A01 = c33917Fy6;
                            c35495GtK.A05 = null;
                            G6C g6cB0k = c35465Gsm.B0k();
                            C24750yX.A0G(g6cB0k, 3);
                            C34110G5w c34110G5w = new C34110G5w();
                            c34110G5w.A00 = context;
                            c34110G5w.A01 = fbUserSessionA0L3;
                            c34110G5w.A06 = g6cB0k;
                            c34110G5w.A03 = c51s;
                            c34110G5w.A07 = EnumC32454FKw.UNSET;
                            GAH gah = (GAH) C272118f.A01(99165);
                            C273318u.A05(context, 99232);
                            AbstractC272018e.A05(99311);
                            C35389GrD c35389GrD = new C35389GrD();
                            c35389GrD.A00 = c51s;
                            c35389GrD.A02 = (C33371FoQ) AbstractC272018e.A05(99308);
                            C35398GrN c35398GrN = new C35398GrN();
                            c35398GrN.A01 = fbUserSessionA0L3;
                            c35398GrN.A02 = c51s;
                            c35398GrN.A00 = context;
                            c35398GrN.A03 = (C33320Fna) AbstractC272018e.A05(98625);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35389GrD.A01 = c35398GrN;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c34110G5w.A08 = c35389GrD;
                            c34110G5w.A02 = C273518x.A00(16424);
                            c34110G5w.A05 = (C31351Sk) C272118f.A01(68201);
                            c34110G5w.A0A = g6cB0k.A0r;
                            c34110G5w.A0B = g6cB0k.A0u;
                            c34110G5w.A0C = C18N.A1X(C1CO.A08(), 36317556261532336L);
                            GCG gcg = (GCG) C273318u.A05(c34110G5w.A00, 99171);
                            FbUserSession fbUserSession2 = c34110G5w.A01;
                            C2B8 c2b8 = C2B8.A03;
                            ImmutableMap immutableMapA00 = F3T.A00(fbUserSession2, c2b8, gcg.A02(fbUserSession2, c2b8, c34110G5w.A0A, c34110G5w.A0C), C272118f.A01(99200));
                            ImmutableMap.Builder builderA15 = ECF.A15();
                            C4GG c4ggA0e = C18N.A0e((ImmutableSet) immutableMapA00.entrySet());
                            while (c4ggA0e.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
                                C24750yX.A0F(entryA13);
                                Object key = entryA13.getKey();
                                Object value = entryA13.getValue();
                                InterfaceC36393HQs interfaceC36393HQs = (InterfaceC36393HQs) key;
                                C24750yX.A0F(interfaceC36393HQs);
                                builderA15.put(new C35319Gq1(interfaceC36393HQs, new F3S(c34110G5w, 1)), value);
                            }
                            ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA15);
                            GLC glc = new GLC(new C30413EMb(), "broadcast_flow_search_manager");
                            glc.A01(new C35353Gqa(c34110G5w));
                            glc.A09.add((Object) new C35309Gpr(c34110G5w, 6));
                            C273318u.A05(context, 99310);
                            C35331GqD c35331GqD = new C35331GqD();
                            c35331GqD.A00 = context;
                            c35331GqD.A01 = fbUserSessionA0L3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ImmutableList.Builder builder = glc.A08;
                            builder.add((Object) c35331GqD);
                            builder.add((Object) F3K.A00);
                            glc.A02(immutableMapA0R.keySet());
                            glc.A04 = false;
                            gah.A00(fbUserSessionA0L3, null, c2b8, glc, immutableMapA0R);
                            c34110G5w.A04 = C34259GFd.A00(context, fbUserSessionA0L3, glc);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35495GtK.A04 = c34110G5w;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A0J = c35495GtK;
                            C35496GtL c35496GtL = new C35496GtL();
                            c35496GtL.A00 = context2;
                            c35496GtL.A0G = c35465Gsm;
                            c35496GtL.A0I = c35465Gsm;
                            c35496GtL.A0H = c35465Gsm;
                            c35496GtL.A0J = c35465Gsm;
                            c35496GtL.A01 = fbUserSessionA0L3;
                            c35496GtL.A0N = new C0SN(0);
                            c35496GtL.A0B = C273318u.A00(147481);
                            c35496GtL.A0F = C273518x.A00(16398);
                            c35496GtL.A0A = C273318u.A00(164157);
                            c35496GtL.A03 = C273518x.A00(16424);
                            c35496GtL.A0E = C27791Ba.A00(context2, 68269);
                            c35496GtL.A02 = AbstractC22354AkF.A0O();
                            c35496GtL.A09 = AbstractC22354AkF.A0U(context2);
                            c35496GtL.A0D = AbstractC29061Hl.A02(fbUserSessionA0L3, 67152);
                            c35496GtL.A06 = C273318u.A00(99966);
                            c35496GtL.A08 = AbstractC22354AkF.A0S();
                            c35496GtL.A0C = C273518x.A00(100340);
                            c35496GtL.A05 = AbstractC22354AkF.A0I();
                            c35496GtL.A07 = C27791Ba.A00(C18N.A0D(), 99967);
                            c35496GtL.A04 = C273518x.A00(99834);
                            C33937FyR c33937FyR = new C33937FyR(c35496GtL);
                            c35496GtL.A0K = c33937FyR;
                            c35496GtL.A0M = (C33373FoS) AbstractC272018e.A05(164158);
                            GJE gje = new GJE();
                            gje.A00 = context2;
                            gje.A0B = c33937FyR;
                            gje.A01 = fbUserSessionA0L3;
                            gje.A0C = (AnonymousClass451) C272118f.A01(16965);
                            gje.A09 = C273318u.A01(context2, 66826);
                            gje.A08 = C273318u.A00(99966);
                            gje.A04 = new C51192Og();
                            gje.A05 = new C51192Og();
                            gje.A03 = new C51192Og();
                            gje.A02 = new C51192Og();
                            gje.A06 = new C51192Og();
                            gje.A07 = new C51192Og();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35496GtL.A0L = gje;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35465Gsm.A0K = c35496GtL;
                            FTC ftc = new FTC();
                            ftc.A00 = c35465Gsm;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35465Gsm.A03 = ftc;
                            AbstractC272018e.A0F(c4mp10);
                            C35482Gt3 c35482Gt3 = new C35482Gt3();
                            c35482Gt3.A00 = context2;
                            c35482Gt3.A01 = fbUserSessionA0L3;
                            c35482Gt3.A0I = C18N.A0f();
                            c35482Gt3.A05 = C273318u.A00(68007);
                            C33934FyO c33934FyO = new C33934FyO(c35482Gt3);
                            c35482Gt3.A0G = c33934FyO;
                            C32175F4a c32175F4a = new C32175F4a(c35482Gt3, 1);
                            c35482Gt3.A09 = c32175F4a;
                            c35482Gt3.A0B = (GE0) AbstractC272018e.A07(context2, 99994);
                            c35482Gt3.A03 = C273518x.A00(99982);
                            c35482Gt3.A04 = C273318u.A00(100811);
                            c35482Gt3.A02 = C273518x.A00(32879);
                            c35482Gt3.A06 = C273318u.A00(49243);
                            c35482Gt3.A07 = C273518x.A00(32774);
                            C34125G8b c34125G8b = (C34125G8b) AbstractC272018e.A05(100990);
                            c35482Gt3.A0E = c35465Gsm;
                            c35482Gt3.A0C = c35465Gsm;
                            c35482Gt3.A0D = c35465Gsm;
                            c35482Gt3.A0F = c35465Gsm;
                            c35482Gt3.A08 = c33924FyD;
                            c35482Gt3.A0H = c35465Gsm;
                            C35496GtL c35496GtL2 = c35465Gsm.A0K;
                            ECI.A1M(c35496GtL2.A03);
                            c35496GtL2.A0N.add(c33934FyO);
                            c34125G8b.A00(c32175F4a, c35465Gsm.Au4());
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A0F = c35482Gt3;
                            AbstractC272018e.A0F(c4mp11);
                            Gt5 gt5 = new Gt5();
                            C32175F4a c32175F4a2 = new C32175F4a(gt5, 2);
                            gt5.A04 = c32175F4a2;
                            gt5.A03 = new F35(gt5, 7);
                            gt5.A02 = C273318u.A00(99984);
                            gt5.A01 = C273318u.A00(99979);
                            gt5.A0C = C18N.A0f();
                            gt5.A0B = C18N.A0f();
                            C34125G8b c34125G8b2 = (C34125G8b) AbstractC272018e.A05(100990);
                            gt5.A06 = c35465Gsm;
                            gt5.A08 = c35465Gsm;
                            gt5.A0A = c35465Gsm;
                            c34125G8b2.A00(c32175F4a2, c35465Gsm.Au4());
                            gt5.A09 = c35465Gsm;
                            gt5.A05 = c35465Gsm;
                            gt5.A07 = c35465Gsm;
                            gt5.A00 = fbUserSessionA0L3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c35465Gsm.A0H = gt5;
                            Gt4 gt4 = new Gt4();
                            gt4.A00 = c35465Gsm;
                            gt4.A01 = c35465Gsm;
                            gt4.A02 = c35465Gsm;
                            gt4.A04 = c35465Gsm;
                            C33936FyQ c33936FyQ = new C33936FyQ(gt4);
                            gt4.A03 = c33936FyQ;
                            C35470Gsr c35470Gsr2 = c35465Gsm.A0E;
                            ECH.A1I(c35470Gsr2.A00);
                            c35470Gsr2.A05.add(c33936FyQ);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35465Gsm.A0G = gt4;
                            C35469Gsq c35469Gsq = new C35469Gsq();
                            c35469Gsq.A00 = context2;
                            c35469Gsq.A07 = c35465Gsm;
                            c35469Gsq.A06 = c35465Gsm;
                            c35469Gsq.A0A = c35465Gsm;
                            c35469Gsq.A01 = fbUserSessionA0L3;
                            SettableFuture settableFutureA0f = C18N.A0f();
                            c35469Gsq.A0B = settableFutureA0f;
                            SettableFuture settableFutureA0f2 = C18N.A0f();
                            c35469Gsq.A0C = settableFutureA0f2;
                            c35469Gsq.A02 = C273518x.A00(99835);
                            c35469Gsq.A04 = C273518x.A00(99348);
                            GC2 gc2 = new GC2(c35469Gsq);
                            c35469Gsq.A09 = gc2;
                            C32175F4a c32175F4a3 = new C32175F4a(c35469Gsq, 0);
                            c35469Gsq.A05 = c32175F4a3;
                            c35469Gsq.A03 = C273318u.A01(context2, 99994);
                            AbstractC272018e.A05(99327);
                            C34125G8b c34125G8b3 = (C34125G8b) AbstractC272018e.A05(100990);
                            SettableFuture settableFuture2 = c35465Gsm.A0F.A0I;
                            SettableFuture settableFuture3 = c35465Gsm.A0H.A0C;
                            C24750yX.A0G(settableFuture2, 3);
                            C24750yX.A0G(settableFuture3, 4);
                            C32830Fcx c32830Fcx = new C32830Fcx();
                            c32830Fcx.A09 = gc2;
                            c32830Fcx.A07 = c35465Gsm;
                            c32830Fcx.A0F = settableFuture2;
                            c32830Fcx.A0G = settableFuture3;
                            c32830Fcx.A0C = settableFutureA0f;
                            c32830Fcx.A0E = settableFutureA0f2;
                            c32830Fcx.A08 = c35465Gsm;
                            c32830Fcx.A01 = fbUserSessionA0L3;
                            c32830Fcx.A0H = str8;
                            c32830Fcx.A00 = C18N.A0D();
                            c32830Fcx.A02 = C273518x.A00(16406);
                            c32830Fcx.A05 = C273518x.A00(16408);
                            c32830Fcx.A03 = C273518x.A00(99316);
                            c32830Fcx.A06 = C273518x.A00(68201);
                            c32830Fcx.A04 = C273518x.A00(99835);
                            c32830Fcx.A0D = c35465Gsm.A06.A04;
                            c32830Fcx.A0B = ImmutableList.builder();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35469Gsq.A08 = c32830Fcx;
                            c34125G8b3.A00(c32175F4a3, c35465Gsm.Au4());
                            c35469Gsq.A0D = new EGU(context2, 23);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35465Gsm.A0D = c35469Gsq;
                            C35468Gsp c35468Gsp = new C35468Gsp();
                            c35468Gsp.A00 = context2;
                            c35468Gsp.A04 = c35465Gsm;
                            c35468Gsp.A03 = c33915Fy4;
                            c35468Gsp.A05 = c35465Gsm;
                            c35468Gsp.A06 = c35465Gsm;
                            c35468Gsp.A01 = fbUserSessionA0L3;
                            c35468Gsp.A02 = C273318u.A01(context2, 99305);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35465Gsm.A0C = c35468Gsp;
                            c35465Gsm.A0L = gt5.A0B;
                            InterfaceC36404HRe interfaceC36404HRe = gt5.A09;
                            if (interfaceC36404HRe.B0k().A09 instanceof C35449GsT) {
                                C35449GsT c35449GsT = (C35449GsT) interfaceC36404HRe.B0k().A09;
                                if (c35449GsT == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                speakeasyShareSheetModel = c35449GsT.A00;
                            } else {
                                speakeasyShareSheetModel = null;
                            }
                            c35465Gsm.A02 = speakeasyShareSheetModel;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = c35465Gsm;
                            this.A0D = new C33916Fy5(this);
                            this.A0e.get();
                            AbstractC272018e.A05(164120);
                            FbUserSession fbUserSessionA0L4 = ECF.A0L(this);
                            C24750yX.A0G(fbUserSessionA0L4, 1);
                            C32800FcC c32800FcC = new C32800FcC();
                            c32800FcC.A00 = fbUserSessionA0L4;
                            C1071251k c1071251kA00 = C1071251k.A00();
                            c32800FcC.A06 = c1071251kA00;
                            GLS gls = new GLS();
                            c32800FcC.A02 = gls;
                            c32800FcC.A01 = AbstractC165607oQ.A0P();
                            AbstractC272018e.A05(164119);
                            C34972GiQ c34972GiQ = new C34972GiQ();
                            c34972GiQ.A00 = fbUserSessionA0L4;
                            c34972GiQ.A01 = C273318u.A00(99970);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gls.A03(c34972GiQ, 1, 0L);
                            C0Js c0Js = (C0Js) C273418w.A0D(c32800FcC.A01);
                            C24750yX.A0G(c0Js, 2);
                            H94 h94 = new H94();
                            h94.A01 = gls;
                            h94.A00 = c0Js;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c32800FcC.A03 = h94;
                            c32800FcC.A05 = new ELJ(this);
                            A1T(new C30611EWd(c32800FcC));
                            GzA gzA = new GzA();
                            gzA.A01 = c1071251kA00;
                            gzA.A00 = h94;
                            gzA.A02 = new WeakHashMap();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c32800FcC.A04 = gzA;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = c32800FcC;
                            C32941FfZ c32941FfZ = (C32941FfZ) AbstractC22356AkH.A0l(this, 99967);
                            c32941FfZ.A00(ECF.A0L(this), this.A0E);
                            ((AbstractC63092tJ) c0m4.get()).A0V(TraceFieldType.ContentType, c32941FfZ.A05);
                            Context contextA02 = AbstractC22354AkF.A02(this, 148057);
                            Preconditions.checkNotNull(contextA02);
                            String str9 = c32941FfZ.A05;
                            ThreadKey threadKeyA02 = A02();
                            FbUserSession fbUserSessionA0L5 = ECF.A0L(this);
                            C24750yX.A0G(str9, 2);
                            C24750yX.A0G(fbUserSessionA0L5, 4);
                            C32942Ffc c32942Ffc = new C32942Ffc();
                            c32942Ffc.A05 = str9;
                            c32942Ffc.A04 = threadKeyA02;
                            c32942Ffc.A00 = fbUserSessionA0L5;
                            c32942Ffc.A01 = AbstractC93734aB.A0d();
                            c32942Ffc.A02 = C273318u.A01(contextA02, 67133);
                            c32942Ffc.A03 = C273318u.A01(contextA02, 148056);
                            c32942Ffc.A06 = AnonymousClass016.A01(new C22371AkX(41, contextA02, c32942Ffc));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Context contextA022 = AbstractC22354AkF.A02(this, 101074);
                            Preconditions.checkNotNull(contextA022);
                            String str10 = c32941FfZ.A05;
                            GQT gqt16 = this.A0G;
                            if (gqt16 != null) {
                                z = gqt16.A00.A0j;
                            }
                            FbUserSession fbUserSessionA0L6 = ECF.A0L(this);
                            C24750yX.A0G(str10, 2);
                            C24750yX.A0G(fbUserSessionA0L6, 4);
                            C34429GRe c34429GRe = new C34429GRe();
                            c34429GRe.A05 = str10;
                            c34429GRe.A08 = z;
                            c34429GRe.A01 = fbUserSessionA0L6;
                            c34429GRe.A02 = C273518x.A00(65727);
                            c34429GRe.A04 = C273518x.A00(115406);
                            c34429GRe.A03 = C273318u.A01(contextA022, 101071);
                            c34429GRe.A00 = -1;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            FbUserSession fbUserSessionA09 = ECJ.A09(this);
                            AbstractC272018e.A05(99807);
                            Context context3 = getContext();
                            Preconditions.checkNotNull(context3);
                            GQT gqt17 = this.A0G;
                            Preconditions.checkNotNull(gqt17);
                            C35465Gsm c35465Gsm2 = this.A0H;
                            C32800FcC c32800FcC2 = this.A0K;
                            String str11 = this.A0O;
                            MigColorScheme migColorSchemeA04 = A04(this);
                            int iA01 = A01(this);
                            C33914Fy3 c33914Fy3 = new C33914Fy3(this);
                            C33920Fy9 c33920Fy9 = this.A0l;
                            C33921FyA c33921FyA = this.A0m;
                            C33922FyB c33922FyB = this.A0n;
                            HPR hpr = this.A0I;
                            ThreadKey threadKeyA022 = A02();
                            C33923FyC c33923FyC = this.A0o;
                            C33916Fy5 c33916Fy5 = this.A0D;
                            BroadcastFlowIntentModel broadcastFlowIntentModel9 = this.A0E;
                            FSY fsy = null;
                            if (broadcastFlowIntentModel9 != null && (broadcastFlowIntentModel9 instanceof InviteLinkShareIntentModel)) {
                                GroupInviteLinkData groupInviteLinkData = ((InviteLinkShareIntentModel) broadcastFlowIntentModel9).A00;
                                if (groupInviteLinkData.A04 == FLX.A05 && groupInviteLinkData.A05 != null && C18N.A1X(C53222Yx.A00((C53222Yx) this.A0T.get()), 36318990786378564L)) {
                                    C2MQ c2mq = new C2MQ();
                                    c2mq.A02(groupInviteLinkData.A05);
                                    c2mq.A0c = EnumC28011By.A0M;
                                    c2mq.A1s = groupInviteLinkData.A0G;
                                    String str12 = groupInviteLinkData.A0E;
                                    c2mq.A0R = AbstractC93734aB.A0H(str12);
                                    c2mq.A0S = groupInviteLinkData.A03;
                                    C50902Mt c50902Mt = new C50902Mt();
                                    c50902Mt.A0B = groupInviteLinkData.A0A;
                                    c2mq.A03(new GroupThreadData(c50902Mt));
                                    int i2 = groupInviteLinkData.A00;
                                    c2mq.A0E = i2 > 0 ? i2 : 1L;
                                    ThreadSummary threadSummaryA0q = ECF.A0q(c2mq);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C26713CiM c26713CiM = (C26713CiM) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_externalsharehscrollbutton_ExternalShareHscrollButtonInterfaceSpec", "PublicChannels", new Object[]{ECF.A0v(this.A0Y), this.mFragmentManager, threadSummaryA0q, str12, "", groupInviteLinkData.A0F, groupInviteLinkData.A0D, ECF.A0L(this), Pj8.A0u});
                                    fsy = new FSY();
                                    fsy.A00 = c26713CiM;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                            }
                            boolean booleanExtra = this.A00.getBooleanExtra("should_show_nudity_warning", false);
                            C24750yX.A0G(context3, 1);
                            C24750yX.A0G(gqt17, 2);
                            C18O.A1N(c35465Gsm2, 3, str11);
                            AbstractC165617oR.A1V(migColorSchemeA04, 6, c33920Fy9);
                            AbstractC22357AkI.A1Q(c33921FyA, 12, c33922FyB);
                            C24750yX.A0G(fbUserSessionA09, 16);
                            C24750yX.A0G(c33923FyC, 17);
                            GQ0 gq0 = new GQ0();
                            gq0.A01 = context3;
                            gq0.A0B = AbstractC22352AkD.A0L(context3);
                            gq0.A0O = gqt17;
                            gq0.A0D = new C44101wk(context3, null, null, null, 6);
                            C33940FyV c33940FyV = new C33940FyV(gq0);
                            gq0.A0S = c33940FyV;
                            gqt17.A01 = c33940FyV;
                            gq0.A0P = c35465Gsm2;
                            gq0.A0U = c32800FcC2;
                            gq0.A0Y = str11;
                            gq0.A0H = c33914Fy3;
                            gq0.A0J = c33920Fy9;
                            gq0.A0K = c33921FyA;
                            gq0.A0L = c33922FyB;
                            gq0.A0Q = hpr;
                            gq0.A0M = c33923FyC;
                            gq0.A0X = migColorSchemeA04;
                            gq0.A00 = iA01;
                            gq0.A0W = c34429GRe;
                            gq0.A0V = c32942Ffc;
                            LithoView lithoView = new LithoView(context3, (AttributeSet) null);
                            gq0.A0C = lithoView;
                            lithoView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
                            gq0.A0G = (C31351Sk) C272118f.A01(68201);
                            gq0.A0b = C18N.A1X(ECJ.A0S(), 36315932762581452L);
                            gq0.A0Z = false;
                            gq0.A02 = fbUserSessionA09;
                            gq0.A0R = (FyT) AbstractC272018e.A05(99804);
                            gq0.A0T = (C33378FoX) AbstractC272018e.A05(99798);
                            gq0.A03 = C273518x.A00(16424);
                            gq0.A0A = C273518x.A00(16426);
                            gq0.A0N = (C33346Fo1) AbstractC272018e.A05(99842);
                            gq0.A07 = C273318u.A00(99795);
                            gq0.A06 = C273318u.A00(99881);
                            gq0.A05 = C273518x.A00(100340);
                            gq0.A09 = C273318u.A00(82349);
                            gq0.A04 = C273318u.A00(99838);
                            gq0.A08 = C273518x.A00(115407);
                            gq0.A0F = threadKeyA022;
                            gq0.A0I = c33916Fy5;
                            gq0.A0E = fsy;
                            gq0.A0a = booleanExtra;
                            GQ0.A02(gq0, false);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = gq0;
                            Context contextA023 = AbstractC22354AkF.A02(this, 148060);
                            Preconditions.checkNotNull(contextA023);
                            C32808FcS c32808FcS = new C32808FcS();
                            c32808FcS.A00 = contextA023;
                            c32808FcS.A01 = fbUserSessionA09;
                            c32808FcS.A03 = AbstractC29061Hl.A00(contextA023, fbUserSessionA09, 99987);
                            c32808FcS.A04 = AbstractC29061Hl.A00(contextA023, fbUserSessionA09, 83157);
                            c32808FcS.A05 = AbstractC22354AkF.A0A();
                            c32808FcS.A06 = C273318u.A01(contextA023, 99926);
                            c32808FcS.A02 = C273318u.A01(contextA023, 99881);
                            c32808FcS.A07 = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            GQT gqt18 = this.A0G;
                            BroadcastFlowIntentModel broadcastFlowIntentModel10 = this.A0E;
                            String str13 = c32941FfZ.A05;
                            ThreadKey threadKeyA023 = A02();
                            LithoView lithoView2 = this.A0J.A0C;
                            MigColorScheme migColorSchemeA042 = A04(this);
                            C18O.A1N(str13, 3, lithoView2);
                            C24750yX.A0G(migColorSchemeA042, 6);
                            if (gqt18 != null && broadcastFlowIntentModel10 != null && ((C32850FdK) C273418w.A0D(c32808FcS.A03)).A00(broadcastFlowIntentModel10)) {
                                C273418w.A0E(c32808FcS.A05).execute(new HFU(lithoView2, this, threadKeyA023, broadcastFlowIntentModel10, gqt18, c32808FcS, migColorSchemeA042, str13));
                            }
                            AbstractC272018e.A05(147987);
                            C33918Fy7 c33918Fy7 = new C33918Fy7(this);
                            C35465Gsm c35465Gsm3 = this.A0H;
                            Intent intent3 = this.A00;
                            FbUserSession fbUserSession3 = this.A06;
                            Context contextA052 = ECG.A05(this, fbUserSession3);
                            C24750yX.A0G(fbUserSession3, 1);
                            C32934FfP c32934FfP = new C32934FfP();
                            c32934FfP.A01 = fbUserSession3;
                            C273418w c273418wA01 = C273318u.A01(contextA052, 49243);
                            c32934FfP.A02 = c273418wA01;
                            c32934FfP.A03 = C273518x.A00(65777);
                            c32934FfP.A05 = ((C51p) C273418w.A0D(c273418wA01)).A01(this);
                            c32934FfP.A00 = requireContext();
                            c32934FfP.A04 = c33918Fy7;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24750yX.A0G(intent3, 0);
                            C35463Gsk c35463Gsk2 = c35465Gsm3.A0A;
                            G53 g53 = c35463Gsk2.A07;
                            C33933FyM c33933FyM = new C33933FyM(c35463Gsk2);
                            FbUserSession fbUserSession4 = c35463Gsk2.A01;
                            C24750yX.A0G(fbUserSession4, 3);
                            ExecutorService executorService = g53.A05;
                            executorService.execute(new RunnableC36116HFg(intent3, fbUserSession4, g53, c33933FyM, c32934FfP));
                            executorService.execute(new HD1(intent3, g53));
                            SettableFuture settableFuture4 = g53.A04;
                            C24750yX.A0B(settableFuture4);
                            C273418w.A0J(c35463Gsk2.A05, c35463Gsk2.A0A, settableFuture4);
                            Intent intent4 = this.A00;
                            C24750yX.A0G(intent4, 0);
                            String stringExtra5 = intent4.hasExtra("fb_share_suggestion_bcf_entrypoint") ? intent4.getStringExtra("fb_share_suggestion_bcf_entrypoint") : null;
                            GQT gqt19 = this.A0G;
                            G6B g6bA0014 = GQT.A00(this, gqt19);
                            g6bA0014.A0e = stringExtra5;
                            GQT.A01(g6bA0014, gqt19);
                            C35465Gsm c35465Gsm4 = this.A0H;
                            FTB ftb = new FTB();
                            ftb.A00 = AbstractC93734aB.A1C(this);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C34341GIx c34341GIx2 = c35465Gsm4.A0I;
                            C273418w.A0J(c34341GIx2.A02, ED8.A00(c34341GIx2, ftb, 60), c34341GIx2.A05.A0H);
                            this.A0H.BeS(A03(this.A00, ECF.A0L(this)));
                            GwR.A00(this, (C40461pg) C272118f.A01(65982), 17);
                            if (getActivity() != null && (window = A1R().getWindow()) != null) {
                                AbstractC272018e.A05(49152);
                                if (A0D()) {
                                    C43411vV.A02(window, A01(this));
                                    Preconditions.checkNotNull(this.A06);
                                    AbstractC43401vU.A03(window, A01(this));
                                } else {
                                    C93774aF.A01(window, A04(this).BHB(), A04(this).BHB());
                                }
                            }
                            GQ0 gq02 = this.A0J;
                            if (gq02 != null) {
                                AbstractC165617oR.A11(gq02.A0C, A01(this));
                            }
                            if (A0D()) {
                                FbUserSession fbUserSessionA0L7 = ECF.A0L(this);
                                C24750yX.A0G(fbUserSessionA0L7, 1);
                                C30610EWc c30610EWc = new C30610EWc();
                                c30610EWc.A00 = fbUserSessionA0L7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                A1T(c30610EWc);
                            }
                            final ListenableFuture listenableFutureAu42 = this.A0H.Au4();
                            C18N.A14(this.A0Z).execute(new Runnable() { // from class: X.HCz
                                public static final String __redex_internal_original_name = "BroadcastFlowFragment$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ImmutableList immutableList6;
                                    EW4 ew4 = this.A00;
                                    BroadcastFlowIntentModel broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(listenableFutureAu42, "validateMessageSend");
                                    if (broadcastFlowIntentModelA00 == null || !(broadcastFlowIntentModelA00 instanceof MediaShareIntentModel) || (immutableList6 = ((MediaShareIntentModel) broadcastFlowIntentModelA00).A03) == null || immutableList6.isEmpty()) {
                                        return;
                                    }
                                    G14 g14 = (G14) ew4.A0U.get();
                                    FbUserSession fbUserSessionA0L8 = ECF.A0L(ew4);
                                    C24750yX.A0G(fbUserSessionA0L8, 0);
                                    Iterator<E> it2 = immutableList6.iterator();
                                    while (it2.hasNext()) {
                                        MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it2);
                                        String str14 = mediaResourceA0q.A0y;
                                        if (str14 != null && str14.length() != 0 && !AbstractC18130li.A0V(str14, "gif", false) && (AbstractC18130li.A0V(str14, "image", false) || (AbstractC18130li.A0V(str14, "video", false) && C18N.A1X(C273418w.A09(g14.A00), 36324200574834053L)))) {
                                            if (C24750yX.A0W("image/", 1, str14)) {
                                                C877146l c877146l = (C877146l) C1C7.A05(fbUserSessionA0L8, 65701);
                                                String path = mediaResourceA0q.A0G.getPath();
                                                if (path == null) {
                                                    path = "";
                                                }
                                                C0M4 c0m43 = g14.A01.A00;
                                                c877146l.A0Y(Integer.valueOf(mediaResourceA0q.A00), Integer.valueOf(mediaResourceA0q.A04), path, (((FbNetworkManager) c0m43.get()).A0P() && !((FbNetworkManager) c0m43.get()).A0Q()) || (((FbNetworkManager) c0m43.get()).A0S() && C18N.A1X(C273418w.A09(g14.A00), 36324200574702980L)), C18O.A1W(mediaResourceA0q.A0Q, EnumC113715Vc.A04));
                                            } else if (C24750yX.A0W("video/", 1, str14)) {
                                                C877146l c877146l2 = (C877146l) C1C7.A05(fbUserSessionA0L8, 65701);
                                                String path2 = mediaResourceA0q.A0G.getPath();
                                                c877146l2.A0Z(path2 != null ? path2 : "");
                                            }
                                        }
                                    }
                                }
                            });
                            return;
                        }
                    }
                    g6bA009.A0v = zA05;
                    GQT.A01(g6bA009, gqt10);
                    c32890FeA = (C32890FeA) AbstractC165617oR.A0l(this, 99964);
                    if (enumC32463FLfA03 == EnumC32463FLf.A06 || !this.A00.hasExtra("real_time_fetch_param")) {
                        c34093G4m = new C34093G4m();
                        c34093G4m.A02 = c32890FeA.A00(ECF.A0L(this), this.A0E);
                    } else {
                        Parcelable parcelableExtra2 = this.A00.getParcelableExtra("real_time_fetch_param");
                        Preconditions.checkNotNull(parcelableExtra2, "EXTRA_REAL_TIME_FETCH_PARAM: extra cannot be null after check");
                        BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = (BroadcastFlowRealTimeFetchParam) parcelableExtra2;
                        c34093G4m = new C34093G4m();
                        C2N6.A06(broadcastFlowRealTimeFetchParam);
                        c34093G4m.A00 = broadcastFlowRealTimeFetchParam.A00;
                        c34093G4m.A01 = broadcastFlowRealTimeFetchParam.A01;
                        c34093G4m.A02 = broadcastFlowRealTimeFetchParam.A02;
                        c34093G4m.A03 = broadcastFlowRealTimeFetchParam.A03;
                        c34093G4m.A04 = broadcastFlowRealTimeFetchParam.A04;
                        c34093G4m.A05 = broadcastFlowRealTimeFetchParam.A05;
                    }
                    c34093G4m.A03 = enumC32463FLfA03.name();
                    GQT gqt20 = this.A0G;
                    G6B g6bA0015 = GQT.A00(this, gqt20);
                    g6bA0015.A0A = new BroadcastFlowRealTimeFetchParam(c34093G4m);
                    GQT.A01(g6bA0015, gqt20);
                    if (this.A0E != null) {
                        String type = this.A00.getType();
                        if (type == null || ECF.A0L(this) == null) {
                            z2 = false;
                            if (ECF.A0L(this) != null) {
                                this.A0j.get();
                                boolean z8 = C18N.A1V(C1DO.A0A, C1CO.A0B(ECF.A0L(this), 0), 36323779667972758L) ? false : true;
                                if (z2) {
                                    boolean z9 = z8;
                                    gqt2 = this.A0G;
                                    G6B g6bA0016 = GQT.A00(this, gqt2);
                                    g6bA0016.A0g = z9;
                                    String stringExtra6 = this.A00.getStringExtra("ShareType");
                                    if (AbstractC22351AkC.A00(406).equals(stringExtra6)) {
                                        z3 = true;
                                        g6bA0016.A0u = z3;
                                        g6c = new G6C(g6bA0016);
                                    } else if (stringExtra6 == null) {
                                        String type2 = this.A00.getType();
                                        Bundle extras = this.A00.getExtras();
                                        if (extras == null || type2 == null) {
                                            z3 = false;
                                        } else {
                                            Preconditions.checkNotNull(this.A06);
                                            String string4 = extras.getString("android.intent.extra.TEXT");
                                            Integer num3 = C0RG.A0C;
                                            if ((!C24750yX.A0W(AbstractC34271GFu.A00(num3), 1, type2) || string4 == null || (!C24750yX.A0W("https://", 1, string4) && !C24750yX.A0W("http://", 1, string4))) && !AbstractC34271GFu.A01(C0RG.A01, type2) && !AbstractC34271GFu.A01(C0RG.A00, type2) && !AbstractC34271GFu.A01(C0RG.A0N, type2) && !type2.equals(AbstractC34271GFu.A00(C0RG.A0Y)) && (!AbstractC34271GFu.A01(num3, type2) || string4 == null || C24750yX.A0W("https://", 1, string4) || C24750yX.A0W("http://", 1, string4))) {
                                                z3 = false;
                                                if (AbstractC34271GFu.A01(C0RG.A0u, type2)) {
                                                    z3 = true;
                                                }
                                            }
                                        }
                                        g6bA0016.A0u = z3;
                                        g6c = new G6C(g6bA0016);
                                    }
                                }
                            }
                        } else {
                            if (!type.startsWith(AbstractC34271GFu.A00(C0RG.A01))) {
                                if (type.startsWith(AbstractC34271GFu.A00(C0RG.A0N))) {
                                    this.A0j.get();
                                    if (!C18N.A1V(C1DO.A0A, C1CO.A0B(ECF.A0L(this), 0), 36323779667907221L)) {
                                        if (type.startsWith(AbstractC34271GFu.A00(C0RG.A0C))) {
                                        }
                                        if (ECF.A0L(this) != null) {
                                        }
                                    }
                                }
                            }
                            z2 = true;
                            if (ECF.A0L(this) != null) {
                            }
                        }
                        if (bundle != null) {
                            GQT gqt112 = this.A0G;
                            G6B g6bA00102 = GQT.A00(this, gqt112);
                            g6bA00102.A0I = (SendButtonStates) parcelable;
                            GQT.A01(g6bA00102, gqt112);
                        }
                        if (this.A00.getBooleanExtra("extra_sharable_link_options_config", false)) {
                            GQT gqt122 = this.A0G;
                            G6B g6bA00112 = GQT.A00(this, gqt122);
                            g6bA00112.A0l = true;
                            GQT.A01(g6bA00112, gqt122);
                        }
                        if (this.A00.getBooleanExtra("extra_share_to_facebook_options_config", false)) {
                            GQT gqt132 = this.A0G;
                            G6B g6bA00122 = GQT.A00(this, gqt132);
                            g6bA00122.A0m = true;
                            GQT.A01(g6bA00122, gqt132);
                        }
                        this.A0j.get();
                        if (C31351Sk.A05(C18N.A1X(C1CO.A0A(ECF.A0L(this)), 36319944262303582L))) {
                        }
                        Context context22 = getContext();
                        Preconditions.checkNotNull(context22);
                        C0X0 childFragmentManager2 = getChildFragmentManager();
                        GQT gqt152 = this.A0G;
                        Gse gse2 = new Gse(this);
                        C33917Fy6 c33917Fy62 = new C33917Fy6(this);
                        C33924FyD c33924FyD2 = this.A0p;
                        C33915Fy4 c33915Fy42 = new C33915Fy4(this);
                        FbUserSession fbUserSessionA0L32 = ECF.A0L(this);
                        String str82 = this.A0O;
                        AbstractC22360AkL.A0x(1, 2, context22, childFragmentManager2, gqt152);
                        C18O.A1Q(c33924FyD2, 6, fbUserSessionA0L32);
                        C24750yX.A0G(str82, 10);
                        C35465Gsm c35465Gsm5 = new C35465Gsm();
                        c35465Gsm5.A00 = context22;
                        C4MP c4mp12 = (C4MP) AbstractC272018e.A05(702);
                        C4MP c4mp22 = (C4MP) AbstractC272018e.A05(704);
                        C4MP c4mp32 = (C4MP) AbstractC272018e.A05(705);
                        C4MP c4mp42 = (C4MP) AbstractC272018e.A05(700);
                        C4MP c4mp52 = (C4MP) AbstractC272018e.A05(703);
                        AbstractC272018e.A05(147982);
                        C4MP c4mp62 = (C4MP) AbstractC272018e.A05(701);
                        C4MP c4mp72 = (C4MP) AbstractC272018e.A05(706);
                        C4MP c4mp82 = (C4MP) AbstractC272018e.A05(709);
                        AbstractC272018e.A05(147990);
                        C4MP c4mp92 = (C4MP) AbstractC272018e.A07(context22, 710);
                        AbstractC272018e.A05(164160);
                        AbstractC272018e.A05(147991);
                        C4MP c4mp102 = (C4MP) AbstractC272018e.A07(context22, 707);
                        C4MP c4mp112 = (C4MP) AbstractC272018e.A07(context22, 708);
                        AbstractC272018e.A05(147978);
                        AbstractC272018e.A05(99333);
                        AbstractC272018e.A05(148015);
                        C51S c51s2 = (C51S) C28231Dh.A01(context22, 65901);
                        c35465Gsm5.A01 = fbUserSessionA0L32;
                        AbstractC272018e.A0F(c4mp12);
                        C35461Gsh c35461Gsh2 = new C35461Gsh();
                        c35461Gsh2.A00 = context22;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A07 = c35461Gsh2;
                        AbstractC272018e.A0F(c4mp22);
                        C35462Gsj c35462Gsj2 = new C35462Gsj();
                        c35462Gsj2.A00 = childFragmentManager2;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A09 = c35462Gsj2;
                        AbstractC272018e.A0F(c4mp32);
                        C35464Gsl c35464Gsl2 = new C35464Gsl();
                        c35464Gsl2.A00 = gqt152;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A0B = c35464Gsl2;
                        AbstractC272018e.A0F(c4mp42);
                        C35460Gsf c35460Gsf2 = new C35460Gsf();
                        c35460Gsf2.A00 = gse2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A05 = c35460Gsf2;
                        AbstractC272018e.A0F(c4mp52);
                        Gsi gsi2 = new Gsi();
                        gsi2.A00 = c35465Gsm5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A08 = gsi2;
                        C35463Gsk c35463Gsk3 = new C35463Gsk();
                        c35463Gsk3.A00 = context22;
                        c35463Gsk3.A09 = c35465Gsm5;
                        c35463Gsk3.A08 = c35465Gsm5;
                        c35463Gsk3.A01 = fbUserSessionA0L32;
                        c35463Gsk3.A07 = (G53) AbstractC272018e.A07(context22, 100989);
                        c35463Gsk3.A05 = C273518x.A00(16398);
                        c35463Gsk3.A03 = C273318u.A01(context22, 99994);
                        c35463Gsk3.A04 = ECG.A0I();
                        c35463Gsk3.A06 = (C34377GKq) C272118f.A01(99834);
                        c35463Gsk3.A02 = C273318u.A00(99966);
                        c35463Gsk3.A0A = EDM.A00(c35463Gsk3, 73);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35465Gsm5.A0A = c35463Gsk3;
                        AbstractC272018e.A0F(c4mp62);
                        Gsg gsg2 = new Gsg();
                        gsg2.A01 = c35465Gsm5;
                        gsg2.A03 = C18N.A0f();
                        gsg2.A04 = C18N.A0f();
                        EDM edmA002 = EDM.A00(gsg2, 72);
                        gsg2.A02 = edmA002;
                        gsg2.A00 = C273518x.A00(16398);
                        SettableFuture settableFuture5 = c35465Gsm5.A0A.A07.A03;
                        C24750yX.A0B(settableFuture5);
                        C273418w.A0J(gsg2.A00, edmA002, settableFuture5);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A06 = gsg2;
                        AbstractC272018e.A0F(c4mp72);
                        C35470Gsr c35470Gsr3 = new C35470Gsr();
                        c35470Gsr3.A05 = new C0SN(0);
                        c35470Gsr3.A00 = C271818c.A00(16424);
                        c35470Gsr3.A01 = c35465Gsm5;
                        c35470Gsr3.A03 = c35465Gsm5;
                        c35470Gsr3.A02 = c35465Gsm5;
                        AbstractC272018e.A05(164276);
                        GT7 gt72 = new GT7();
                        gt72.A06 = C271818c.A00(65727);
                        gt72.A0B = C271818c.A00(99625);
                        gt72.A0I = C271818c.A00(131280);
                        gt72.A0K = C271818c.A00(99991);
                        gt72.A03 = C271818c.A00(49410);
                        gt72.A05 = C271818c.A00(67424);
                        gt72.A0F = C271818c.A00(68201);
                        gt72.A0M = C271818c.A00(32774);
                        gt72.A07 = C271818c.A00(66526);
                        gt72.A04 = C271818c.A00(16406);
                        AbstractC272018e.A05(147979);
                        C35481Gt2 c35481Gt22 = new C35481Gt2();
                        c35481Gt22.A00 = fbUserSessionA0L32;
                        c35481Gt22.A03 = C27791Ba.A00(context22, 69572);
                        c35481Gt22.A06 = (C82883ss) C272118f.A01(32873);
                        c35481Gt22.A05 = (C83343tv) C272118f.A01(32879);
                        c35481Gt22.A01 = AbstractC22354AkF.A0G();
                        c35481Gt22.A04 = C273518x.A00(100097);
                        c35481Gt22.A02 = C273518x.A00(66526);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt72.A0O = c35481Gt22;
                        AbstractC272018e.A05(148011);
                        C35476Gsx c35476Gsx2 = new C35476Gsx();
                        c35476Gsx2.A00 = fbUserSessionA0L32;
                        c35476Gsx2.A02 = (A6P) C28231Dh.A01(context22, 69572);
                        c35476Gsx2.A03 = (C51X) C272118f.A01(68224);
                        c35476Gsx2.A01 = (C33155Fks) AbstractC272018e.A05(99988);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A05(148000);
                        C35478Gsz c35478Gsz2 = new C35478Gsz();
                        c35478Gsz2.A00 = fbUserSessionA0L32;
                        c35478Gsz2.A01 = C27791Ba.A00(context22, 69572);
                        c35478Gsz2.A02 = (C34349GJi) AbstractC272018e.A05(99989);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt72.A0P = c35478Gsz2;
                        gt72.A0L = C271818c.A00(65723);
                        gt72.A0A = AbstractC22352AkD.A0J(context22, 100030);
                        gt72.A0G = AbstractC22352AkD.A0J(context22, 99947);
                        gt72.A09 = AbstractC22352AkD.A0J(context22, 99969);
                        gt72.A08 = AbstractC22352AkD.A0J(context22, 99964);
                        gt72.A0H = AbstractC22352AkD.A0J(context22, 99836);
                        gt72.A0E = AbstractC22352AkD.A0J(context22, 83128);
                        gt72.A0C = AbstractC22352AkD.A0J(context22, 66038);
                        gt72.A0J = AbstractC22352AkD.A0J(context22, 82912);
                        gt72.A0D = AbstractC22352AkD.A0J(context22, 66826);
                        gt72.A0N = (D9J) AbstractC272018e.A07(context22, 82349);
                        AbstractC272018e.A07(context22, 148012);
                        C35473Gsu c35473Gsu2 = new C35473Gsu();
                        c35473Gsu2.A00 = fbUserSessionA0L32;
                        c35473Gsu2.A01 = (A6P) C28231Dh.A01(context22, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context22, 147997);
                        C35480Gt1 c35480Gt12 = new C35480Gt1();
                        c35480Gt12.A00 = context22;
                        c35480Gt12.A01 = fbUserSessionA0L32;
                        c35480Gt12.A02 = (A6P) C28231Dh.A01(context22, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context22, 148016);
                        C35475Gsw c35475Gsw2 = new C35475Gsw();
                        c35475Gsw2.A00 = fbUserSessionA0L32;
                        c35475Gsw2.A01 = (A6P) C28231Dh.A01(context22, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Object objA072 = AbstractC272018e.A07(context22, 100016);
                        AbstractC272018e.A07(context22, 147985);
                        C35474Gsv c35474Gsv2 = new C35474Gsv();
                        c35474Gsv2.A00 = fbUserSessionA0L32;
                        c35474Gsv2.A01 = AbstractC93734aB.A1C(context22);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context22, 147989);
                        C35477Gsy c35477Gsy2 = new C35477Gsy();
                        c35477Gsy2.A00 = context22;
                        c35477Gsy2.A01 = fbUserSessionA0L32;
                        c35477Gsy2.A02 = (A6P) C28231Dh.A01(context22, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context22, 148014);
                        C35472Gst c35472Gst2 = new C35472Gst();
                        c35472Gst2.A00 = fbUserSessionA0L32;
                        c35472Gst2.A01 = (A6P) C28231Dh.A01(context22, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context22, 148023);
                        C35471Gss c35471Gss2 = new C35471Gss();
                        c35471Gss2.A00 = fbUserSessionA0L32;
                        c35471Gss2.A01 = (A6P) C28231Dh.A01(context22, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt72.A0Q = ImmutableList.m421of(c35473Gsu2, c35481Gt22, c35480Gt12, c35478Gsz2, c35476Gsx2, c35475Gsw2, objA072, c35474Gsv2, c35477Gsy2, c35472Gst2, c35471Gss2);
                        gt72.A00 = context22;
                        gt72.A02 = fbUserSessionA0L32;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35470Gsr3.A04 = gt72;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A0E = c35470Gsr3;
                        AbstractC272018e.A0F(c4mp82);
                        C34341GIx c34341GIx3 = new C34341GIx();
                        C32176F4b c32176F4b3 = new C32176F4b(fbUserSessionA0L32, c34341GIx3, 1);
                        c34341GIx3.A03 = c32176F4b3;
                        c34341GIx3.A01 = C273318u.A01(context22, 99994);
                        c34341GIx3.A00 = C273318u.A00(100990);
                        c34341GIx3.A02 = C273518x.A00(16398);
                        HTL htlA0H2 = AbstractC22355AkG.A0H(115495);
                        c34341GIx3.A04 = c35465Gsm5;
                        ListenableFuture listenableFutureAu43 = c35465Gsm5.Au4();
                        AbstractC272018e.A0F(htlA0H2);
                        C32829Fcw c32829Fcw2 = new C32829Fcw();
                        c32829Fcw2.A03 = C273518x.A00(16406);
                        c32829Fcw2.A0A = C273318u.A00(99956);
                        c32829Fcw2.A09 = C273318u.A00(99955);
                        c32829Fcw2.A04 = C273318u.A00(99951);
                        c32829Fcw2.A0B = C273318u.A00(99957);
                        c32829Fcw2.A0C = C273318u.A00(99958);
                        c32829Fcw2.A06 = C273318u.A00(99953);
                        c32829Fcw2.A05 = C273318u.A00(99952);
                        c32829Fcw2.A0E = C273318u.A00(99960);
                        c32829Fcw2.A0F = C273318u.A00(99961);
                        c32829Fcw2.A02 = C273318u.A01(context22, 99950);
                        c32829Fcw2.A01 = C273318u.A00(99949);
                        c32829Fcw2.A00 = C273318u.A00(99948);
                        c32829Fcw2.A0D = C273318u.A01(context22, 99959);
                        c32829Fcw2.A08 = C273318u.A00(99954);
                        c32829Fcw2.A07 = C273318u.A01(context22, 99994);
                        c32829Fcw2.A0H = C18N.A0f();
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A0A));
                        C273418w.A0G(c32829Fcw2.A09);
                        C35494GtJ c35494GtJ2 = new C35494GtJ();
                        c35494GtJ2.A00 = context22;
                        c35494GtJ2.A01 = fbUserSessionA0L32;
                        c35494GtJ2.A02 = C273518x.A00(99306);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x2.add((Object) c35494GtJ2);
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A04));
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A0B));
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A0C));
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A06));
                        C273418w.A0G(c32829Fcw2.A0E);
                        C35493GtI c35493GtI2 = new C35493GtI();
                        c35493GtI2.A00 = context22;
                        c35493GtI2.A01 = fbUserSessionA0L32;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x2.add((Object) c35493GtI2);
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A0D));
                        C273418w.A0G(c32829Fcw2.A05);
                        C35484Gt8 c35484Gt82 = new C35484Gt8();
                        c35484Gt82.A00 = context22;
                        c35484Gt82.A01 = fbUserSessionA0L32;
                        c35484Gt82.A05 = C273518x.A00(32873);
                        c35484Gt82.A02 = C273518x.A00(32879);
                        c35484Gt82.A03 = C273518x.A00(98494);
                        c35484Gt82.A04 = C273318u.A00(99955);
                        c35484Gt82.A06 = C273318u.A01(context22, 99962);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x2.add((Object) c35484Gt82);
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A0F));
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A02));
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A01));
                        builderA0x2.add(C273418w.A0D(c32829Fcw2.A08));
                        c32829Fcw2.A0G = ECF.A14(builderA0x2, (Gt9) C273418w.A0D(c32829Fcw2.A00));
                        ECH.A0p(c32829Fcw2.A03).execute(new HEG(fbUserSessionA0L32, c32829Fcw2, listenableFutureAu43));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c34341GIx3.A05 = c32829Fcw2;
                        ((C34125G8b) C273418w.A0D(c34341GIx3.A00)).A00(c32176F4b3, listenableFutureAu43);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm5.A0I = c34341GIx3;
                        C35457Gsb c35457Gsb2 = new C35457Gsb();
                        c35457Gsb2.A00 = context22;
                        c35457Gsb2.A01 = fbUserSessionA0L32;
                        c35457Gsb2.A04 = C273318u.A00(99332);
                        c35457Gsb2.A03 = C273318u.A01(context22, 99994);
                        C273418w c273418wA002 = C273318u.A00(100990);
                        c35457Gsb2.A02 = c273418wA002;
                        C32176F4b c32176F4b22 = new C32176F4b(c35465Gsm5, c35457Gsb2, 0);
                        c35457Gsb2.A05 = c32176F4b22;
                        c35457Gsb2.A08 = new EGU(context22, 22);
                        c35457Gsb2.A07 = c35465Gsm5;
                        ((C34125G8b) C273418w.A0D(c273418wA002)).A00(c32176F4b22, c35465Gsm5.Au4());
                        c35457Gsb2.A06 = c35465Gsm5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35465Gsm5.A04 = c35457Gsb2;
                        AbstractC272018e.A0F(c4mp92);
                        C24750yX.A0G(c51s2, 5);
                        C35495GtK c35495GtK2 = new C35495GtK();
                        c35495GtK2.A03 = new C34127G8d(c35495GtK2);
                        c35495GtK2.A00 = AbstractC29061Hl.A02(fbUserSessionA0L32, 67152);
                        context = c35465Gsm5.A07.A00;
                        if (context == null) {
                        }
                    } else {
                        if (((GE0) c0m42.get()).A01(ECF.A0L(this), this.A0E)) {
                            boolean z10 = this.A0q.A01(ECF.A0L(this), this.A0E, enumC32463FLfA03);
                            gqt2 = this.A0G;
                            G6B g6bA0017 = GQT.A00(this, gqt2);
                            g6bA0017.A0u = z10;
                            g6bA0017.A0r = this.A0G.A00.A0r;
                            g6c = new G6C(g6bA0017);
                        }
                        if (bundle != null) {
                        }
                        if (this.A00.getBooleanExtra("extra_sharable_link_options_config", false)) {
                        }
                        if (this.A00.getBooleanExtra("extra_share_to_facebook_options_config", false)) {
                        }
                        this.A0j.get();
                        if (C31351Sk.A05(C18N.A1X(C1CO.A0A(ECF.A0L(this)), 36319944262303582L))) {
                        }
                        Context context222 = getContext();
                        Preconditions.checkNotNull(context222);
                        C0X0 childFragmentManager22 = getChildFragmentManager();
                        GQT gqt1522 = this.A0G;
                        Gse gse22 = new Gse(this);
                        C33917Fy6 c33917Fy622 = new C33917Fy6(this);
                        C33924FyD c33924FyD22 = this.A0p;
                        C33915Fy4 c33915Fy422 = new C33915Fy4(this);
                        FbUserSession fbUserSessionA0L322 = ECF.A0L(this);
                        String str822 = this.A0O;
                        AbstractC22360AkL.A0x(1, 2, context222, childFragmentManager22, gqt1522);
                        C18O.A1Q(c33924FyD22, 6, fbUserSessionA0L322);
                        C24750yX.A0G(str822, 10);
                        C35465Gsm c35465Gsm52 = new C35465Gsm();
                        c35465Gsm52.A00 = context222;
                        C4MP c4mp122 = (C4MP) AbstractC272018e.A05(702);
                        C4MP c4mp222 = (C4MP) AbstractC272018e.A05(704);
                        C4MP c4mp322 = (C4MP) AbstractC272018e.A05(705);
                        C4MP c4mp422 = (C4MP) AbstractC272018e.A05(700);
                        C4MP c4mp522 = (C4MP) AbstractC272018e.A05(703);
                        AbstractC272018e.A05(147982);
                        C4MP c4mp622 = (C4MP) AbstractC272018e.A05(701);
                        C4MP c4mp722 = (C4MP) AbstractC272018e.A05(706);
                        C4MP c4mp822 = (C4MP) AbstractC272018e.A05(709);
                        AbstractC272018e.A05(147990);
                        C4MP c4mp922 = (C4MP) AbstractC272018e.A07(context222, 710);
                        AbstractC272018e.A05(164160);
                        AbstractC272018e.A05(147991);
                        C4MP c4mp1022 = (C4MP) AbstractC272018e.A07(context222, 707);
                        C4MP c4mp1122 = (C4MP) AbstractC272018e.A07(context222, 708);
                        AbstractC272018e.A05(147978);
                        AbstractC272018e.A05(99333);
                        AbstractC272018e.A05(148015);
                        C51S c51s22 = (C51S) C28231Dh.A01(context222, 65901);
                        c35465Gsm52.A01 = fbUserSessionA0L322;
                        AbstractC272018e.A0F(c4mp122);
                        C35461Gsh c35461Gsh22 = new C35461Gsh();
                        c35461Gsh22.A00 = context222;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A07 = c35461Gsh22;
                        AbstractC272018e.A0F(c4mp222);
                        C35462Gsj c35462Gsj22 = new C35462Gsj();
                        c35462Gsj22.A00 = childFragmentManager22;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A09 = c35462Gsj22;
                        AbstractC272018e.A0F(c4mp322);
                        C35464Gsl c35464Gsl22 = new C35464Gsl();
                        c35464Gsl22.A00 = gqt1522;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A0B = c35464Gsl22;
                        AbstractC272018e.A0F(c4mp422);
                        C35460Gsf c35460Gsf22 = new C35460Gsf();
                        c35460Gsf22.A00 = gse22;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A05 = c35460Gsf22;
                        AbstractC272018e.A0F(c4mp522);
                        Gsi gsi22 = new Gsi();
                        gsi22.A00 = c35465Gsm52;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A08 = gsi22;
                        C35463Gsk c35463Gsk32 = new C35463Gsk();
                        c35463Gsk32.A00 = context222;
                        c35463Gsk32.A09 = c35465Gsm52;
                        c35463Gsk32.A08 = c35465Gsm52;
                        c35463Gsk32.A01 = fbUserSessionA0L322;
                        c35463Gsk32.A07 = (G53) AbstractC272018e.A07(context222, 100989);
                        c35463Gsk32.A05 = C273518x.A00(16398);
                        c35463Gsk32.A03 = C273318u.A01(context222, 99994);
                        c35463Gsk32.A04 = ECG.A0I();
                        c35463Gsk32.A06 = (C34377GKq) C272118f.A01(99834);
                        c35463Gsk32.A02 = C273318u.A00(99966);
                        c35463Gsk32.A0A = EDM.A00(c35463Gsk32, 73);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35465Gsm52.A0A = c35463Gsk32;
                        AbstractC272018e.A0F(c4mp622);
                        Gsg gsg22 = new Gsg();
                        gsg22.A01 = c35465Gsm52;
                        gsg22.A03 = C18N.A0f();
                        gsg22.A04 = C18N.A0f();
                        EDM edmA0022 = EDM.A00(gsg22, 72);
                        gsg22.A02 = edmA0022;
                        gsg22.A00 = C273518x.A00(16398);
                        SettableFuture settableFuture52 = c35465Gsm52.A0A.A07.A03;
                        C24750yX.A0B(settableFuture52);
                        C273418w.A0J(gsg22.A00, edmA0022, settableFuture52);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A06 = gsg22;
                        AbstractC272018e.A0F(c4mp722);
                        C35470Gsr c35470Gsr32 = new C35470Gsr();
                        c35470Gsr32.A05 = new C0SN(0);
                        c35470Gsr32.A00 = C271818c.A00(16424);
                        c35470Gsr32.A01 = c35465Gsm52;
                        c35470Gsr32.A03 = c35465Gsm52;
                        c35470Gsr32.A02 = c35465Gsm52;
                        AbstractC272018e.A05(164276);
                        GT7 gt722 = new GT7();
                        gt722.A06 = C271818c.A00(65727);
                        gt722.A0B = C271818c.A00(99625);
                        gt722.A0I = C271818c.A00(131280);
                        gt722.A0K = C271818c.A00(99991);
                        gt722.A03 = C271818c.A00(49410);
                        gt722.A05 = C271818c.A00(67424);
                        gt722.A0F = C271818c.A00(68201);
                        gt722.A0M = C271818c.A00(32774);
                        gt722.A07 = C271818c.A00(66526);
                        gt722.A04 = C271818c.A00(16406);
                        AbstractC272018e.A05(147979);
                        C35481Gt2 c35481Gt222 = new C35481Gt2();
                        c35481Gt222.A00 = fbUserSessionA0L322;
                        c35481Gt222.A03 = C27791Ba.A00(context222, 69572);
                        c35481Gt222.A06 = (C82883ss) C272118f.A01(32873);
                        c35481Gt222.A05 = (C83343tv) C272118f.A01(32879);
                        c35481Gt222.A01 = AbstractC22354AkF.A0G();
                        c35481Gt222.A04 = C273518x.A00(100097);
                        c35481Gt222.A02 = C273518x.A00(66526);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt722.A0O = c35481Gt222;
                        AbstractC272018e.A05(148011);
                        C35476Gsx c35476Gsx22 = new C35476Gsx();
                        c35476Gsx22.A00 = fbUserSessionA0L322;
                        c35476Gsx22.A02 = (A6P) C28231Dh.A01(context222, 69572);
                        c35476Gsx22.A03 = (C51X) C272118f.A01(68224);
                        c35476Gsx22.A01 = (C33155Fks) AbstractC272018e.A05(99988);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A05(148000);
                        C35478Gsz c35478Gsz22 = new C35478Gsz();
                        c35478Gsz22.A00 = fbUserSessionA0L322;
                        c35478Gsz22.A01 = C27791Ba.A00(context222, 69572);
                        c35478Gsz22.A02 = (C34349GJi) AbstractC272018e.A05(99989);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt722.A0P = c35478Gsz22;
                        gt722.A0L = C271818c.A00(65723);
                        gt722.A0A = AbstractC22352AkD.A0J(context222, 100030);
                        gt722.A0G = AbstractC22352AkD.A0J(context222, 99947);
                        gt722.A09 = AbstractC22352AkD.A0J(context222, 99969);
                        gt722.A08 = AbstractC22352AkD.A0J(context222, 99964);
                        gt722.A0H = AbstractC22352AkD.A0J(context222, 99836);
                        gt722.A0E = AbstractC22352AkD.A0J(context222, 83128);
                        gt722.A0C = AbstractC22352AkD.A0J(context222, 66038);
                        gt722.A0J = AbstractC22352AkD.A0J(context222, 82912);
                        gt722.A0D = AbstractC22352AkD.A0J(context222, 66826);
                        gt722.A0N = (D9J) AbstractC272018e.A07(context222, 82349);
                        AbstractC272018e.A07(context222, 148012);
                        C35473Gsu c35473Gsu22 = new C35473Gsu();
                        c35473Gsu22.A00 = fbUserSessionA0L322;
                        c35473Gsu22.A01 = (A6P) C28231Dh.A01(context222, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context222, 147997);
                        C35480Gt1 c35480Gt122 = new C35480Gt1();
                        c35480Gt122.A00 = context222;
                        c35480Gt122.A01 = fbUserSessionA0L322;
                        c35480Gt122.A02 = (A6P) C28231Dh.A01(context222, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context222, 148016);
                        C35475Gsw c35475Gsw22 = new C35475Gsw();
                        c35475Gsw22.A00 = fbUserSessionA0L322;
                        c35475Gsw22.A01 = (A6P) C28231Dh.A01(context222, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Object objA0722 = AbstractC272018e.A07(context222, 100016);
                        AbstractC272018e.A07(context222, 147985);
                        C35474Gsv c35474Gsv22 = new C35474Gsv();
                        c35474Gsv22.A00 = fbUserSessionA0L322;
                        c35474Gsv22.A01 = AbstractC93734aB.A1C(context222);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context222, 147989);
                        C35477Gsy c35477Gsy22 = new C35477Gsy();
                        c35477Gsy22.A00 = context222;
                        c35477Gsy22.A01 = fbUserSessionA0L322;
                        c35477Gsy22.A02 = (A6P) C28231Dh.A01(context222, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context222, 148014);
                        C35472Gst c35472Gst22 = new C35472Gst();
                        c35472Gst22.A00 = fbUserSessionA0L322;
                        c35472Gst22.A01 = (A6P) C28231Dh.A01(context222, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A07(context222, 148023);
                        C35471Gss c35471Gss22 = new C35471Gss();
                        c35471Gss22.A00 = fbUserSessionA0L322;
                        c35471Gss22.A01 = (A6P) C28231Dh.A01(context222, 69572);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        gt722.A0Q = ImmutableList.m421of(c35473Gsu22, c35481Gt222, c35480Gt122, c35478Gsz22, c35476Gsx22, c35475Gsw22, objA0722, c35474Gsv22, c35477Gsy22, c35472Gst22, c35471Gss22);
                        gt722.A00 = context222;
                        gt722.A02 = fbUserSessionA0L322;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35470Gsr32.A04 = gt722;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A0E = c35470Gsr32;
                        AbstractC272018e.A0F(c4mp822);
                        C34341GIx c34341GIx32 = new C34341GIx();
                        C32176F4b c32176F4b32 = new C32176F4b(fbUserSessionA0L322, c34341GIx32, 1);
                        c34341GIx32.A03 = c32176F4b32;
                        c34341GIx32.A01 = C273318u.A01(context222, 99994);
                        c34341GIx32.A00 = C273318u.A00(100990);
                        c34341GIx32.A02 = C273518x.A00(16398);
                        HTL htlA0H22 = AbstractC22355AkG.A0H(115495);
                        c34341GIx32.A04 = c35465Gsm52;
                        ListenableFuture listenableFutureAu432 = c35465Gsm52.Au4();
                        AbstractC272018e.A0F(htlA0H22);
                        C32829Fcw c32829Fcw22 = new C32829Fcw();
                        c32829Fcw22.A03 = C273518x.A00(16406);
                        c32829Fcw22.A0A = C273318u.A00(99956);
                        c32829Fcw22.A09 = C273318u.A00(99955);
                        c32829Fcw22.A04 = C273318u.A00(99951);
                        c32829Fcw22.A0B = C273318u.A00(99957);
                        c32829Fcw22.A0C = C273318u.A00(99958);
                        c32829Fcw22.A06 = C273318u.A00(99953);
                        c32829Fcw22.A05 = C273318u.A00(99952);
                        c32829Fcw22.A0E = C273318u.A00(99960);
                        c32829Fcw22.A0F = C273318u.A00(99961);
                        c32829Fcw22.A02 = C273318u.A01(context222, 99950);
                        c32829Fcw22.A01 = C273318u.A00(99949);
                        c32829Fcw22.A00 = C273318u.A00(99948);
                        c32829Fcw22.A0D = C273318u.A01(context222, 99959);
                        c32829Fcw22.A08 = C273318u.A00(99954);
                        c32829Fcw22.A07 = C273318u.A01(context222, 99994);
                        c32829Fcw22.A0H = C18N.A0f();
                        ImmutableList.Builder builderA0x22 = AbstractC93734aB.A0x();
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A0A));
                        C273418w.A0G(c32829Fcw22.A09);
                        C35494GtJ c35494GtJ22 = new C35494GtJ();
                        c35494GtJ22.A00 = context222;
                        c35494GtJ22.A01 = fbUserSessionA0L322;
                        c35494GtJ22.A02 = C273518x.A00(99306);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x22.add((Object) c35494GtJ22);
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A04));
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A0B));
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A0C));
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A06));
                        C273418w.A0G(c32829Fcw22.A0E);
                        C35493GtI c35493GtI22 = new C35493GtI();
                        c35493GtI22.A00 = context222;
                        c35493GtI22.A01 = fbUserSessionA0L322;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x22.add((Object) c35493GtI22);
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A0D));
                        C273418w.A0G(c32829Fcw22.A05);
                        C35484Gt8 c35484Gt822 = new C35484Gt8();
                        c35484Gt822.A00 = context222;
                        c35484Gt822.A01 = fbUserSessionA0L322;
                        c35484Gt822.A05 = C273518x.A00(32873);
                        c35484Gt822.A02 = C273518x.A00(32879);
                        c35484Gt822.A03 = C273518x.A00(98494);
                        c35484Gt822.A04 = C273318u.A00(99955);
                        c35484Gt822.A06 = C273318u.A01(context222, 99962);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x22.add((Object) c35484Gt822);
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A0F));
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A02));
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A01));
                        builderA0x22.add(C273418w.A0D(c32829Fcw22.A08));
                        c32829Fcw22.A0G = ECF.A14(builderA0x22, (Gt9) C273418w.A0D(c32829Fcw22.A00));
                        ECH.A0p(c32829Fcw22.A03).execute(new HEG(fbUserSessionA0L322, c32829Fcw22, listenableFutureAu432));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c34341GIx32.A05 = c32829Fcw22;
                        ((C34125G8b) C273418w.A0D(c34341GIx32.A00)).A00(c32176F4b32, listenableFutureAu432);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c35465Gsm52.A0I = c34341GIx32;
                        C35457Gsb c35457Gsb22 = new C35457Gsb();
                        c35457Gsb22.A00 = context222;
                        c35457Gsb22.A01 = fbUserSessionA0L322;
                        c35457Gsb22.A04 = C273318u.A00(99332);
                        c35457Gsb22.A03 = C273318u.A01(context222, 99994);
                        C273418w c273418wA0022 = C273318u.A00(100990);
                        c35457Gsb22.A02 = c273418wA0022;
                        C32176F4b c32176F4b222 = new C32176F4b(c35465Gsm52, c35457Gsb22, 0);
                        c35457Gsb22.A05 = c32176F4b222;
                        c35457Gsb22.A08 = new EGU(context222, 22);
                        c35457Gsb22.A07 = c35465Gsm52;
                        ((C34125G8b) C273418w.A0D(c273418wA0022)).A00(c32176F4b222, c35465Gsm52.Au4());
                        c35457Gsb22.A06 = c35465Gsm52;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35465Gsm52.A04 = c35457Gsb22;
                        AbstractC272018e.A0F(c4mp922);
                        C24750yX.A0G(c51s22, 5);
                        C35495GtK c35495GtK22 = new C35495GtK();
                        c35495GtK22.A03 = new C34127G8d(c35495GtK22);
                        c35495GtK22.A00 = AbstractC29061Hl.A02(fbUserSessionA0L322, 67152);
                        context = c35465Gsm52.A07.A00;
                        if (context == null) {
                        }
                    }
                    gqt2.A03(g6c);
                    if (bundle != null) {
                    }
                    if (this.A00.getBooleanExtra("extra_sharable_link_options_config", false)) {
                    }
                    if (this.A00.getBooleanExtra("extra_share_to_facebook_options_config", false)) {
                    }
                    this.A0j.get();
                    if (C31351Sk.A05(C18N.A1X(C1CO.A0A(ECF.A0L(this)), 36319944262303582L))) {
                    }
                    Context context2222 = getContext();
                    Preconditions.checkNotNull(context2222);
                    C0X0 childFragmentManager222 = getChildFragmentManager();
                    GQT gqt15222 = this.A0G;
                    Gse gse222 = new Gse(this);
                    C33917Fy6 c33917Fy6222 = new C33917Fy6(this);
                    C33924FyD c33924FyD222 = this.A0p;
                    C33915Fy4 c33915Fy4222 = new C33915Fy4(this);
                    FbUserSession fbUserSessionA0L3222 = ECF.A0L(this);
                    String str8222 = this.A0O;
                    AbstractC22360AkL.A0x(1, 2, context2222, childFragmentManager222, gqt15222);
                    C18O.A1Q(c33924FyD222, 6, fbUserSessionA0L3222);
                    C24750yX.A0G(str8222, 10);
                    C35465Gsm c35465Gsm522 = new C35465Gsm();
                    c35465Gsm522.A00 = context2222;
                    C4MP c4mp1222 = (C4MP) AbstractC272018e.A05(702);
                    C4MP c4mp2222 = (C4MP) AbstractC272018e.A05(704);
                    C4MP c4mp3222 = (C4MP) AbstractC272018e.A05(705);
                    C4MP c4mp4222 = (C4MP) AbstractC272018e.A05(700);
                    C4MP c4mp5222 = (C4MP) AbstractC272018e.A05(703);
                    AbstractC272018e.A05(147982);
                    C4MP c4mp6222 = (C4MP) AbstractC272018e.A05(701);
                    C4MP c4mp7222 = (C4MP) AbstractC272018e.A05(706);
                    C4MP c4mp8222 = (C4MP) AbstractC272018e.A05(709);
                    AbstractC272018e.A05(147990);
                    C4MP c4mp9222 = (C4MP) AbstractC272018e.A07(context2222, 710);
                    AbstractC272018e.A05(164160);
                    AbstractC272018e.A05(147991);
                    C4MP c4mp10222 = (C4MP) AbstractC272018e.A07(context2222, 707);
                    C4MP c4mp11222 = (C4MP) AbstractC272018e.A07(context2222, 708);
                    AbstractC272018e.A05(147978);
                    AbstractC272018e.A05(99333);
                    AbstractC272018e.A05(148015);
                    C51S c51s222 = (C51S) C28231Dh.A01(context2222, 65901);
                    c35465Gsm522.A01 = fbUserSessionA0L3222;
                    AbstractC272018e.A0F(c4mp1222);
                    C35461Gsh c35461Gsh222 = new C35461Gsh();
                    c35461Gsh222.A00 = context2222;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A07 = c35461Gsh222;
                    AbstractC272018e.A0F(c4mp2222);
                    C35462Gsj c35462Gsj222 = new C35462Gsj();
                    c35462Gsj222.A00 = childFragmentManager222;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A09 = c35462Gsj222;
                    AbstractC272018e.A0F(c4mp3222);
                    C35464Gsl c35464Gsl222 = new C35464Gsl();
                    c35464Gsl222.A00 = gqt15222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A0B = c35464Gsl222;
                    AbstractC272018e.A0F(c4mp4222);
                    C35460Gsf c35460Gsf222 = new C35460Gsf();
                    c35460Gsf222.A00 = gse222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A05 = c35460Gsf222;
                    AbstractC272018e.A0F(c4mp5222);
                    Gsi gsi222 = new Gsi();
                    gsi222.A00 = c35465Gsm522;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A08 = gsi222;
                    C35463Gsk c35463Gsk322 = new C35463Gsk();
                    c35463Gsk322.A00 = context2222;
                    c35463Gsk322.A09 = c35465Gsm522;
                    c35463Gsk322.A08 = c35465Gsm522;
                    c35463Gsk322.A01 = fbUserSessionA0L3222;
                    c35463Gsk322.A07 = (G53) AbstractC272018e.A07(context2222, 100989);
                    c35463Gsk322.A05 = C273518x.A00(16398);
                    c35463Gsk322.A03 = C273318u.A01(context2222, 99994);
                    c35463Gsk322.A04 = ECG.A0I();
                    c35463Gsk322.A06 = (C34377GKq) C272118f.A01(99834);
                    c35463Gsk322.A02 = C273318u.A00(99966);
                    c35463Gsk322.A0A = EDM.A00(c35463Gsk322, 73);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35465Gsm522.A0A = c35463Gsk322;
                    AbstractC272018e.A0F(c4mp6222);
                    Gsg gsg222 = new Gsg();
                    gsg222.A01 = c35465Gsm522;
                    gsg222.A03 = C18N.A0f();
                    gsg222.A04 = C18N.A0f();
                    EDM edmA00222 = EDM.A00(gsg222, 72);
                    gsg222.A02 = edmA00222;
                    gsg222.A00 = C273518x.A00(16398);
                    SettableFuture settableFuture522 = c35465Gsm522.A0A.A07.A03;
                    C24750yX.A0B(settableFuture522);
                    C273418w.A0J(gsg222.A00, edmA00222, settableFuture522);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A06 = gsg222;
                    AbstractC272018e.A0F(c4mp7222);
                    C35470Gsr c35470Gsr322 = new C35470Gsr();
                    c35470Gsr322.A05 = new C0SN(0);
                    c35470Gsr322.A00 = C271818c.A00(16424);
                    c35470Gsr322.A01 = c35465Gsm522;
                    c35470Gsr322.A03 = c35465Gsm522;
                    c35470Gsr322.A02 = c35465Gsm522;
                    AbstractC272018e.A05(164276);
                    GT7 gt7222 = new GT7();
                    gt7222.A06 = C271818c.A00(65727);
                    gt7222.A0B = C271818c.A00(99625);
                    gt7222.A0I = C271818c.A00(131280);
                    gt7222.A0K = C271818c.A00(99991);
                    gt7222.A03 = C271818c.A00(49410);
                    gt7222.A05 = C271818c.A00(67424);
                    gt7222.A0F = C271818c.A00(68201);
                    gt7222.A0M = C271818c.A00(32774);
                    gt7222.A07 = C271818c.A00(66526);
                    gt7222.A04 = C271818c.A00(16406);
                    AbstractC272018e.A05(147979);
                    C35481Gt2 c35481Gt2222 = new C35481Gt2();
                    c35481Gt2222.A00 = fbUserSessionA0L3222;
                    c35481Gt2222.A03 = C27791Ba.A00(context2222, 69572);
                    c35481Gt2222.A06 = (C82883ss) C272118f.A01(32873);
                    c35481Gt2222.A05 = (C83343tv) C272118f.A01(32879);
                    c35481Gt2222.A01 = AbstractC22354AkF.A0G();
                    c35481Gt2222.A04 = C273518x.A00(100097);
                    c35481Gt2222.A02 = C273518x.A00(66526);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt7222.A0O = c35481Gt2222;
                    AbstractC272018e.A05(148011);
                    C35476Gsx c35476Gsx222 = new C35476Gsx();
                    c35476Gsx222.A00 = fbUserSessionA0L3222;
                    c35476Gsx222.A02 = (A6P) C28231Dh.A01(context2222, 69572);
                    c35476Gsx222.A03 = (C51X) C272118f.A01(68224);
                    c35476Gsx222.A01 = (C33155Fks) AbstractC272018e.A05(99988);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A05(148000);
                    C35478Gsz c35478Gsz222 = new C35478Gsz();
                    c35478Gsz222.A00 = fbUserSessionA0L3222;
                    c35478Gsz222.A01 = C27791Ba.A00(context2222, 69572);
                    c35478Gsz222.A02 = (C34349GJi) AbstractC272018e.A05(99989);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt7222.A0P = c35478Gsz222;
                    gt7222.A0L = C271818c.A00(65723);
                    gt7222.A0A = AbstractC22352AkD.A0J(context2222, 100030);
                    gt7222.A0G = AbstractC22352AkD.A0J(context2222, 99947);
                    gt7222.A09 = AbstractC22352AkD.A0J(context2222, 99969);
                    gt7222.A08 = AbstractC22352AkD.A0J(context2222, 99964);
                    gt7222.A0H = AbstractC22352AkD.A0J(context2222, 99836);
                    gt7222.A0E = AbstractC22352AkD.A0J(context2222, 83128);
                    gt7222.A0C = AbstractC22352AkD.A0J(context2222, 66038);
                    gt7222.A0J = AbstractC22352AkD.A0J(context2222, 82912);
                    gt7222.A0D = AbstractC22352AkD.A0J(context2222, 66826);
                    gt7222.A0N = (D9J) AbstractC272018e.A07(context2222, 82349);
                    AbstractC272018e.A07(context2222, 148012);
                    C35473Gsu c35473Gsu222 = new C35473Gsu();
                    c35473Gsu222.A00 = fbUserSessionA0L3222;
                    c35473Gsu222.A01 = (A6P) C28231Dh.A01(context2222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context2222, 147997);
                    C35480Gt1 c35480Gt1222 = new C35480Gt1();
                    c35480Gt1222.A00 = context2222;
                    c35480Gt1222.A01 = fbUserSessionA0L3222;
                    c35480Gt1222.A02 = (A6P) C28231Dh.A01(context2222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context2222, 148016);
                    C35475Gsw c35475Gsw222 = new C35475Gsw();
                    c35475Gsw222.A00 = fbUserSessionA0L3222;
                    c35475Gsw222.A01 = (A6P) C28231Dh.A01(context2222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Object objA07222 = AbstractC272018e.A07(context2222, 100016);
                    AbstractC272018e.A07(context2222, 147985);
                    C35474Gsv c35474Gsv222 = new C35474Gsv();
                    c35474Gsv222.A00 = fbUserSessionA0L3222;
                    c35474Gsv222.A01 = AbstractC93734aB.A1C(context2222);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context2222, 147989);
                    C35477Gsy c35477Gsy222 = new C35477Gsy();
                    c35477Gsy222.A00 = context2222;
                    c35477Gsy222.A01 = fbUserSessionA0L3222;
                    c35477Gsy222.A02 = (A6P) C28231Dh.A01(context2222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context2222, 148014);
                    C35472Gst c35472Gst222 = new C35472Gst();
                    c35472Gst222.A00 = fbUserSessionA0L3222;
                    c35472Gst222.A01 = (A6P) C28231Dh.A01(context2222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context2222, 148023);
                    C35471Gss c35471Gss222 = new C35471Gss();
                    c35471Gss222.A00 = fbUserSessionA0L3222;
                    c35471Gss222.A01 = (A6P) C28231Dh.A01(context2222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt7222.A0Q = ImmutableList.m421of(c35473Gsu222, c35481Gt2222, c35480Gt1222, c35478Gsz222, c35476Gsx222, c35475Gsw222, objA07222, c35474Gsv222, c35477Gsy222, c35472Gst222, c35471Gss222);
                    gt7222.A00 = context2222;
                    gt7222.A02 = fbUserSessionA0L3222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35470Gsr322.A04 = gt7222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A0E = c35470Gsr322;
                    AbstractC272018e.A0F(c4mp8222);
                    C34341GIx c34341GIx322 = new C34341GIx();
                    C32176F4b c32176F4b322 = new C32176F4b(fbUserSessionA0L3222, c34341GIx322, 1);
                    c34341GIx322.A03 = c32176F4b322;
                    c34341GIx322.A01 = C273318u.A01(context2222, 99994);
                    c34341GIx322.A00 = C273318u.A00(100990);
                    c34341GIx322.A02 = C273518x.A00(16398);
                    HTL htlA0H222 = AbstractC22355AkG.A0H(115495);
                    c34341GIx322.A04 = c35465Gsm522;
                    ListenableFuture listenableFutureAu4322 = c35465Gsm522.Au4();
                    AbstractC272018e.A0F(htlA0H222);
                    C32829Fcw c32829Fcw222 = new C32829Fcw();
                    c32829Fcw222.A03 = C273518x.A00(16406);
                    c32829Fcw222.A0A = C273318u.A00(99956);
                    c32829Fcw222.A09 = C273318u.A00(99955);
                    c32829Fcw222.A04 = C273318u.A00(99951);
                    c32829Fcw222.A0B = C273318u.A00(99957);
                    c32829Fcw222.A0C = C273318u.A00(99958);
                    c32829Fcw222.A06 = C273318u.A00(99953);
                    c32829Fcw222.A05 = C273318u.A00(99952);
                    c32829Fcw222.A0E = C273318u.A00(99960);
                    c32829Fcw222.A0F = C273318u.A00(99961);
                    c32829Fcw222.A02 = C273318u.A01(context2222, 99950);
                    c32829Fcw222.A01 = C273318u.A00(99949);
                    c32829Fcw222.A00 = C273318u.A00(99948);
                    c32829Fcw222.A0D = C273318u.A01(context2222, 99959);
                    c32829Fcw222.A08 = C273318u.A00(99954);
                    c32829Fcw222.A07 = C273318u.A01(context2222, 99994);
                    c32829Fcw222.A0H = C18N.A0f();
                    ImmutableList.Builder builderA0x222 = AbstractC93734aB.A0x();
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A0A));
                    C273418w.A0G(c32829Fcw222.A09);
                    C35494GtJ c35494GtJ222 = new C35494GtJ();
                    c35494GtJ222.A00 = context2222;
                    c35494GtJ222.A01 = fbUserSessionA0L3222;
                    c35494GtJ222.A02 = C273518x.A00(99306);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x222.add((Object) c35494GtJ222);
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A04));
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A0B));
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A0C));
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A06));
                    C273418w.A0G(c32829Fcw222.A0E);
                    C35493GtI c35493GtI222 = new C35493GtI();
                    c35493GtI222.A00 = context2222;
                    c35493GtI222.A01 = fbUserSessionA0L3222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x222.add((Object) c35493GtI222);
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A0D));
                    C273418w.A0G(c32829Fcw222.A05);
                    C35484Gt8 c35484Gt8222 = new C35484Gt8();
                    c35484Gt8222.A00 = context2222;
                    c35484Gt8222.A01 = fbUserSessionA0L3222;
                    c35484Gt8222.A05 = C273518x.A00(32873);
                    c35484Gt8222.A02 = C273518x.A00(32879);
                    c35484Gt8222.A03 = C273518x.A00(98494);
                    c35484Gt8222.A04 = C273318u.A00(99955);
                    c35484Gt8222.A06 = C273318u.A01(context2222, 99962);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x222.add((Object) c35484Gt8222);
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A0F));
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A02));
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A01));
                    builderA0x222.add(C273418w.A0D(c32829Fcw222.A08));
                    c32829Fcw222.A0G = ECF.A14(builderA0x222, (Gt9) C273418w.A0D(c32829Fcw222.A00));
                    ECH.A0p(c32829Fcw222.A03).execute(new HEG(fbUserSessionA0L3222, c32829Fcw222, listenableFutureAu4322));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c34341GIx322.A05 = c32829Fcw222;
                    ((C34125G8b) C273418w.A0D(c34341GIx322.A00)).A00(c32176F4b322, listenableFutureAu4322);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm522.A0I = c34341GIx322;
                    C35457Gsb c35457Gsb222 = new C35457Gsb();
                    c35457Gsb222.A00 = context2222;
                    c35457Gsb222.A01 = fbUserSessionA0L3222;
                    c35457Gsb222.A04 = C273318u.A00(99332);
                    c35457Gsb222.A03 = C273318u.A01(context2222, 99994);
                    C273418w c273418wA00222 = C273318u.A00(100990);
                    c35457Gsb222.A02 = c273418wA00222;
                    C32176F4b c32176F4b2222 = new C32176F4b(c35465Gsm522, c35457Gsb222, 0);
                    c35457Gsb222.A05 = c32176F4b2222;
                    c35457Gsb222.A08 = new EGU(context2222, 22);
                    c35457Gsb222.A07 = c35465Gsm522;
                    ((C34125G8b) C273418w.A0D(c273418wA00222)).A00(c32176F4b2222, c35465Gsm522.Au4());
                    c35457Gsb222.A06 = c35465Gsm522;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35465Gsm522.A04 = c35457Gsb222;
                    AbstractC272018e.A0F(c4mp9222);
                    C24750yX.A0G(c51s222, 5);
                    C35495GtK c35495GtK222 = new C35495GtK();
                    c35495GtK222.A03 = new C34127G8d(c35495GtK222);
                    c35495GtK222.A00 = AbstractC29061Hl.A02(fbUserSessionA0L3222, 67152);
                    context = c35465Gsm522.A07.A00;
                    if (context == null) {
                    }
                } else if (broadcastFlowIntentModel6 instanceof CowatchShareIntentModel) {
                    CowatchShareModel cowatchShareModel = ((CowatchShareIntentModel) broadcastFlowIntentModel6).A00;
                    gqt = this.A0G;
                    g6bA00 = GQT.A00(this, gqt);
                    g6bA00.A0i = true;
                    g6bA00.A02 = cowatchShareModel;
                } else if (broadcastFlowIntentModel6 instanceof ContactShareIntentModel) {
                    ContactShareModel contactShareModel = ((ContactShareIntentModel) broadcastFlowIntentModel6).A01;
                    gqt = this.A0G;
                    g6bA00 = GQT.A00(this, gqt);
                    this.A0a.get();
                    g6bA00.A0r = ECG.A1a(C1CO.A0B(ECF.A0L(this), 0), 36316065906829838L);
                    g6bA00.A0C = contactShareModel;
                } else if (broadcastFlowIntentModel6 instanceof ForwardIntentModel) {
                    gqt = this.A0G;
                    g6bA00 = GQT.A00(this, gqt);
                    C0M4 c0m43 = this.A0c;
                    GE0 ge03 = (GE0) c0m43.get();
                    FbUserSession fbUserSessionA0L8 = ECF.A0L(this);
                    ForwardIntentModel forwardIntentModel2 = (ForwardIntentModel) this.A0E;
                    C18O.A1K(fbUserSessionA0L8, 0, forwardIntentModel2);
                    if (ge03.A04(forwardIntentModel2)) {
                        boolean z11 = C18N.A1X(C273418w.A09(ge03.A06), 36316065906829838L) ? false : true;
                        g6bA00.A0r = z11;
                        GE0 ge04 = (GE0) c0m43.get();
                        ForwardIntentModel forwardIntentModel3 = (ForwardIntentModel) this.A0E;
                        C24750yX.A0G(forwardIntentModel3, 0);
                        ContactShareModel contactShareModel2 = null;
                        if (ge04.A04(forwardIntentModel3) && (interfaceC22304AjR = forwardIntentModel3.A00.A09) != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y = c118265hNBG0.A0y()) != null && (c118285hPA0y = c118275hOA0y.A0y()) != null && (strA0t = c118285hPA0y.A0t(-815576439)) != null) {
                            ContactShareModel contactShareModel3 = new ContactShareModel();
                            contactShareModel3.A00 = null;
                            contactShareModel3.A01 = null;
                            contactShareModel3.A02 = null;
                            contactShareModel3.A07 = false;
                            contactShareModel3.A08 = false;
                            contactShareModel3.A03 = null;
                            contactShareModel3.A04 = null;
                            contactShareModel3.A05 = null;
                            contactShareModel3.A06 = strA0t;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            contactShareModel2 = contactShareModel3;
                        }
                        g6bA00.A0C = contactShareModel2;
                        g6bA00.A0n = false;
                        GE0 ge05 = (GE0) c0m43.get();
                        ForwardIntentModel forwardIntentModel4 = (ForwardIntentModel) this.A0E;
                        C24750yX.A0G(forwardIntentModel4, 0);
                        C273418w.A0G(ge05.A05);
                        g6bA00.A0j = C113755Vh.A00(forwardIntentModel4.A00);
                    }
                    GQT gqt42 = this.A0G;
                    G6B g6bA0032 = GQT.A00(this, gqt42);
                    broadcastFlowIntentModel2 = this.A0E;
                    if (broadcastFlowIntentModel2 == null) {
                    }
                    g6bA0032.A01 = i;
                    C0M4 c0m422 = this.A0c;
                    GE0 ge022 = (GE0) c0m422.get();
                    broadcastFlowIntentModel3 = this.A0E;
                    FbUserSession fbUserSessionA0L22 = ECF.A0L(this);
                    boolean z72 = false;
                    if (broadcastFlowIntentModel3 != null) {
                    }
                    g6bA0032.A0g = !z72;
                    GQT.A01(g6bA0032, gqt42);
                    if (this.A00.hasExtra("post_owner_id")) {
                    }
                    if (this.A00.hasExtra("attribution_id_v2")) {
                    }
                    if (this.A00.hasExtra("fb_sharing_logging_share_session_id")) {
                    }
                    enumC32463FLfA03 = A03(this.A00, ECF.A0L(this));
                    if (enumC32463FLfA03 == EnumC32463FLf.A0C) {
                    }
                    GQT gqt102 = this.A0G;
                    G6B g6bA0092 = GQT.A00(this, gqt102);
                    ge0 = (GE0) c0m422.get();
                    FbUserSession fbUserSession5 = this.A06;
                    BroadcastFlowIntentModel broadcastFlowIntentModel82 = this.A0E;
                    C24750yX.A0G(fbUserSession5, 0);
                    if (enumC32463FLfA03 == EnumC32463FLf.A0A) {
                        zA05 = C31351Sk.A05(C18N.A1X(C273418w.A09(ge0.A0A), 36317556260680363L));
                        g6bA0092.A0v = zA05;
                        GQT.A01(g6bA0092, gqt102);
                        c32890FeA = (C32890FeA) AbstractC165617oR.A0l(this, 99964);
                        if (enumC32463FLfA03 == EnumC32463FLf.A06) {
                            c34093G4m = new C34093G4m();
                            c34093G4m.A02 = c32890FeA.A00(ECF.A0L(this), this.A0E);
                            c34093G4m.A03 = enumC32463FLfA03.name();
                            GQT gqt202 = this.A0G;
                            G6B g6bA00152 = GQT.A00(this, gqt202);
                            g6bA00152.A0A = new BroadcastFlowRealTimeFetchParam(c34093G4m);
                            GQT.A01(g6bA00152, gqt202);
                            if (this.A0E != null) {
                            }
                            gqt2.A03(g6c);
                        }
                    }
                    if (bundle != null) {
                    }
                    if (this.A00.getBooleanExtra("extra_sharable_link_options_config", false)) {
                    }
                    if (this.A00.getBooleanExtra("extra_share_to_facebook_options_config", false)) {
                    }
                    this.A0j.get();
                    if (C31351Sk.A05(C18N.A1X(C1CO.A0A(ECF.A0L(this)), 36319944262303582L))) {
                    }
                    Context context22222 = getContext();
                    Preconditions.checkNotNull(context22222);
                    C0X0 childFragmentManager2222 = getChildFragmentManager();
                    GQT gqt152222 = this.A0G;
                    Gse gse2222 = new Gse(this);
                    C33917Fy6 c33917Fy62222 = new C33917Fy6(this);
                    C33924FyD c33924FyD2222 = this.A0p;
                    C33915Fy4 c33915Fy42222 = new C33915Fy4(this);
                    FbUserSession fbUserSessionA0L32222 = ECF.A0L(this);
                    String str82222 = this.A0O;
                    AbstractC22360AkL.A0x(1, 2, context22222, childFragmentManager2222, gqt152222);
                    C18O.A1Q(c33924FyD2222, 6, fbUserSessionA0L32222);
                    C24750yX.A0G(str82222, 10);
                    C35465Gsm c35465Gsm5222 = new C35465Gsm();
                    c35465Gsm5222.A00 = context22222;
                    C4MP c4mp12222 = (C4MP) AbstractC272018e.A05(702);
                    C4MP c4mp22222 = (C4MP) AbstractC272018e.A05(704);
                    C4MP c4mp32222 = (C4MP) AbstractC272018e.A05(705);
                    C4MP c4mp42222 = (C4MP) AbstractC272018e.A05(700);
                    C4MP c4mp52222 = (C4MP) AbstractC272018e.A05(703);
                    AbstractC272018e.A05(147982);
                    C4MP c4mp62222 = (C4MP) AbstractC272018e.A05(701);
                    C4MP c4mp72222 = (C4MP) AbstractC272018e.A05(706);
                    C4MP c4mp82222 = (C4MP) AbstractC272018e.A05(709);
                    AbstractC272018e.A05(147990);
                    C4MP c4mp92222 = (C4MP) AbstractC272018e.A07(context22222, 710);
                    AbstractC272018e.A05(164160);
                    AbstractC272018e.A05(147991);
                    C4MP c4mp102222 = (C4MP) AbstractC272018e.A07(context22222, 707);
                    C4MP c4mp112222 = (C4MP) AbstractC272018e.A07(context22222, 708);
                    AbstractC272018e.A05(147978);
                    AbstractC272018e.A05(99333);
                    AbstractC272018e.A05(148015);
                    C51S c51s2222 = (C51S) C28231Dh.A01(context22222, 65901);
                    c35465Gsm5222.A01 = fbUserSessionA0L32222;
                    AbstractC272018e.A0F(c4mp12222);
                    C35461Gsh c35461Gsh2222 = new C35461Gsh();
                    c35461Gsh2222.A00 = context22222;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A07 = c35461Gsh2222;
                    AbstractC272018e.A0F(c4mp22222);
                    C35462Gsj c35462Gsj2222 = new C35462Gsj();
                    c35462Gsj2222.A00 = childFragmentManager2222;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A09 = c35462Gsj2222;
                    AbstractC272018e.A0F(c4mp32222);
                    C35464Gsl c35464Gsl2222 = new C35464Gsl();
                    c35464Gsl2222.A00 = gqt152222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A0B = c35464Gsl2222;
                    AbstractC272018e.A0F(c4mp42222);
                    C35460Gsf c35460Gsf2222 = new C35460Gsf();
                    c35460Gsf2222.A00 = gse2222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A05 = c35460Gsf2222;
                    AbstractC272018e.A0F(c4mp52222);
                    Gsi gsi2222 = new Gsi();
                    gsi2222.A00 = c35465Gsm5222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A08 = gsi2222;
                    C35463Gsk c35463Gsk3222 = new C35463Gsk();
                    c35463Gsk3222.A00 = context22222;
                    c35463Gsk3222.A09 = c35465Gsm5222;
                    c35463Gsk3222.A08 = c35465Gsm5222;
                    c35463Gsk3222.A01 = fbUserSessionA0L32222;
                    c35463Gsk3222.A07 = (G53) AbstractC272018e.A07(context22222, 100989);
                    c35463Gsk3222.A05 = C273518x.A00(16398);
                    c35463Gsk3222.A03 = C273318u.A01(context22222, 99994);
                    c35463Gsk3222.A04 = ECG.A0I();
                    c35463Gsk3222.A06 = (C34377GKq) C272118f.A01(99834);
                    c35463Gsk3222.A02 = C273318u.A00(99966);
                    c35463Gsk3222.A0A = EDM.A00(c35463Gsk3222, 73);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35465Gsm5222.A0A = c35463Gsk3222;
                    AbstractC272018e.A0F(c4mp62222);
                    Gsg gsg2222 = new Gsg();
                    gsg2222.A01 = c35465Gsm5222;
                    gsg2222.A03 = C18N.A0f();
                    gsg2222.A04 = C18N.A0f();
                    EDM edmA002222 = EDM.A00(gsg2222, 72);
                    gsg2222.A02 = edmA002222;
                    gsg2222.A00 = C273518x.A00(16398);
                    SettableFuture settableFuture5222 = c35465Gsm5222.A0A.A07.A03;
                    C24750yX.A0B(settableFuture5222);
                    C273418w.A0J(gsg2222.A00, edmA002222, settableFuture5222);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A06 = gsg2222;
                    AbstractC272018e.A0F(c4mp72222);
                    C35470Gsr c35470Gsr3222 = new C35470Gsr();
                    c35470Gsr3222.A05 = new C0SN(0);
                    c35470Gsr3222.A00 = C271818c.A00(16424);
                    c35470Gsr3222.A01 = c35465Gsm5222;
                    c35470Gsr3222.A03 = c35465Gsm5222;
                    c35470Gsr3222.A02 = c35465Gsm5222;
                    AbstractC272018e.A05(164276);
                    GT7 gt72222 = new GT7();
                    gt72222.A06 = C271818c.A00(65727);
                    gt72222.A0B = C271818c.A00(99625);
                    gt72222.A0I = C271818c.A00(131280);
                    gt72222.A0K = C271818c.A00(99991);
                    gt72222.A03 = C271818c.A00(49410);
                    gt72222.A05 = C271818c.A00(67424);
                    gt72222.A0F = C271818c.A00(68201);
                    gt72222.A0M = C271818c.A00(32774);
                    gt72222.A07 = C271818c.A00(66526);
                    gt72222.A04 = C271818c.A00(16406);
                    AbstractC272018e.A05(147979);
                    C35481Gt2 c35481Gt22222 = new C35481Gt2();
                    c35481Gt22222.A00 = fbUserSessionA0L32222;
                    c35481Gt22222.A03 = C27791Ba.A00(context22222, 69572);
                    c35481Gt22222.A06 = (C82883ss) C272118f.A01(32873);
                    c35481Gt22222.A05 = (C83343tv) C272118f.A01(32879);
                    c35481Gt22222.A01 = AbstractC22354AkF.A0G();
                    c35481Gt22222.A04 = C273518x.A00(100097);
                    c35481Gt22222.A02 = C273518x.A00(66526);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt72222.A0O = c35481Gt22222;
                    AbstractC272018e.A05(148011);
                    C35476Gsx c35476Gsx2222 = new C35476Gsx();
                    c35476Gsx2222.A00 = fbUserSessionA0L32222;
                    c35476Gsx2222.A02 = (A6P) C28231Dh.A01(context22222, 69572);
                    c35476Gsx2222.A03 = (C51X) C272118f.A01(68224);
                    c35476Gsx2222.A01 = (C33155Fks) AbstractC272018e.A05(99988);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A05(148000);
                    C35478Gsz c35478Gsz2222 = new C35478Gsz();
                    c35478Gsz2222.A00 = fbUserSessionA0L32222;
                    c35478Gsz2222.A01 = C27791Ba.A00(context22222, 69572);
                    c35478Gsz2222.A02 = (C34349GJi) AbstractC272018e.A05(99989);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt72222.A0P = c35478Gsz2222;
                    gt72222.A0L = C271818c.A00(65723);
                    gt72222.A0A = AbstractC22352AkD.A0J(context22222, 100030);
                    gt72222.A0G = AbstractC22352AkD.A0J(context22222, 99947);
                    gt72222.A09 = AbstractC22352AkD.A0J(context22222, 99969);
                    gt72222.A08 = AbstractC22352AkD.A0J(context22222, 99964);
                    gt72222.A0H = AbstractC22352AkD.A0J(context22222, 99836);
                    gt72222.A0E = AbstractC22352AkD.A0J(context22222, 83128);
                    gt72222.A0C = AbstractC22352AkD.A0J(context22222, 66038);
                    gt72222.A0J = AbstractC22352AkD.A0J(context22222, 82912);
                    gt72222.A0D = AbstractC22352AkD.A0J(context22222, 66826);
                    gt72222.A0N = (D9J) AbstractC272018e.A07(context22222, 82349);
                    AbstractC272018e.A07(context22222, 148012);
                    C35473Gsu c35473Gsu2222 = new C35473Gsu();
                    c35473Gsu2222.A00 = fbUserSessionA0L32222;
                    c35473Gsu2222.A01 = (A6P) C28231Dh.A01(context22222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context22222, 147997);
                    C35480Gt1 c35480Gt12222 = new C35480Gt1();
                    c35480Gt12222.A00 = context22222;
                    c35480Gt12222.A01 = fbUserSessionA0L32222;
                    c35480Gt12222.A02 = (A6P) C28231Dh.A01(context22222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context22222, 148016);
                    C35475Gsw c35475Gsw2222 = new C35475Gsw();
                    c35475Gsw2222.A00 = fbUserSessionA0L32222;
                    c35475Gsw2222.A01 = (A6P) C28231Dh.A01(context22222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Object objA072222 = AbstractC272018e.A07(context22222, 100016);
                    AbstractC272018e.A07(context22222, 147985);
                    C35474Gsv c35474Gsv2222 = new C35474Gsv();
                    c35474Gsv2222.A00 = fbUserSessionA0L32222;
                    c35474Gsv2222.A01 = AbstractC93734aB.A1C(context22222);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context22222, 147989);
                    C35477Gsy c35477Gsy2222 = new C35477Gsy();
                    c35477Gsy2222.A00 = context22222;
                    c35477Gsy2222.A01 = fbUserSessionA0L32222;
                    c35477Gsy2222.A02 = (A6P) C28231Dh.A01(context22222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context22222, 148014);
                    C35472Gst c35472Gst2222 = new C35472Gst();
                    c35472Gst2222.A00 = fbUserSessionA0L32222;
                    c35472Gst2222.A01 = (A6P) C28231Dh.A01(context22222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context22222, 148023);
                    C35471Gss c35471Gss2222 = new C35471Gss();
                    c35471Gss2222.A00 = fbUserSessionA0L32222;
                    c35471Gss2222.A01 = (A6P) C28231Dh.A01(context22222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt72222.A0Q = ImmutableList.m421of(c35473Gsu2222, c35481Gt22222, c35480Gt12222, c35478Gsz2222, c35476Gsx2222, c35475Gsw2222, objA072222, c35474Gsv2222, c35477Gsy2222, c35472Gst2222, c35471Gss2222);
                    gt72222.A00 = context22222;
                    gt72222.A02 = fbUserSessionA0L32222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35470Gsr3222.A04 = gt72222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A0E = c35470Gsr3222;
                    AbstractC272018e.A0F(c4mp82222);
                    C34341GIx c34341GIx3222 = new C34341GIx();
                    C32176F4b c32176F4b3222 = new C32176F4b(fbUserSessionA0L32222, c34341GIx3222, 1);
                    c34341GIx3222.A03 = c32176F4b3222;
                    c34341GIx3222.A01 = C273318u.A01(context22222, 99994);
                    c34341GIx3222.A00 = C273318u.A00(100990);
                    c34341GIx3222.A02 = C273518x.A00(16398);
                    HTL htlA0H2222 = AbstractC22355AkG.A0H(115495);
                    c34341GIx3222.A04 = c35465Gsm5222;
                    ListenableFuture listenableFutureAu43222 = c35465Gsm5222.Au4();
                    AbstractC272018e.A0F(htlA0H2222);
                    C32829Fcw c32829Fcw2222 = new C32829Fcw();
                    c32829Fcw2222.A03 = C273518x.A00(16406);
                    c32829Fcw2222.A0A = C273318u.A00(99956);
                    c32829Fcw2222.A09 = C273318u.A00(99955);
                    c32829Fcw2222.A04 = C273318u.A00(99951);
                    c32829Fcw2222.A0B = C273318u.A00(99957);
                    c32829Fcw2222.A0C = C273318u.A00(99958);
                    c32829Fcw2222.A06 = C273318u.A00(99953);
                    c32829Fcw2222.A05 = C273318u.A00(99952);
                    c32829Fcw2222.A0E = C273318u.A00(99960);
                    c32829Fcw2222.A0F = C273318u.A00(99961);
                    c32829Fcw2222.A02 = C273318u.A01(context22222, 99950);
                    c32829Fcw2222.A01 = C273318u.A00(99949);
                    c32829Fcw2222.A00 = C273318u.A00(99948);
                    c32829Fcw2222.A0D = C273318u.A01(context22222, 99959);
                    c32829Fcw2222.A08 = C273318u.A00(99954);
                    c32829Fcw2222.A07 = C273318u.A01(context22222, 99994);
                    c32829Fcw2222.A0H = C18N.A0f();
                    ImmutableList.Builder builderA0x2222 = AbstractC93734aB.A0x();
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A0A));
                    C273418w.A0G(c32829Fcw2222.A09);
                    C35494GtJ c35494GtJ2222 = new C35494GtJ();
                    c35494GtJ2222.A00 = context22222;
                    c35494GtJ2222.A01 = fbUserSessionA0L32222;
                    c35494GtJ2222.A02 = C273518x.A00(99306);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x2222.add((Object) c35494GtJ2222);
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A04));
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A0B));
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A0C));
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A06));
                    C273418w.A0G(c32829Fcw2222.A0E);
                    C35493GtI c35493GtI2222 = new C35493GtI();
                    c35493GtI2222.A00 = context22222;
                    c35493GtI2222.A01 = fbUserSessionA0L32222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x2222.add((Object) c35493GtI2222);
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A0D));
                    C273418w.A0G(c32829Fcw2222.A05);
                    C35484Gt8 c35484Gt82222 = new C35484Gt8();
                    c35484Gt82222.A00 = context22222;
                    c35484Gt82222.A01 = fbUserSessionA0L32222;
                    c35484Gt82222.A05 = C273518x.A00(32873);
                    c35484Gt82222.A02 = C273518x.A00(32879);
                    c35484Gt82222.A03 = C273518x.A00(98494);
                    c35484Gt82222.A04 = C273318u.A00(99955);
                    c35484Gt82222.A06 = C273318u.A01(context22222, 99962);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x2222.add((Object) c35484Gt82222);
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A0F));
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A02));
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A01));
                    builderA0x2222.add(C273418w.A0D(c32829Fcw2222.A08));
                    c32829Fcw2222.A0G = ECF.A14(builderA0x2222, (Gt9) C273418w.A0D(c32829Fcw2222.A00));
                    ECH.A0p(c32829Fcw2222.A03).execute(new HEG(fbUserSessionA0L32222, c32829Fcw2222, listenableFutureAu43222));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c34341GIx3222.A05 = c32829Fcw2222;
                    ((C34125G8b) C273418w.A0D(c34341GIx3222.A00)).A00(c32176F4b3222, listenableFutureAu43222);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm5222.A0I = c34341GIx3222;
                    C35457Gsb c35457Gsb2222 = new C35457Gsb();
                    c35457Gsb2222.A00 = context22222;
                    c35457Gsb2222.A01 = fbUserSessionA0L32222;
                    c35457Gsb2222.A04 = C273318u.A00(99332);
                    c35457Gsb2222.A03 = C273318u.A01(context22222, 99994);
                    C273418w c273418wA002222 = C273318u.A00(100990);
                    c35457Gsb2222.A02 = c273418wA002222;
                    C32176F4b c32176F4b22222 = new C32176F4b(c35465Gsm5222, c35457Gsb2222, 0);
                    c35457Gsb2222.A05 = c32176F4b22222;
                    c35457Gsb2222.A08 = new EGU(context22222, 22);
                    c35457Gsb2222.A07 = c35465Gsm5222;
                    ((C34125G8b) C273418w.A0D(c273418wA002222)).A00(c32176F4b22222, c35465Gsm5222.Au4());
                    c35457Gsb2222.A06 = c35465Gsm5222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35465Gsm5222.A04 = c35457Gsb2222;
                    AbstractC272018e.A0F(c4mp92222);
                    C24750yX.A0G(c51s2222, 5);
                    C35495GtK c35495GtK2222 = new C35495GtK();
                    c35495GtK2222.A03 = new C34127G8d(c35495GtK2222);
                    c35495GtK2222.A00 = AbstractC29061Hl.A02(fbUserSessionA0L32222, 67152);
                    context = c35465Gsm5222.A07.A00;
                    if (context == null) {
                    }
                } else {
                    if (broadcastFlowIntentModel6 instanceof InviteLinkShareIntentModel) {
                        GroupInviteLinkData groupInviteLinkData2 = ((InviteLinkShareIntentModel) broadcastFlowIntentModel6).A00;
                        if (groupInviteLinkData2.A04 == FLX.A05) {
                            boolean z12 = A0F(broadcastFlowIntentModel6) ? false : true;
                            gqt = this.A0G;
                            g6bA00 = GQT.A00(this, gqt);
                            g6bA00.A0n = !z12;
                            g6bA00.A0q = true;
                            if (z12) {
                                String str14 = groupInviteLinkData2.A0G;
                                C2N6.A07(str14, "threadName");
                                String str15 = groupInviteLinkData2.A0A;
                                int i3 = groupInviteLinkData2.A00;
                                ThreadKey threadKey2 = groupInviteLinkData2.A05;
                                String strA0g3 = threadKey2 != null ? C18O.A0g(threadKey2) : "";
                                C2N6.A07(strA0g3, "threadId");
                                Uri uri = groupInviteLinkData2.A03;
                                string = uri != null ? uri.toString() : "";
                                String strA00 = AbstractC165597oP.A00(109);
                                C2N6.A07(string, strA00);
                                c32980Fgb = new C32980Fgb();
                                c32980Fgb.A00 = i3;
                                c32980Fgb.A01 = str15;
                                C2N6.A07(strA0g3, "threadId");
                                c32980Fgb.A02 = strA0g3;
                                C2N6.A07(string, strA00);
                                c32980Fgb.A03 = string;
                                C2N6.A07(str14, "threadName");
                                c32980Fgb.A04 = str14;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                c32980Fgb = null;
                            }
                            g6bA00.A0B = c32980Fgb;
                        }
                    }
                    GQT gqt422 = this.A0G;
                    G6B g6bA00322 = GQT.A00(this, gqt422);
                    broadcastFlowIntentModel2 = this.A0E;
                    if (broadcastFlowIntentModel2 == null) {
                    }
                    g6bA00322.A01 = i;
                    C0M4 c0m4222 = this.A0c;
                    GE0 ge0222 = (GE0) c0m4222.get();
                    broadcastFlowIntentModel3 = this.A0E;
                    FbUserSession fbUserSessionA0L222 = ECF.A0L(this);
                    boolean z722 = false;
                    if (broadcastFlowIntentModel3 != null) {
                    }
                    g6bA00322.A0g = !z722;
                    GQT.A01(g6bA00322, gqt422);
                    if (this.A00.hasExtra("post_owner_id")) {
                    }
                    if (this.A00.hasExtra("attribution_id_v2")) {
                    }
                    if (this.A00.hasExtra("fb_sharing_logging_share_session_id")) {
                    }
                    enumC32463FLfA03 = A03(this.A00, ECF.A0L(this));
                    if (enumC32463FLfA03 == EnumC32463FLf.A0C) {
                    }
                    GQT gqt1022 = this.A0G;
                    G6B g6bA00922 = GQT.A00(this, gqt1022);
                    ge0 = (GE0) c0m4222.get();
                    FbUserSession fbUserSession52 = this.A06;
                    BroadcastFlowIntentModel broadcastFlowIntentModel822 = this.A0E;
                    C24750yX.A0G(fbUserSession52, 0);
                    if (enumC32463FLfA03 == EnumC32463FLf.A0A) {
                    }
                    if (bundle != null) {
                    }
                    if (this.A00.getBooleanExtra("extra_sharable_link_options_config", false)) {
                    }
                    if (this.A00.getBooleanExtra("extra_share_to_facebook_options_config", false)) {
                    }
                    this.A0j.get();
                    if (C31351Sk.A05(C18N.A1X(C1CO.A0A(ECF.A0L(this)), 36319944262303582L))) {
                    }
                    Context context222222 = getContext();
                    Preconditions.checkNotNull(context222222);
                    C0X0 childFragmentManager22222 = getChildFragmentManager();
                    GQT gqt1522222 = this.A0G;
                    Gse gse22222 = new Gse(this);
                    C33917Fy6 c33917Fy622222 = new C33917Fy6(this);
                    C33924FyD c33924FyD22222 = this.A0p;
                    C33915Fy4 c33915Fy422222 = new C33915Fy4(this);
                    FbUserSession fbUserSessionA0L322222 = ECF.A0L(this);
                    String str822222 = this.A0O;
                    AbstractC22360AkL.A0x(1, 2, context222222, childFragmentManager22222, gqt1522222);
                    C18O.A1Q(c33924FyD22222, 6, fbUserSessionA0L322222);
                    C24750yX.A0G(str822222, 10);
                    C35465Gsm c35465Gsm52222 = new C35465Gsm();
                    c35465Gsm52222.A00 = context222222;
                    C4MP c4mp122222 = (C4MP) AbstractC272018e.A05(702);
                    C4MP c4mp222222 = (C4MP) AbstractC272018e.A05(704);
                    C4MP c4mp322222 = (C4MP) AbstractC272018e.A05(705);
                    C4MP c4mp422222 = (C4MP) AbstractC272018e.A05(700);
                    C4MP c4mp522222 = (C4MP) AbstractC272018e.A05(703);
                    AbstractC272018e.A05(147982);
                    C4MP c4mp622222 = (C4MP) AbstractC272018e.A05(701);
                    C4MP c4mp722222 = (C4MP) AbstractC272018e.A05(706);
                    C4MP c4mp822222 = (C4MP) AbstractC272018e.A05(709);
                    AbstractC272018e.A05(147990);
                    C4MP c4mp922222 = (C4MP) AbstractC272018e.A07(context222222, 710);
                    AbstractC272018e.A05(164160);
                    AbstractC272018e.A05(147991);
                    C4MP c4mp1022222 = (C4MP) AbstractC272018e.A07(context222222, 707);
                    C4MP c4mp1122222 = (C4MP) AbstractC272018e.A07(context222222, 708);
                    AbstractC272018e.A05(147978);
                    AbstractC272018e.A05(99333);
                    AbstractC272018e.A05(148015);
                    C51S c51s22222 = (C51S) C28231Dh.A01(context222222, 65901);
                    c35465Gsm52222.A01 = fbUserSessionA0L322222;
                    AbstractC272018e.A0F(c4mp122222);
                    C35461Gsh c35461Gsh22222 = new C35461Gsh();
                    c35461Gsh22222.A00 = context222222;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A07 = c35461Gsh22222;
                    AbstractC272018e.A0F(c4mp222222);
                    C35462Gsj c35462Gsj22222 = new C35462Gsj();
                    c35462Gsj22222.A00 = childFragmentManager22222;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A09 = c35462Gsj22222;
                    AbstractC272018e.A0F(c4mp322222);
                    C35464Gsl c35464Gsl22222 = new C35464Gsl();
                    c35464Gsl22222.A00 = gqt1522222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A0B = c35464Gsl22222;
                    AbstractC272018e.A0F(c4mp422222);
                    C35460Gsf c35460Gsf22222 = new C35460Gsf();
                    c35460Gsf22222.A00 = gse22222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A05 = c35460Gsf22222;
                    AbstractC272018e.A0F(c4mp522222);
                    Gsi gsi22222 = new Gsi();
                    gsi22222.A00 = c35465Gsm52222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A08 = gsi22222;
                    C35463Gsk c35463Gsk32222 = new C35463Gsk();
                    c35463Gsk32222.A00 = context222222;
                    c35463Gsk32222.A09 = c35465Gsm52222;
                    c35463Gsk32222.A08 = c35465Gsm52222;
                    c35463Gsk32222.A01 = fbUserSessionA0L322222;
                    c35463Gsk32222.A07 = (G53) AbstractC272018e.A07(context222222, 100989);
                    c35463Gsk32222.A05 = C273518x.A00(16398);
                    c35463Gsk32222.A03 = C273318u.A01(context222222, 99994);
                    c35463Gsk32222.A04 = ECG.A0I();
                    c35463Gsk32222.A06 = (C34377GKq) C272118f.A01(99834);
                    c35463Gsk32222.A02 = C273318u.A00(99966);
                    c35463Gsk32222.A0A = EDM.A00(c35463Gsk32222, 73);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35465Gsm52222.A0A = c35463Gsk32222;
                    AbstractC272018e.A0F(c4mp622222);
                    Gsg gsg22222 = new Gsg();
                    gsg22222.A01 = c35465Gsm52222;
                    gsg22222.A03 = C18N.A0f();
                    gsg22222.A04 = C18N.A0f();
                    EDM edmA0022222 = EDM.A00(gsg22222, 72);
                    gsg22222.A02 = edmA0022222;
                    gsg22222.A00 = C273518x.A00(16398);
                    SettableFuture settableFuture52222 = c35465Gsm52222.A0A.A07.A03;
                    C24750yX.A0B(settableFuture52222);
                    C273418w.A0J(gsg22222.A00, edmA0022222, settableFuture52222);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A06 = gsg22222;
                    AbstractC272018e.A0F(c4mp722222);
                    C35470Gsr c35470Gsr32222 = new C35470Gsr();
                    c35470Gsr32222.A05 = new C0SN(0);
                    c35470Gsr32222.A00 = C271818c.A00(16424);
                    c35470Gsr32222.A01 = c35465Gsm52222;
                    c35470Gsr32222.A03 = c35465Gsm52222;
                    c35470Gsr32222.A02 = c35465Gsm52222;
                    AbstractC272018e.A05(164276);
                    GT7 gt722222 = new GT7();
                    gt722222.A06 = C271818c.A00(65727);
                    gt722222.A0B = C271818c.A00(99625);
                    gt722222.A0I = C271818c.A00(131280);
                    gt722222.A0K = C271818c.A00(99991);
                    gt722222.A03 = C271818c.A00(49410);
                    gt722222.A05 = C271818c.A00(67424);
                    gt722222.A0F = C271818c.A00(68201);
                    gt722222.A0M = C271818c.A00(32774);
                    gt722222.A07 = C271818c.A00(66526);
                    gt722222.A04 = C271818c.A00(16406);
                    AbstractC272018e.A05(147979);
                    C35481Gt2 c35481Gt222222 = new C35481Gt2();
                    c35481Gt222222.A00 = fbUserSessionA0L322222;
                    c35481Gt222222.A03 = C27791Ba.A00(context222222, 69572);
                    c35481Gt222222.A06 = (C82883ss) C272118f.A01(32873);
                    c35481Gt222222.A05 = (C83343tv) C272118f.A01(32879);
                    c35481Gt222222.A01 = AbstractC22354AkF.A0G();
                    c35481Gt222222.A04 = C273518x.A00(100097);
                    c35481Gt222222.A02 = C273518x.A00(66526);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt722222.A0O = c35481Gt222222;
                    AbstractC272018e.A05(148011);
                    C35476Gsx c35476Gsx22222 = new C35476Gsx();
                    c35476Gsx22222.A00 = fbUserSessionA0L322222;
                    c35476Gsx22222.A02 = (A6P) C28231Dh.A01(context222222, 69572);
                    c35476Gsx22222.A03 = (C51X) C272118f.A01(68224);
                    c35476Gsx22222.A01 = (C33155Fks) AbstractC272018e.A05(99988);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A05(148000);
                    C35478Gsz c35478Gsz22222 = new C35478Gsz();
                    c35478Gsz22222.A00 = fbUserSessionA0L322222;
                    c35478Gsz22222.A01 = C27791Ba.A00(context222222, 69572);
                    c35478Gsz22222.A02 = (C34349GJi) AbstractC272018e.A05(99989);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt722222.A0P = c35478Gsz22222;
                    gt722222.A0L = C271818c.A00(65723);
                    gt722222.A0A = AbstractC22352AkD.A0J(context222222, 100030);
                    gt722222.A0G = AbstractC22352AkD.A0J(context222222, 99947);
                    gt722222.A09 = AbstractC22352AkD.A0J(context222222, 99969);
                    gt722222.A08 = AbstractC22352AkD.A0J(context222222, 99964);
                    gt722222.A0H = AbstractC22352AkD.A0J(context222222, 99836);
                    gt722222.A0E = AbstractC22352AkD.A0J(context222222, 83128);
                    gt722222.A0C = AbstractC22352AkD.A0J(context222222, 66038);
                    gt722222.A0J = AbstractC22352AkD.A0J(context222222, 82912);
                    gt722222.A0D = AbstractC22352AkD.A0J(context222222, 66826);
                    gt722222.A0N = (D9J) AbstractC272018e.A07(context222222, 82349);
                    AbstractC272018e.A07(context222222, 148012);
                    C35473Gsu c35473Gsu22222 = new C35473Gsu();
                    c35473Gsu22222.A00 = fbUserSessionA0L322222;
                    c35473Gsu22222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context222222, 147997);
                    C35480Gt1 c35480Gt122222 = new C35480Gt1();
                    c35480Gt122222.A00 = context222222;
                    c35480Gt122222.A01 = fbUserSessionA0L322222;
                    c35480Gt122222.A02 = (A6P) C28231Dh.A01(context222222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context222222, 148016);
                    C35475Gsw c35475Gsw22222 = new C35475Gsw();
                    c35475Gsw22222.A00 = fbUserSessionA0L322222;
                    c35475Gsw22222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Object objA0722222 = AbstractC272018e.A07(context222222, 100016);
                    AbstractC272018e.A07(context222222, 147985);
                    C35474Gsv c35474Gsv22222 = new C35474Gsv();
                    c35474Gsv22222.A00 = fbUserSessionA0L322222;
                    c35474Gsv22222.A01 = AbstractC93734aB.A1C(context222222);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context222222, 147989);
                    C35477Gsy c35477Gsy22222 = new C35477Gsy();
                    c35477Gsy22222.A00 = context222222;
                    c35477Gsy22222.A01 = fbUserSessionA0L322222;
                    c35477Gsy22222.A02 = (A6P) C28231Dh.A01(context222222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context222222, 148014);
                    C35472Gst c35472Gst22222 = new C35472Gst();
                    c35472Gst22222.A00 = fbUserSessionA0L322222;
                    c35472Gst22222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A07(context222222, 148023);
                    C35471Gss c35471Gss22222 = new C35471Gss();
                    c35471Gss22222.A00 = fbUserSessionA0L322222;
                    c35471Gss22222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    gt722222.A0Q = ImmutableList.m421of(c35473Gsu22222, c35481Gt222222, c35480Gt122222, c35478Gsz22222, c35476Gsx22222, c35475Gsw22222, objA0722222, c35474Gsv22222, c35477Gsy22222, c35472Gst22222, c35471Gss22222);
                    gt722222.A00 = context222222;
                    gt722222.A02 = fbUserSessionA0L322222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35470Gsr32222.A04 = gt722222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A0E = c35470Gsr32222;
                    AbstractC272018e.A0F(c4mp822222);
                    C34341GIx c34341GIx32222 = new C34341GIx();
                    C32176F4b c32176F4b32222 = new C32176F4b(fbUserSessionA0L322222, c34341GIx32222, 1);
                    c34341GIx32222.A03 = c32176F4b32222;
                    c34341GIx32222.A01 = C273318u.A01(context222222, 99994);
                    c34341GIx32222.A00 = C273318u.A00(100990);
                    c34341GIx32222.A02 = C273518x.A00(16398);
                    HTL htlA0H22222 = AbstractC22355AkG.A0H(115495);
                    c34341GIx32222.A04 = c35465Gsm52222;
                    ListenableFuture listenableFutureAu432222 = c35465Gsm52222.Au4();
                    AbstractC272018e.A0F(htlA0H22222);
                    C32829Fcw c32829Fcw22222 = new C32829Fcw();
                    c32829Fcw22222.A03 = C273518x.A00(16406);
                    c32829Fcw22222.A0A = C273318u.A00(99956);
                    c32829Fcw22222.A09 = C273318u.A00(99955);
                    c32829Fcw22222.A04 = C273318u.A00(99951);
                    c32829Fcw22222.A0B = C273318u.A00(99957);
                    c32829Fcw22222.A0C = C273318u.A00(99958);
                    c32829Fcw22222.A06 = C273318u.A00(99953);
                    c32829Fcw22222.A05 = C273318u.A00(99952);
                    c32829Fcw22222.A0E = C273318u.A00(99960);
                    c32829Fcw22222.A0F = C273318u.A00(99961);
                    c32829Fcw22222.A02 = C273318u.A01(context222222, 99950);
                    c32829Fcw22222.A01 = C273318u.A00(99949);
                    c32829Fcw22222.A00 = C273318u.A00(99948);
                    c32829Fcw22222.A0D = C273318u.A01(context222222, 99959);
                    c32829Fcw22222.A08 = C273318u.A00(99954);
                    c32829Fcw22222.A07 = C273318u.A01(context222222, 99994);
                    c32829Fcw22222.A0H = C18N.A0f();
                    ImmutableList.Builder builderA0x22222 = AbstractC93734aB.A0x();
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A0A));
                    C273418w.A0G(c32829Fcw22222.A09);
                    C35494GtJ c35494GtJ22222 = new C35494GtJ();
                    c35494GtJ22222.A00 = context222222;
                    c35494GtJ22222.A01 = fbUserSessionA0L322222;
                    c35494GtJ22222.A02 = C273518x.A00(99306);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x22222.add((Object) c35494GtJ22222);
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A04));
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A0B));
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A0C));
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A06));
                    C273418w.A0G(c32829Fcw22222.A0E);
                    C35493GtI c35493GtI22222 = new C35493GtI();
                    c35493GtI22222.A00 = context222222;
                    c35493GtI22222.A01 = fbUserSessionA0L322222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x22222.add((Object) c35493GtI22222);
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A0D));
                    C273418w.A0G(c32829Fcw22222.A05);
                    C35484Gt8 c35484Gt822222 = new C35484Gt8();
                    c35484Gt822222.A00 = context222222;
                    c35484Gt822222.A01 = fbUserSessionA0L322222;
                    c35484Gt822222.A05 = C273518x.A00(32873);
                    c35484Gt822222.A02 = C273518x.A00(32879);
                    c35484Gt822222.A03 = C273518x.A00(98494);
                    c35484Gt822222.A04 = C273318u.A00(99955);
                    c35484Gt822222.A06 = C273318u.A01(context222222, 99962);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x22222.add((Object) c35484Gt822222);
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A0F));
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A02));
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A01));
                    builderA0x22222.add(C273418w.A0D(c32829Fcw22222.A08));
                    c32829Fcw22222.A0G = ECF.A14(builderA0x22222, (Gt9) C273418w.A0D(c32829Fcw22222.A00));
                    ECH.A0p(c32829Fcw22222.A03).execute(new HEG(fbUserSessionA0L322222, c32829Fcw22222, listenableFutureAu432222));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c34341GIx32222.A05 = c32829Fcw22222;
                    ((C34125G8b) C273418w.A0D(c34341GIx32222.A00)).A00(c32176F4b32222, listenableFutureAu432222);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c35465Gsm52222.A0I = c34341GIx32222;
                    C35457Gsb c35457Gsb22222 = new C35457Gsb();
                    c35457Gsb22222.A00 = context222222;
                    c35457Gsb22222.A01 = fbUserSessionA0L322222;
                    c35457Gsb22222.A04 = C273318u.A00(99332);
                    c35457Gsb22222.A03 = C273318u.A01(context222222, 99994);
                    C273418w c273418wA0022222 = C273318u.A00(100990);
                    c35457Gsb22222.A02 = c273418wA0022222;
                    C32176F4b c32176F4b222222 = new C32176F4b(c35465Gsm52222, c35457Gsb22222, 0);
                    c35457Gsb22222.A05 = c32176F4b222222;
                    c35457Gsb22222.A08 = new EGU(context222222, 22);
                    c35457Gsb22222.A07 = c35465Gsm52222;
                    ((C34125G8b) C273418w.A0D(c273418wA0022222)).A00(c32176F4b222222, c35465Gsm52222.Au4());
                    c35457Gsb22222.A06 = c35465Gsm52222;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35465Gsm52222.A04 = c35457Gsb22222;
                    AbstractC272018e.A0F(c4mp922222);
                    C24750yX.A0G(c51s22222, 5);
                    C35495GtK c35495GtK22222 = new C35495GtK();
                    c35495GtK22222.A03 = new C34127G8d(c35495GtK22222);
                    c35495GtK22222.A00 = AbstractC29061Hl.A02(fbUserSessionA0L322222, 67152);
                    context = c35465Gsm52222.A07.A00;
                    if (context == null) {
                    }
                }
                C32829Fcw c32829Fcw222222 = new C32829Fcw();
                c32829Fcw222222.A03 = C273518x.A00(16406);
                c32829Fcw222222.A0A = C273318u.A00(99956);
                c32829Fcw222222.A09 = C273318u.A00(99955);
                c32829Fcw222222.A04 = C273318u.A00(99951);
                c32829Fcw222222.A0B = C273318u.A00(99957);
                c32829Fcw222222.A0C = C273318u.A00(99958);
                c32829Fcw222222.A06 = C273318u.A00(99953);
                c32829Fcw222222.A05 = C273318u.A00(99952);
                c32829Fcw222222.A0E = C273318u.A00(99960);
                c32829Fcw222222.A0F = C273318u.A00(99961);
                c32829Fcw222222.A02 = C273318u.A01(context222222, 99950);
                c32829Fcw222222.A01 = C273318u.A00(99949);
                c32829Fcw222222.A00 = C273318u.A00(99948);
                c32829Fcw222222.A0D = C273318u.A01(context222222, 99959);
                c32829Fcw222222.A08 = C273318u.A00(99954);
                c32829Fcw222222.A07 = C273318u.A01(context222222, 99994);
                c32829Fcw222222.A0H = C18N.A0f();
                ImmutableList.Builder builderA0x222222 = AbstractC93734aB.A0x();
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A0A));
                C273418w.A0G(c32829Fcw222222.A09);
                C35494GtJ c35494GtJ222222 = new C35494GtJ();
                c35494GtJ222222.A00 = context222222;
                c35494GtJ222222.A01 = fbUserSessionA0L322222;
                c35494GtJ222222.A02 = C273518x.A00(99306);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x222222.add((Object) c35494GtJ222222);
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A04));
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A0B));
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A0C));
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A06));
                C273418w.A0G(c32829Fcw222222.A0E);
                C35493GtI c35493GtI222222 = new C35493GtI();
                c35493GtI222222.A00 = context222222;
                c35493GtI222222.A01 = fbUserSessionA0L322222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x222222.add((Object) c35493GtI222222);
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A0D));
                C273418w.A0G(c32829Fcw222222.A05);
                C35484Gt8 c35484Gt8222222 = new C35484Gt8();
                c35484Gt8222222.A00 = context222222;
                c35484Gt8222222.A01 = fbUserSessionA0L322222;
                c35484Gt8222222.A05 = C273518x.A00(32873);
                c35484Gt8222222.A02 = C273518x.A00(32879);
                c35484Gt8222222.A03 = C273518x.A00(98494);
                c35484Gt8222222.A04 = C273318u.A00(99955);
                c35484Gt8222222.A06 = C273318u.A01(context222222, 99962);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x222222.add((Object) c35484Gt8222222);
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A0F));
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A02));
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A01));
                builderA0x222222.add(C273418w.A0D(c32829Fcw222222.A08));
                c32829Fcw222222.A0G = ECF.A14(builderA0x222222, (Gt9) C273418w.A0D(c32829Fcw222222.A00));
                ECH.A0p(c32829Fcw222222.A03).execute(new HEG(fbUserSessionA0L322222, c32829Fcw222222, listenableFutureAu432222));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c34341GIx32222.A05 = c32829Fcw222222;
                ((C34125G8b) C273418w.A0D(c34341GIx32222.A00)).A00(c32176F4b32222, listenableFutureAu432222);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c35465Gsm52222.A0I = c34341GIx32222;
                C35457Gsb c35457Gsb222222 = new C35457Gsb();
                c35457Gsb222222.A00 = context222222;
                c35457Gsb222222.A01 = fbUserSessionA0L322222;
                c35457Gsb222222.A04 = C273318u.A00(99332);
                c35457Gsb222222.A03 = C273318u.A01(context222222, 99994);
                C273418w c273418wA00222222 = C273318u.A00(100990);
                c35457Gsb222222.A02 = c273418wA00222222;
                C32176F4b c32176F4b2222222 = new C32176F4b(c35465Gsm52222, c35457Gsb222222, 0);
                c35457Gsb222222.A05 = c32176F4b2222222;
                c35457Gsb222222.A08 = new EGU(context222222, 22);
                c35457Gsb222222.A07 = c35465Gsm52222;
                ((C34125G8b) C273418w.A0D(c273418wA00222222)).A00(c32176F4b2222222, c35465Gsm52222.Au4());
                c35457Gsb222222.A06 = c35465Gsm52222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35465Gsm52222.A04 = c35457Gsb222222;
                AbstractC272018e.A0F(c4mp922222);
                C24750yX.A0G(c51s22222, 5);
                C35495GtK c35495GtK222222 = new C35495GtK();
                c35495GtK222222.A03 = new C34127G8d(c35495GtK222222);
                c35495GtK222222.A00 = AbstractC29061Hl.A02(fbUserSessionA0L322222, 67152);
                context = c35465Gsm52222.A07.A00;
                if (context == null) {
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
            C35461Gsh c35461Gsh222222 = new C35461Gsh();
            c35461Gsh222222.A00 = context222222;
            AbstractC272018e.A0D();
            c35465Gsm52222.A07 = c35461Gsh222222;
            AbstractC272018e.A0F(c4mp222222);
            C35462Gsj c35462Gsj222222 = new C35462Gsj();
            c35462Gsj222222.A00 = childFragmentManager22222;
            AbstractC272018e.A0D();
            c35465Gsm52222.A09 = c35462Gsj222222;
            AbstractC272018e.A0F(c4mp322222);
            C35464Gsl c35464Gsl222222 = new C35464Gsl();
            c35464Gsl222222.A00 = gqt1522222;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c35465Gsm52222.A0B = c35464Gsl222222;
            AbstractC272018e.A0F(c4mp422222);
            C35460Gsf c35460Gsf222222 = new C35460Gsf();
            c35460Gsf222222.A00 = gse22222;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c35465Gsm52222.A05 = c35460Gsf222222;
            AbstractC272018e.A0F(c4mp522222);
            Gsi gsi222222 = new Gsi();
            gsi222222.A00 = c35465Gsm52222;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c35465Gsm52222.A08 = gsi222222;
            C35463Gsk c35463Gsk322222 = new C35463Gsk();
            c35463Gsk322222.A00 = context222222;
            c35463Gsk322222.A09 = c35465Gsm52222;
            c35463Gsk322222.A08 = c35465Gsm52222;
            c35463Gsk322222.A01 = fbUserSessionA0L322222;
            c35463Gsk322222.A07 = (G53) AbstractC272018e.A07(context222222, 100989);
            c35463Gsk322222.A05 = C273518x.A00(16398);
            c35463Gsk322222.A03 = C273318u.A01(context222222, 99994);
            c35463Gsk322222.A04 = ECG.A0I();
            c35463Gsk322222.A06 = (C34377GKq) C272118f.A01(99834);
            c35463Gsk322222.A02 = C273318u.A00(99966);
            c35463Gsk322222.A0A = EDM.A00(c35463Gsk322222, 73);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35465Gsm52222.A0A = c35463Gsk322222;
            AbstractC272018e.A0F(c4mp622222);
            Gsg gsg222222 = new Gsg();
            gsg222222.A01 = c35465Gsm52222;
            gsg222222.A03 = C18N.A0f();
            gsg222222.A04 = C18N.A0f();
            EDM edmA00222222 = EDM.A00(gsg222222, 72);
            gsg222222.A02 = edmA00222222;
            gsg222222.A00 = C273518x.A00(16398);
            SettableFuture settableFuture522222 = c35465Gsm52222.A0A.A07.A03;
            C24750yX.A0B(settableFuture522222);
            C273418w.A0J(gsg222222.A00, edmA00222222, settableFuture522222);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c35465Gsm52222.A06 = gsg222222;
            AbstractC272018e.A0F(c4mp722222);
            C35470Gsr c35470Gsr322222 = new C35470Gsr();
            c35470Gsr322222.A05 = new C0SN(0);
            c35470Gsr322222.A00 = C271818c.A00(16424);
            c35470Gsr322222.A01 = c35465Gsm52222;
            c35470Gsr322222.A03 = c35465Gsm52222;
            c35470Gsr322222.A02 = c35465Gsm52222;
            AbstractC272018e.A05(164276);
            GT7 gt7222222 = new GT7();
            gt7222222.A06 = C271818c.A00(65727);
            gt7222222.A0B = C271818c.A00(99625);
            gt7222222.A0I = C271818c.A00(131280);
            gt7222222.A0K = C271818c.A00(99991);
            gt7222222.A03 = C271818c.A00(49410);
            gt7222222.A05 = C271818c.A00(67424);
            gt7222222.A0F = C271818c.A00(68201);
            gt7222222.A0M = C271818c.A00(32774);
            gt7222222.A07 = C271818c.A00(66526);
            gt7222222.A04 = C271818c.A00(16406);
            AbstractC272018e.A05(147979);
            C35481Gt2 c35481Gt2222222 = new C35481Gt2();
            c35481Gt2222222.A00 = fbUserSessionA0L322222;
            c35481Gt2222222.A03 = C27791Ba.A00(context222222, 69572);
            c35481Gt2222222.A06 = (C82883ss) C272118f.A01(32873);
            c35481Gt2222222.A05 = (C83343tv) C272118f.A01(32879);
            c35481Gt2222222.A01 = AbstractC22354AkF.A0G();
            c35481Gt2222222.A04 = C273518x.A00(100097);
            c35481Gt2222222.A02 = C273518x.A00(66526);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            gt7222222.A0O = c35481Gt2222222;
            AbstractC272018e.A05(148011);
            C35476Gsx c35476Gsx222222 = new C35476Gsx();
            c35476Gsx222222.A00 = fbUserSessionA0L322222;
            c35476Gsx222222.A02 = (A6P) C28231Dh.A01(context222222, 69572);
            c35476Gsx222222.A03 = (C51X) C272118f.A01(68224);
            c35476Gsx222222.A01 = (C33155Fks) AbstractC272018e.A05(99988);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A05(148000);
            C35478Gsz c35478Gsz222222 = new C35478Gsz();
            c35478Gsz222222.A00 = fbUserSessionA0L322222;
            c35478Gsz222222.A01 = C27791Ba.A00(context222222, 69572);
            c35478Gsz222222.A02 = (C34349GJi) AbstractC272018e.A05(99989);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            gt7222222.A0P = c35478Gsz222222;
            gt7222222.A0L = C271818c.A00(65723);
            gt7222222.A0A = AbstractC22352AkD.A0J(context222222, 100030);
            gt7222222.A0G = AbstractC22352AkD.A0J(context222222, 99947);
            gt7222222.A09 = AbstractC22352AkD.A0J(context222222, 99969);
            gt7222222.A08 = AbstractC22352AkD.A0J(context222222, 99964);
            gt7222222.A0H = AbstractC22352AkD.A0J(context222222, 99836);
            gt7222222.A0E = AbstractC22352AkD.A0J(context222222, 83128);
            gt7222222.A0C = AbstractC22352AkD.A0J(context222222, 66038);
            gt7222222.A0J = AbstractC22352AkD.A0J(context222222, 82912);
            gt7222222.A0D = AbstractC22352AkD.A0J(context222222, 66826);
            gt7222222.A0N = (D9J) AbstractC272018e.A07(context222222, 82349);
            AbstractC272018e.A07(context222222, 148012);
            C35473Gsu c35473Gsu222222 = new C35473Gsu();
            c35473Gsu222222.A00 = fbUserSessionA0L322222;
            c35473Gsu222222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A07(context222222, 147997);
            C35480Gt1 c35480Gt1222222 = new C35480Gt1();
            c35480Gt1222222.A00 = context222222;
            c35480Gt1222222.A01 = fbUserSessionA0L322222;
            c35480Gt1222222.A02 = (A6P) C28231Dh.A01(context222222, 69572);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A07(context222222, 148016);
            C35475Gsw c35475Gsw222222 = new C35475Gsw();
            c35475Gsw222222.A00 = fbUserSessionA0L322222;
            c35475Gsw222222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objA07222222 = AbstractC272018e.A07(context222222, 100016);
            AbstractC272018e.A07(context222222, 147985);
            C35474Gsv c35474Gsv222222 = new C35474Gsv();
            c35474Gsv222222.A00 = fbUserSessionA0L322222;
            c35474Gsv222222.A01 = AbstractC93734aB.A1C(context222222);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A07(context222222, 147989);
            C35477Gsy c35477Gsy222222 = new C35477Gsy();
            c35477Gsy222222.A00 = context222222;
            c35477Gsy222222.A01 = fbUserSessionA0L322222;
            c35477Gsy222222.A02 = (A6P) C28231Dh.A01(context222222, 69572);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A07(context222222, 148014);
            C35472Gst c35472Gst222222 = new C35472Gst();
            c35472Gst222222.A00 = fbUserSessionA0L322222;
            c35472Gst222222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A07(context222222, 148023);
            C35471Gss c35471Gss222222 = new C35471Gss();
            c35471Gss222222.A00 = fbUserSessionA0L322222;
            c35471Gss222222.A01 = (A6P) C28231Dh.A01(context222222, 69572);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            gt7222222.A0Q = ImmutableList.m421of(c35473Gsu222222, c35481Gt2222222, c35480Gt1222222, c35478Gsz222222, c35476Gsx222222, c35475Gsw222222, objA07222222, c35474Gsv222222, c35477Gsy222222, c35472Gst222222, c35471Gss222222);
            gt7222222.A00 = context222222;
            gt7222222.A02 = fbUserSessionA0L322222;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35470Gsr322222.A04 = gt7222222;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c35465Gsm52222.A0E = c35470Gsr322222;
            AbstractC272018e.A0F(c4mp822222);
            C34341GIx c34341GIx322222 = new C34341GIx();
            C32176F4b c32176F4b322222 = new C32176F4b(fbUserSessionA0L322222, c34341GIx322222, 1);
            c34341GIx322222.A03 = c32176F4b322222;
            c34341GIx322222.A01 = C273318u.A01(context222222, 99994);
            c34341GIx322222.A00 = C273318u.A00(100990);
            c34341GIx322222.A02 = C273518x.A00(16398);
            HTL htlA0H222222 = AbstractC22355AkG.A0H(115495);
            c34341GIx322222.A04 = c35465Gsm52222;
            ListenableFuture listenableFutureAu4322222 = c35465Gsm52222.Au4();
            AbstractC272018e.A0F(htlA0H222222);
        } catch (Throwable th2) {
            AbstractC272018e.A0D();
            throw th2;
        }
        GQT.A01(g6bA00, gqt);
        GQT gqt4222 = this.A0G;
        G6B g6bA003222 = GQT.A00(this, gqt4222);
        broadcastFlowIntentModel2 = this.A0E;
        if (broadcastFlowIntentModel2 == null) {
        }
        g6bA003222.A01 = i;
        C0M4 c0m42222 = this.A0c;
        GE0 ge02222 = (GE0) c0m42222.get();
        broadcastFlowIntentModel3 = this.A0E;
        FbUserSession fbUserSessionA0L2222 = ECF.A0L(this);
        boolean z7222 = false;
        if (broadcastFlowIntentModel3 != null) {
        }
        g6bA003222.A0g = !z7222;
        GQT.A01(g6bA003222, gqt4222);
        if (this.A00.hasExtra("post_owner_id")) {
        }
        if (this.A00.hasExtra("attribution_id_v2")) {
        }
        if (this.A00.hasExtra("fb_sharing_logging_share_session_id")) {
        }
        enumC32463FLfA03 = A03(this.A00, ECF.A0L(this));
        if (enumC32463FLfA03 == EnumC32463FLf.A0C) {
        }
        GQT gqt10222 = this.A0G;
        G6B g6bA009222 = GQT.A00(this, gqt10222);
        ge0 = (GE0) c0m42222.get();
        FbUserSession fbUserSession522 = this.A06;
        BroadcastFlowIntentModel broadcastFlowIntentModel8222 = this.A0E;
        C24750yX.A0G(fbUserSession522, 0);
        if (enumC32463FLfA03 == EnumC32463FLf.A0A) {
        }
        if (bundle != null) {
        }
        if (this.A00.getBooleanExtra("extra_sharable_link_options_config", false)) {
        }
        if (this.A00.getBooleanExtra("extra_share_to_facebook_options_config", false)) {
        }
        this.A0j.get();
        if (C31351Sk.A05(C18N.A1X(C1CO.A0A(ECF.A0L(this)), 36319944262303582L))) {
        }
        Context context2222222 = getContext();
        Preconditions.checkNotNull(context2222222);
        C0X0 childFragmentManager222222 = getChildFragmentManager();
        GQT gqt15222222 = this.A0G;
        Gse gse222222 = new Gse(this);
        C33917Fy6 c33917Fy6222222 = new C33917Fy6(this);
        C33924FyD c33924FyD222222 = this.A0p;
        C33915Fy4 c33915Fy4222222 = new C33915Fy4(this);
        FbUserSession fbUserSessionA0L3222222 = ECF.A0L(this);
        String str8222222 = this.A0O;
        AbstractC22360AkL.A0x(1, 2, context2222222, childFragmentManager222222, gqt15222222);
        C18O.A1Q(c33924FyD222222, 6, fbUserSessionA0L3222222);
        C24750yX.A0G(str8222222, 10);
        C35465Gsm c35465Gsm522222 = new C35465Gsm();
        c35465Gsm522222.A00 = context2222222;
        C4MP c4mp1222222 = (C4MP) AbstractC272018e.A05(702);
        C4MP c4mp2222222 = (C4MP) AbstractC272018e.A05(704);
        C4MP c4mp3222222 = (C4MP) AbstractC272018e.A05(705);
        C4MP c4mp4222222 = (C4MP) AbstractC272018e.A05(700);
        C4MP c4mp5222222 = (C4MP) AbstractC272018e.A05(703);
        AbstractC272018e.A05(147982);
        C4MP c4mp6222222 = (C4MP) AbstractC272018e.A05(701);
        C4MP c4mp7222222 = (C4MP) AbstractC272018e.A05(706);
        C4MP c4mp8222222 = (C4MP) AbstractC272018e.A05(709);
        AbstractC272018e.A05(147990);
        C4MP c4mp9222222 = (C4MP) AbstractC272018e.A07(context2222222, 710);
        AbstractC272018e.A05(164160);
        AbstractC272018e.A05(147991);
        C4MP c4mp10222222 = (C4MP) AbstractC272018e.A07(context2222222, 707);
        C4MP c4mp11222222 = (C4MP) AbstractC272018e.A07(context2222222, 708);
        AbstractC272018e.A05(147978);
        AbstractC272018e.A05(99333);
        AbstractC272018e.A05(148015);
        C51S c51s222222 = (C51S) C28231Dh.A01(context2222222, 65901);
        c35465Gsm522222.A01 = fbUserSessionA0L3222222;
        AbstractC272018e.A0F(c4mp1222222);
    }

    public void A1X(ThreadSummary threadSummary) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        C35465Gsm c35465Gsm = this.A0H;
        String str7 = this.A0O;
        C24750yX.A0G(str7, 1);
        C35468Gsp c35468Gsp = c35465Gsm.A0C;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        InterfaceC36404HRe interfaceC36404HRe = c35468Gsp.A04;
        G6C g6cB0k = interfaceC36404HRe.B0k();
        BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = g6cB0k.A0A;
        Long lA0c = null;
        if (broadcastFlowRealTimeFetchParam != null) {
            str = broadcastFlowRealTimeFetchParam.A05;
            str2 = broadcastFlowRealTimeFetchParam.A04;
            str3 = broadcastFlowRealTimeFetchParam.A01;
            str4 = broadcastFlowRealTimeFetchParam.A00;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        C32941FfZ c32941FfZ = (C32941FfZ) AbstractC93744aC.A0c(c35468Gsp.A00, 1, 99967);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String str8 = c32941FfZ.A05;
        String str9 = g6cB0k.A0a;
        String str10 = c35468Gsp.A07;
        ImmutableMap immutableMapA00 = AbstractC33348Fo3.A00(threadSummary.A1B);
        String str11 = c32941FfZ.A04.analyticsName;
        C2N6.A07(str11, "shareSource");
        FO6 fo6 = FO6.CREATE_GROUP_NULL_STATE;
        String str12 = g6cB0k.A0Z;
        C273418w.A0G(c35468Gsp.A02);
        String strA00 = C34272GFv.A00(c35468Gsp.A01, threadSummary);
        long j = threadKeyA0b.A03;
        FOT fot = FOT.A0N;
        HashSet hashSetA0e = AbstractC93764aE.A0e("rankSection", hashSetA0x, hashSetA0x);
        Long lA0c2 = (!interfaceC36404HRe.B0k().A0G.A0E || (str6 = interfaceC36404HRe.B0k().A0G.A08) == null) ? null : C18O.A0c(str6);
        ContactShareModel contactShareModel = interfaceC36404HRe.B0k().A0C;
        if (contactShareModel != null && (str5 = contactShareModel.A06) != null) {
            lA0c = C18O.A0c(str5);
        }
        c35468Gsp.A06.CvG(C1CR.A04, threadKeyA0b, threadSummary, new BroadcastFlowMnetItem(fot, fo6, immutableMapA00, null, null, lA0c, lA0c2, str, str7, str8, str9, str2, str10, null, str3, str4, "create_group_null_state", null, str11, str12, null, strA00, null, hashSetA0e, 0, 0, 0, ECI.A04(threadKeyA0b), j), null, "create_group_null_state");
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A0I = SendButtonStates.A00(threadKeyA0b, interfaceC36404HRe.B0k().A0I, SendState.SENT);
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
        InterfaceC36404HRe interfaceC36404HRe2 = c35468Gsp.A04;
        ImmutableList immutableList = interfaceC36404HRe2.B0k().A0O;
        G6B g6bB0n2 = interfaceC36404HRe2.B0n();
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new GsO(fot, threadSummary, "create_group_null_state"));
        g6bB0n2.A0O = C1C4.A02(builder, immutableList);
        InterfaceC36404HRe.A00(g6bB0n2, interfaceC36404HRe2);
        c35468Gsp.A05.BeS(interfaceC36404HRe2.B0k().A0J);
    }

    public boolean A1Y(String str) {
        MenuItem menuItem = this.A04;
        Preconditions.checkNotNull(menuItem);
        if (!menuItem.isVisible()) {
            this.A0h.get();
            if (!C18P.A1O()) {
                return false;
            }
        }
        C35465Gsm c35465Gsm = this.A0H;
        C24750yX.A0G(str, 0);
        C35495GtK c35495GtK = c35465Gsm.A0J;
        C34110G5w c34110G5w = c35495GtK.A04;
        int length = str.length();
        C34110G5w.A00(length == 0 ? EnumC32454FKw.NULL_STATE : EnumC32454FKw.SEARCH_LOADING, c34110G5w);
        c34110G5w.A04.A0F(str, false);
        C32941FfZ c32941FfZ = (C32941FfZ) AbstractC165627oS.A12(c34110G5w.A00, 99967);
        c32941FfZ.A01 = Math.max(length, c32941FfZ.A01);
        InterfaceC36404HRe interfaceC36404HRe = c35495GtK.A02;
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A0d = str;
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:261:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0347  */
    @Override // p000X.C4AH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        C21L c21l;
        String str;
        SpeakeasyRoomShareIntentModel speakeasyRoomShareIntentModel;
        SpeakeasyShareSheetModel speakeasyShareSheetModel;
        String str2;
        SpeakeasyShareSheetModel speakeasyShareSheetModel2;
        CallLinkModel callLinkModel;
        Long lValueOf;
        boolean z;
        boolean z2;
        boolean z3;
        String str3;
        Integer numA01;
        FOS fos;
        int i;
        Integer numA012;
        BroadcastFlowIntentModel broadcastFlowIntentModel;
        SpeakeasyShareSheetModel speakeasyShareSheetModel3;
        FOP fop;
        C0M4 c0m4;
        char c;
        SpeakeasyRoomShareIntentModel speakeasyRoomShareIntentModel2;
        K20 k20;
        this.A0e.get();
        this.A0j.get();
        if (C18N.A1X(C1CO.A0B(ECF.A0L(this), 0), 36323002279022284L) && this.A0G != null && ECF.A0L(this) != null) {
            GQT gqt = this.A0G;
            Preconditions.checkNotNull(gqt);
            ((GKX) AbstractC272018e.A05(99319)).A00(ECF.A0L(this), gqt.A00, null);
        }
        Toolbar toolbar = this.A05;
        if (toolbar == null || (k20 = toolbar.A0J) == null || k20.A01 == null) {
            if (this.A0E instanceof CowatchShareIntentModel) {
                C118295hQ c118295hQ = (C118295hQ) this.A0X.get();
                FbUserSession fbUserSession = C19p.A07;
                C118295hQ.A00(C273418w.A04(c118295hQ.A03), c118295hQ, "cowatch_omnipicker_dismiss_tapped");
            }
            BroadcastFlowIntentModel broadcastFlowIntentModel2 = this.A0E;
            if (!(broadcastFlowIntentModel2 instanceof SpeakeasyRoomShareIntentModel) || (speakeasyRoomShareIntentModel = (SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel2) == null || (speakeasyShareSheetModel = speakeasyRoomShareIntentModel.A00) == null || (str2 = speakeasyShareSheetModel.A0B) == null || !str2.equals("create_mode")) {
                if (A0D()) {
                    ((C8BY) C1C7.A04(ECF.A0L(this), 66419)).A0m(__redex_internal_original_name);
                }
                FragmentActivity activity = getActivity();
                if (activity != null && this.A0G != null) {
                    if (activity.getIntent().getBooleanExtra("extra_should_bcf_return_result", false)) {
                        Intent intentA03 = AbstractC76803hP.A03();
                        ImmutableList immutableListA06 = this.A0G.A00.A0I.A06(SendState.SENT);
                        ImmutableList immutableListA062 = this.A0G.A00.A0I.A06(SendState.UNDO);
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        for (int i2 = 0; i2 < immutableListA06.size(); i2++) {
                            hashSetA0x.add(AbstractC93734aB.A15((ThreadKey) immutableListA06.get(i2)));
                        }
                        for (int i3 = 0; i3 < immutableListA062.size(); i3++) {
                            hashSetA0x.add(AbstractC93734aB.A15((ThreadKey) immutableListA062.get(i3)));
                        }
                        Intent intent = getActivity().getIntent();
                        String strA00 = AbstractC76793hO.A00(156);
                        if (intent.getStringExtra(strA00) != null) {
                            C061604x c061604x = new C061604x();
                            c061604x.A01();
                            if (c061604x.A00().A04(requireContext(), intentA03, null)) {
                                String stringExtra = getActivity().getIntent().getStringExtra(strA00);
                                C24750yX.A0G(stringExtra, 2);
                                PrivateGroupContentShareResult privateGroupContentShareResult = new PrivateGroupContentShareResult();
                                privateGroupContentShareResult.A01 = hashSetA0x;
                                privateGroupContentShareResult.A00 = stringExtra;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                intentA03.putExtra("extra_bcf_selected_recipients", privateGroupContentShareResult);
                            }
                        }
                        getActivity().setResult(-1, intentA03);
                        getActivity().finish();
                        return true;
                    }
                }
                GI5 gi5 = (GI5) AbstractC272018e.A05(99938);
                FbUserSession fbUserSessionA0L = ECF.A0L(this);
                Context applicationContext = getActivity().getApplicationContext();
                GQT gqt2 = this.A0G;
                Preconditions.checkNotNull(gqt2);
                C24750yX.A0H(fbUserSessionA0L, 0, gqt2);
                if (applicationContext != null) {
                    C0M4 c0m42 = gi5.A01.A00;
                    if (C18N.A1X(C1CO.A09(c0m42), 36322096040659517L)) {
                        G6C g6c = gqt2.A00;
                        if (g6c.A0J == EnumC32463FLf.A0A && C24750yX.areEqual(g6c.A0d, "") && !GI5.A00(gqt2)) {
                            c21l = (C21L) C273418w.A0D(gi5.A00);
                            str = "169638629513037";
                        } else {
                            c0m42.get();
                            if (C1CO.A0C(36322096040659517L)) {
                                G6C g6c2 = gqt2.A00;
                                if (g6c2.A0J == EnumC32463FLf.A0A && !C24750yX.areEqual(g6c2.A0d, "") && !GI5.A00(gqt2)) {
                                    c21l = (C21L) C273418w.A0D(gi5.A00);
                                    str = "856867912472165";
                                }
                            }
                        }
                        c21l.A04(applicationContext, str);
                    }
                }
            } else {
                C0X0 c0x0 = this.mFragmentManager;
                if (c0x0.A0T() == 1 || __redex_internal_original_name.equals(((C0A7) c0x0.A0d(c0x0.A0T() - 1)).A0A)) {
                    GQT gqt3 = this.A0G;
                    Preconditions.checkNotNull(gqt3);
                    G6C g6c3 = gqt3.A00;
                    SpeakeasyShareSheetModel speakeasyShareSheetModel4 = this.A0H.A02;
                    BroadcastFlowIntentModel broadcastFlowIntentModel3 = this.A0E;
                    if (!(broadcastFlowIntentModel3 instanceof SpeakeasyRoomShareIntentModel) || (speakeasyRoomShareIntentModel2 = (SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel3) == null || (speakeasyShareSheetModel2 = speakeasyRoomShareIntentModel2.A00) == null) {
                        speakeasyShareSheetModel2 = null;
                    }
                    CallLinkModel callLinkModel2 = speakeasyShareSheetModel4 != null ? speakeasyShareSheetModel4.A02 : null;
                    if (speakeasyShareSheetModel2 != null && (callLinkModel = speakeasyShareSheetModel2.A02) != null && callLinkModel2 != null && !AbstractC29281Ij.A0A(callLinkModel2.A0G)) {
                        C33941FyW c33941FyW = (C33941FyW) this.A0i.get();
                        C24750yX.A0G(g6c3, 0);
                        if (!AbstractC33379FoY.A00(g6c3)) {
                            if (!C0DB.A00(g6c3.A0I.A06(SendState.CHECKED))) {
                                G2Y g2y = (G2Y) C273418w.A0D(c33941FyW.A00);
                                C24750yX.A0G(callLinkModel, 0);
                                SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel = callLinkModel2.A05;
                                C273418w.A0G(g2y.A02);
                                GCj gCj = new GCj();
                                gCj.A01(callLinkModel2.A0I);
                                String str4 = callLinkModel2.A09;
                                if (str4 != null) {
                                    gCj.A00(str4);
                                }
                                SpeakeasyTopicModel speakeasyTopicModel = new SpeakeasyTopicModel(gCj);
                                C0M4 c0m43 = g2y.A00.A00;
                                c0m43.get();
                                JoinableVideoChatAvailabilitySettings joinableVideoChatAvailabilitySettings = callLinkModel2.A04;
                                if (joinableVideoChatAvailabilitySettings == null || (numA012 = joinableVideoChatAvailabilitySettings.A01()) == null) {
                                    Integer num = callLinkModel2.A0P ? C0RG.A00 : C0RG.A01;
                                    lValueOf = Long.valueOf(callLinkModel2.A02);
                                    if (speakeasyRoomOptionsModel != null) {
                                        z = speakeasyRoomOptionsModel.A03;
                                        z2 = speakeasyRoomOptionsModel.A02;
                                        z3 = speakeasyRoomOptionsModel.A01;
                                    } else {
                                        z = false;
                                        z2 = false;
                                        z3 = false;
                                    }
                                    long jA00 = C273418w.A00(g2y.A01);
                                    str3 = callLinkModel.A09;
                                    if ((str3 == null || str3.equals(speakeasyTopicModel.A01)) && !(!callLinkModel.A0I.equals(speakeasyTopicModel.A02))) {
                                        if (lValueOf != null) {
                                            long jLongValue = lValueOf.longValue();
                                            if (jLongValue != 0) {
                                                long j = callLinkModel.A02;
                                                if (j != 0 && Math.abs(j - jLongValue) < TimeUnit.MINUTES.toMillis(1L)) {
                                                    SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel2 = callLinkModel.A05;
                                                    if (speakeasyRoomOptionsModel2 == null || (speakeasyRoomOptionsModel2.A03 == z && speakeasyRoomOptionsModel2.A02 == z2 && speakeasyRoomOptionsModel2.A01 == z3)) {
                                                        c0m43.get();
                                                        JoinableVideoChatAvailabilitySettings joinableVideoChatAvailabilitySettings2 = callLinkModel.A04;
                                                        if (joinableVideoChatAvailabilitySettings2 == null || (numA01 = joinableVideoChatAvailabilitySettings2.A01()) == null) {
                                                            Integer num2 = callLinkModel.A0P ? C0RG.A00 : C0RG.A01;
                                                            c = num == num2 ? (char) 2 : (char) 3;
                                                        } else {
                                                            if (numA01 != C0RG.A0C) {
                                                                if (numA01 != C0RG.A0j) {
                                                                }
                                                                if (num == num2) {
                                                                }
                                                            }
                                                            if (num == num2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (jA00 >= callLinkModel.A02) {
                                            }
                                        }
                                    }
                                    fos = FOS.A02;
                                    i = 0;
                                    A05(callLinkModel2, i);
                                    broadcastFlowIntentModel = this.A0E;
                                    if (broadcastFlowIntentModel != null && (broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel) && (speakeasyShareSheetModel3 = ((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel).A00) != null && (fop = speakeasyShareSheetModel3.A00) != null && (c0m4 = this.A0A) != null) {
                                        C185128nE c185128nE = (C185128nE) c0m4.get();
                                        C209149wt c209149wt = new C209149wt();
                                        c209149wt.A00 = fos;
                                        c209149wt.A02 = FOQ.A03;
                                        c209149wt.A04 = callLinkModel2.A0A;
                                        c209149wt.A03 = fop;
                                        c185128nE.A03(new C209619xx(c209149wt));
                                        return true;
                                    }
                                } else {
                                    if (numA012 != C0RG.A0C) {
                                        if (numA012 != C0RG.A0j) {
                                        }
                                        lValueOf = Long.valueOf(callLinkModel2.A02);
                                        if (speakeasyRoomOptionsModel != null) {
                                        }
                                        long jA002 = C273418w.A00(g2y.A01);
                                        str3 = callLinkModel.A09;
                                        if (str3 == null) {
                                            if (lValueOf != null) {
                                            }
                                        } else if (lValueOf != null) {
                                        }
                                    }
                                    lValueOf = Long.valueOf(callLinkModel2.A02);
                                    if (speakeasyRoomOptionsModel != null) {
                                    }
                                    long jA0022 = C273418w.A00(g2y.A01);
                                    str3 = callLinkModel.A09;
                                    if (str3 == null) {
                                    }
                                }
                            }
                            i = 1;
                            fos = FOS.A02;
                            if (c != 2) {
                                A05(callLinkModel2, 2);
                            } else {
                                A05(callLinkModel2, i);
                            }
                            broadcastFlowIntentModel = this.A0E;
                            if (broadcastFlowIntentModel != null) {
                                C185128nE c185128nE2 = (C185128nE) c0m4.get();
                                C209149wt c209149wt2 = new C209149wt();
                                c209149wt2.A00 = fos;
                                c209149wt2.A02 = FOQ.A03;
                                c209149wt2.A04 = callLinkModel2.A0A;
                                c209149wt2.A03 = fop;
                                c185128nE2.A03(new C209619xx(c209149wt2));
                                return true;
                            }
                        }
                    }
                }
            }
            A06(this);
            return true;
        }
        toolbar.A0G();
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        ThreadSummary threadSummary;
        if (i == 1 && i2 == -1 && intent != null && (threadSummary = (ThreadSummary) intent.getParcelableExtra("thread_summary_key")) != null) {
            A1X(threadSummary);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A06 = ECJ.A09(this);
        this.A0G = (GQT) AbstractC272018e.A05(99946);
        this.A08 = C271918d.A00(68401);
        FbUserSession fbUserSession = this.A06;
        this.A09 = AbstractC93734aB.A0L(fbUserSession, 99855);
        this.A0A = ECF.A0J(fbUserSession, 67152);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1957154481);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e00cb);
        ((ViewGroup) viewA0C.requireViewById(R.id._name_removed__res_0x7f0b02f3)).addView(this.A0J.A0C);
        C0DX.A08(1945381913, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1056668123);
        super.onPause();
        C3IP c3ip = (C3IP) AbstractC22356AkH.A0l(this, 100036);
        ECH.A1V(this.A06);
        C3IP.A00(c3ip, (short) 4);
        ((AbstractC63092tJ) this.A0d.get()).A0G("fragment on pause");
        C0DX.A08(-1979491023, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("session_id", this.A0O);
        bundle.putString("media_type", this.A0M);
        bundle.putString("source_thread_id", this.A0N);
        bundle.putParcelable("source_thread_key", this.A0B);
        bundle.putParcelable("extra_share_model", this.A0E);
        bundle.putParcelable("fragment_host_intent", this.A00);
        GQT gqt = this.A0G;
        Preconditions.checkNotNull(gqt);
        bundle.putParcelable("SEND_STATES", gqt.A00.A0I);
        bundle.putParcelable("extra_config_ui_model", this.A0P);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1789048726);
        super.onStart();
        BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0E;
        if ((broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel) && this.A0A != null) {
            SpeakeasyShareSheetModel speakeasyShareSheetModel = ((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel).A00;
            C06D.A02(speakeasyShareSheetModel);
            C185128nE c185128nE = (C185128nE) this.A0A.get();
            String str = speakeasyShareSheetModel.A0D;
            String str2 = speakeasyShareSheetModel.A0C;
            ImmutableList immutableList = speakeasyShareSheetModel.A05;
            int size = C0DB.A00(immutableList) ? immutableList.size() : 0;
            FOP fop = speakeasyShareSheetModel.A00;
            C24750yX.A0I(str, str2);
            C24750yX.A0G(fop, 3);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "room_share_sheet_impression");
            if (c62112rgA0A.isSampled()) {
                C9BV c9bv = new C9BV();
                String strA00 = C185128nE.A01(c185128nE).A00();
                if (strA00 == null) {
                    throw AnonymousClass001.A0O();
                }
                c9bv.A07("tray_session_id", C185128nE.A02(c9bv, c185128nE, strA00));
                c62112rgA0A.A7h(c9bv, "session_ids");
                c62112rgA0A.A7f("room_url", str2);
                c62112rgA0A.A6X(AbstractC165597oP.A00(661), C18N.A0l(size));
                c62112rgA0A.A5q(fop, Property.SYMBOL_Z_ORDER_SOURCE);
                c62112rgA0A.A5q(EnumC32506FNa.MESSENGER, "surface");
                c62112rgA0A.A5q(FOQ.A03, "sheet_type");
                c62112rgA0A.A7f("link_hash_id", str);
                c62112rgA0A.A5q(EnumC32517FNt.SINGLE_STEP, "creation_version");
                c62112rgA0A.Beo();
            }
        }
        C0DX.A08(-1649941063, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1428595607);
        super.onStop();
        C0DX.A08(1573604351, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0311  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        SpeakeasyShareSheetModel speakeasyShareSheetModel;
        MenuItem menuItem;
        MenuItem menuItem2;
        C0M4 c0m4;
        GroupInviteLinkData groupInviteLinkData;
        FLX flx;
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) view.requireViewById(R.id._name_removed__res_0x7f0b1734);
        boolean zA01 = C0BV.A01(A04(this).BHB());
        int i2 = C01942._name_removed__res_0x7f1f0356;
        if (zA01) {
            i2 = C01942._name_removed__res_0x7f1f0357;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), i2);
        Toolbar toolbar = (Toolbar) LayoutInflater.from(contextThemeWrapper).inflate(C01932._name_removed__res_0x7f1e00cc, viewGroup, false);
        toolbar.A0K(2132019039);
        Drawable drawableA0A = ((C45761zk) this.A0f.get()).A0A(EnumC34131dQ.A0h, A04(this).B7S());
        if (AbstractC49292Ff.A00(contextThemeWrapper)) {
            drawableA0A = HV4.A00(drawableA0A);
        }
        toolbar.A0O(drawableA0A);
        toolbar.A0M(A04(this).B7S());
        toolbar.setBackgroundColor(A01(this));
        if (A0D()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.setMargins(0, C43411vV.A01(AbstractC93744aC.A05(this), A1R().getWindow()), 0, 0);
            toolbar.setLayoutParams(marginLayoutParams);
        }
        this.A05 = toolbar;
        if (this.A0L.booleanValue()) {
            this.A0j.get();
            if (C31351Sk.A01() && this.A0F != null && ECF.A0L(this) != null) {
                ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(requireContext(), R.attr._name_removed__res_0x7f040d7d, C01942._name_removed__res_0x7f1f0369);
                BroadcastFlowConfigModel broadcastFlowConfigModel = this.A0F;
                C06D.A02(broadcastFlowConfigModel);
                ThreadKey threadKey = (ThreadKey) broadcastFlowConfigModel.A00.get(0);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                builderA0x.add((Object) AbstractC93734aB.A15(threadKey));
                C118305hR c118305hR = (C118305hR) C272118f.A01(82800);
                C472926b c472926b = (C472926b) AbstractC272018e.A05(16740);
                FbUserSession fbUserSessionA0L = ECF.A0L(this);
                C06D.A02(fbUserSessionA0L);
                ImmutableList immutableListBuild = builderA0x.build();
                C473126d c473126dA00 = c472926b.A00("broadcast_flow_users_fetcher");
                c473126dA00.A06 = UserKey.A03(immutableListBuild);
                ImmutableList immutableListA00 = c118305hR.A00(fbUserSessionA0L, c473126dA00);
                ThreadTileView threadTileView = new ThreadTileView(contextThemeWrapperA06);
                C36492HVl c36492HVl = threadTileView.A02;
                Preconditions.checkNotNull(c36492HVl);
                c36492HVl.A09.A03();
                FbUserSession fbUserSessionA0L2 = ECF.A0L(this);
                C06D.A02(fbUserSessionA0L2);
                threadTileView.A01(((C36571hz) C1C7.A04(fbUserSessionA0L2, 16670)).A0S((User) immutableListA00.get(0), EnumC51172Oe.A0P));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams2.setMargins(0, 0, 30, 0);
                this.A05.addView(threadTileView, marginLayoutParams2);
                FbUserSession fbUserSessionA0L3 = ECF.A0L(this);
                C06D.A02(fbUserSessionA0L3);
                C24750yX.A0G(fbUserSessionA0L3, 2);
                FFS ffs = new FFS(contextThemeWrapperA06);
                ffs.A08 = C56K.A08;
                ffs.A05 = new GvC(ffs);
                ffs.A02 = fbUserSessionA0L3;
                ffs.A03 = AbstractC165627oS.A0N();
                ffs.A07 = (G1E) AbstractC272018e.A05(99975);
                ffs.A06 = (C136096Zp) AbstractC272018e.A05(99973);
                ffs.A01 = (C35261ff) C272118f.A01(16661);
                FbUserSession fbUserSession = ffs.A02;
                String str = "fbUserSession";
                TextView textView = null;
                if (fbUserSession != null) {
                    ffs.A09 = (C48332Ba) C1C7.A05(fbUserSession, 65744);
                    ffs.A0B = true;
                    ffs.A0T(C01932._name_removed__res_0x7f1e05bf);
                    ffs.A04 = (ThreadNameView) AbstractC07540Bh.A02(ffs, R.id._name_removed__res_0x7f0b16df);
                    if (ffs.A0B) {
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(AbstractC22354AkF.A0U(contextThemeWrapperA06));
                        ThreadNameView threadNameView = (ThreadNameView) AbstractC07540Bh.A02(ffs, R.id._name_removed__res_0x7f0b16df);
                        ffs.A04 = threadNameView;
                        if (threadNameView != null) {
                            threadNameView.A07(16, 20);
                        }
                        ThreadNameView threadNameView2 = ffs.A04;
                        if (threadNameView2 != null) {
                            if (ffs.A02 != null) {
                                threadNameView2.A08(Typeface.DEFAULT_BOLD, 1);
                            }
                        }
                        ThreadNameView threadNameView3 = ffs.A04;
                        if (threadNameView3 != null) {
                            threadNameView3.setTextColor(migColorSchemeA0o.B7S());
                        }
                    } else {
                        textView = (TextView) ffs.findViewById(R.id._name_removed__res_0x7f0b16e0);
                    }
                    ffs.A00 = textView;
                    ffs.A0C = ffs.getResources().getBoolean(R.bool._name_removed__res_0x7f050008);
                    GvD gvD = new GvD(ffs, 4);
                    C136096Zp c136096Zp = ffs.A06;
                    C24750yX.A0F(c136096Zp);
                    ((C79H) c136096Zp).A00 = gvD;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSessionA0L4 = ECF.A0L(this);
                    C06D.A02(fbUserSessionA0L4);
                    C1C7.A04(fbUserSessionA0L4, 65584);
                    C5TN c5tnA03 = C5TM.A03((User) immutableListA00.get(0));
                    FbUserSession fbUserSessionA0L5 = ECF.A0L(this);
                    C06D.A02(fbUserSessionA0L5);
                    C24750yX.A0G(fbUserSessionA0L5, 0);
                    C1CI c1ci = ffs.A03;
                    if (c1ci == null) {
                        str = "androidThreadUtil";
                    } else {
                        c1ci.A06(new HEL(fbUserSessionA0L5, ffs, c5tnA03));
                        this.A05.addView(ffs);
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            BroadcastFlowIntentModel broadcastFlowIntentModel = this.A0E;
            if (broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel) {
                SpeakeasyRoomShareIntentModel speakeasyRoomShareIntentModel = (SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel;
                if (speakeasyRoomShareIntentModel != null && (speakeasyShareSheetModel = speakeasyRoomShareIntentModel.A00) != null && speakeasyShareSheetModel.A0B.equals("create_mode")) {
                    this.A05.A0L(2132033331);
                }
            } else if (broadcastFlowIntentModel instanceof CowatchShareIntentModel) {
                CowatchShareModel cowatchShareModel = ((CowatchShareIntentModel) broadcastFlowIntentModel).A00;
                if (cowatchShareModel != null) {
                    Integer num = cowatchShareModel.A01;
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        i = 2132021107;
                    } else {
                        if (iIntValue != 1) {
                            throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported CowatchShareSource: ", AbstractC26357Cc9.A00(num)));
                        }
                        i = 2132021100;
                    }
                    this.A05.A0L(i);
                }
            } else {
                boolean zA0F = A0F(broadcastFlowIntentModel);
                Toolbar toolbar2 = this.A05;
                if (zA0F) {
                    toolbar2.A0L(2132033000);
                } else {
                    String string = getString(2132032878);
                    MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(getContext(), 66203);
                    LithoView lithoViewA0J = ECI.A0J(this);
                    FbUserSession fbUserSessionA0L6 = ECF.A0L(this);
                    AbstractC93764aE.A0j(1, fbUserSessionA0L6, string, migColorScheme);
                    C31894EvL c31894EvL = new C31894EvL();
                    c31894EvL.A00 = fbUserSessionA0L6;
                    c31894EvL.A02 = string;
                    c31894EvL.A01 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoViewA0J.A10(c31894EvL);
                    toolbar2.addView(lithoViewA0J);
                }
            }
        }
        viewGroup.addView(this.A05);
        this.A05.A0P(this.A0R);
        if (!(this.A0E instanceof SpeakeasyRoomShareIntentModel)) {
            this.A0V.get();
            if (C18N.A1X(C1CO.A0B(ECF.A0L(this), 0), 2342156605514128816L)) {
                this.A05.A0J(R.menu._name_removed__res_0x7f0f000e);
                this.A05.setVisibility(4);
                MenuItem menuItemFindItem = this.A05.A0F().findItem(R.id._name_removed__res_0x7f0b006a);
                this.A03 = menuItemFindItem;
                if (menuItemFindItem != null) {
                    menuItemFindItem.setIcon(AbstractC22356AkH.A09(EnumC34131dQ.A1h, (C45761zk) AbstractC22354AkF.A0u(), A04(this)));
                }
                MenuItem menuItemFindItem2 = this.A05.A0F().findItem(R.id._name_removed__res_0x7f0b006b);
                this.A04 = menuItemFindItem2;
                if (menuItemFindItem2 != null) {
                    menuItemFindItem2.setIcon(AbstractC22356AkH.A09(EnumC34131dQ.A4s, (C45761zk) AbstractC22354AkF.A0u(), A04(this)));
                    SearchView searchView = (SearchView) this.A04.getActionView();
                    if (searchView != null) {
                        searchView.setQueryHint(getString(2132029649));
                        searchView.mOnQueryChangeListener = this.A0S;
                        searchView.setMaxWidth(Integer.MAX_VALUE);
                        View viewFindViewById = searchView.findViewById(R.id._name_removed__res_0x7f0b13ce);
                        if (viewFindViewById != null) {
                            viewFindViewById.setContentDescription(getString(R.string._name_removed__res_0x7f140217));
                        }
                        TextView textViewA0D = ECF.A0D(searchView, R.id._name_removed__res_0x7f0b13e2);
                        if (textViewA0D != null) {
                            AbstractC22355AkG.A16(textViewA0D, A04(this));
                            textViewA0D.setHintTextColor(A04(this).BCT());
                        }
                    }
                    this.A04.setOnActionExpandListener(this.A0Q);
                    C33925FyE c33925FyE = (C33925FyE) this.A0b.get();
                    FbUserSession fbUserSessionA0L7 = ECF.A0L(this);
                    C24750yX.A0G(fbUserSessionA0L7, 0);
                    if (((C34331dm) C273418w.A0D(c33925FyE.A00)).A03(fbUserSessionA0L7, 39)) {
                        MenuItem menuItemFindItem3 = this.A05.A0F().findItem(R.id._name_removed__res_0x7f0b005f);
                        Preconditions.checkNotNull(menuItemFindItem3);
                        this.A02 = menuItemFindItem3;
                        C0UX.A00(menuItemFindItem3, AbstractC93744aC.A05(this).getString(2132021133));
                        this.A02.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC34474Ga2(this, 0));
                        A0B(this, true);
                        if (A0E() && (c0m4 = this.A09) != null) {
                            ((C78643l3) c0m4.get()).A05(FOW.A01, FO5.NAVIGATION_BAR, FNk.START_GROUP_CREATION, this.A0B);
                        }
                    }
                    BroadcastFlowIntentModel broadcastFlowIntentModel2 = this.A0E;
                    if (broadcastFlowIntentModel2 instanceof SpeakeasyRoomShareIntentModel) {
                        MenuItem menuItem3 = this.A04;
                        if (menuItem3 != null) {
                            menuItem3.setVisible(false);
                        }
                        MenuItem menuItem4 = this.A02;
                        if (menuItem4 != null) {
                            menuItem4.setVisible(false);
                        }
                        if (this.A03 != null) {
                            FxT fxT = (FxT) AbstractC272018e.A05(98679);
                            this.A03.setVisible(true);
                            this.A03.setTitle(AbstractC93744aC.A0k(AbstractC93744aC.A06(fxT.A00), 2132032267));
                            this.A03.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC34474Ga2(this, 1));
                        }
                    } else if ((broadcastFlowIntentModel2 instanceof CowatchShareIntentModel) && (menuItem = this.A02) != null && !A0C()) {
                        menuItem.setVisible(false);
                    }
                    this.A0h.get();
                    if (C18P.A1O() && (menuItem2 = this.A04) != null) {
                        menuItem2.setVisible(false);
                    }
                    MenuItem menuItemFindItem4 = this.A05.A0F().findItem(R.id._name_removed__res_0x7f0b0060);
                    Preconditions.checkNotNull(menuItemFindItem4);
                    this.A01 = menuItemFindItem4;
                    menuItemFindItem4.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC34474Ga2(this, 2));
                    this.A01.setEnabled(false);
                    A08(this);
                }
            }
        }
        C32800FcC c32800FcC = this.A0K;
        if (c32800FcC != null) {
            c32800FcC.A02.A02();
        }
        BroadcastFlowIntentModel broadcastFlowIntentModel3 = this.A0E;
        if (broadcastFlowIntentModel3 != null && (broadcastFlowIntentModel3 instanceof InviteLinkShareIntentModel) && ((flx = (groupInviteLinkData = ((InviteLinkShareIntentModel) broadcastFlowIntentModel3).A00).A04) == FLX.A02 || flx == FLX.A03 || flx == FLX.A04)) {
            C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
            Preconditions.checkNotNull(this.A06);
            String str2 = groupInviteLinkData.A07;
            String str3 = groupInviteLinkData.A0D;
            ThreadKey threadKey2 = groupInviteLinkData.A05;
            c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, str2, str3, threadKey2 == null ? null : C18O.A0g(threadKey2), null, null, "community_invite_sheet", "community_invite_sheet_rendered", groupInviteLinkData.A0F, null, null));
        }
        BroadcastFlowIntentModel broadcastFlowIntentModel4 = this.A0E;
        if (broadcastFlowIntentModel4 != null && (broadcastFlowIntentModel4 instanceof InviteLinkShareIntentModel)) {
            GroupInviteLinkData groupInviteLinkData2 = ((InviteLinkShareIntentModel) broadcastFlowIntentModel4).A00;
            ThreadKey threadKey3 = groupInviteLinkData2.A05;
            Long lA0j = threadKey3 == null ? null : AbstractC165617oR.A0j(threadKey3);
            FLX flx2 = groupInviteLinkData2.A04;
            if (flx2 == FLX.A06) {
                C272118f.A01(100340);
                FbUserSession fbUserSessionA0L8 = ECF.A0L(this);
                String str4 = groupInviteLinkData2.A0F;
                C24750yX.A0G(fbUserSessionA0L8, 0);
                C30185ECc.A04(fbUserSessionA0L8, lA0j, 13, 12, C30185ECc.A01(str4));
            } else if (flx2 == FLX.A05) {
                C118315hS c118315hS = (C118315hS) C272118f.A01(68126);
                String str5 = groupInviteLinkData2.A0F;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c118315hS.A00), "messenger_discoverable_broadcast_chats_client_events");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A0I("action_name");
                    C62112rg.A07(c62112rgA0A, TraceFieldType.AdhocEventName, 9);
                    c62112rgA0A.A5q(C118315hS.A04(str5), "surface_name");
                    c62112rgA0A.A0I("parent_surface_name");
                    C62112rg.A07(c62112rgA0A, "source_name", 16);
                    c62112rgA0A.Beo();
                }
            }
        }
        this.A07 = (C41161r5) AbstractC44921yC.A00(view);
        if (this.A0E instanceof CowatchShareIntentModel) {
            AbstractC272018e.A05(67899);
            Preconditions.checkNotNull(this.A06);
            C118295hQ c118295hQ = (C118295hQ) this.A0X.get();
            FbUserSession fbUserSessionA0L9 = ECF.A0L(this);
            C24750yX.A0G(fbUserSessionA0L9, 0);
            C118295hQ.A00(fbUserSessionA0L9, c118295hQ, "cowatch_omnipicker_capability_error");
            this.A08.get();
            Context contextRequireContext = requireContext();
            MigColorScheme migColorSchemeA04 = A04(this);
            C24750yX.A0I(contextRequireContext, migColorSchemeA04);
            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorSchemeA04);
            c23061AwO.A0M(2132021102);
            c23061AwO.A05(2132021101);
            c23061AwO.A09(GUS.A00(this, 82));
            c23061AwO.A06(new GTI(this, 8));
            c23061AwO.A03();
        }
    }
}
