package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.modularsync.manager.impl.MessengerMsysBasedMDCoreSyncManagerImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.api.model.Note;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.gif.event.GifImpressionEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedGifClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedStickerClickEvent;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AsN */
/* loaded from: classes6.dex */
public final class C22829AsN extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1018$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22829AsN(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f1018$t = i2;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = i;
    }

    private final void A00() {
        ContentAppAttribution contentAppAttribution;
        C26940Cm3 c26940Cm3 = ((C24790BlT) this.A03).A04;
        InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) this.A02;
        int i = this.A00;
        InterfaceC146816tC interfaceC146816tC = (InterfaceC146816tC) this.A01;
        AbstractC93754aD.A1K(interfaceC30059E6w, interfaceC146816tC);
        C25691C4m c25691C4m = c26940Cm3.A00;
        if (c25691C4m.A0G) {
            return;
        }
        String str = null;
        if (c25691C4m.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        User user = c25691C4m.A0A;
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        GFE.A00(user.A17, i);
        MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w;
        COS cos = COS.A0H;
        String str2 = messengerExternalMediaResource.A04;
        C24750yX.A0C(str2);
        MediaResource mediaResource = messengerExternalMediaResource.A02;
        if (mediaResource != null && (contentAppAttribution = mediaResource.A0J) != null) {
            str = contentAppAttribution.A06;
        }
        SuggestedGifClickEvent suggestedGifClickEvent = new SuggestedGifClickEvent();
        suggestedGifClickEvent.A01 = messengerExternalMediaResource;
        suggestedGifClickEvent.A00 = cos;
        suggestedGifClickEvent.A02 = str2;
        suggestedGifClickEvent.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC146816tC.ARd(suggestedGifClickEvent);
    }

    private final void A01() {
        C26940Cm3 c26940Cm3 = ((C24790BlT) this.A03).A04;
        Sticker sticker = (Sticker) this.A02;
        int i = this.A00;
        InterfaceC146816tC interfaceC146816tC = (InterfaceC146816tC) this.A01;
        AbstractC93754aD.A1K(sticker, interfaceC146816tC);
        C25691C4m c25691C4m = c26940Cm3.A00;
        if (c25691C4m.A0G) {
            return;
        }
        if (c25691C4m.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        User user = c25691C4m.A0A;
        if (user == null) {
            throw AnonymousClass001.A0O();
        }
        GFE.A00(user.A17, i);
        COR cor = COR.A04;
        SuggestedStickerClickEvent suggestedStickerClickEvent = new SuggestedStickerClickEvent();
        suggestedStickerClickEvent.A00 = sticker;
        suggestedStickerClickEvent.A01 = cor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC146816tC.ARd(suggestedStickerClickEvent);
    }

    private final void A02() {
        String str;
        C81433qH c81433qH = (C81433qH) this.A01;
        C24649BjC c24649BjC = (C24649BjC) this.A03;
        BS3 bs3 = c24649BjC.A03;
        EnumC131656Hr enumC131656Hr = bs3.A02;
        EnumC56827SXp enumC56827SXp = bs3.A03;
        boolean z = bs3.A0A;
        Note note = c24649BjC.A02;
        long j = note.A05;
        long jA00 = BS3.A00(bs3);
        long j2 = note.A07;
        EnumC53342Zk enumC53342ZkA01 = bs3.A01();
        boolean z2 = bs3.A09;
        int i = this.A00;
        C24750yX.A0G(enumC131656Hr, 0);
        C2KL c2kl = C2KL.LONG_PRESS;
        C2KN c2knA05 = AbstractC22354AkF.A05(z ? 1 : 0);
        C2KO c2ko = C2KO.A05;
        C2KS c2ks = C2KS.A06;
        C81433qH.A01(EnumC81693qi.A1o, enumC131656Hr, c2knA05, c2ko, enumC56827SXp, c81433qH.A07(enumC53342ZkA01, false), c2ks, null, c2kl, c81433qH, null, Integer.valueOf(i), Long.valueOf(j), null, jA00, j2, 0L, z2);
        C27046Cnx c27046Cnx = c24649BjC.A04;
        if (c27046Cnx != null) {
            BT1 bt1 = (BT1) this.A02;
            C24750yX.A0G(bt1, 0);
            C27753D2o c27753D2o = (C27753D2o) AbstractC272018e.A05(82798);
            B55 b55 = c27046Cnx.A00;
            Context context = b55.A01;
            if (context == null) {
                str = "context";
            } else {
                FbUserSession fbUserSession = b55.A05;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C0X0 c0x0A0C = AbstractC22355AkG.A0C(b55);
                    MigColorScheme migColorScheme = b55.A09;
                    if (migColorScheme == null) {
                        str = "colorScheme";
                    } else {
                        Note note2 = b55.A0A;
                        if (note2 == null) {
                            str = "note";
                        } else {
                            BS3 bs32 = b55.A0C;
                            if (bs32 != null) {
                                C18O.A1K(context, 0, fbUserSession);
                                C35515Gte c35515Gte = new C35515Gte(context, fbUserSession, bt1, note2, bs32, c27753D2o, i);
                                C32799FcA c32799FcA = new C32799FcA();
                                c32799FcA.A01 = c0x0A0C;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c32799FcA.A04 = migColorScheme;
                                ImmutableList.Builder builder = ImmutableList.builder();
                                builder.add((Object) new C28207DQf(EnumC34131dQ.A4F, c27753D2o, C18N.A0t(context, 2132027365), 76));
                                D5Q d5qA00 = D5Q.A00(c32799FcA, c35515Gte, AbstractC22358AkJ.A0r(builder, new C28207DQf(EnumC34131dQ.A4E, c27753D2o, C18N.A0t(context, 2132027363), 77)));
                                c27753D2o.A00 = d5qA00;
                                d5qA00.A03();
                                return;
                            }
                            str = "consumptionViewDataModel";
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    private final void A03() {
        MessengerExternalMediaResource messengerExternalMediaResource;
        InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) this.A02;
        COS cos = (COS) this.A03;
        int i = this.A00;
        C4H5 c4h5 = (C4H5) this.A01;
        if (!(interfaceC30059E6w instanceof MessengerExternalMediaResource) || (messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w) == null) {
            return;
        }
        String str = messengerExternalMediaResource.A04;
        C24750yX.A0C(str);
        C24750yX.A0G(cos, 2);
        GifImpressionEvent gifImpressionEvent = new GifImpressionEvent();
        gifImpressionEvent.A02 = messengerExternalMediaResource;
        gifImpressionEvent.A00 = i;
        gifImpressionEvent.A01 = cos;
        gifImpressionEvent.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(gifImpressionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x040a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        Uri uri;
        Uri uri2;
        switch (this.f1018$t) {
            case 0:
                C40708JPb c40708JPb = (C40708JPb) obj;
                C24750yX.A0G(c40708JPb, 0);
                boolean z2 = c40708JPb.A01;
                C118825ig c118825ig = (C118825ig) this.A01;
                AbstractC36708Hbw abstractC36708Hbw = AbstractC42032JuC.A01(c118825ig).A01;
                C24750yX.A0C(abstractC36708Hbw);
                abstractC36708Hbw.A06(c118825ig, new RunnableC28843Dhg(abstractC36708Hbw, c118825ig, this.A00, z2));
                ((AbstractC41993JtO) (z2 ? this.A03 : this.A02)).A06();
                return null;
            case 1:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                AbstractC36759Hcp.A01((JAW) this.A02, c49412Fr, C29755Dxo.A00);
                BtZ btZ = (BtZ) this.A03;
                try {
                    AbstractC22353AkE.A1R(c49412Fr, "scrollbarEnabled");
                    AbstractC22355AkG.A1U(c49412Fr, btZ, new Object[]{false}, 26);
                    c49412Fr.A00 = null;
                    try {
                        AbstractC22353AkE.A1R(c49412Fr, "overScrollMode");
                        c49412Fr.A01(Integer.valueOf(btZ.A00), 1, C29080Dmp.A00);
                        c49412Fr.A00 = null;
                        try {
                            AbstractC22353AkE.A1R(c49412Fr, "horizontalFadingEdgeEnabled");
                            c49412Fr.A01(Boolean.valueOf(btZ.A05), false, C29081Dmq.A00);
                            c49412Fr.A00 = null;
                            int i = this.A00;
                            try {
                                AbstractC22353AkE.A1R(c49412Fr, "scrollbarFadingEnabled");
                                c49412Fr.A01(Integer.valueOf(i), 0, C29082Dmr.A00);
                                c49412Fr.A00 = null;
                                C2JG c2jg = (C2JG) this.A01;
                                try {
                                    AbstractC22353AkE.A1R(c49412Fr, "scrollPosition");
                                    c49412Fr.A01(c2jg.A00(), null, C43351Kdz.A00);
                                    c49412Fr.A00 = null;
                                    try {
                                        AbstractC22353AkE.A1R(c49412Fr, "onScrollStateChange");
                                        c49412Fr.A01(btZ.A04, null, C29083Dms.A00);
                                        c49412Fr.A00 = null;
                                        try {
                                            AbstractC22353AkE.A1R(c49412Fr, "scrollStateListener");
                                            c49412Fr.A01(btZ.A03, null, C43352Ke0.A00);
                                            c49412Fr.A00 = null;
                                            try {
                                                AbstractC22353AkE.A1R(c49412Fr, "eventsController");
                                                AbstractC22355AkG.A1U(c49412Fr, btZ, new Object[]{btZ.A02}, 27);
                                                break;
                                            } finally {
                                            }
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            case 2:
                C49412Fr c49412Fr2 = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr2, 0);
                AbstractC36759Hcp.A01((JAW) this.A02, c49412Fr2, C29756Dxp.A00);
                C22828AsM c22828AsM = (C22828AsM) this.A03;
                try {
                    AbstractC22353AkE.A1R(c49412Fr2, "onScrollStateChange");
                    c49412Fr2.A01(c22828AsM.A02, null, C43353Ke1.A00);
                    c49412Fr2.A00 = null;
                    C2JG c2jg2 = (C2JG) this.A01;
                    try {
                        AbstractC22353AkE.A1R(c49412Fr2, "scrollPosition");
                        c49412Fr2.A01(c2jg2.A00(), null, C43354Ke2.A00);
                        c49412Fr2.A00 = null;
                        try {
                            AbstractC22353AkE.A1R(c49412Fr2, "nestedScrollingEnabled");
                            c49412Fr2.A01(Boolean.valueOf(c22828AsM.A07), false, C29085Dmu.A00);
                            c49412Fr2.A00 = null;
                            try {
                                AbstractC22353AkE.A1R(c49412Fr2, "verticalFadingEdgeEnabled");
                                c49412Fr2.A01(Boolean.valueOf(c22828AsM.A0A), false, C29086Dmv.A00);
                                c49412Fr2.A00 = null;
                                try {
                                    AbstractC22353AkE.A1R(c49412Fr2, "scrollbarFadingEnabled");
                                    c49412Fr2.A01(Boolean.valueOf(c22828AsM.A09), false, C29087Dmw.A00);
                                    c49412Fr2.A00 = null;
                                    int i2 = this.A00;
                                    try {
                                        AbstractC22353AkE.A1R(c49412Fr2, "fadingEdgeLengthPx");
                                        c49412Fr2.A01(Integer.valueOf(i2), 0, C29088Dmx.A00);
                                        c49412Fr2.A00 = null;
                                        try {
                                            AbstractC22353AkE.A1R(c49412Fr2, "fadingEdgeColor");
                                            c49412Fr2.A01(null, null, C29089Dmy.A00);
                                            c49412Fr2.A00 = null;
                                            try {
                                                AbstractC22353AkE.A1R(c49412Fr2, "scrollbarEnabled");
                                                AbstractC22355AkG.A1U(c49412Fr2, c22828AsM, new Object[]{Boolean.valueOf(c22828AsM.A08)}, 32);
                                                c49412Fr2.A00 = null;
                                                try {
                                                    AbstractC22353AkE.A1R(c49412Fr2, "onScrollChange");
                                                    AbstractC22355AkG.A1U(c49412Fr2, c22828AsM, new Object[]{c22828AsM.A05}, 29);
                                                    c49412Fr2.A00 = null;
                                                    try {
                                                        AbstractC22353AkE.A1R(c49412Fr2, "onInterceptTouch");
                                                        AbstractC22355AkG.A1U(c49412Fr2, c22828AsM, new Object[]{c22828AsM.A04}, 30);
                                                        c49412Fr2.A00 = null;
                                                        try {
                                                            AbstractC22353AkE.A1R(c49412Fr2, "overScrollMode");
                                                            Integer numValueOf = Integer.valueOf(c22828AsM.A00);
                                                            c49412Fr2.A01(numValueOf, numValueOf, C29084Dmt.A00);
                                                            c49412Fr2.A00 = null;
                                                            try {
                                                                AbstractC22353AkE.A1R(c49412Fr2, "eventsController");
                                                                AbstractC22355AkG.A1U(c49412Fr2, c22828AsM, new Object[]{c22828AsM.A03}, 31);
                                                                break;
                                                            } finally {
                                                            }
                                                        } finally {
                                                        }
                                                    } finally {
                                                    }
                                                } finally {
                                                }
                                            } finally {
                                            }
                                        } finally {
                                        }
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            case 3:
                C0BU c0bu = (C0BU) obj;
                C24750yX.A0G(c0bu, 0);
                AbstractC26073CQq abstractC26073CQq = (AbstractC26073CQq) c0bu.A01;
                boolean z3 = abstractC26073CQq instanceof C0G;
                C23924BRb c23924BRb = z3 ? ((C0G) abstractC26073CQq).A00 : null;
                BST bst = (BST) this.A02;
                if (bst.A06) {
                    z = c0bu.A00 == bst.A00;
                }
                C41769JnE c41769JnE = z3 ? ((C0G) abstractC26073CQq).A01 : new C41769JnE(null, null, null, null, false, true, false, false);
                C41769JnE c41769JnE2 = new C41769JnE(c41769JnE.A01, c41769JnE.A02, c41769JnE.A03, c41769JnE.A00, z, c41769JnE.A05, c41769JnE.A07, c41769JnE.A06);
                C24574Bhz c24574Bhz = (C24574Bhz) this.A03;
                String str = c41769JnE2.A01;
                if (str != null && (uri2 = Uri.parse(str)) != null) {
                    C1075053c.A02().CiJ(uri2, null, null, "AI_BOT_PREVIEW_PREFETCH");
                }
                String str2 = c41769JnE2.A02;
                if (str2 != null && (uri = Uri.parse(str2)) != null) {
                    C1075053c.A02().CiJ(uri, null, null, "AI_BOT_PREVIEW_PREFETCH");
                }
                C29X c29x = (C29X) this.A01;
                MigColorScheme migColorScheme = c24574Bhz.A02;
                int i3 = this.A00;
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = c24574Bhz.A01;
                return new C25127Bqu(c29x, c23924BRb, migColorScheme, c41769JnE2, AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel, 31), c24574Bhz.A04, c24574Bhz.A03, AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel, 32), AbstractC22352AkD.A0w(aiBotImmersivePreviewTabViewModel, 33), new L8D(39, c0bu, c23924BRb, c24574Bhz), new L8D(40, c0bu, c23924BRb, c24574Bhz), i3, AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel));
            case 4:
                InterfaceC60136UAa interfaceC60136UAa = (InterfaceC60136UAa) obj;
                C24750yX.A0G(interfaceC60136UAa, 0);
                return new MessengerMsysBasedMDCoreSyncManagerImpl(interfaceC60136UAa, ((MDCoreSyncConfig) this.A03).A04, (U6v) this.A01, (C57187SiI) this.A02, this.A00);
            case 5:
                AbstractC22353AkE.A1N((C2JG) this.A02, this.A00);
                ((C24944Bnx) this.A03).A00.invoke(this.A01);
                break;
            case 6:
                A00();
                break;
            case 7:
                A01();
                break;
            case 8:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                BtY btY = (BtY) this.A03;
                c49412FrA0g.A02(new E48(this.A00, 4, this.A02, btY, this.A01), new Object[]{btY.A04, Integer.valueOf(btY.A01), Long.valueOf(btY.A02), C18N.A0g(), Boolean.valueOf(btY.A05)});
                break;
            case 9:
                C81433qH c81433qH = (C81433qH) this.A01;
                C24649BjC c24649BjC = (C24649BjC) this.A03;
                BS3 bs3 = c24649BjC.A03;
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                boolean z4 = bs3.A0A;
                Note note = c24649BjC.A02;
                long j = note.A05;
                long jA00 = BS3.A00(bs3);
                long j2 = note.A07;
                EnumC53342Zk enumC53342ZkA01 = bs3.A01();
                boolean z5 = bs3.A09;
                int i4 = this.A00;
                C24750yX.A0G(enumC131656Hr, 0);
                C81433qH.A02(EnumC81693qi.A1o, enumC131656Hr, AbstractC22354AkF.A05(z4 ? 1 : 0), C2KO.A05, enumC56827SXp, c81433qH.A07(enumC53342ZkA01, false), C2KS.A06, c81433qH, Integer.valueOf(i4), Long.valueOf(j), jA00, j2, z5);
                C27046Cnx c27046Cnx = c24649BjC.A04;
                if (c27046Cnx != null) {
                    BT1 bt1 = (BT1) this.A02;
                    C24750yX.A0G(bt1, 0);
                    B55 b55 = c27046Cnx.A00;
                    C27332Csq c27332Csq = b55.A0H;
                    if (c27332Csq != null) {
                        C137236bs c137236bs = c27332Csq.A05;
                        AbstractC167517se.A02(c137236bs, ClearTextEvent.A00);
                        AbstractC167517se.A02(c137236bs, C7VS.A00(bt1.A01));
                        C27186CqH c27186CqH = (C27186CqH) b55.A0Y.getValue();
                        if (c27186CqH != null) {
                            c27186CqH.A01 = Boolean.valueOf(AnonymousClass001.A1T(c27186CqH.A01));
                            break;
                        }
                    } else {
                        C24750yX.A0O("replyComposerController");
                        throw C0RU.createAndThrow();
                    }
                }
                break;
            case 10:
                A02();
                break;
            case 11:
                C24847BmO c24847BmO = (C24847BmO) this.A03;
                C41792Jnf c41792Jnf = c24847BmO.A03;
                boolean zA1T = c24847BmO.A05.A1T();
                Sticker sticker = (Sticker) this.A02;
                List list = c24847BmO.A0C;
                c41792Jnf.A03(sticker, c24847BmO.A0B, "AVATAR_STICKER", list.size(), list.size(), this.A00, zA1T, ((C22641Ap3) this.A01).A09);
                break;
            case 12:
                C89744Gn c89744Gn = (C89744Gn) this.A03;
                InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) this.A02;
                C27061CoC c27061CoC = new C27061CoC();
                c27061CoC.A00 = interfaceC30059E6w;
                c89744Gn.A00(c27061CoC);
                break;
            case 13:
                A03();
                break;
            case 14:
                C71W c71w = ((ANC) this.A03).A01;
                Object obj2 = this.A01;
                EnumC113145Sj enumC113145SjA00 = ((C200949g7) ((C9IU) this.A02).A00).A00();
                int i5 = this.A00;
                C24750yX.A0I(obj2, enumC113145SjA00);
                if (AbstractC22353AkE.A1Z(c71w.A00)) {
                    Set set = c71w.A03;
                    if (!set.contains(enumC113145SjA00) && enumC113145SjA00.isAvatarType) {
                        ((C41913Jrc) C273418w.A0D(c71w.A01)).A05(c71w.A02, enumC113145SjA00, c71w.A00, i5);
                        set.add(enumC113145SjA00);
                        break;
                    }
                }
                break;
            case 15:
                ANB anb = (ANB) this.A03;
                View viewA00 = ((C4b5) obj).A00();
                C113955Wf c113955Wf = (C113955Wf) this.A02;
                ANB.A01(viewA00, (InterfaceC1519178w) ((C186418px) c113955Wf.A0G.get(this.A00)).A00, c113955Wf, anb);
                break;
            case 16:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                AN7 an7 = (AN7) this.A03;
                InterfaceC22078AfE interfaceC22078AfE = an7.A01;
                View viewA002 = c4b5A0F.A00();
                C113955Wf c113955Wf2 = (C113955Wf) this.A02;
                C130906Du c130906Du = (C130906Du) this.A01;
                if (!interfaceC22078AfE.Buz(viewA002, c130906Du, c113955Wf2)) {
                    C18960nH.A0G("ThreadShortcutXmaRendererForLegacySidechatsOnly_DEPRECATED_DO_NOT_COPY", AbstractC165647oU.A0a(c130906Du));
                }
                OnXmaCtaClicked.A00(c130906Du, an7.A00, c113955Wf2, Integer.valueOf(this.A00));
                break;
            default:
                View view = (View) this.A02;
                View view2 = (View) this.A01;
                Interpolator interpolator = C23053Aw8.A06;
                view.setAlpha(0.0f);
                view2.setAlpha(1.0f);
                C27530Cwm c27530Cwm = new C27530Cwm();
                ViewPropertyAnimator duration = view.animate().alpha(1.0f).setDuration(500L);
                Interpolator interpolator2 = C23053Aw8.A06;
                c27530Cwm.A01.add(new C27205Cqa(AbstractC061004r.A0C(new ViewPropertyAnimator[]{duration.setInterpolator(interpolator2), view2.animate().alpha(0.0f).setStartDelay(100L).setDuration(500L).setInterpolator(interpolator2)})));
                c27530Cwm.A00();
                C23053Aw8 c23053Aw8 = (C23053Aw8) this.A03;
                c23053Aw8.A00 = this.A00;
                Function1 function1 = c23053Aw8.A05;
                if (function1 != null) {
                    function1.invoke(obj);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
