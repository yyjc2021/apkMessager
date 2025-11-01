package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.common.VideoPlugin;
import com.facebook.video.plugins.subtitle.SubtitlePlugin;
import com.facebook.video.subtitles.views.FbSubtitleView;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.8pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186198pb extends AbstractC1521779z {

    /* renamed from: $t */
    public final int f399$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186198pb(C41681s6 c41681s6) {
        super(false);
        this.f399$t = 11;
        this.A00 = c41681s6;
    }

    public static RichVideoPlayer A00(C186198pb c186198pb) {
        return (RichVideoPlayer) ((C6IB) c186198pb.A00).A0N.get();
    }

    private void A07() {
        InterfaceC22232AiA interfaceC22232AiA;
        RichVideoPlayer richVideoPlayerA00 = A00(this);
        if (richVideoPlayerA00 == null || (interfaceC22232AiA = richVideoPlayerA00.A07) == null) {
            return;
        }
        HWV hwvA0G = richVideoPlayerA00.A0G();
        int iBND = richVideoPlayerA00.BND();
        C6IQ c6iq = new C6IQ();
        c6iq.A00 = iBND;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List list = hwvA0G.A07;
        C24750yX.A0G(list, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
        interfaceC22232AiA.CXI(c6iq);
    }

    @Override // p000X.HVH
    public Class A05() {
        switch (this.f399$t) {
            case 0:
            case 2:
                return AbstractC138556eG.class;
            case 1:
            case 13:
            case 23:
            case 32:
            default:
                return C6IN.class;
            case 3:
                return C89B.class;
            case 4:
            case 14:
                return AbstractC131736Ib.class;
            case 5:
            case 22:
                return C6IT.class;
            case 6:
            case 17:
                return C6IF.class;
            case 7:
                return C6JU.class;
            case 8:
                return C6JX.class;
            case 9:
                return C6JW.class;
            case 10:
            case 30:
                return C6IV.class;
            case 11:
                return C9VF.class;
            case 12:
                return C6IL.class;
            case 15:
                return C6ID.class;
            case 16:
                return C6IE.class;
            case 18:
                return C6IG.class;
            case 19:
                return C6IH.class;
            case 20:
                return C6II.class;
            case 21:
                return C6IK.class;
            case 24:
                return C6IU.class;
            case 25:
                return C6IR.class;
            case 26:
                return C6IO.class;
            case 27:
                return C6IP.class;
            case 28:
                return C6IQ.class;
            case 29:
                return C6IS.class;
            case 31:
                return C9V9.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC131956Iy.class;
            case 34:
                return C131926Iv.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return C6J0.class;
            case 36:
                return AbstractC131936Iw.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return C131946Ix.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC138436e2.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC138446e3.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return C138416e0.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return C138406dz.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C138386dx.class;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return C138396dy.class;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:337:0x05e5  */
    @Override // p000X.HVH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) throws Throwable {
        VideoPlugin videoPlugin;
        String strBNI;
        int i;
        InterfaceC22232AiA interfaceC22232AiA;
        HWV hwv;
        AbstractC39108Igg abstractC39108Igg;
        C6J9 c6j9;
        C6J9 c6j92;
        RichVideoPlayer richVideoPlayer;
        InterfaceC22232AiA interfaceC22232AiA2;
        L6Q l6qB5z;
        InterfaceC22232AiA interfaceC22232AiA3;
        InterfaceC22232AiA interfaceC22232AiA4;
        InterfaceC22232AiA interfaceC22232AiA5;
        C167327sI c167327sI;
        float f;
        EnumC105054wK enumC105054wK;
        C6J9 c6j9A0d;
        switch (this.f399$t) {
            case 1:
                C138596eN c138596eN = (C138596eN) this.A00;
                if (((AbstractC36482HUz) c138596eN).A08 != null) {
                    C138596eN.A00(c138596eN);
                    return;
                }
                return;
            case 2:
            case 9:
            case 20:
            default:
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            case 3:
                if (((C89A) this.A00).A00 != null) {
                    throw AnonymousClass001.A0R("getNextAudioLang");
                }
                return;
            case 4:
                throw AnonymousClass001.A0R("getState");
            case 5:
                C6IT c6it = (C6IT) interfaceC21871Abq;
                C24750yX.A0G(c6it, 0);
                c167327sI = ((C89A) this.A00).A00;
                f = c6it.A01 ? 0.0f : 1.0f;
                if (c167327sI != null) {
                    enumC105054wK = c6it.A00;
                    c167327sI.A1I(enumC105054wK, f);
                    return;
                }
                return;
            case 6:
                C6IF c6if = (C6IF) interfaceC21871Abq;
                C24750yX.A0G(c6if, 0);
                C167327sI c167327sI2 = ((C89A) this.A00).A00;
                if (c167327sI2 != null) {
                    c167327sI2.Cgd(c6if.A00);
                    return;
                }
                return;
            case 7:
                C6JU c6ju = (C6JU) interfaceC21871Abq;
                C24750yX.A0G(c6ju, 0);
                C89A c89a = (C89A) this.A00;
                C167327sI c167327sI3 = c89a.A00;
                if (c167327sI3 != null) {
                    if (!c167327sI3.A1Q() || c167327sI3.A04 == null) {
                        C167207rt c167207rt = c89a.A02;
                        C167227rv c167227rvA07 = c89a.A03.A07(c167207rt.A00, c167207rt.A01);
                        C24750yX.A0G(c167227rvA07, 0);
                        if (c167327sI3.A22.get() == PlayerOrigin.A0m) {
                            C167327sI.A0L(c167227rvA07.A0E, c167227rvA07.A0G, null, c167227rvA07.A0H, c167327sI3, c167227rvA07.A09, c167227rvA07.A05(), c167227rvA07.A0L, c167227rvA07.A0h, c167227rvA07.A0c, false, false);
                        }
                        ViewGroup viewGroupA03 = c167227rvA07.A03();
                        C6J9 c6j93 = c167227rvA07.A0L;
                        InterfaceC162837jT interfaceC162837jT = (InterfaceC162837jT) c167227rvA07.A05.get();
                        if (viewGroupA03 == null || c6j93 == null) {
                            C6G0 c6g0 = c167327sI3.A1Q;
                            String string = EnumC51000OiK.A08.toString();
                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("bindVideoState failed with grootVideoContainer %s, richVideoPlayerParams %s", AbstractC18990nK.A00(viewGroupA03), AbstractC18990nK.A00(c6j93));
                            C24750yX.A0C(strLocaleSafe);
                            c6g0.A05(string, strLocaleSafe, c6j93 != null ? c6j93.A03() : null);
                        } else {
                            if (c167327sI3.A1Q()) {
                                C18960nH.A0F("FbGrootPlayer", "Player already bound during preparation");
                            } else {
                                c167327sI3.A1M(c6j93);
                            }
                            C1CI c1ci = c167327sI3.A0s;
                            if (c1ci.A0A()) {
                                C167327sI.A0I(viewGroupA03, EnumC1736588z.A03, c167327sI3, null, null, null);
                            } else {
                                c1ci.A04(new AUQ(viewGroupA03, c167327sI3, interfaceC162837jT));
                            }
                            if (C6I3.A0Q == c167327sI3.B6N()) {
                                c167327sI3.A0p.post(new AT7(c167327sI3, c89a));
                            }
                        }
                    }
                    int i2 = c6ju.A00;
                    if (i2 != -1 && !c167327sI3.A1T()) {
                        c167327sI3.Cub(c6ju.A01, i2);
                    }
                    c167327sI3.ChJ(c6ju.A01);
                    return;
                }
                return;
            case 8:
                C6JX c6jx = (C6JX) interfaceC21871Abq;
                C24750yX.A0G(c6jx, 0);
                C167327sI c167327sI4 = ((C89A) this.A00).A00;
                if (c167327sI4 != null) {
                    String str = c6jx.A00;
                    InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI4);
                    if (interfaceC22337AjyA0a == null || (c6j9A0d = AbstractC165617oR.A0d(c167327sI4)) == null) {
                        return;
                    }
                    int iAhp = interfaceC22337AjyA0a.Ahp();
                    interfaceC22337AjyA0a.Cy5(str);
                    if (c6j9A0d.A04()) {
                        interfaceC22337AjyA0a.D3v(iAhp);
                        return;
                    } else {
                        interfaceC22337AjyA0a.Cud(iAhp);
                        return;
                    }
                }
                return;
            case 10:
                C6IV c6iv = (C6IV) interfaceC21871Abq;
                C24750yX.A0G(c6iv, 0);
                c167327sI = ((C89A) this.A00).A00;
                if (c167327sI != null) {
                    f = c6iv.A00;
                    enumC105054wK = c6iv.A01;
                    c167327sI.A1I(enumC105054wK, f);
                    return;
                }
                return;
            case 11:
                throw AnonymousClass001.A0R("isRemoved");
            case 12:
                throw AnonymousClass001.A0R("previousState");
            case 13:
                C6IN c6in = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in, 0);
                String str2 = c6in.A02;
                boolean zContains = C6IW.A04.contains(c6in.A01);
                C6IW c6iw = (C6IW) this.A00;
                synchronized (c6iw.A01) {
                    if (zContains) {
                        Set set = c6iw.A03;
                        if (!set.contains(str2)) {
                            set.add(str2);
                            for (C191008yy c191008yy : c6iw.A02) {
                                if (str2 != null) {
                                    AbstractC88854Ci abstractC88854Ci = (AbstractC88854Ci) c191008yy.A00.A00.get();
                                    synchronized (abstractC88854Ci.A01) {
                                        abstractC88854Ci.A00 = true;
                                    }
                                }
                            }
                            return;
                        }
                    } else {
                        Set set2 = c6iw.A03;
                        if (set2.contains(str2)) {
                            set2.remove(str2);
                            for (C191008yy c191008yy2 : c6iw.A02) {
                                if (str2 != null) {
                                    AbstractC88854Ci abstractC88854Ci2 = (AbstractC88854Ci) c191008yy2.A00.A00.get();
                                    Object obj = abstractC88854Ci2.A01;
                                    synchronized (obj) {
                                        abstractC88854Ci2.A00 = false;
                                        obj.notifyAll();
                                    }
                                }
                            }
                            return;
                        }
                    }
                    return;
                }
            case 14:
                throw AnonymousClass001.A0R("getState");
            case 15:
                RichVideoPlayer richVideoPlayerA00 = A00(this);
                if (richVideoPlayerA00 != null) {
                    richVideoPlayerA00.A0E = true;
                    if (richVideoPlayerA00.A0F) {
                        return;
                    }
                    richVideoPlayerA00.A0F = true;
                    L6Q l6qB5z2 = richVideoPlayerA00.B5z();
                    if (l6qB5z2 != null) {
                        C6IX c6ixB6L = l6qB5z2.B6L();
                        boolean zA00 = c6ixB6L != null ? c6ixB6L.A00() : false;
                        richVideoPlayerA00.A0H = zA00;
                        if (zA00) {
                            richVideoPlayerA00.Cgd(EnumC105054wK.A0w);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                C6IE c6ie = (C6IE) interfaceC21871Abq;
                C24750yX.A0G(c6ie, 0);
                RichVideoPlayer richVideoPlayerA002 = A00(this);
                if (richVideoPlayerA002 == null || (interfaceC22232AiA5 = richVideoPlayerA002.A07) == null) {
                    return;
                }
                interfaceC22232AiA5.CKH(c6ie.A00);
                return;
            case 17:
                C6IF c6if2 = (C6IF) interfaceC21871Abq;
                C24750yX.A0G(c6if2, 0);
                RichVideoPlayer richVideoPlayer2 = (RichVideoPlayer) ((C6IB) this.A00).A0N.get();
                if (richVideoPlayer2 == null || (interfaceC22232AiA4 = richVideoPlayer2.A07) == null) {
                    return;
                }
                interfaceC22232AiA4.BrY(c6if2.A00);
                return;
            case 18:
                RichVideoPlayer richVideoPlayer3 = (RichVideoPlayer) ((C6IB) this.A00).A0N.get();
                if (richVideoPlayer3 == null || (l6qB5z = richVideoPlayer3.B5z()) == null || !l6qB5z.Bbl() || (interfaceC22232AiA3 = richVideoPlayer3.A07) == null) {
                    return;
                }
                interfaceC22232AiA3.BrZ();
                return;
            case 19:
                C6IH c6ih = (C6IH) interfaceC21871Abq;
                C24750yX.A0G(c6ih, 0);
                C6IB c6ib = (C6IB) this.A00;
                richVideoPlayer = (RichVideoPlayer) c6ib.A0N.get();
                if (richVideoPlayer == null || richVideoPlayer.getParent() == null || richVideoPlayer.A08 == null || c6ih.A01 || !AbstractC879047q.A01(richVideoPlayer.getContext(), true) || !AbstractC40461JFe.A00(richVideoPlayer, c6ib.A02)) {
                    return;
                }
                richVideoPlayer.sendAccessibilityEvent(8);
                return;
            case 21:
                RichVideoPlayer richVideoPlayerA003 = A00(this);
                if (richVideoPlayerA003 == null || (interfaceC22232AiA2 = richVideoPlayerA003.A07) == null) {
                    return;
                }
                interfaceC22232AiA2.C6F();
                return;
            case 22:
                C6IT c6it2 = (C6IT) interfaceC21871Abq;
                C24750yX.A0G(c6it2, 0);
                RichVideoPlayer richVideoPlayerA004 = A00(this);
                if (richVideoPlayerA004 != null) {
                    richVideoPlayerA004.D1c(c6it2.A00, c6it2.A01);
                    return;
                }
                return;
            case 23:
                C6IN c6in2 = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in2, 0);
                richVideoPlayer = (RichVideoPlayer) ((C6IB) this.A00).A0N.get();
                if (richVideoPlayer == null || richVideoPlayer.B5z() == null) {
                    return;
                }
                C02M.A05("RichVideoPlayerSubscriberManager.handlePlayerStateChangedEvent", 1251254138);
                try {
                    C6J9 c6j94 = richVideoPlayer.A08;
                    if (c6j94 != null) {
                        c6j94.A02("GraphQLStoryProps");
                    }
                    C02M.A00(401100461);
                    if (!c6in2.A01.A00()) {
                        return;
                    }
                    richVideoPlayer.sendAccessibilityEvent(8);
                    return;
                } catch (Throwable th) {
                    th = th;
                    i = 350777361;
                    C02M.A00(i);
                    throw th;
                }
            case 24:
                A07();
                return;
            case 25:
                RichVideoPlayer richVideoPlayerA005 = A00(this);
                if (richVideoPlayerA005 == null || (c6j92 = richVideoPlayerA005.A08) == null || richVideoPlayerA005.A0H(AbstractC197849Vg.class) == null) {
                    return;
                }
                richVideoPlayerA005.A0T(AbstractC197849Vg.class);
                richVideoPlayerA005.A0R(new VideoPlugin(AbstractC93734aB.A0B(richVideoPlayerA005)));
                richVideoPlayerA005.A0P(c6j92);
                richVideoPlayerA005.ChJ(EnumC105054wK.A24);
                return;
            case 26:
                RichVideoPlayer richVideoPlayerA006 = A00(this);
                if (richVideoPlayerA006 == null || (hwv = richVideoPlayerA006.A06) == null || (abstractC39108Igg = hwv.A01) == null || (c6j9 = richVideoPlayerA006.A08) == null) {
                    return;
                }
                C24750yX.A0C(richVideoPlayerA006.getContext());
                AbstractC39108Igg.A01(null, abstractC39108Igg, c6j9, false, false);
                AbstractC39108Igg.A02(richVideoPlayerA006, abstractC39108Igg, c6j9, richVideoPlayerA006.A0A, false);
                richVideoPlayerA006.A0Q(c6j9);
                return;
            case 27:
                ((C6IB) this.A00).A0N.get();
                return;
            case 28:
                C6IQ c6iq = (C6IQ) interfaceC21871Abq;
                C24750yX.A0G(c6iq, 0);
                RichVideoPlayer richVideoPlayerA007 = A00(this);
                if (richVideoPlayerA007 == null || (interfaceC22232AiA = richVideoPlayerA007.A07) == null) {
                    return;
                }
                List list = richVideoPlayerA007.A0G().A07;
                C24750yX.A0G(list, 0);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                interfaceC22232AiA.CXI(c6iq);
                return;
            case 29:
                RichVideoPlayer richVideoPlayerA008 = A00(this);
                if (richVideoPlayerA008 != null && richVideoPlayerA008.A0B != null && richVideoPlayerA008.B6L() != null) {
                    throw AnonymousClass001.A0R("videoId");
                }
                return;
            case 30:
                C6IV c6iv2 = (C6IV) interfaceC21871Abq;
                C24750yX.A0G(c6iv2, 0);
                RichVideoPlayer richVideoPlayerA009 = A00(this);
                if (richVideoPlayerA009 != null) {
                    richVideoPlayerA009.A0L(c6iv2.A01, c6iv2.A00);
                    return;
                }
                return;
            case 31:
                throw AnonymousClass001.A0R("state");
            case 32:
                C6IN c6in3 = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in3, 0);
                C138286dl.A00(c6in3.A01, (C138286dl) this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                throw AnonymousClass001.A0R(AbstractC93724aA.A00(1388));
            case 34:
                videoPlugin = (VideoPlugin) this.A00;
                videoPlugin.A0j();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                throw AnonymousClass001.A0R("gravity");
            case 36:
                throw AnonymousClass001.A0R("maxHeight");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C131946Ix c131946Ix = (C131946Ix) interfaceC21871Abq;
                C24750yX.A0G(c131946Ix, 0);
                videoPlugin = (VideoPlugin) this.A00;
                int i3 = c131946Ix.A01;
                int i4 = c131946Ix.A00;
                if (i3 <= 0 || i4 <= 0) {
                    return;
                }
                double d = i3 / i4;
                Object objA05 = AbstractC272018e.A05(66263);
                if (((Boolean) AbstractC272018e.A05(65945)).booleanValue() || objA05 == TriState.YES) {
                    Double dValueOf = Double.valueOf(d);
                    String strA0v = AbstractC165617oR.A0v(videoPlugin);
                    L6R l6r = ((AbstractC36482HUz) videoPlugin).A07;
                    if (l6r == null || (strBNI = l6r.BNI()) == null) {
                        strBNI = "NullRVP";
                    }
                    Object obj2 = ((AbstractC36482HUz) videoPlugin).A07;
                    if (obj2 != null) {
                        double width = ((View) obj2).getHeight() != 0 ? r1.getWidth() / r1.getHeight() : 0.0d;
                        C18960nH.A0O("VideoPlugin", "Updating aspect ratio to [%f] based on setVideoSize. VideoPlugin [%s]. VideoId [%s]. RVP Aspect Ratio. [%f]", dValueOf, strA0v, strBNI, Double.valueOf(width));
                    }
                    videoPlugin.A0j();
                    return;
                }
                videoPlugin.A00 = d;
                videoPlugin.A0j();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (((SubtitlePlugin) this.A00).A05 != null) {
                    throw AnonymousClass001.A0R("textColor");
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (((SubtitlePlugin) this.A00).A05 != null) {
                    throw AnonymousClass001.A0R("textSizeId");
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                SubtitlePlugin subtitlePlugin = (SubtitlePlugin) this.A00;
                subtitlePlugin.A0p();
                C56522SCd c56522SCd = subtitlePlugin.A01;
                if (subtitlePlugin.A08 || subtitlePlugin.A02 == null || c56522SCd == null) {
                    return;
                }
                C273418w.A0G(((C206439qj) C273418w.A0D(subtitlePlugin.A0F)).A00);
                subtitlePlugin.A0s(c56522SCd);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C138406dz c138406dz = (C138406dz) interfaceC21871Abq;
                C24750yX.A0G(c138406dz, 0);
                SubtitlePlugin subtitlePlugin2 = (SubtitlePlugin) this.A00;
                if (AbstractC40460JFd.A00(subtitlePlugin2.A01) && C24750yX.areEqual(subtitlePlugin2.A06, "asr")) {
                    C02M.A05("SubtitlePlugin.handleCaptionOnCueEvent", -735098650);
                    try {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        for (C206429qi c206429qi : c138406dz.A00) {
                            if (sbA0k.length() > 0) {
                                sbA0k.append("\n");
                            }
                            sbA0k.append(c206429qi.A00);
                        }
                        FbSubtitleView fbSubtitleView = subtitlePlugin2.A05;
                        if (fbSubtitleView != null) {
                            fbSubtitleView.A0J(new TC6(C24750yX.A03(sbA0k)));
                            subtitlePlugin2.A0r(C1BN.A02(), true);
                        }
                        C02M.A00(1979359949);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        i = -211063344;
                        C02M.A00(i);
                        throw th;
                    }
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C138386dx c138386dx = (C138386dx) interfaceC21871Abq;
                C24750yX.A0G(c138386dx, 0);
                SubtitlePlugin subtitlePlugin3 = (SubtitlePlugin) this.A00;
                C24750yX.areEqual(subtitlePlugin3.A06, "asr");
                subtitlePlugin3.A0p();
                C40798JSx c40798JSx = c138386dx.A00;
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(subtitlePlugin3.getContext());
                if (c40798JSx != null) {
                    String str3 = c40798JSx.A02;
                    VideoPlayerParams videoPlayerParams = subtitlePlugin3.A02;
                    if (C24750yX.areEqual(str3, videoPlayerParams != null ? videoPlayerParams.A0u : null)) {
                        if (c40798JSx.A03) {
                            subtitlePlugin3.A0o();
                            return;
                        } else {
                            subtitlePlugin3.A0q(fbUserSessionA0G, c40798JSx);
                            return;
                        }
                    }
                }
                subtitlePlugin3.A0q(fbUserSessionA0G, null);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C138396dy c138396dy = (C138396dy) interfaceC21871Abq;
                C24750yX.A0G(c138396dy, 0);
                FbUserSession fbUserSessionA02 = C1BN.A02();
                SubtitlePlugin subtitlePlugin4 = (SubtitlePlugin) this.A00;
                boolean z = c138396dy.A00;
                C24750yX.A0G(fbUserSessionA02, 0);
                if (C273418w.A0K(((A0Y) C273418w.A0D(subtitlePlugin4.A0I)).A00)) {
                    subtitlePlugin4.A0p();
                    subtitlePlugin4.A0r(fbUserSessionA02, z);
                }
                if (!z) {
                    subtitlePlugin4.A0q(fbUserSessionA02, null);
                    return;
                }
                VideoPlayerParams videoPlayerParams2 = subtitlePlugin4.A02;
                if (videoPlayerParams2 != null) {
                    C85303yD c85303yD = subtitlePlugin4.A00;
                    if (c85303yD != null) {
                        c85303yD.cancel(true);
                        subtitlePlugin4.A00 = null;
                    }
                    C41678Jld c41678Jld = (C41678Jld) C273418w.A0D(subtitlePlugin4.A0G);
                    String str4 = videoPlayerParams2.A0u;
                    String str5 = subtitlePlugin4.A06;
                    C56522SCd c56522SCd2 = subtitlePlugin4.A01;
                    InterfaceC44537KyJ interfaceC44537KyJ = subtitlePlugin4.A0Q;
                    Context context = subtitlePlugin4.getContext();
                    if (context == null) {
                        context = FbInjector.A00();
                    }
                    C24750yX.A0F(context);
                    c41678Jld.A01(context, fbUserSessionA02, c56522SCd2, subtitlePlugin4.A0M, interfaceC44537KyJ, str4, str5);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186198pb(Object obj, int i) {
        super(false);
        this.f399$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186198pb(C6IB c6ib, int i) {
        super(false);
        this.f399$t = i;
        this.A00 = c6ib;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186198pb(VideoPlugin videoPlugin, int i) {
        super(false);
        this.f399$t = i;
        this.A00 = videoPlugin;
    }
}
