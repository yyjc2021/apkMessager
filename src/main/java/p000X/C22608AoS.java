package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.feedback.aibuttonrail.AIButtonRailDecorator;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayPogsGridBottomsheetFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedimage.sharedmediareactions.SharedMediaWithReactions;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.Reaction;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.primitive.textinput.TextInputView;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSize;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedStickerClickEvent;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreSubscriptionServiceImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoS */
/* loaded from: classes6.dex */
public final class C22608AoS extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f987$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22608AoS(int i, Object obj, Object obj2, Object obj3) {
        super(2);
        this.f987$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    public static C2SI A00(Object obj, int i) {
        C24750yX.A0G(obj, 0);
        C2SI c2si = new C2SI();
        c2si.A00 = i;
        return c2si;
    }

    private final void A01(C23902BQf c23902BQf, int i) throws NumberFormatException {
        String str;
        C24750yX.A0G(c23902BQf, 1);
        C24698Bjz c24698Bjz = (C24698Bjz) this.A02;
        List list = c24698Bjz.A03.A07;
        C2JG c2jg = (C2JG) this.A00;
        C271918d c271918dA00 = C271918d.A00(83174);
        if (c24698Bjz.A05) {
            if (!((Set) c2jg.A00()).contains(c23902BQf)) {
                C22470AmA c22470AmA = (C22470AmA) c271918dA00.get();
                FbUserSession fbUserSession = c24698Bjz.A00;
                ThreadKey threadKey = c24698Bjz.A01;
                long j = Long.parseLong(c23902BQf.A0D);
                long j2 = c24698Bjz.A03.A02;
                AbstractC93754aD.A1N(fbUserSession, threadKey, 1);
                C22470AmA.A03(EnumC26024CNy.ALBUM_VIEWER_SELECT, EnumC26018CNs.NONE, threadKey, c22470AmA, "click", "contribution", AbstractC22360AkL.A0u(j), AbstractC22360AkL.A0u(i), j2);
            }
            c2jg.A05(C22540AnK.A01(c23902BQf, 41));
            return;
        }
        AbstractC26194CXw abstractC26194CXw = c24698Bjz.A02;
        FbUserSession fbUserSession2 = c24698Bjz.A00;
        boolean z = c24698Bjz.A06;
        C78 c78 = (C78) abstractC26194CXw;
        AbstractC93754aD.A1L(fbUserSession2, list);
        if (z) {
            C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c78.A04);
            ThreadKey threadKey2 = c78.A07.A01;
            ArrayList arrayListA1S = AnonymousClass177.A1S(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C18N.A1R(arrayListA1S, Long.parseLong(((C23902BQf) it.next()).A0D));
            }
            C24750yX.A0G(threadKey2, 1);
            C22470AmA.A03(EnumC26024CNy.MEDIA_VIEWER, EnumC26018CNs.NONE, threadKey2, c22470AmAA0Y, "impression", "none", arrayListA1S, AbstractC22360AkL.A0u(i), 0L);
            SharedMediaWithReactions sharedMediaWithReactionsA01 = C78.A01(c23902BQf, c78);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayListA1S2.add(C78.A01((C23902BQf) it2.next(), c78));
            }
            Context contextA0B = AbstractC93734aB.A0B(c78.A00);
            C0X0 c0x0 = c78.A01;
            SharedAlbumArgs sharedAlbumArgs = c78.A07;
            ThreadKey threadKey3 = sharedAlbumArgs.A01;
            long j3 = sharedAlbumArgs.A00;
            BQU bqu = c78.A0B;
            if (bqu == null || (str = bqu.A06) == null) {
                str = "";
            }
            ArrayList arrayListA1S3 = AnonymousClass177.A1S(list);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayListA1S3.add(((C23902BQf) it3.next()).A0D);
            }
            AbstractC165637oT.A11(1, c0x0, threadKey3, str);
            if (c0x0.A0a("shared_album_media_view_fragment") == null) {
                SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = new SharedAlbumMediaViewerArgs();
                sharedAlbumMediaViewerArgs.A00 = j3;
                sharedAlbumMediaViewerArgs.A01 = str;
                sharedAlbumMediaViewerArgs.A02 = arrayListA1S3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextA0B);
                MediaViewFragment.A1Z.A00(null, sharedAlbumMediaViewerArgs, new MediaViewerTheme(null, migColorSchemeA0Y.BHB(), migColorSchemeA0Y.BHB(), migColorSchemeA0Y.B7P()), threadKey3, sharedMediaWithReactionsA01, C0RG.A0N, null, arrayListA1S2, 0, true, true, true, false).A0x(c0x0, "shared_album_media_view_fragment");
            }
        }
    }

    private final void A02(Sticker sticker, COR cor) {
        C24750yX.A0I(sticker, cor);
        C4H5 c4h5 = (C4H5) this.A01;
        InterfaceC30135E9v interfaceC30135E9v = (InterfaceC30135E9v) this.A02;
        C24750yX.A0G(c4h5, 2);
        SuggestedStickerClickEvent suggestedStickerClickEvent = new SuggestedStickerClickEvent();
        suggestedStickerClickEvent.A00 = sticker;
        suggestedStickerClickEvent.A01 = cor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(suggestedStickerClickEvent);
        if (interfaceC30135E9v != null) {
            interfaceC30135E9v.AGj();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:705:0x06f6 A[PHI: r1
      0x06f6: PHI (r1v221 X.0Sg) = (r1v167 X.0Sg), (r1v194 X.0Sg), (r1v222 X.0Sg) binds: [B:685:0x063f, B:609:0x028d, B:570:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:893:0x0e88  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x114d  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x1167  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Resources.NotFoundException, NumberFormatException {
        C29X c29xA00;
        C61682qx c61682qxA0s;
        boolean z;
        C29X c29xA0Q;
        int iA01;
        boolean z2;
        boolean z3;
        int i;
        User user;
        Name name;
        Object[] objArr;
        boolean z4;
        String strA0l;
        C1GB c1gbA0Y;
        C2SI c2siA00;
        C2SJ c2sj;
        InterfaceC10960Sg interfaceC10960Sg;
        View view;
        C181488gO c181488gO;
        ThreadSummary threadSummary;
        JXF jxf;
        long jA00;
        C1GB c1gbA0G;
        switch (this.f987$t) {
            case 0:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                int iA012 = AnonymousClass001.A01(obj2);
                if (interfaceC10960Sg.D7k(iA012 & 1, AbstractC93754aD.A1U(iA012 & 3, 2))) {
                    TRj.A00(interfaceC10960Sg, (AndroidComposeView) this.A01, (C58731Tbi) this.A02, (Function2) this.A00, 0);
                } else {
                    interfaceC10960Sg.DB8();
                }
                return C0Es.A00;
            case 1:
                C62O c62o = (C62O) obj;
                EnumC39816IvN enumC39816IvN = (EnumC39816IvN) obj2;
                C24750yX.A0I(c62o, enumC39816IvN);
                C479229a c479229a = (C479229a) this.A02;
                C41922Jrn c41922Jrn = (C41922Jrn) this.A01;
                C41797Jnk c41797Jnk = (C41797Jnk) this.A00;
                AbstractC93764aE.A0k(0, c479229a, c41922Jrn, c41797Jnk);
                C03G c03gA0x = AbstractC22352AkD.A0x();
                Systrace.A07(new KZI(c41922Jrn, c41797Jnk, enumC39816IvN, c479229a, c62o, c03gA0x), AbstractC36434HSp.A00(408));
                return c03gA0x.element;
            case 2:
                C37291Hmd c37291Hmd = (C37291Hmd) obj2;
                C24750yX.A0G(c37291Hmd, 1);
                C38596IRn c38596IRn = (C38596IRn) this.A02;
                c37291Hmd.A01(c38596IRn.A0O);
                c37291Hmd.setCustomSelectionActionModeCallback(c38596IRn.A0I);
                c37291Hmd.setCustomInsertionActionModeCallback(c38596IRn.A0H);
                c37291Hmd.A03 = ((C479229a) this.A01).A06;
                c37291Hmd.A0B = c38596IRn.A0S;
                c37291Hmd.A0A = c38596IRn.A0R;
                c37291Hmd.A08 = c38596IRn.A0P;
                c37291Hmd.A0D = c38596IRn.A0U;
                c37291Hmd.A09 = c38596IRn.A0Q;
                c37291Hmd.A0C = c38596IRn.A0T;
                c37291Hmd.A04 = (C2JG) this.A00;
                return new C2K7(new C36442HSy(c37291Hmd, 22));
            case 3:
                long j = ((C2HK) obj2).A00;
                IEx iEx = (IEx) this.A01;
                if (iEx.A07 == EnumC44251wz.A02) {
                    if (iEx.A03 == 1) {
                        int iA00 = C2HK.A00(j);
                        jxf = (JXF) this.A00;
                        if (iA00 > C2HK.A00(jxf.A04)) {
                            jA00 = C2HJ.A00(iA00, (int) (jxf.A04 & KeyPairVersion.UINT32MAX));
                            jxf.A04 = jA00;
                            ((C2JG) this.A02).A05(C29757Dxq.A00);
                        }
                    } else {
                        int i2 = (int) (j & KeyPairVersion.UINT32MAX);
                        jxf = (JXF) this.A00;
                        if (i2 > ((int) (jxf.A04 & KeyPairVersion.UINT32MAX))) {
                            jA00 = C2HJ.A00(C2HK.A00(jxf.A04), i2);
                            jxf.A04 = jA00;
                            ((C2JG) this.A02).A05(C29757Dxq.A00);
                        }
                    }
                }
                return C0Es.A00;
            case 4:
                C2TT c2ttA0X = AbstractC22360AkL.A0X(obj2);
                D53 d53 = (D53) this.A02;
                AnonymousClass476 anonymousClass476 = (AnonymousClass476) this.A01;
                C37521HsG c37521HsG = (C37521HsG) this.A00;
                C24750yX.A0H(anonymousClass476, 0, c37521HsG);
                d53.A03 = anonymousClass476;
                d53.A04 = c37521HsG;
                d53.A02 = c2ttA0X;
                int iMax = d53.A01;
                AbstractC882949k abstractC882949kAvr = anonymousClass476.Avr();
                C0CN c0cn = new C0CN();
                c0cn.element = iMax;
                if (c37521HsG.A03) {
                    if (iMax < 0) {
                        int size = c37521HsG.A0K().size();
                        iMax = (Math.max(0, c0cn.element) + 1073741823) - (size > 0 ? 1073741823 % size : 0);
                    }
                    c2ttA0X.A0w(iMax);
                    C37611Htk c37611Htk = new C37611Htk(abstractC882949kAvr, c2ttA0X, c37521HsG);
                    c2ttA0X.A0P = c37611Htk;
                    C0AH.A0B(c2ttA0X, c37611Htk);
                } else if (iMax >= 0) {
                    Integer num = d53.A05;
                    if (num != null) {
                        d53.A02(num, iMax, d53.A00);
                    } else if (d53.A03 instanceof C5XZ) {
                        c2ttA0X.post(new RunnableC28692DfF(d53, c0cn));
                    } else {
                        d53.A01(iMax, d53.A00);
                    }
                }
                return new C2K7(new C22532AnB(12, c2ttA0X, d53));
            case 5:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) != 2 || !interfaceC10960Sg.BEM()) {
                    S4M s4m = AbstractC57789SvB.A00;
                    TUA.A02(interfaceC10960Sg, null, null, null, (JYC) this.A02, (Function0) this.A01, AbstractC26630Cgv.A00, null, AbstractC58461THe.A00(interfaceC10960Sg, new HT6(this.A00, 8), 1761908863), 0.0f, 100663296, 48, 1652, ((CWC) interfaceC10960Sg.AHs(s4m)).A0D, ((CWC) interfaceC10960Sg.AHs(s4m)).A0Q, false);
                }
                return C0Es.A00;
            case 6:
                C120955my c120955my = (C120955my) obj;
                C0BU c0bu = (C0BU) obj2;
                C24750yX.A0I(c120955my, c0bu);
                C120825ml c120825ml = (C120825ml) this.A02;
                int i3 = c0bu.A00;
                List list = (List) this.A00;
                Object obj3 = c0bu.A01;
                C24750yX.A0C(obj3);
                return C120825ml.A05(c120955my, c120825ml, (C120865mp) obj3, list, (Function1) this.A01, i3);
            case 7:
                C23940BRr c23940BRr = (C23940BRr) obj2;
                C18O.A1K(obj, 0, c23940BRr);
                int iA03 = AbstractC22356AkH.A03(this.A01);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C24716BkH c24716BkH = (C24716BkH) this.A02;
                MigColorScheme migColorScheme = c24716BkH.A04;
                long j2 = c23940BRr.A00;
                Uri uri = c23940BRr.A01;
                String str = c23940BRr.A07;
                String str2 = c23940BRr.A04;
                String str3 = c23940BRr.A05;
                boolean z5 = c23940BRr.A0E;
                boolean z6 = c23940BRr.A0D;
                boolean z7 = c24716BkH.A02.A03;
                Integer num2 = c23940BRr.A03;
                if (!z7 || num2 == null || num2.intValue() < 100) {
                    num2 = null;
                }
                return new C25227Bse(uri, c23940BRr.A02, c24716BkH.A00, CNF.JTBD, fbUserSession, c24716BkH.A03, migColorScheme, num2, str, str2, str3, c23940BRr.A09, c23940BRr.A0C, c23940BRr.A0B, c24716BkH.A05, iA03, 4, j2, z5, z6, false, false);
            case 8:
                C23940BRr c23940BRr2 = (C23940BRr) obj2;
                C24750yX.A0I(obj, c23940BRr2);
                int iA032 = AbstractC22356AkH.A03(this.A01);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C25135Br2 c25135Br2 = (C25135Br2) this.A02;
                MigColorScheme migColorScheme2 = c25135Br2.A06;
                long j3 = c23940BRr2.A00;
                Uri uri2 = c23940BRr2.A01;
                String str4 = c23940BRr2.A07;
                String str5 = c23940BRr2.A04;
                String str6 = c23940BRr2.A05;
                boolean z8 = c23940BRr2.A0E;
                boolean z9 = c23940BRr2.A0D;
                boolean z10 = c25135Br2.A0C;
                Integer num3 = c23940BRr2.A03;
                if (!z10 || num3 == null || num3.intValue() < 100) {
                    num3 = null;
                }
                return new C25227Bse(uri2, c23940BRr2.A02, c25135Br2.A01, CNF.JTBD, fbUserSession2, c25135Br2.A03, migColorScheme2, num3, str4, str5, str6, c23940BRr2.A09, null, null, null, iA032, 5, j3, z8, z9, c25135Br2.A0B, c25135Br2.A0A);
            case 9:
                C23940BRr c23940BRr3 = (C23940BRr) obj2;
                C24750yX.A0I(obj, c23940BRr3);
                int iA033 = AbstractC22356AkH.A03(this.A01);
                C25135Br2 c25135Br22 = (C25135Br2) this.A02;
                D9J d9j = c25135Br22.A04;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                String str7 = c23940BRr3.A07;
                String str8 = c23940BRr3.A09;
                long j4 = c23940BRr3.A00;
                String strValueOf = String.valueOf(j4);
                C2ON c2on = c25135Br22.A01;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9j.A00), "messenger_ai_home_agent_impression");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22361AkM.A19(c62112rgA0A, AbstractC22358AkJ.A0t(strValueOf), str7, str8);
                    c62112rgA0A.A0G("screen_type");
                    c62112rgA0A.A7f("extra_section_name", "SUGGESTED");
                    AbstractC22356AkH.A16(c2on, c62112rgA0A);
                }
                MigColorScheme migColorScheme3 = c25135Br22.A06;
                Uri uri3 = c23940BRr3.A01;
                String str9 = c23940BRr3.A04;
                String str10 = c23940BRr3.A05;
                boolean z11 = c23940BRr3.A0E;
                boolean z12 = c23940BRr3.A0D;
                boolean z13 = c25135Br22.A0C;
                Integer num4 = c23940BRr3.A03;
                if (!z13 || num4 == null || num4.intValue() < 100) {
                    num4 = null;
                }
                return new C25227Bse(uri3, null, c2on, CNF.JTBD, fbUserSession3, c25135Br22.A03, migColorScheme3, num4, str7, str9, str10, str8, null, null, null, iA033, 5, j4, z11, z12, c25135Br22.A0B, c25135Br22.A0A);
            case 10:
                C22795Arn c22795Arn = (C22795Arn) obj2;
                boolean zA0Q = C24750yX.A0Q(0, obj, c22795Arn);
                boolean zA1P = AnonymousClass001.A1P(AbstractC165627oS.A08((C2JG) this.A01), Integer.parseInt(c22795Arn.A06));
                MigColorScheme migColorScheme4 = ((C24573Bhy) this.A02).A03;
                return new Bs7((FbUserSession) this.A00, null, null, c22795Arn, AbstractC26505Cee.A00(C29T.A03, zA0Q), migColorScheme4, null, null, zA1P ? migColorScheme4.B7K() : migColorScheme4.BCk(), migColorScheme4.B7K(), migColorScheme4.BCk(), 0, 7728);
            case 11:
                InterfaceC22216Aht interfaceC22216Aht = (InterfaceC22216Aht) obj;
                MenuDialogItem menuDialogItem = (MenuDialogItem) obj2;
                C24750yX.A0I(interfaceC22216Aht, menuDialogItem);
                AIButtonRailDecorator aIButtonRailDecorator = (AIButtonRailDecorator) this.A02;
                InterfaceC141096ir interfaceC141096ir = aIButtonRailDecorator.A04;
                if (interfaceC141096ir != null && (view = (View) this.A01) != null && (threadSummary = (c181488gO = aIButtonRailDecorator.A07).A05) != null) {
                    Context contextA03 = AbstractC22354AkF.A03(this.A00);
                    C0X0 c0x0 = aIButtonRailDecorator.A00;
                    InterfaceC165037nE interfaceC165037nE = aIButtonRailDecorator.A06;
                    Message message = c181488gO.A03;
                    C24750yX.A0B(message);
                    interfaceC22216Aht.CEj(contextA03, view, c0x0, menuDialogItem, message, threadSummary, interfaceC141096ir, interfaceC165037nE, AbstractC93734aB.A0m(aIButtonRailDecorator.A03), threadSummary.A2L);
                    String str11 = AbstractC182408iA.A09(message) ? "image" : "text";
                    A0Z a0z = (A0Z) C273418w.A0D(aIButtonRailDecorator.A02);
                    String strName = interfaceC22216Aht.Auk().name();
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                    ParticipantInfo participantInfo = message.A0L;
                    String str12 = participantInfo != null ? participantInfo.A0G.f3830id : null;
                    BotResponseMetadata botResponseMetadata = message.A0o;
                    String str13 = botResponseMetadata != null ? botResponseMetadata.A0E : null;
                    ImmutableList immutableList = threadSummary.A1B;
                    C24750yX.A0C(immutableList);
                    long size2 = immutableList.size();
                    C24750yX.A0G(strName, 0);
                    A0Z.A00(threadKeyA0b, a0z, strName, str12, str13, AbstractC165597oP.A00(610), str11, null, size2);
                }
                return C0Es.A00;
            case 12:
                String str14 = (String) obj2;
                int iA034 = AbstractC22359AkK.A03((CM5) obj);
                if (iA034 != 1) {
                    if (iA034 != 2) {
                        AbstractC22358AkJ.A12(((C92134Sl) this.A02).A00, (Function1) this.A00, 2132023306);
                    } else if (str14 != null) {
                        C92134Sl c92134Sl = (C92134Sl) this.A02;
                        C27800D4x.A00(c92134Sl.A00, (C27800D4x) C273418w.A0D(c92134Sl.A02), null, str14);
                    }
                }
                return C0Es.A00;
            case 13:
                EnumC25914CJm enumC25914CJm = (EnumC25914CJm) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, enumC25914CJm);
                C273418w.A0G((C273418w) this.A00);
                AbstractC165607oQ.A1O(((C479229a) this.A01).A06);
                C24721BkM c24721BkM = (C24721BkM) this.A02;
                D02.A00(c24721BkM.A01, enumC25914CJm, Long.valueOf(c24721BkM.A03.A00), zA1a);
                return C0Es.A00;
            case 14:
                AnonymousClass700 anonymousClass700 = (AnonymousClass700) obj;
                Boolean bool = (Boolean) obj2;
                boolean zBooleanValue = bool.booleanValue();
                C24750yX.A0G(anonymousClass700, 0);
                int i4 = anonymousClass700.A00;
                Preconditions.checkArgument(AnonymousClass001.A1N(i4));
                C479229a c479229a2 = (C479229a) this.A01;
                C2GG c2ggA05 = C2GF.A05(c479229a2.A06);
                C29Y c29y = C29X.A02;
                Integer num5 = C0RG.A01;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num5, "android.widget.Button", 0));
                C28u c28u = C28u.CENTER;
                Integer num6 = C0RG.A00;
                C29X c29xA0O = AbstractC22361AkM.A0O(AbstractC22362AkN.A0d(C61692qy.A01(C61692qy.A01(c29xA0d, num6, c28u, 1), num6, zBooleanValue ? this.A00 : null, 2), c479229a2, anonymousClass700.A01, 0), num5, 1);
                C25101BqU c25101BqU = (C25101BqU) this.A02;
                AbstractC22361AkM.A1D(c2ggA05, AbstractC22360AkL.A0W(C61682qx.A00(c29xA0O, C0RG.A0C, 0, c25101BqU.A05), new C29706Dwz(1, anonymousClass700, c25101BqU), 2), C0RG.A06, bool, 2);
                c2ggA05.A2P(zBooleanValue ? c25101BqU.A00 : c25101BqU.A03);
                c2ggA05.A2S(i4);
                return AbstractC22352AkD.A0E(c2ggA05);
            case 15:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) != 2 || !interfaceC10960Sg.BEM()) {
                    C23377B5y c23377B5y = (C23377B5y) this.A02;
                    C0K4 c0k4 = c23377B5y.A0C;
                    C0WF c0wf = AbstractC22353AkE.A0c(c0k4).A0F;
                    C0WF c0wf2 = AbstractC22353AkE.A0c(c0k4).A0H;
                    boolean zAEi = interfaceC10960Sg.AEi(c23377B5y);
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zAEi || objA0G == C10950Sf.A00) {
                        objA0G = new C22832AsQ(c23377B5y, 16);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    Function0 function0 = (Function0) objA0G;
                    DNA dna = (DNA) this.A00;
                    DNC dnc = (DNC) this.A01;
                    boolean z14 = !C34831en.A00();
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23377B5y.A07);
                    Function0 function02 = null;
                    C42271tO c42271tO = (C42271tO) AbstractC57435SnF.A00(interfaceC10960Sg, AbstractC22353AkE.A0c(c0k4).A0G).getValue();
                    C273418w.A0G(c23377B5y.A08);
                    if (c23377B5y.A00 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    boolean zA1X = C18N.A1X(C1CO.A03(), 72341143484308050L);
                    if (C34831en.A00()) {
                        interfaceC10960Sg.DCf(-527734153);
                    } else {
                        interfaceC10960Sg.DCf(-527673145);
                        boolean zAEi2 = interfaceC10960Sg.AEi(c23377B5y);
                        Object objA0G2 = C11000Sk.A0G(c11000Sk);
                        if (zAEi2 || objA0G2 == C10950Sf.A00) {
                            objA0G2 = new C22832AsQ(c23377B5y, 17);
                            C11000Sk.A0n(c11000Sk, objA0G2);
                        }
                        function02 = (Function0) objA0G2;
                    }
                    interfaceC10960Sg.ARQ();
                    SpV.A00(interfaceC10960Sg, c42271tO, dna, dnc, migColorSchemeA0o, function0, function02, c0wf, c0wf2, 0, z14, zA1X);
                }
                return C0Es.A00;
            case 16:
                C65012wz c65012wz = (C65012wz) obj;
                C24750yX.A0G(c65012wz, 0);
                C33823FwK c33823FwK = (C33823FwK) AbstractC165617oR.A0o(this.A00);
                C25220BsX c25220BsX = (C25220BsX) this.A02;
                FbUserSession fbUserSession4 = c25220BsX.A03;
                if (C18N.A1X(AbstractC93744aC.A0L(c33823FwK.A00), 36324840525354946L)) {
                    InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A01;
                    AbstractC272018e.A05(82509);
                    new C27517CwZ(AbstractC480329m.A00(interfaceC881248q), c25220BsX.A01).A00(EnumC131656Hr.A0v, fbUserSession4, c65012wz.A00.A06);
                }
                return C0Es.A00;
            case 17:
                C5qI c5qI = (C5qI) obj2;
                C24750yX.A0G(c5qI, 1);
                C25129Bqw c25129Bqw = (C25129Bqw) this.A02;
                return new C31967EwX(c25129Bqw.A03, c5qI, (EnumC25962CLi) this.A01, c25129Bqw.A0B, c25129Bqw.A0C, AbstractC22356AkH.A03(this.A00));
            case 18:
                MemoryListItemModel memoryListItemModel = (MemoryListItemModel) obj2;
                C24750yX.A0G(memoryListItemModel, 1);
                C24612Bib c24612Bib = (C24612Bib) this.A02;
                return new C25165BrW(c24612Bib.A00, memoryListItemModel, c24612Bib.A04, (Function1) this.A01, (Function1) this.A00);
            case 19:
                if (obj2 != null) {
                    C18960nH.A0F("MessengerMDCoreThreadsSubscriber", AbstractC10760Rg.A0k("Subscription for thread ID ", AbstractC93744aC.A0n((ThreadKey) this.A01), AbstractC50862Ofx.A00(130)));
                    return obj2;
                }
                C27233Cr7 c27233Cr7 = (C27233Cr7) this.A02;
                ThreadKey threadKey = (ThreadKey) this.A01;
                MDCoreSubscriptionServiceImpl mDCoreSubscriptionServiceImpl = null;
                if (threadKey.A1T()) {
                    CTR ctr = (CTR) c27233Cr7.A01.getValue();
                    if (ctr != null) {
                        mDCoreSubscriptionServiceImpl = ctr.A02;
                    }
                } else if (threadKey.A19()) {
                    CTR ctr2 = (CTR) c27233Cr7.A01.getValue();
                    if (ctr2 != null) {
                        mDCoreSubscriptionServiceImpl = ctr2.A01;
                    }
                } else if (threadKey.A1H()) {
                    CTR ctr3 = (CTR) c27233Cr7.A01.getValue();
                    if (ctr3 != null) {
                        mDCoreSubscriptionServiceImpl = ctr3.A00;
                    }
                } else {
                    C18960nH.A0E("MessengerMDCoreThreadsSubscriber", AnonymousClass001.A0Z(threadKey, "Unsupported thread type: ", AnonymousClass001.A0k()));
                }
                return new C27338Csx((EnumC28011By) this.A00, threadKey, mDCoreSubscriptionServiceImpl, C29691Dwk.A01(c27233Cr7, threadKey, 33), c27233Cr7.A02);
            case 20:
                C0BU c0bu2 = (C0BU) obj2;
                C24750yX.A0G(c0bu2, 1);
                int i5 = c0bu2.A00;
                Map.Entry entry = (Map.Entry) c0bu2.A01;
                C48U c48u = (C48U) entry.getKey();
                int iA013 = AnonymousClass001.A01(entry.getValue());
                C27408CuV c27408CuV = InboxTrayPogsGridBottomsheetFragment.A05;
                if (iA013 == 0) {
                    if (c48u instanceof C78453ki) {
                        C78453ki c78453ki = (C78453ki) c48u;
                        C24750yX.A0G(c78453ki, 0);
                        c2siA00 = new C2SI();
                        c2siA00.A00 = 0;
                        c2siA00.A02 = c78453ki;
                        c2sj = new C2SJ(c2siA00);
                    }
                    c2sj = null;
                } else {
                    if (iA013 != 3 && iA013 != 2) {
                        if (iA013 == 8) {
                            if (c48u instanceof C35801gd) {
                                C35801gd c35801gd = (C35801gd) c48u;
                                c2siA00 = A00(c35801gd, 8);
                                c2siA00.A04 = c35801gd;
                                c2sj = new C2SJ(c2siA00);
                            }
                        } else if (iA013 == 14) {
                            if (c48u instanceof C78483kl) {
                                C78483kl c78483kl = (C78483kl) c48u;
                                c2siA00 = A00(c78483kl, 14);
                                c2siA00.A03 = c78483kl;
                                c2sj = new C2SJ(c2siA00);
                            }
                        } else if (iA013 == 6) {
                            if (c48u instanceof C56512ft) {
                                C56512ft c56512ft = (C56512ft) c48u;
                                c2siA00 = A00(c56512ft, 6);
                                c2siA00.A06 = c56512ft;
                                c2sj = new C2SJ(c2siA00);
                            }
                        } else if (iA013 != 11) {
                            if (iA013 == 10) {
                                if (c48u instanceof C78063jw) {
                                    C78063jw c78063jw = (C78063jw) c48u;
                                    c2siA00 = A00(c78063jw, 10);
                                    c2siA00.A01 = c78063jw;
                                    c2sj = new C2SJ(c2siA00);
                                }
                            } else if (iA013 == 13 && (c48u instanceof C78073jx)) {
                                C78073jx c78073jx = (C78073jx) c48u;
                                c2siA00 = A00(c78073jx, 13);
                                c2siA00.A05 = c78073jx;
                                c2sj = new C2SJ(c2siA00);
                            }
                        }
                    }
                    c2sj = null;
                }
                if (c2sj == null) {
                    return AbstractC474926y.A00((C41681s6) this.A01).A00;
                }
                final InboxTrayPogsGridBottomsheetFragment inboxTrayPogsGridBottomsheetFragment = (InboxTrayPogsGridBottomsheetFragment) this.A02;
                C41681s6 c41681s6 = (C41681s6) this.A01;
                MigColorScheme migColorScheme5 = (MigColorScheme) this.A00;
                C52132Ss c52132Ss = (C52132Ss) C272118f.A01(67427);
                final InterfaceC90114Ij interfaceC90114Ij = inboxTrayPogsGridBottomsheetFragment.A02;
                if (interfaceC90114Ij == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC90114Ij interfaceC90114Ij2 = new InterfaceC90114Ij() { // from class: X.3Ro
                    @Override // p000X.InterfaceC90114Ij
                    public void Bvt(C56512ft c56512ft2) {
                        interfaceC90114Ij.Bvt(c56512ft2);
                        inboxTrayPogsGridBottomsheetFragment.A10();
                    }

                    @Override // p000X.InterfaceC90114Ij
                    public boolean Bvu(View view2, C56512ft c56512ft2) {
                        return interfaceC90114Ij.Bvu(view2, c56512ft2);
                    }

                    @Override // p000X.InterfaceC90114Ij
                    public void Bvv(C56512ft c56512ft2) {
                        interfaceC90114Ij.Bvv(c56512ft2);
                        inboxTrayPogsGridBottomsheetFragment.A10();
                    }

                    @Override // p000X.InterfaceC90114Ij
                    public void C96(InterfaceC877646s interfaceC877646s, Integer num7, String str15) {
                        C24750yX.A0G(num7, 1);
                        interfaceC90114Ij.C96(interfaceC877646s, num7, str15);
                        inboxTrayPogsGridBottomsheetFragment.A10();
                    }

                    @Override // p000X.InterfaceC90114Ij
                    public void CFk(InterfaceC877646s interfaceC877646s, long j5) {
                        interfaceC90114Ij.CFk(interfaceC877646s, j5);
                        inboxTrayPogsGridBottomsheetFragment.A10();
                    }
                };
                InterfaceC881948z interfaceC881948z = inboxTrayPogsGridBottomsheetFragment.A01;
                if (interfaceC881948z == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                DOW dow = new DOW(inboxTrayPogsGridBottomsheetFragment, interfaceC881948z);
                boolean zA1X2 = C18N.A1X(C31991Xn.A01((C31991Xn) C272118f.A01(68262)), 72340009621983127L);
                FbUserSession fbUserSession5 = inboxTrayPogsGridBottomsheetFragment.fbUserSession;
                C44791xx c44791xx = inboxTrayPogsGridBottomsheetFragment.A00;
                if (c44791xx == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C2QP c2qp = inboxTrayPogsGridBottomsheetFragment.A03;
                if (c2qp == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                DR7 dr7 = DR7.A00;
                Integer num7 = C0RG.A00;
                Integer num8 = C0RG.A01;
                Map map = inboxTrayPogsGridBottomsheetFragment.A04;
                C1GB c1gbA00 = C52132Ss.A00(fbUserSession5, c41681s6, c44791xx, c52132Ss, dow, c2sj, interfaceC90114Ij2, dr7, new AnonymousClass348(num7, num8, Integer.valueOf(map != null ? map.size() : 0), Integer.valueOf(i5)), c2qp, migColorScheme5, false, zA1X2);
                if (c1gbA00 == null) {
                    c1gbA00 = AbstractC474926y.A01(c41681s6, null).A00;
                }
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A0p(96.0f);
                c26uA01.A0a(142.0f);
                c26uA01.A2R(C28u.FLEX_END);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2V();
                anonymousClass273A01.A2U();
                AbstractC22355AkG.A1D(c26uA01, c1gbA00, anonymousClass273A01);
                return c26uA01.A00;
            case 21:
                C120955my c120955my2 = (C120955my) obj;
                C03R c03r = (C03R) obj2;
                C24750yX.A0I(c120955my2, c03r);
                String str15 = (String) c03r.first;
                File file = (File) c03r.second;
                C25209BsM c25209BsM = (C25209BsM) this.A02;
                FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                C23928BRf c23928BRf = (C23928BRf) this.A01;
                C41681s6 c41681s62 = c120955my2.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                C2HE c2heA0X = AbstractC22364AkP.A0X(c2h4A0V);
                AbstractC165627oS.A1O(c2heA0X, str15);
                c2h4A0V.A00(AbstractC22353AkE.A0g(c25209BsM.A02, c2heA0X));
                Uri uriFromFile = Uri.fromFile(file);
                C24750yX.A0C(uriFromFile);
                return AbstractC165617oR.A0H(C25209BsM.A06(uriFromFile, fbUserSession6, null, c23928BRf.A01, c23928BRf.A00), c41681s62, c2h4A0V);
            case 22:
                HT4 ht4 = (HT4) obj2;
                if (ht4 == null || ht4.A0W(BOZ.class, -1485409830, -2067892959, 1133594216) == null) {
                    return null;
                }
                C24254Bcp c24254Bcp = (C24254Bcp) this.A02;
                return new C25231Bsi(c24254Bcp.A00, (D38) this.A01, (CU3) this.A00, (BOZ) ht4.A0W(BOZ.class, -1485409830, -2067892959, 1133594216), c24254Bcp.A01);
            case 23:
                String strA0w = AbstractC22356AkH.A0w(obj2);
                FbUserSession fbUserSession7 = (FbUserSession) this.A00;
                C9LL c9ll = (C9LL) this.A02;
                return new C24995Bom(fbUserSession7, c9ll.A02, strA0w, (Function1) this.A01, c9ll.A04);
            case 24:
                C24750yX.A0G(obj, 0);
                C52052Sj eventTrigger = C1GB.getEventTrigger(((C479229a) this.A01).A06, -493367959, (C57162hE) this.A00);
                if (eventTrigger != null) {
                    AnonymousClass815 anonymousClass815 = new AnonymousClass815();
                    anonymousClass815.A00 = "";
                    AbstractC22352AkD.A1J(eventTrigger, anonymousClass815);
                }
                ((C24846BmN) this.A02).A0A.invoke(obj, obj2);
                return C0Es.A00;
            case 25:
                C120955my c120955my3 = (C120955my) obj;
                BRZ brz = (BRZ) obj2;
                C24750yX.A0I(c120955my3, brz);
                C24536BhN c24536BhN = (C24536BhN) this.A02;
                C41681s6 c41681s63 = (C41681s6) this.A00;
                C4D0 c4d0 = (C4D0) this.A01;
                MigColorScheme migColorScheme6 = c24536BhN.A01;
                C56662gH c56662gH = (C56662gH) C272118f.A01(16824);
                String str16 = brz.A01;
                C109815Cy c109815Cy = new C109815Cy(new PicSquare(new PicSquareUrlWithSize(c56662gH.A00(), brz.A02), null, null), AbstractC480029j.A08(c120955my3, 2132027520), 2);
                C5BD c5bdA00 = AbstractC26528CfC.A00(new DS9(brz, c41681s63, c120955my3, c24536BhN, c4d0), migColorScheme6, AbstractC480029j.A08(c120955my3, 2132027519), AbstractC480029j.A09(c120955my3, str16, 2132027519));
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A08(str16);
                c1083656wA0c.A03 = c109815Cy;
                AbstractC22355AkG.A1S(c1083656wA0c, c5bdA00);
                c1083656wA0c.A05(migColorScheme6);
                return AbstractC22359AkK.A0R(c41681s63, AbstractC22353AkE.A0W(c1083656wA0c));
            case 26:
                A01((C23902BQf) obj2, AnonymousClass001.A01(obj));
                return C0Es.A00;
            case 27:
                C120955my c120955my4 = (C120955my) obj;
                int iA014 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(c120955my4, 0);
                C25176Brh c25176Brh = (C25176Brh) this.A02;
                C45441zC c45441zC = (C45441zC) AbstractC22352AkD.A0o(this.A01, iA014);
                Object obj4 = this.A00;
                C41681s6 c41681s64 = c120955my4.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
                String str17 = ((LyricsEntry) c25176Brh.A03.get(iA014)).A02;
                C29T c29t = C29T.A08;
                long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
                Typeface typefaceA0E = AbstractC22360AkL.A0E(c2h4A0V2, c29t);
                C29Y c29y2 = C29X.A02;
                C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(AbstractC22362AkN.A0Q(null, 32.0d, 0), C0RG.A0H, 0, AbstractC22359AkK.A07()), new C22691Apr(iA014, 18, obj4));
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0h = AbstractC165607oQ.A0h(c2h4A0V2.A00, str17, 0);
                c2imA0h.A2z(c45441zC);
                c2imA0h.A2o(-16777216);
                AbstractC165637oT.A1D(c2h4A0V2, c2imA0h, 0, jA0A);
                AbstractC165647oU.A0r(typefaceA0E, c2h4A0V2, c2imA0h, jA04);
                c2imA0h.A2Q();
                AbstractC165647oU.A18(c2imA0h, false);
                AbstractC165637oT.A1E(c2h4A0V2, c2imA0h, jA04);
                AbstractC165637oT.A1I(c2imA0h, false);
                AbstractC165637oT.A14(null, c2h4A0V2, c29xA0P, c2imA0h);
                return C2H5.A03(c41681s64, c2h4A0V2);
            case 28:
                Boolean bool2 = (Boolean) obj2;
                boolean zBooleanValue2 = bool2.booleanValue();
                AbstractC22352AkD.A1U(this.A00, obj);
                AbstractC22352AkD.A1U(this.A01, bool2);
                if (zBooleanValue2) {
                    ((C2JG) this.A02).A02();
                }
                return C0Es.A00;
            case 29:
                C120955my c120955my5 = (C120955my) obj;
                NotePromptResponse notePromptResponse = (NotePromptResponse) obj2;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my5, notePromptResponse);
                int iIndexOf = ((List) this.A01).indexOf(notePromptResponse);
                C29Y c29y3 = C29X.A02;
                C29X c29xA002 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165617oR.A05());
                Object obj5 = this.A00;
                C22563Ani c22563Ani = new C22563Ani(iIndexOf, 14, notePromptResponse, obj5);
                Integer num9 = C0RG.A1G;
                C29X c29xA01 = C61692qy.A01(c29xA002, num9, c22563Ani, 2);
                C41681s6 c41681s65 = c120955my5.A00;
                Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s65);
                String str18 = notePromptResponse.A04;
                if (str18 == null || str18.length() == 0) {
                    i = 2132029221;
                    user = notePromptResponse.A03;
                    name = user.A0a;
                    objArr = new Object[]{name.firstName};
                } else {
                    i = 2132029223;
                    user = notePromptResponse.A03;
                    name = user.A0a;
                    objArr = new Object[]{name.firstName, str18};
                }
                String string = resourcesA0E.getString(i, objArr);
                if (string != null) {
                    c29xA01 = AbstractC165637oT.A0U(c29xA01, string, 0);
                }
                C24743Bki c24743Bki = (C24743Bki) this.A02;
                C22563Ani c22563Ani2 = new C22563Ani(iIndexOf, 15, c24743Bki, notePromptResponse);
                Integer num10 = C0RG.A00;
                C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA01, num10, c22563Ani2);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s65);
                C29X c29xA012 = C61692qy.A01(null, num9, new C22563Ani(iIndexOf, 16, notePromptResponse, obj5), 2);
                FbUserSession fbUserSession8 = c24743Bki.A00;
                MigColorScheme migColorScheme7 = c24743Bki.A01;
                BS3 bs3 = c24743Bki.A04;
                Context context = bs3.A01;
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                ThreadKey threadKey2 = bs3.A05;
                EnumC51172Oe enumC51172Oe = bs3.A08;
                NavigationTrigger navigationTrigger = bs3.A06;
                boolean z15 = bs3.A0A;
                boolean z16 = bs3.A09;
                int i6 = bs3.A00;
                P1N p1n = bs3.A04;
                C24750yX.A0G(context, 0);
                C24750yX.A0G(enumC131656Hr, zA0Q2 ? 1 : 0);
                AbstractC93754aD.A1M(enumC51172Oe, navigationTrigger);
                BS3 bs32 = new BS3(context, enumC131656Hr, enumC56827SXp, p1n, threadKey2, navigationTrigger, user, enumC51172Oe, i6, z15, z16);
                if (!AbstractC22356AkH.A1Y(c24743Bki.A00, user.A17)) {
                    z4 = user.A1m;
                }
                c2h4A0V3.A00(new C25235Bsm(fbUserSession8, z4 ? EnumC34131dQ.A6J : null, c29xA012, migColorScheme7, null, notePromptResponse, bs32, null, null, null, null, 3, false, false, zA0Q2, zA0Q2));
                c2h4A0V3.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(null, num10, C28u.CENTER, zA0Q2 ? 1 : 0), C29W.A02, EnumC49722Gy.A04, C29V.A09, null, C29T.A0A, migColorScheme7, null, name.firstName, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q2, false, zA0Q2, false, false, false, false));
                return C2H5.A05(c41681s65, c2h4A0V3, c29xA0Y);
            case 30:
                C120955my c120955my6 = (C120955my) obj;
                int iA015 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(c120955my6, 0);
                C25072Bq1 c25072Bq1 = (C25072Bq1) this.A02;
                LightweightInteractions lightweightInteractions = (LightweightInteractions) c25072Bq1.A05.get(iA015);
                String strA0t = AbstractC22356AkH.A0t(c120955my6, AbstractC22353AkE.A0z(lightweightInteractions.A00), AbstractC12100Xa.A0b(", ", "", "", lightweightInteractions.A01, C29926E1t.A00, -1), 2132029253);
                boolean zA1X3 = C18N.A1X(AbstractC93734aB.A0o(c25072Bq1.A01, 0), 72340576555505191L);
                C36571hz c36571hz = (C36571hz) this.A01;
                if (!zA1X3) {
                    AbstractC272018e.A05(68418);
                    FbUserSession fbUserSession9 = c25072Bq1.A01;
                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession9, 83130);
                    User user2 = lightweightInteractions.A00;
                    InterfaceC78183kB interfaceC78183kBA0Q = c36571hz.A0Q(user2);
                    C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
                    c1083656wA0c2.A08 = interfaceC78183kBA0Q;
                    Name name2 = user2.A0a;
                    c1083656wA0c2.A08(name2.A00());
                    c1083656wA0c2.A0A = strA0t;
                    c1083656wA0c2.A07(AbstractC12100Xa.A0b(" ", "", "", lightweightInteractions.A01, C29925E1s.A00, -1));
                    MigColorScheme migColorScheme8 = c25072Bq1.A02;
                    c1083656wA0c2.A05(migColorScheme8);
                    c1083656wA0c2.A04 = new DRJ(iA015, 1, c273418wA02, lightweightInteractions, c25072Bq1, interfaceC78183kBA0Q);
                    if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession9, 0), 72340576555439654L)) {
                        EnumC34141dR enumC34141dR = EnumC34141dR.A2G;
                        C2JK c2jk = C2JK.SIZE_32;
                        DSA dsa = new DSA(c273418wA02, lightweightInteractions, c25072Bq1, interfaceC78183kBA0Q, iA015);
                        String strA00 = name2.A00();
                        C24750yX.A0C(strA00);
                        AbstractC22355AkG.A1S(c1083656wA0c2, DAC.A02(enumC34141dR, c2jk, dsa, migColorScheme8, AbstractC480029j.A09(c120955my6, strA00, 2132029252)));
                    }
                    C58H c58hA05 = C58G.A05(c120955my6.A00);
                    AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c2);
                    C29Y c29y4 = C29X.A02;
                    AbstractC22360AkL.A1D(c58hA05, null, C0RG.A00, new C22565Ank(iA015, 7, lightweightInteractions, c25072Bq1, c273418wA02, interfaceC78183kBA0Q));
                    return c58hA05.A2N();
                }
                AbstractC272018e.A05(68418);
                FbUserSession fbUserSession10 = c25072Bq1.A01;
                Object objA06 = AbstractC29061Hl.A06(fbUserSession10, 83130);
                User user3 = lightweightInteractions.A00;
                UserKey userKey = user3.A0n;
                C51332Ox c51332OxA0K = c36571hz.A0K(userKey);
                C29Y c29y5 = C29X.A02;
                C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC22360AkL.A0W(AbstractC165637oT.A0U(C61682qx.A00(null, C0RG.A07, 0, AbstractC165627oS.A0B()), strA0t, 0), new C22565Ank(iA015, 4, lightweightInteractions, c25072Bq1, objA06, c51332OxA0K), 2), new C22565Ank(iA015, 5, lightweightInteractions, c25072Bq1, objA06, c51332OxA0K));
                C41681s6 c41681s66 = c120955my6.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
                C41681s6 c41681s67 = c2h4A0V4.A00;
                C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession10, c41681s67);
                c53402ZqA0g.A2S(userKey);
                MigColorScheme migColorScheme9 = c25072Bq1.A02;
                c53402ZqA0g.A2R(migColorScheme9);
                c53402ZqA0g.A2Q(AbstractC53282Ze.A06);
                c53402ZqA0g.A01.A07 = C25072Bq1.A05(c51332OxA0K.A03);
                c53402ZqA0g.A0G();
                c53402ZqA0g.A0O();
                AbstractC22354AkF.A1N(c2h4A0V4, c53402ZqA0g);
                C29X c29xA0I = AbstractC22361AkM.A0I(null);
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s67);
                C41681s6 c41681s68 = c2h4A0V5.A00;
                C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s68, migColorScheme9, 0);
                Name name3 = user3.A0a;
                AbstractC22358AkJ.A1U(c2heA0n, name3.A00());
                C2H4 c2h4A0P = AbstractC22360AkL.A0P(c2heA0n.A2N(), c41681s68, c2h4A0V5);
                Iterator it = lightweightInteractions.A01.iterator();
                while (it.hasNext()) {
                    c2h4A0P.A00(new C123705s5(fbUserSession10, AbstractC22362AkN.A0O(null, 4.0d, 0), null, null, C18O.A0Z(), ((Reaction) it.next()).A01, 16.0f, 0.002f, true));
                }
                AbstractC165627oS.A1I(C2H5.A0T(c41681s68, c2h4A0P), c41681s67, c2h4A0V5, c2h4A0V4, c29xA0I);
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession10, 0), 72340576555439654L)) {
                    C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession10, c41681s67);
                    c79063luA0f.A2Y(migColorScheme9);
                    c79063luA0f.A2S(EnumC34141dR.A2G);
                    String strA002 = name3.A00();
                    C24750yX.A0C(strA002);
                    c79063luA0f.A2L(AbstractC480029j.A09(c2h4A0V4, strA002, 2132029252));
                    c79063luA0f.A2Q();
                    c79063luA0f.A0G();
                    c79063luA0f.A0O();
                    AbstractC22356AkH.A1L(c79063luA0f, new C22565Ank(iA015, 6, lightweightInteractions, c25072Bq1, objA06, c51332OxA0K));
                    AbstractC22353AkE.A1L(c2h4A0V4, c79063luA0f);
                }
                return C2H5.A0Y(c41681s66, c2h4A0V4, c29xA0V);
            case 31:
                TextInputView textInputView = (TextInputView) obj2;
                C24750yX.A0G(textInputView, 1);
                C0BN c0bn = new C0BN();
                C22893AtQ c22893AtQ = (C22893AtQ) this.A02;
                EnumC36892Hf1 enumC36892Hf1 = c22893AtQ.A07;
                Integer numValueOf = enumC36892Hf1 != null ? Integer.valueOf(enumC36892Hf1.A00()) : null;
                EnumC22923Atv enumC22923Atv = c22893AtQ.A05;
                boolean z17 = c22893AtQ.A0T;
                int iA002 = AbstractC22894AtS.A00(enumC22923Atv, numValueOf, z17);
                boolean zA02 = C22895AtT.A02(iA002);
                if (!zA02) {
                    z2 = C22895AtT.A02(textInputView.getInputType());
                }
                if (!((iA002 & 131087) == 131073)) {
                    z3 = (textInputView.getInputType() & 131087) == 131073;
                }
                if (iA002 != textInputView.getInputType()) {
                    if (z2) {
                        textInputView.setInputType(iA002);
                    } else if (!z3) {
                        textInputView.setRawInputType(iA002);
                        AbstractC22361AkM.A07(textInputView.getContext()).restartInput(textInputView);
                    } else if (iA002 == 0) {
                        textInputView.setRawInputType(0);
                        AbstractC22361AkM.A07(textInputView.getContext()).restartInput(textInputView);
                    } else {
                        textInputView.setInputType(iA002);
                    }
                }
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A01;
                C22899AtX c22899AtX = c36894Hf4.A03;
                if (c22899AtX == null) {
                    throw AnonymousClass001.A0O();
                }
                Typeface typeface = c22899AtX.A0C;
                Typeface typeface2 = c22893AtQ.A01;
                if (typeface2 != null) {
                    textInputView.setTypeface(typeface2);
                } else if (textInputView.getTypeface() != typeface) {
                    textInputView.setTypeface(typeface);
                }
                if (!zA02 && z17 != textInputView.A00()) {
                    textInputView.setSingleLine(z17);
                }
                String str19 = c22893AtQ.A0L;
                boolean z18 = c22893AtQ.A0S;
                boolean z19 = c22893AtQ.A0V;
                KeyListener keyListener = textInputView.getKeyListener();
                if (!z18 || z19) {
                    keyListener = null;
                } else if (str19 != null) {
                    keyListener = DigitsKeyListener.getInstance(str19);
                }
                if (keyListener != textInputView.getKeyListener()) {
                    textInputView.setKeyListener(keyListener);
                    c0bn.element = true;
                }
                textInputView.setEnabled(z18);
                AbstractC22896AtU.A02(textInputView, !z19);
                C03G c03g = new C03G();
                View.OnFocusChangeListener onFocusChangeListener = textInputView.getOnFocusChangeListener();
                ViewOnFocusChangeListenerC22900AtY viewOnFocusChangeListenerC22900AtY = onFocusChangeListener instanceof ViewOnFocusChangeListenerC22900AtY ? (ViewOnFocusChangeListenerC22900AtY) onFocusChangeListener : null;
                if (z19) {
                    DFK dfk = new DFK(this.A00, 2);
                    c03g.element = dfk;
                    if (viewOnFocusChangeListenerC22900AtY != null) {
                        viewOnFocusChangeListenerC22900AtY.A00.add(dfk);
                    }
                }
                return new C2K7(new C22534AnD(24, c36894Hf4, c0bn, c03g, textInputView, viewOnFocusChangeListenerC22900AtY));
            case 32:
                TextInputView textInputView2 = (TextInputView) obj2;
                C24750yX.A0G(textInputView2, 1);
                C03G c03g2 = new C03G();
                if (((C22893AtQ) this.A01).A0U) {
                    C42151JyW c42151JyW = new C42151JyW(textInputView2, new C22449Alp(31, this.A02, textInputView2));
                    c03g2.element = c42151JyW;
                    ((C36894Hf4) this.A00).A01.A02.add(c42151JyW);
                }
                return new C2K7(new C22688Apo(8, this.A00, c03g2));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Number number = (Number) obj;
                IVideoSize iVideoSize = (IVideoSize) obj2;
                RawVideoFrameDistributor rawVideoFrameDistributor = (RawVideoFrameDistributor) this.A02;
                Object obj6 = rawVideoFrameDistributor.A04;
                EglRenderer eglRenderer = (EglRenderer) this.A01;
                Object obj7 = this.A00;
                synchronized (obj6) {
                    if (iVideoSize != null) {
                        eglRenderer.setLayoutAspectRatio(iVideoSize.getAspectRatio());
                    }
                    if (number != null) {
                        int iIntValue = number.intValue();
                        float f = iIntValue;
                        if (iIntValue == 0) {
                            f = Float.POSITIVE_INFINITY;
                        }
                        eglRenderer.setFpsReduction(f);
                    }
                    rawVideoFrameDistributor.A05.put(obj7, C18N.A17(number, iVideoSize));
                    RawVideoFrameDistributor.A02(rawVideoFrameDistributor);
                }
                return C0Es.A00;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                C120955my c120955my7 = (C120955my) obj;
                BS2 bs2 = (BS2) obj2;
                boolean zA0Q3 = C24750yX.A0Q(0, c120955my7, bs2);
                C25092BqL c25092BqL = (C25092BqL) this.A02;
                Object obj8 = this.A00;
                EnumC78663l7 enumC78663l7 = bs2.A03;
                C41681s6 c41681s69 = c120955my7.A00;
                if (enumC78663l7 != null) {
                    C2GG c2ggA052 = C2GF.A05(c41681s69);
                    c2ggA052.A28("android.widget.Button");
                    c2ggA052.A2L(bs2.A05);
                    AbstractC22362AkN.A1M(c2ggA052, c120955my7);
                    AbstractC480329m.A00(c120955my7);
                    c2ggA052.A2T(C86N.A00(enumC78663l7, C0RG.A01, C0RG.A00));
                    InterfaceC22548AnS.A01(c2ggA052, c25092BqL.A04, c25092BqL.A02 == bs2.A00 ? C0RG.A0Q : C0RG.A0R);
                    Float f2 = c25092BqL.A05;
                    if (f2 != null) {
                        float fFloatValue = f2.floatValue();
                        c2ggA052.A0p(fFloatValue);
                        c2ggA052.A0a(fFloatValue);
                    }
                    c1gbA0G = AbstractC22352AkD.A0E(c2ggA052);
                } else {
                    C53E c53eA06 = C53C.A06(c41681s69);
                    c53eA06.A2P(bs2.A02);
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    c53gA0E.A0J = zA0Q3;
                    c53gA0E.A05(bs2.A01);
                    c53gA0E.A0D = InterfaceC84623wX.A00;
                    c53gA0E.A01(InterfaceC84623wX.A05);
                    AbstractC165617oR.A18(c53eA06, c53gA0E);
                    c53eA06.A28("android.widget.Button");
                    c53eA06.A2L(bs2.A05);
                    AbstractC22362AkN.A1M(c53eA06, c120955my7);
                    c1gbA0G = AbstractC22355AkG.A0G(c53eA06, C25092BqL.A09);
                }
                C29Y c29y6 = C29X.A02;
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(42.0d);
                Integer num11 = C0RG.A0C;
                ShapeDrawable shapeDrawableA08 = null;
                C29X c29xA013 = C61692qy.A01(C61682qx.A00(null, num11, 0, jDoubleToRawLongBits), C0RG.A1G, new C22394Aku(21, obj8, c25092BqL, bs2), 2);
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s69);
                C29X c29xA0O2 = AbstractC165637oT.A0O(null, num11, 30.0d, 0);
                long jA042 = AbstractC22352AkD.A04(c25092BqL.A01);
                Integer num12 = C0RG.A00;
                C29X c29xA003 = C61682qx.A00(c29xA0O2, num12, 0, jA042);
                if (AnonymousClass001.A1P(c25092BqL.A02, bs2.A00)) {
                    shapeDrawableA08 = AbstractC22363AkO.A08(AbstractC165607oQ.A09(c2h4A0V6.A00), new float[8], C01882._name_removed__res_0x7f19001a);
                    shapeDrawableA08.setColorFilter(c25092BqL.A04.CsH(num11), PorterDuff.Mode.SRC_IN);
                }
                C29X c29xA014 = C61692qy.A01(c29xA003, num12, shapeDrawableA08, 2);
                C41681s6 c41681s610 = c2h4A0V6.A00;
                AbstractC22355AkG.A1J(c41681s610, AbstractC22360AkL.A0O(c1gbA0G, c41681s610), c2h4A0V6, c29xA014);
                return C2H5.A0Z(c41681s69, c2h4A0V6, c29xA013);
            case 36:
                A02((Sticker) obj, (COR) obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0BU c0bu3 = (C0BU) obj2;
                C24750yX.A0G(c0bu3, 1);
                Sticker sticker = (Sticker) c0bu3.A01;
                C25223Bsa c25223Bsa = (C25223Bsa) this.A02;
                long j5 = C25223Bsa.A0E;
                List list2 = c25223Bsa.A08;
                return ((list2 == null || !list2.contains(Integer.valueOf(c0bu3.A00))) && sticker != null) ? C25223Bsa.A06((FbUserSession) this.A00, (C479229a) this.A01, sticker, c25223Bsa, c0bu3.A00).A00 : C25223Bsa.A05((C479229a) this.A01, c25223Bsa);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C479229a c479229a3 = (C479229a) obj;
                long j6 = ((C49502Gb) obj2).A00;
                C24750yX.A0G(c479229a3, 0);
                if (C49502Gb.A05(j6)) {
                    iA01 = C49502Gb.A00(j6);
                } else {
                    if (!C49502Gb.A06(j6)) {
                        C29Y c29y7 = C29X.A02;
                        c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
                        C25187Brs c25187Brs = (C25187Brs) this.A02;
                        C28u c28u2 = c25187Brs.A04;
                        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                        C29X c29xA004 = AbstractC22361AkM.A0P(null, new C22393Akt(49, c479229a3, c25187Brs)).A00(c29xA0Q).A00(c25187Brs.A02);
                        C1GB c1gb = (C1GB) this.A00;
                        C1GB c1gb2 = (C1GB) this.A01;
                        C41681s6 c41681s6AgU = c479229a3.AgU();
                        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6AgU);
                        c2h4A0O.A00(c1gb2);
                        return C2H5.A0L(c41681s6AgU, c2h4A0O, c29xA004, c28u2, enumC49622Gn);
                    }
                    iA01 = C49502Gb.A01(j6);
                }
                long j7 = 9221401712017801216L | iA01;
                C29Y c29y8 = C29X.A02;
                c29xA0Q = AbstractC165647oU.A0P(null, C0RG.A00, 0, j7);
                C25187Brs c25187Brs2 = (C25187Brs) this.A02;
                C28u c28u22 = c25187Brs2.A04;
                EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
                C29X c29xA0042 = AbstractC22361AkM.A0P(null, new C22393Akt(49, c479229a3, c25187Brs2)).A00(c29xA0Q).A00(c25187Brs2.A02);
                C1GB c1gb3 = (C1GB) this.A00;
                C1GB c1gb22 = (C1GB) this.A01;
                C41681s6 c41681s6AgU2 = c479229a3.AgU();
                C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(c1gb3, c41681s6AgU2);
                c2h4A0O2.A00(c1gb22);
                return C2H5.A0L(c41681s6AgU2, c2h4A0O2, c29xA0042, c28u22, enumC49622Gn2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                InterfaceC44357KvK interfaceC44357KvK = (InterfaceC44357KvK) obj2;
                C24750yX.A0G(interfaceC44357KvK, 1);
                if (interfaceC44357KvK instanceof C5RI) {
                    C5RI c5ri = (C5RI) interfaceC44357KvK;
                    ((C10700Qz) this.A01).element += c5ri.A00;
                    ((C10700Qz) this.A02).element += c5ri.A02;
                    ((C0BN) this.A00).element = true;
                } else if (interfaceC44357KvK instanceof C672732y) {
                    C10700Qz c10700Qz = (C10700Qz) this.A01;
                    long j8 = c10700Qz.element;
                    long j9 = ((C672732y) interfaceC44357KvK).A02;
                    c10700Qz.element = j8 + j9;
                    ((C10700Qz) this.A02).element += j9;
                } else if (!(interfaceC44357KvK instanceof C5RG)) {
                    throw C18N.A16();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ViewGroup viewGroup = (ViewGroup) obj2;
                C24750yX.A0G(viewGroup, 1);
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                BtV btV = (BtV) this.A02;
                HTL htlA0H = AbstractC22355AkG.A0H(546);
                MediaPickerEnvironment mediaPickerEnvironment = MediaPickerEnvironment.A0Q;
                Integer num13 = mediaPickerEnvironment.A04;
                Integer num14 = mediaPickerEnvironment.A03;
                ThreadKey threadKey3 = mediaPickerEnvironment.A01;
                EnumC39780Iun enumC39780Iun = btV.A03;
                int iOrdinal = enumC39780Iun.ordinal();
                if (iOrdinal == 0) {
                    z = false;
                } else {
                    if (iOrdinal != 2 && iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    z = true;
                }
                boolean zA1W = C18O.A1W(enumC39780Iun, EnumC39780Iun.A04);
                boolean z20 = btV.A05;
                int i7 = btV.A00;
                C41999JtV c41999JtVA0d = htlA0H.A0d(viewGroup, AbstractC165637oT.A0G(viewGroup.getContext()), new MediaPickerEnvironment(threadKey3, Integer.valueOf(i7), num14, num13, z20, i7 == 1, z, zA1W), C6HV.A0C);
                c03gA0x2.element = c41999JtVA0d;
                c41999JtVA0d.A05();
                C41999JtV c41999JtV = (C41999JtV) c03gA0x2.element;
                if (c41999JtV != null) {
                    c41999JtV.A0R = new DO4(btV, (Set) this.A01);
                    c41999JtV.A0Q = new DO1(viewGroup, btV);
                }
                InterfaceC165107nL interfaceC165107nLA01 = AbstractC22359AkK.A0p().A01(btV.A01);
                C41999JtV c41999JtV2 = (C41999JtV) c03gA0x2.element;
                if (c41999JtV2 != null) {
                    c41999JtV2.A0A(interfaceC165107nLA01);
                }
                C41999JtV c41999JtV3 = (C41999JtV) c03gA0x2.element;
                if (c41999JtV3 != null) {
                    c41999JtV3.A08((FbUserSession) this.A00);
                }
                return new C2K7(new C43748KkW(c03gA0x2, 22));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                C41744Jmp c41744Jmp = (C41744Jmp) obj2;
                C24750yX.A0I(imagineGeneratedMedia, c41744Jmp);
                Object obj9 = this.A02;
                C479229a c479229a4 = (C479229a) this.A00;
                AbstractC36487HVf.A01(c479229a4.A06, c41744Jmp, new C43753Kkb(14, obj9, imagineGeneratedMedia), new C43764Kkm(10, imagineGeneratedMedia, JH7.A00(imagineGeneratedMedia, ((C39513IqG) this.A01).A00), obj9), new C43753Kkb(15, obj9, imagineGeneratedMedia), C29654Dw9.A00, 0, -AbstractC165637oT.A05(c479229a4, 16.0d), 8388659);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C120955my c120955my8 = (C120955my) obj;
                C0BU c0bu4 = (C0BU) obj2;
                boolean zA0Q4 = C24750yX.A0Q(0, c120955my8, c0bu4);
                J9S j9s = (J9S) c0bu4.A01;
                C38561IQc c38561IQc = (C38561IQc) this.A02;
                C29Y c29y9 = C29X.A02;
                return C38561IQc.A05(c120955my8, AbstractC22362AkN.A0L(AbstractC165637oT.A0P(AbstractC93754aD.A0S(C0RG.A0Y, c38561IQc.A01.value, zA0Q4 ? 1 : 0), C0RG.A01, 0), 8.0d, 0), (C29X) this.A00, (InterfaceC44260Kth) this.A01, j9s, c38561IQc, c38561IQc.A03, c38561IQc.A0B, c38561IQc.A0D);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0I(obj, obj2);
                ((C38450ILv) this.A02).A02.invoke(((C2H4) this.A01).A00, obj, this.A00, obj2);
                return C0Es.A00;
            case 44:
                C120955my c120955my9 = (C120955my) obj;
                EnumC39820IvR enumC39820IvR = (EnumC39820IvR) obj2;
                boolean zA0Q5 = C24750yX.A0Q(0, c120955my9, enumC39820IvR);
                int iOrdinal2 = enumC39820IvR.ordinal();
                if (iOrdinal2 == 0) {
                    IRR irr = (IRR) this.A02;
                    long j10 = IRR.A05;
                    AnonymousClass473 anonymousClass473 = irr.A00;
                    String strA08 = AbstractC480029j.A08(c120955my9, 2132026386);
                    C24750yX.A0G(anonymousClass473, 0);
                    C1BN.A0A();
                    String strA0l2 = C18O.A0l(C1CO.A03(), strA08, 1225826658901754287L);
                    EnumC40028Iys enumC40028Iys = EnumC40028Iys.A06;
                    EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
                    EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
                    C29Y c29y10 = C29X.A02;
                    return new IQY(null, C61682qx.A00(null, C0RG.A0A, 0, AbstractC165617oR.A05()), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, strA0l2, null, null, null, 0, 0, false);
                }
                if (iOrdinal2 != zA0Q5) {
                    if (iOrdinal2 == 2) {
                        IRR irr2 = (IRR) this.A02;
                        long j11 = IRR.A05;
                        List list3 = irr2.A02.A04;
                        if (list3 == null && irr2.A04) {
                            return null;
                        }
                        AnonymousClass473 anonymousClass4732 = irr2.A00;
                        String strA082 = AbstractC480029j.A08(c120955my9, 2132026393);
                        C24750yX.A0G(anonymousClass4732, 0);
                        C1BN.A0A();
                        return IRR.A07(c120955my9, irr2, C18O.A0l(C1CO.A03(), strA082, 1225826658901426603L), list3);
                    }
                    if (iOrdinal2 != 3) {
                        if (iOrdinal2 != 4) {
                            throw C18N.A16();
                        }
                        IRR irr3 = (IRR) this.A02;
                        long j12 = IRR.A05;
                        if (irr3.A02.A03 == null && irr3.A04) {
                            return null;
                        }
                        return IRR.A06(c120955my9, (C2JG) this.A00, irr3);
                    }
                    IRR irr4 = (IRR) this.A02;
                    long j13 = IRR.A05;
                    List list4 = irr4.A02.A05;
                    if (list4 == null && irr4.A04) {
                        return null;
                    }
                    AnonymousClass473 anonymousClass4733 = irr4.A00;
                    String strA083 = AbstractC480029j.A08(c120955my9, 2132026394);
                    C24750yX.A0G(anonymousClass4733, 0);
                    C1BN.A0A();
                    return IRR.A07(c120955my9, irr4, C18O.A0l(C1CO.A03(), strA083, 1225826658901557677L), list4);
                }
                IRR irr5 = (IRR) this.A02;
                long j14 = IRR.A05;
                if (irr5.A02.A00 == null && irr5.A04) {
                    return null;
                }
                C2JG c2jg = (C2JG) this.A01;
                long jA06 = AbstractC22357AkI.A06();
                C29X c29xA005 = C61682qx.A00(null, C0RG.A0G, 0, jA06);
                C41681s6 c41681s611 = c120955my9.A00;
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s611);
                J9X j9x = irr5.A02.A00;
                if (j9x == null || j9x.A01 != zA0Q5) {
                    AnonymousClass473 anonymousClass4734 = irr5.A00;
                    String strA084 = AbstractC480029j.A08(c2h4A0V7, 2132026395);
                    C24750yX.A0G(anonymousClass4734, 0);
                    C1BN.A0A();
                    strA0l = C18O.A0l(C1CO.A03(), strA084, 1225826658901361066L);
                } else {
                    AnonymousClass473 anonymousClass4735 = irr5.A00;
                    String strA085 = AbstractC480029j.A08(c2h4A0V7, 2132026396);
                    C24750yX.A0G(anonymousClass4735, 0);
                    C1BN.A0A();
                    strA0l = C18O.A0l(C1CO.A03(), strA085, 1225826658901688750L);
                }
                c2h4A0V7.A00(IRR.A09(strA0l));
                if (j9x != null) {
                    String str20 = j9x.A00;
                    EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0a;
                    EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2Q;
                    int i8 = AbstractC165627oS.A1Y(c2jg) ? 3 : 0;
                    long j15 = IRR.A05;
                    C39688ItG c39688ItG = new C39688ItG(j15, j15);
                    EnumC49692Gu enumC49692Gu = EnumC49692Gu.A04;
                    Integer num15 = C0RG.A0j;
                    C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC22362AkN.A0b(null, enumC49692Gu, num15, 0), C0RG.A0Y, new C43986Kod(irr5, 40));
                    EnumC65342xb enumC65342xb2 = EnumC65342xb.TEXT_START;
                    c2h4A0V7.A00(new IQY(null, c29xA0Y2, enumC65342xb2, null, enumC40033Iyx2, enumC40028Iys2, c39688ItG, str20, null, null, null, i8, 0, false));
                    c1gbA0Y = new IQY(null, AbstractC22360AkL.A0W(AbstractC22362AkN.A0K(C61692qy.A01(AbstractC22362AkN.A0b(null, enumC49692Gu, num15, 0), C0RG.A01, Boolean.valueOf(zA0Q5), 2), 4.0d, 0), new C43986Kod(c2jg, 42), 2), enumC65342xb2, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0A, new C39688ItG(j15, j15), AbstractC165627oS.A1Y(c2jg) ? AbstractC480029j.A08(c2h4A0V7, 2132026398) : AbstractC480029j.A08(c2h4A0V7, 2132026397), null, null, null, 0, 0, false);
                } else {
                    C29X c29xA0T = AbstractC22360AkL.A0T(null, 0, jA06);
                    C41681s6 c41681s612 = c2h4A0V7.A00;
                    C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s612);
                    Integer num16 = C0RG.A00;
                    long jA03 = AbstractC165617oR.A03();
                    C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA03);
                    long jA0G = AbstractC165627oS.A0G();
                    C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA0G);
                    Float fValueOf = Float.valueOf(100.0f);
                    long jA05 = AbstractC165617oR.A05();
                    C29X c29x = new C29X(null, null);
                    Integer num17 = C0RG.A0A;
                    c2h4A0V8.A00(new IQJ(c29x.A00(C61682qx.A00(null, num17, 0, jA05)), c2h6A0f, null, c2h6A0f2, null, fValueOf, null, num16, 0));
                    c2h4A0V8.A00(new IQJ(new C29X(null, null).A00(C61682qx.A00(null, num17, 0, jA05)), AbstractC22352AkD.A0f(jA03), null, AbstractC22352AkD.A0f(jA0G), null, fValueOf, null, num16, 0));
                    c1gbA0Y = AbstractC165607oQ.A0Y(new IQJ(new C29X(null, null).A00(C61682qx.A00(null, num17, 0, jA05)), AbstractC22352AkD.A0f(jA03), null, AbstractC22352AkD.A0f(jA0G), null, Float.valueOf(80.0f), null, num16, 0), c41681s612, c2h4A0V8, c29xA0T);
                }
                return AbstractC165607oQ.A0Y(c1gbA0Y, c41681s611, c2h4A0V7, c29xA005);
            case 45:
                C120955my c120955my10 = (C120955my) obj;
                C0BU c0bu5 = (C0BU) obj2;
                boolean zA0Q6 = C24750yX.A0Q(0, c120955my10, c0bu5);
                Object obj10 = this.A02;
                C39585Irb c39585Irb = (C39585Irb) c0bu5.A01;
                int i9 = c0bu5.A00;
                int iA02 = AbstractC22352AkD.A02(this.A01);
                Object obj11 = this.A00;
                long j16 = IRR.A05;
                Integer num18 = C0RG.A01;
                Integer num19 = C0RG.A00;
                Integer num20 = C0RG.A0C;
                KKZ kkz = new KKZ(num18, num19, num20);
                EnumC49622Gn enumC49622Gn3 = EnumC49622Gn.FLEX_START;
                C41681s6 c41681s613 = c120955my10.A00;
                C2H4 c2h4A0V9 = AbstractC165627oS.A0V(c41681s613);
                InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(c39585Irb.A01, null);
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i9 == 0 ? 18.0d : 4.0d);
                long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(i9 == iA02 + (-1) ? 18.0d : 4.0d);
                C37262Hm3 c37262Hm3 = new C37262Hm3(AbstractC165617oR.A02(c2h4A0V9, jDoubleToRawLongBits2), AbstractC165617oR.A02(c2h4A0V9, jDoubleToRawLongBits3), AbstractC165617oR.A02(c2h4A0V9, jDoubleToRawLongBits2), AbstractC165617oR.A02(c2h4A0V9, jDoubleToRawLongBits3));
                C29Y c29y11 = C29X.A02;
                if (iA02 == zA0Q6) {
                    long jDoubleToRawLongBits4 = Double.doubleToRawLongBits(320.0d);
                    c29xA00 = C61682qx.A00(null, num20, 0, jDoubleToRawLongBits4);
                    c61682qxA0s = AbstractC165607oQ.A0s(num19, 0, jDoubleToRawLongBits4);
                } else {
                    long jDoubleToRawLongBits5 = Double.doubleToRawLongBits(172.0d);
                    c29xA00 = C61682qx.A00(null, num20, 0, jDoubleToRawLongBits5);
                    c61682qxA0s = AbstractC165607oQ.A0s(num19, 0, jDoubleToRawLongBits5);
                }
                return new C38575IQr(AbstractC22354AkF.A0Z(new IR8(scaleType, interfaceC162197iLA02, null, AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(c29xA00, c61682qxA0s), C0RG.A0Y, new C43987Koe(33, obj11, obj10)), interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, c37262Hm3, null, null, new C43754Kkc(19, c39585Irb, obj10), null, new C43754Kkc(20, c39585Irb, obj10), null, MapboxConstants.ANIMATION_DURATION_SHORT, AbstractC165627oS.A0E(), zA0Q6, false), c41681s613, c2h4A0V9, null, enumC49622Gn3), c29y11, kkz, C29651Dw6.A00, null);
            case 46:
                C39461IpQ c39461IpQ = (C39461IpQ) obj2;
                C24750yX.A0G(c39461IpQ, 1);
                JPF jpf = (JPF) this.A00;
                if (jpf.A00 == null) {
                    jpf.A00 = c39461IpQ;
                }
                CQB cqb = ((IRW) this.A02).A01;
                C24750yX.A0G(cqb, 0);
                C39461IpQ c39461IpQ2 = jpf.A00;
                if (c39461IpQ2 != null) {
                    c39461IpQ2.A04(cqb);
                }
                c39461IpQ.setKeepScreenOn(true);
                J9K j9k = (J9K) this.A01;
                if (j9k != null) {
                    float fMin = Math.min(Math.max((j9k.A00 - 0.17f) / 0.83f, 0.0f), 1.0f);
                    LinkedList linkedList = c39461IpQ.A0S;
                    if (linkedList.size() >= c39461IpQ.A0F) {
                        c39461IpQ.A05 -= C18N.A00(AbstractC12100Xa.A0W(linkedList));
                        linkedList.removeLast();
                    }
                    linkedList.addFirst(Float.valueOf(fMin));
                    float f3 = c39461IpQ.A05 + fMin;
                    c39461IpQ.A05 = f3;
                    c39461IpQ.A0E = Math.max(fMin - Math.min(Math.max(f3 / linkedList.size(), 0.0f), 1.0f), 0.0f);
                    c39461IpQ.A04 = fMin;
                    c39461IpQ.invalidate();
                }
                return new C2K7(new C43754Kkc(44, jpf, c39461IpQ));
            case 47:
                C24750yX.A0I(obj, obj2);
                C38477IMw c38477IMw = (C38477IMw) this.A02;
                c38477IMw.A03.invoke(obj, ((JAC) this.A00).A03 ? new C43764Kkm(49, this.A01, obj2, c38477IMw) : null);
                return C0Es.A00;
        }
    }
}
