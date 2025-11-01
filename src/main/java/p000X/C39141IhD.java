package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.gif.AnimatedImagePlayButtonView;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.SeekBarPreviewThumbnailPlugin;
import com.facebook.video.plugins.SeekBarPreviewThumbnailView;
import com.facebook.video.plugins.SoundTogglePlugin;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.IhD */
/* loaded from: classes8.dex */
public final class C39141IhD extends AbstractC1521779z {

    /* renamed from: $t */
    public final int f2269$t;
    public final Object A00;
    public final Object A01;

    @Override // p000X.HVH
    public Class A05() {
        switch (this.f2269$t) {
            case 0:
                return C6IT.class;
            case 1:
            case 5:
            case 6:
            case 9:
            case 15:
            default:
                return C6IN.class;
            case 2:
                return C9VJ.class;
            case 3:
                return AbstractC39109Igh.class;
            case 4:
                return C188898vG.class;
            case 7:
                return C6IH.class;
            case 8:
                return C9VD.class;
            case 10:
                return AbstractC39118Igq.class;
            case 11:
                return C39126Igy.class;
            case 12:
                return C6JU.class;
            case 13:
                return C6JV.class;
            case 14:
                return AbstractC138556eG.class;
            case 16:
                return C6IU.class;
            case 17:
                return C9VC.class;
            case 18:
                return AbstractC39111Igj.class;
            case 19:
                return HWb.class;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:572:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x0511 A[Catch: all -> 0x05ae, TryCatch #7 {all -> 0x05ae, blocks: (B:726:0x04c5, B:728:0x04cc, B:730:0x04d0, B:732:0x04d7, B:734:0x04e4, B:743:0x0509, B:745:0x0511, B:746:0x0524, B:749:0x0539, B:751:0x0541, B:756:0x05a4, B:757:0x05a8, B:753:0x0593, B:754:0x059a, B:755:0x059f, B:735:0x04f8, B:737:0x04fc, B:739:0x0500), top: B:839:0x04c5, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:746:0x0524 A[Catch: all -> 0x05ae, TryCatch #7 {all -> 0x05ae, blocks: (B:726:0x04c5, B:728:0x04cc, B:730:0x04d0, B:732:0x04d7, B:734:0x04e4, B:743:0x0509, B:745:0x0511, B:746:0x0524, B:749:0x0539, B:751:0x0541, B:756:0x05a4, B:757:0x05a8, B:753:0x0593, B:754:0x059a, B:755:0x059f, B:735:0x04f8, B:737:0x04fc, B:739:0x0500), top: B:839:0x04c5, inners: #0 }] */
    @Override // p000X.HVH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) throws Throwable {
        C39229Ijy c39229Ijy;
        String str;
        String string;
        HandlerC37149HjT handlerC37149HjT;
        int i;
        int i2;
        boolean zA1V;
        int iAhp;
        PlayerOrigin playerOriginB6J;
        C6I3 c6i3B6N;
        boolean zIsPlaying;
        AnimatedImagePlayButtonView animatedImagePlayButtonView;
        Integer num;
        C167327sI c167327sIA00;
        FbUserSession fbUserSessionA0H;
        boolean z;
        PlayerOrigin playerOrigin;
        C42015Jtq c42015Jtq;
        int iA03;
        boolean z2;
        C2D2 c2d2;
        int iA032;
        int i3;
        Bitmap bitmap;
        C2D2 c2d2A02;
        int i4;
        switch (this.f2269$t) {
            case 0:
                C39155IhW c39155IhW = (C39155IhW) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                boolean z3 = ((C6IT) interfaceC21871Abq).A01;
                VideoPlayerParams videoPlayerParams = c39155IhW.A02;
                if (videoPlayerParams != null) {
                    if (((AbstractC36482HUz) c39155IhW).A0B) {
                        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39155IhW).A09;
                        if (anonymousClass899 == null) {
                            return;
                        }
                        iAhp = anonymousClass899.A02(((AbstractC36482HUz) c39155IhW).A03, videoPlayerParams.A0u);
                        playerOriginB6J = ((AbstractC36482HUz) c39155IhW).A03;
                        c6i3B6N = c39155IhW.A0M;
                    } else {
                        L6R l6r = ((AbstractC36482HUz) c39155IhW).A07;
                        if (l6r == null) {
                            return;
                        }
                        iAhp = l6r.Ahp();
                        playerOriginB6J = ((AbstractC36482HUz) c39155IhW).A07.B6J();
                        c6i3B6N = ((AbstractC36482HUz) c39155IhW).A07.B6N();
                    }
                    Preconditions.checkNotNull(c6i3B6N);
                    Preconditions.checkNotNull(playerOriginB6J);
                    VideoPlayerParams videoPlayerParams2 = c39155IhW.A02;
                    C18N.A14(c39155IhW.A00).execute(z3 ? new KZO(fbUserSession, c39155IhW, c6i3B6N, playerOriginB6J, videoPlayerParams2, iAhp) : new KZP(fbUserSession, c39155IhW, c6i3B6N, playerOriginB6J, videoPlayerParams2, iAhp));
                    return;
                }
                return;
            case 1:
                C6IX c6ix = HVH.A01(interfaceC21871Abq).A01;
                if (c6ix == C6IX.A08) {
                    ((C81433qH) this.A00).A09(1, ((C24775BlE) this.A01).A02.A09);
                    return;
                } else {
                    if (c6ix == C6IX.A06) {
                        ((C81433qH) this.A00).A0A(((C24775BlE) this.A01).A02.A09, 1);
                        return;
                    }
                    return;
                }
            case 2:
                C9VJ c9vj = (C9VJ) interfaceC21871Abq;
                C24750yX.A0G(c9vj, 0);
                AAR aar = c9vj.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                if (aar != null) {
                    List list = aar.A00;
                    if (!list.isEmpty()) {
                        sbA0k.append("active:");
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            sbA0k.append(ECI.A07(it));
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        }
                    }
                    List list2 = aar.A02;
                    if (!list2.isEmpty()) {
                        if (list2.size() > 5) {
                            AbstractC36438HSt.A1X("unmuted_count:", sbA0k, list2);
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        } else {
                            sbA0k.append("unmuted:");
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                sbA0k.append(ECI.A07(it2));
                                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            }
                        }
                    }
                    List list3 = aar.A01;
                    if (!list3.isEmpty()) {
                        if (list3.size() > 5) {
                            AbstractC36438HSt.A1X("muted_count:", sbA0k, list3);
                        } else {
                            sbA0k.append("muted:");
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                sbA0k.append(ECI.A07(it3));
                                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            }
                        }
                    }
                }
                c39229Ijy = (C39229Ijy) this.A01;
                str = "huddle";
                Collections.addAll(c39229Ijy.A0G, Arrays.copyOf(new String[]{"huddle"}, 1));
                string = sbA0k.toString();
                c39229Ijy.A0G(str, string);
                return;
            case 3:
                C39229Ijy c39229Ijy2 = (C39229Ijy) this.A01;
                if (!c39229Ijy2.A0M && !c39229Ijy2.A0K) {
                    throw AnonymousClass001.A0R("getFailureReasons");
                }
                return;
            case 4:
                C188898vG c188898vG = (C188898vG) interfaceC21871Abq;
                C24750yX.A0G(c188898vG, 0);
                c39229Ijy = (C39229Ijy) this.A01;
                if (c39229Ijy.A0M || c39229Ijy.A0K) {
                    return;
                }
                str = "surfaceId";
                string = c188898vG.A00;
                c39229Ijy.A0G(str, string);
                return;
            case 5:
                int iOrdinal = HVH.A01(interfaceC21871Abq).A01.ordinal();
                if (iOrdinal == 3) {
                    C39154IhV c39154IhV = (C39154IhV) this.A01;
                    boolean z4 = true;
                    if (((AbstractC36482HUz) c39154IhV).A0B) {
                        C167327sI c167327sIA002 = C39154IhV.A00(c39154IhV);
                        if (c167327sIA002 != null) {
                            zIsPlaying = c167327sIA002.isPlaying();
                            if (!zIsPlaying) {
                            }
                            if (!((AbstractC36482HUz) c39154IhV).A0B && (c167327sIA00 = C39154IhV.A00(c39154IhV)) != null && c167327sIA00.A1S()) {
                                return;
                            }
                            animatedImagePlayButtonView = c39154IhV.A00;
                            num = !z4 ? C0RG.A0C : C0RG.A01;
                        }
                        z4 = false;
                        if (!((AbstractC36482HUz) c39154IhV).A0B) {
                        }
                        animatedImagePlayButtonView = c39154IhV.A00;
                        if (!z4) {
                        }
                    } else {
                        L6R l6r2 = ((AbstractC36482HUz) c39154IhV).A07;
                        if (l6r2 != null) {
                            zIsPlaying = l6r2.isPlaying();
                            if (!zIsPlaying) {
                            }
                            if (!((AbstractC36482HUz) c39154IhV).A0B) {
                            }
                            animatedImagePlayButtonView = c39154IhV.A00;
                            if (!z4) {
                            }
                        }
                        z4 = false;
                        if (!((AbstractC36482HUz) c39154IhV).A0B) {
                        }
                        animatedImagePlayButtonView = c39154IhV.A00;
                        if (!z4) {
                        }
                    }
                } else if (iOrdinal == 4) {
                    animatedImagePlayButtonView = ((C39154IhV) this.A01).A00;
                    num = C0RG.A0C;
                } else {
                    if (iOrdinal != 6) {
                        return;
                    }
                    animatedImagePlayButtonView = ((C39154IhV) this.A01).A00;
                    num = C0RG.A00;
                }
                animatedImagePlayButtonView.A0U(num);
                return;
            case 6:
                C6IN c6in = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in, 0);
                C02M.A05("BaseCoverImagePlugin.handlePlayerStateChangedEvent", 1371218278);
                try {
                    HWW hww = (HWW) this.A01;
                    C6IX c6ix2 = c6in.A01;
                    C24750yX.A0G(c6ix2, 0);
                    C273418w.A0G(hww.A0G);
                    AbstractC36439HSu.A19(hww);
                    int iOrdinal2 = c6ix2.ordinal();
                    if (iOrdinal2 == 4) {
                        if (hww.A0I) {
                            HWW.A05(c6ix2, hww, 4);
                        }
                        ImageView imageView = hww.A00;
                        if (imageView != null) {
                            AbstractC36436HSr.A0u(new C36516HWt(imageView, 4, 3), AbstractC36438HSt.A0W(imageView).setDuration(100L).setInterpolator(((C36519HWw) C273418w.A0D(hww.A0F)).A01).setStartDelay(0L));
                            HWW.A03(imageView, hww);
                        }
                    } else if (iOrdinal2 == 9) {
                        C119055j4 c119055j4 = (C119055j4) C273418w.A0D(hww.A0D);
                        if (c119055j4.A03) {
                            zA1V = c119055j4.A02;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140320805368L);
                            c119055j4.A02 = zA1V;
                            c119055j4.A03 = true;
                        }
                        if (!zA1V) {
                            C273418w.A0G(hww.A0A);
                            if (hww.A06) {
                                HWW.A05(c6ix2, hww, 0);
                                hww.A0k(true);
                            }
                        }
                    }
                    i2 = -1509718117;
                    C02M.A00(i2);
                    return;
                } catch (Throwable th) {
                    th = th;
                    i = -43521890;
                    C02M.A00(i);
                    throw th;
                }
            case 7:
                C6IH c6ih = (C6IH) interfaceC21871Abq;
                C24750yX.A0G(c6ih, 0);
                AbstractC39178Ihz abstractC39178Ihz = (AbstractC39178Ihz) this.A01;
                boolean z5 = c6ih.A01;
                abstractC39178Ihz.A0A = z5;
                if (z5) {
                    if (((AbstractC36482HUz) abstractC39178Ihz).A08 != null || ((AbstractC36482HUz) abstractC39178Ihz).A09 != null) {
                        abstractC39178Ihz.A0o((FbUserSession) this.A00, true);
                    }
                    HandlerC37149HjT handlerC37149HjT2 = abstractC39178Ihz.A0M;
                    handlerC37149HjT2.removeMessages(2);
                    handlerC37149HjT2.sendEmptyMessageDelayed(2, abstractC39178Ihz instanceof C39144IhK ? ((C39144IhK) abstractC39178Ihz).A0G : abstractC39178Ihz instanceof C39143IhH ? 42L : abstractC39178Ihz instanceof C39142IhG ? 25L : 1000L);
                    return;
                }
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                if (((AbstractC36482HUz) abstractC39178Ihz).A08 != null || ((AbstractC36482HUz) abstractC39178Ihz).A09 != null) {
                    abstractC39178Ihz.A0o(fbUserSession2, false);
                }
                handlerC37149HjT = abstractC39178Ihz.A0M;
                handlerC37149HjT.removeMessages(2);
                return;
            case 8:
                ((AbstractC39178Ihz) this.A01).A0o((FbUserSession) this.A00, true);
                return;
            case 9:
                C6IN c6inA01 = HVH.A01(interfaceC21871Abq);
                AbstractC39178Ihz abstractC39178Ihz2 = (AbstractC39178Ihz) this.A01;
                VideoPlayerParams videoPlayerParams3 = abstractC39178Ihz2.A09;
                boolean z6 = false;
                if (videoPlayerParams3 != null && videoPlayerParams3.A1K) {
                    z6 = true;
                }
                C6IX c6ix3 = c6inA01.A01;
                if (c6ix3 == C6IX.A08) {
                    if (abstractC39178Ihz2.A01 <= 0) {
                        L6Q l6q = ((AbstractC36482HUz) abstractC39178Ihz2).A08;
                        AnonymousClass899 anonymousClass8992 = ((AbstractC36482HUz) abstractC39178Ihz2).A09;
                        abstractC39178Ihz2.A01 = l6q != null ? l6q.BND() : (anonymousClass8992 == null || videoPlayerParams3 == null) ? -1 : anonymousClass8992.A03(((AbstractC36482HUz) abstractC39178Ihz2).A03, videoPlayerParams3.A0u);
                    }
                    VideoPlayerParams videoPlayerParams4 = abstractC39178Ihz2.A09;
                    if (videoPlayerParams4 != null && videoPlayerParams4.A2C && (playerOrigin = ((AbstractC36482HUz) abstractC39178Ihz2).A03) != null) {
                        AnonymousClass899 anonymousClass8993 = ((AbstractC36482HUz) abstractC39178Ihz2).A09;
                        if (anonymousClass8993 == null || anonymousClass8993.A05(playerOrigin, videoPlayerParams4.A0u) == null) {
                            C6G0 c6g0A00 = C6G1.A00();
                            VideoPlayerParams videoPlayerParams5 = abstractC39178Ihz2.A09;
                            String str2 = videoPlayerParams5 != null ? videoPlayerParams5.A0u : null;
                            String string2 = playerOrigin.toString();
                            Object obj = ((AbstractC36482HUz) abstractC39178Ihz2).A0M;
                            if (obj == null) {
                                obj = C6I3.A0N.value;
                            }
                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("VideoId [%s], PlayerOrigin [%s], PlayerFormat [%s]", str2, string2, obj);
                            C24750yX.A0C(strLocaleSafe);
                            VideoPlayerParams videoPlayerParams6 = abstractC39178Ihz2.A09;
                            c6g0A00.A05("Seek_Bar_Has_Playing_Without_Player", strLocaleSafe, videoPlayerParams6 != null ? videoPlayerParams6.A0u : null);
                        }
                    }
                    fbUserSessionA0H = AbstractC36439HSu.A0H(abstractC39178Ihz2);
                    z = false;
                } else {
                    if (c6ix3 == C6IX.A06 && !abstractC39178Ihz2.A0C) {
                        FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                        boolean z7 = !z6;
                        if (((AbstractC36482HUz) abstractC39178Ihz2).A08 != null || ((AbstractC36482HUz) abstractC39178Ihz2).A09 != null) {
                            abstractC39178Ihz2.A0o(fbUserSession3, z7);
                        }
                        handlerC37149HjT = abstractC39178Ihz2.A0M;
                        handlerC37149HjT.removeMessages(2);
                        return;
                    }
                    if (!((AbstractC36482HUz) abstractC39178Ihz2).A0B || c6ix3 != C6IX.A0A || abstractC39178Ihz2.A0C) {
                        if (c6ix3 == C6IX.A07) {
                            abstractC39178Ihz2.A0o((FbUserSession) this.A00, true);
                            return;
                        }
                        return;
                    }
                    fbUserSessionA0H = (FbUserSession) this.A00;
                    z = !z6;
                }
                abstractC39178Ihz2.A0o(fbUserSessionA0H, z);
                return;
            case 10:
                throw AnonymousClass001.A0R("state");
            case 11:
                C39126Igy c39126Igy = (C39126Igy) interfaceC21871Abq;
                C24750yX.A0G(c39126Igy, 0);
                SeekBarPreviewThumbnailPlugin seekBarPreviewThumbnailPlugin = (SeekBarPreviewThumbnailPlugin) this.A01;
                c42015Jtq = seekBarPreviewThumbnailPlugin.A00;
                if (c42015Jtq != null) {
                    L6Q l6q2 = ((AbstractC36482HUz) seekBarPreviewThumbnailPlugin).A08;
                    AnonymousClass899 anonymousClass8994 = ((AbstractC36482HUz) seekBarPreviewThumbnailPlugin).A09;
                    if (l6q2 != null) {
                        iA03 = l6q2.BND();
                    } else if (anonymousClass8994 == null) {
                        return;
                    } else {
                        iA03 = anonymousClass8994.A03(((AbstractC36482HUz) seekBarPreviewThumbnailPlugin).A03, ((AbstractC36482HUz) seekBarPreviewThumbnailPlugin).A0A);
                    }
                    int iIntValue = c39126Igy.A01.intValue();
                    if (iIntValue == 0) {
                        c42015Jtq.A0I = false;
                        C24750yX.A0C(seekBarPreviewThumbnailPlugin.getContext());
                        FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                        C24750yX.A0G(fbUserSession4, 1);
                        C02M.A05("ScrubberPreviewThumbnailController.loadThumbnailInfo", -1943787423);
                        try {
                            C5LB c5lb = c42015Jtq.A0A;
                            String str3 = c42015Jtq.A0E;
                            String strA0Z = AbstractC10760Rg.A0Z("thumbnail_sprite_uri_fetch_info_fetch_", str3);
                            CallerContext callerContext = K4V.A02;
                            C24750yX.A0G(str3, 0);
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, str3);
                            Integer numValueOf = Integer.valueOf((int) (1.0d * 100.0d));
                            graphQlQueryParamSetA0U.A05("scrubber_preview_width", numValueOf);
                            graphQlQueryParamSetA0U.A05("scrubber_preview_height", numValueOf);
                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I7D.class, null, "FetchVideoScrubberPreviewQuery", null, "fbandroid", null, 1000185482, 0, 261449473L, 261449473L, false, true));
                            c84793wtA0F.A0C(604800L);
                            c84793wtA0F.A0B(604800L);
                            C1OB c1obA02 = C1O9.A02(fbUserSession4);
                            AbstractC93734aB.A1N(c84793wtA0F, 900907473652242L);
                            c5lb.A03(new C37819Hy1(c42015Jtq, 15), c1obA02.A03(c84793wtA0F), strA0Z);
                            i2 = -246121010;
                            C02M.A00(i2);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            i = -1472967774;
                            C02M.A00(i);
                            throw th;
                        }
                    }
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            throw C18N.A16();
                        }
                        c42015Jtq.A0I = true;
                        c42015Jtq.A07();
                        return;
                    }
                    FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                    int i5 = c39126Igy.A00;
                    C24750yX.A0G(fbUserSession5, 0);
                    C02M.A05("ScrubberPreviewThumbnailController.showThumbnailWithCallback", -88669538);
                    try {
                        int iA00 = C42015Jtq.A00(c42015Jtq, i5);
                        if (iA00 == -1 || c42015Jtq.A0D == null) {
                            i2 = 475395435;
                        } else {
                            C42015Jtq.A05(c42015Jtq);
                            I7B i7b = c42015Jtq.A0D;
                            if (i7b == null) {
                                throw AnonymousClass001.A0O();
                            }
                            int intValue = iA00 / i7b.getIntValue(887924417);
                            I7B i7b2 = c42015Jtq.A0D;
                            if (i7b2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            int size = intValue % AbstractC93764aE.A0R(i7b2, 248549825).size();
                            C02M.A05("ScrubberPreviewThumbnailController.hasCurrentThumbnailSprite", 536680486);
                            try {
                                if (c42015Jtq.A00 != size || (c2d2 = c42015Jtq.A06) == null) {
                                    z2 = false;
                                    C02M.A00(143947350);
                                    if (z2) {
                                        c42015Jtq.A02 = i5;
                                        C42015Jtq.A03(fbUserSession5, null, c42015Jtq, iA00, i5, iA03, true);
                                        if (size == c42015Jtq.A01) {
                                            i2 = 270027861;
                                        } else {
                                            c42015Jtq.A01 = size;
                                            K4V k4v = c42015Jtq.A0B;
                                            I7B i7b3 = c42015Jtq.A0D;
                                            if (i7b3 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            String str4 = (String) AbstractC93744aC.A0g(AbstractC93764aE.A0R(i7b3, 248549825), size);
                                            C37849Hyo c37849Hyo = new C37849Hyo(fbUserSession5, c42015Jtq, size, iA00, iA03);
                                            C24750yX.A0G(str4, 1);
                                            C2DT c2dt = (C2DT) C273418w.A0D(k4v.A00);
                                            Uri uri = C0CP.A00;
                                            C2F8 c2f8A01 = C2F8.A01(Uri.parse(str4));
                                            C2CA c2ca = new C2CA();
                                            c2ca.A00(Bitmap.Config.RGB_565);
                                            c2f8A01.A04 = new C2C8(c2ca);
                                            c2dt.A09(c2f8A01.A04(), K4V.A02).DDv(c37849Hyo, ECH.A18(k4v.A01));
                                            i2 = 1699652305;
                                        }
                                    } else {
                                        c42015Jtq.A02 = -1;
                                        C42015Jtq.A03(fbUserSession5, c42015Jtq.A06, c42015Jtq, iA00, i5, iA03, false);
                                        i2 = -823407823;
                                    }
                                } else {
                                    z2 = true;
                                    if (c2d2.A0A()) {
                                    }
                                    C02M.A00(143947350);
                                    if (z2) {
                                    }
                                }
                            } catch (Throwable th3) {
                                C02M.A00(-1038265261);
                                throw th3;
                            }
                        }
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        i = -229550976;
                        C02M.A00(i);
                        throw th;
                    }
                }
                return;
            case 12:
                c42015Jtq = ((SeekBarPreviewThumbnailPlugin) this.A01).A00;
                if (c42015Jtq == null) {
                    return;
                }
                c42015Jtq.A07();
                return;
            case 13:
                C6JV c6jv = (C6JV) interfaceC21871Abq;
                C24750yX.A0G(c6jv, 0);
                SeekBarPreviewThumbnailPlugin seekBarPreviewThumbnailPlugin2 = (SeekBarPreviewThumbnailPlugin) this.A01;
                c42015Jtq = seekBarPreviewThumbnailPlugin2.A00;
                if (c42015Jtq != null) {
                    L6Q l6q3 = ((AbstractC36482HUz) seekBarPreviewThumbnailPlugin2).A08;
                    if (l6q3 != null) {
                        iA032 = l6q3.BND();
                    } else {
                        AnonymousClass899 anonymousClass8995 = ((AbstractC36482HUz) seekBarPreviewThumbnailPlugin2).A09;
                        iA032 = anonymousClass8995 != null ? anonymousClass8995.A03(((AbstractC36482HUz) seekBarPreviewThumbnailPlugin2).A03, ((AbstractC36482HUz) seekBarPreviewThumbnailPlugin2).A0A) : -1;
                    }
                    if (c6jv.A03 == EnumC105054wK.A2g && iA032 > 0 && c42015Jtq.A0G) {
                        int i6 = c6jv.A02;
                        C02M.A05("ScrubberPreviewThumbnailController.showThumbnail", 912497586);
                        try {
                            c42015Jtq.A0G = true;
                            int iA002 = C42015Jtq.A00(c42015Jtq, i6);
                            if (iA002 == -1) {
                                i2 = -2069672301;
                            } else {
                                C42015Jtq.A05(c42015Jtq);
                                I7B i7b4 = c42015Jtq.A0D;
                                if (i7b4 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                int intValue2 = iA002 / i7b4.getIntValue(887924417);
                                if (c42015Jtq.A0H) {
                                    C02M.A05("ScrubberPreviewThumbnailController.getThumbnailSprite", -1701894253);
                                    try {
                                        C2D5 c2d5 = (C2D5) c42015Jtq.A03.get(intValue2);
                                        C02M.A00(496316433);
                                        bitmap = (c2d5 == null || c2d5.isClosed()) ? null : c2d5.A04;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        i3 = -481749717;
                                        C02M.A00(i3);
                                        throw th;
                                    }
                                } else {
                                    C02M.A05("ScrubberPreviewThumbnailController.fetchThumbnailFromPlaybackPosition", 1342252023);
                                    try {
                                        I7B i7b5 = c42015Jtq.A0D;
                                        if (i7b5 == null) {
                                            i4 = 1340877908;
                                        } else {
                                            int iA01 = C42015Jtq.A01(i7b5, i6);
                                            if (iA01 == -1) {
                                                i4 = -941786189;
                                            } else {
                                                int intValue3 = iA01 / i7b5.getIntValue(887924417);
                                                ImmutableList immutableListA0R = AbstractC93764aE.A0R(i7b5, 248549825);
                                                if (intValue3 >= immutableListA0R.size()) {
                                                    intValue3 = immutableListA0R.size() - 1;
                                                }
                                                C02M.A05("ScrubberPreviewThumbnailController.loadSpritesInsideOutFromIndex", 573400534);
                                                int i7 = intValue3 + 1;
                                                while (true) {
                                                    if (intValue3 < 0) {
                                                        try {
                                                            if (i7 >= immutableListA0R.size()) {
                                                                C02M.A00(180412906);
                                                                c42015Jtq.A0H = true;
                                                                i4 = 535513229;
                                                            }
                                                        } catch (Throwable th6) {
                                                            C02M.A00(-1137392387);
                                                            throw th6;
                                                        }
                                                    } else {
                                                        C42015Jtq.A06(c42015Jtq, C18N.A0w(immutableListA0R, intValue3), intValue3);
                                                        intValue3--;
                                                    }
                                                    if (i7 < immutableListA0R.size()) {
                                                        C42015Jtq.A06(c42015Jtq, C18N.A0w(immutableListA0R, i7), i7);
                                                        i7++;
                                                    }
                                                }
                                            }
                                        }
                                        C02M.A00(i4);
                                    } catch (Throwable th7) {
                                        th = th7;
                                        i3 = -1281557048;
                                        C02M.A00(i3);
                                        throw th;
                                    }
                                }
                                C42015Jtq.A04(c42015Jtq);
                                if (bitmap == null || bitmap.isRecycled()) {
                                    c2d2A02 = c42015Jtq.A07;
                                } else {
                                    c2d2A02 = C42015Jtq.A02(bitmap, c42015Jtq, iA002);
                                    if (c2d2A02 == null) {
                                        i2 = -1158516165;
                                    }
                                }
                                c42015Jtq.A05 = c2d2A02;
                                if (c2d2A02 == null) {
                                    throw AnonymousClass001.A0P("Current Showing bitmap must be available and valid.");
                                }
                                if (!c2d2A02.A0A()) {
                                    throw AnonymousClass001.A0P("Current Showing bitmap must be available and valid.");
                                }
                                SeekBarPreviewThumbnailView seekBarPreviewThumbnailView = c42015Jtq.A0C;
                                if (seekBarPreviewThumbnailView != null) {
                                    seekBarPreviewThumbnailView.A0U(AbstractC22357AkI.A0C(c2d2A02), i6, iA032);
                                }
                                i2 = 425966881;
                            }
                            C02M.A00(i2);
                            return;
                        } catch (Throwable th8) {
                            th = th8;
                            i = -1090786971;
                            C02M.A00(i);
                            throw th;
                        }
                    }
                    c42015Jtq.A07();
                    return;
                }
                return;
            case 14:
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            case 15:
                C6IN c6inA012 = HVH.A01(interfaceC21871Abq);
                C39157IhZ c39157IhZ = (C39157IhZ) this.A01;
                C6IX c6ix4 = c6inA012.A01;
                c39157IhZ.A03 = c6ix4;
                if (c6ix4 != C6IX.A09) {
                    C02M.A05("SinglePlayIconPlugin.handlePlayerStateChangedEvent", -1106944108);
                    try {
                        c39157IhZ.A0i((FbUserSession) this.A00, c6inA012.A00, c6ix4);
                        i2 = -1073717831;
                        C02M.A00(i2);
                        return;
                    } catch (Throwable th9) {
                        th = th9;
                        i = 485310166;
                        C02M.A00(i);
                        throw th;
                    }
                }
                return;
            case 16:
            case 17:
            default:
                ((C39157IhZ) this.A01).A0i((FbUserSession) this.A00, null, C6IX.A07);
                return;
            case 18:
                throw AnonymousClass001.A0R("newStatus");
            case 19:
                HWb hWb = (HWb) interfaceC21871Abq;
                C24750yX.A0G(hWb, 0);
                SoundTogglePlugin.A02((SoundTogglePlugin) this.A01, hWb.A00);
                return;
            case 20:
                C39148IhO c39148IhO = (C39148IhO) this.A01;
                L6Q l6q4 = ((AbstractC36482HUz) c39148IhO).A08;
                if (l6q4 != null) {
                    C6IX c6ixB6L = l6q4.B6L();
                    if (c6ixB6L == C6IX.A08 || c6ixB6L == C6IX.A03) {
                        c39148IhO.A00.setVisibility(8);
                        return;
                    }
                    FbTextView fbTextView = c39148IhO.A00;
                    fbTextView.setText(c39148IhO.A02);
                    fbTextView.setVisibility(0);
                    return;
                }
                return;
            case 21:
                C39152IhS.A00((C39152IhS) this.A01);
                return;
            case 22:
                C39153IhT c39153IhT = (C39153IhT) this.A01;
                if (((AbstractC36482HUz) c39153IhT).A08 != null) {
                    C39153IhT.A00(c39153IhT);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, C39154IhV c39154IhV) {
        super(false);
        this.f2269$t = 5;
        this.A01 = c39154IhV;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, C39148IhO c39148IhO) {
        super(false);
        this.f2269$t = 20;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c39148IhO;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, C39152IhS c39152IhS) {
        super(false);
        this.f2269$t = 21;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c39152IhS;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, C39153IhT c39153IhT) {
        super(false);
        this.f2269$t = 22;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c39153IhT;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, SoundTogglePlugin soundTogglePlugin) {
        super(false);
        this.f2269$t = 19;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = soundTogglePlugin;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, HWW hww) {
        super(false);
        this.f2269$t = 6;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = hww;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, C39157IhZ c39157IhZ, int i) {
        super(false);
        this.f2269$t = i;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c39157IhZ;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, AbstractC39178Ihz abstractC39178Ihz, int i) {
        super(false);
        this.f2269$t = i;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = abstractC39178Ihz;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, C39229Ijy c39229Ijy, int i) {
        super(false);
        this.f2269$t = i;
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c39229Ijy;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, SeekBarPreviewThumbnailPlugin seekBarPreviewThumbnailPlugin, int i) {
        super(false);
        this.f2269$t = i;
        this.A01 = seekBarPreviewThumbnailPlugin;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(C81433qH c81433qH, C24775BlE c24775BlE) {
        super(false);
        this.f2269$t = 1;
        this.A00 = c81433qH;
        this.A01 = c24775BlE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39141IhD(FbUserSession fbUserSession, C39155IhW c39155IhW) {
        super(false);
        this.f2269$t = 0;
        this.A01 = c39155IhW;
        this.A00 = fbUserSession;
    }
}
