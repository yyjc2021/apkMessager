package p000X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.editing.ContentFramingLayout;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GBk */
/* loaded from: classes7.dex */
public abstract class AbstractC34186GBk {
    public void A02() {
        if (this instanceof EI6) {
            EI6 ei6 = (EI6) this;
            ei6.A0I.A03();
            HRE hre = ei6.A06;
            if (hre != null) {
                hre.DGZ();
            }
            ei6.A03 = null;
            ei6.A09 = false;
            return;
        }
        if (this instanceof EI4) {
            EI4 ei4 = (EI4) this;
            ei4.A03.A03();
            TextView textView = ei4.A00;
            if (textView != null) {
                textView.setText("");
                return;
            }
            return;
        }
        if (this instanceof EI3) {
            EI3 ei3 = (EI3) this;
            ei3.A07.A03();
            EI3.A01(ei3);
        } else if (this instanceof F1R) {
            F1R f1r = (F1R) this;
            f1r.A0F.A03();
            F1R.A00(f1r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0466 A[PHI: r1
      0x0466: PHI (r1v36 com.facebook.messaging.attachments.VideoAttachmentData) = 
      (r1v61 com.facebook.messaging.attachments.VideoAttachmentData)
      (r1v62 com.facebook.messaging.attachments.VideoAttachmentData)
     binds: [B:277:0x0270, B:298:0x02c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v49, types: [android.view.View, com.facebook.widget.RoundedCornersFrameLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(MontageCard montageCard) {
        ContentFramingLayout contentFramingLayout;
        GradientDrawable gradientDrawable;
        boolean z;
        Uri uri;
        VideoAttachmentData videoAttachmentData;
        int i;
        MontageMetadata montageMetadata;
        StoryBackgroundInfo storyBackgroundInfo;
        MontageCard montageCardCsJ = montageCard;
        if (!(this instanceof EI6)) {
            if (this instanceof F1Q) {
                return;
            }
            if (this instanceof EI4) {
                EI4 ei4 = (EI4) this;
                C24750yX.A0G(montageCardCsJ, 0);
                C43961wV c43961wV = ei4.A03;
                c43961wV.A01();
                TextView textView = ei4.A00;
                if (textView == null) {
                    throw AnonymousClass001.A0O();
                }
                textView.setText(montageCardCsJ.A0M);
                ei4.A01.Cxe(-16089857);
                c43961wV.A04();
                ei4.A02.By3();
                return;
            }
            if (this instanceof EI3) {
                EI3 ei3 = (EI3) this;
                if (montageCardCsJ.A07 != EnumC54922cc.A04) {
                    throw AnonymousClass001.A0P("Created a StatusStickerFragment for a non-sticker message.");
                }
                EI3.A01(ei3);
                ei3.A07.A04();
                String str = montageCardCsJ.A0L;
                if (str != null) {
                    FbUserSession fbUserSession = ei3.A02;
                    Sticker stickerA02 = ((C139266fc) C1C7.A04(fbUserSession, 66663)).A02(str);
                    if (stickerA02 != null) {
                        EI3.A00(fbUserSession, ei3, stickerA02);
                        return;
                    }
                }
                C1E6.A0E(EDM.A00(ei3, 46), ei3.A06.A01(ei3.A02, str), ei3.A09);
                return;
            }
            F1R f1r = (F1R) this;
            if (montageCardCsJ.A07 != EnumC54922cc.A03) {
                throw AnonymousClass001.A0P("Created a StatusPhotoFragment for a non-photos message.");
            }
            F1R.A00(f1r);
            f1r.A0B.Cxe(-16777216);
            if (f1r.A05 == null || f1r.A09 == null) {
                ContentFramingLayout contentFramingLayout2 = (ContentFramingLayout) f1r.A0F.A01();
                f1r.A09 = contentFramingLayout2;
                f1r.A05 = (FbDraweeView) AbstractC07540Bh.A02(contentFramingLayout2, R.id._name_removed__res_0x7f0b071a);
                ((C30371EKd) C1C7.A04(f1r.A03, 101160)).A01(f1r.A00, f1r.A0A);
            }
            f1r.A0F.A04();
            ImmutableList immutableListA01 = ((C64M) f1r.A06.get()).A01(f1r.A03, montageCardCsJ);
            if (immutableListA01.isEmpty()) {
                return;
            }
            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) immutableListA01.get(0);
            f1r.A08 = imageAttachmentData;
            C2CD[] c2cdArrA01 = EJP.A01(imageAttachmentData);
            Preconditions.checkNotNull(f1r.A05);
            f1r.A05.A00.A00().A01 = 0;
            int i2 = f1r.A08.A02;
            float f = i2 != 0 ? r0.A03 / i2 : 1.0f;
            int i3 = C18O.A08(f1r.A00).heightPixels;
            float f2 = i3 != 0 ? C18O.A08(r5).widthPixels / i3 : 1.0f;
            Preconditions.checkNotNull(f1r.A09);
            double dAbs = Math.abs(f - f2) / f2;
            FbDraweeView fbDraweeView = f1r.A05;
            if (dAbs <= 0.15d) {
                fbDraweeView.A0B(InterfaceC84623wX.A01);
                contentFramingLayout = f1r.A09;
                contentFramingLayout.A01 = 0;
            } else {
                fbDraweeView.A0B(InterfaceC84623wX.A05);
                ContentFramingLayout contentFramingLayout3 = f1r.A09;
                if (contentFramingLayout3.A00 != f) {
                    contentFramingLayout3.A00 = f;
                    if (contentFramingLayout3.A01 != 0) {
                        contentFramingLayout3.invalidate();
                    }
                }
                contentFramingLayout = f1r.A09;
                contentFramingLayout.A01 = 1;
            }
            contentFramingLayout.setPadding(0, 0, 0, 0);
            if (contentFramingLayout.getWidth() > 0 && contentFramingLayout.getHeight() > 0) {
                ContentFramingLayout.A00(contentFramingLayout, contentFramingLayout.getWidth(), contentFramingLayout.getHeight());
            }
            contentFramingLayout.invalidate();
            F1R.A01(f1r);
            String str2 = f1r.A08.A0E;
            if (str2 != null) {
                C1E6.A0E(ED8.A00(f1r.A05, f1r, 45), f1r.A0D.A00(f1r.A03, str2, f), f1r.A0G);
            }
            FbDraweeView fbDraweeView2 = f1r.A05;
            AbstractC1286864n.A03(fbDraweeView2, new AnonymousClass547(new HzD(f1r, 3)), fbDraweeView2.A00.A01(), C53Y.A00(c2cdArrA01), f1r.A04);
            return;
        }
        EI6 ei6 = (EI6) this;
        if (montageCardCsJ.A07 != EnumC54922cc.A06) {
            throw AnonymousClass001.A0P("Attempt to load a non-video message with video controller.");
        }
        HRE hre = ei6.A06;
        if (hre != null) {
            hre.DGZ();
        }
        ei6.A03 = null;
        ei6.A09 = false;
        ImmutableList immutableListA02 = montageCardCsJ.A0C;
        if (immutableListA02 != null || montageCardCsJ.A02() != null) {
            if (immutableListA02 == null) {
                immutableListA02 = montageCardCsJ.A02();
            }
            if (!immutableListA02.isEmpty() && C5VN.A03(AbstractC93734aB.A0r(montageCardCsJ.A02(), 0))) {
                montageCardCsJ = ((HRG) C1C7.A04(ei6.A01, 132652)).CsJ(montageCardCsJ);
            }
        }
        try {
            montageMetadata = montageCardCsJ.A0A;
        } catch (Exception e) {
            C18960nH.A0S(AbstractC34186GBk.class.getName(), e, "failed to generate drawable from montage card");
        }
        if (montageMetadata == null || (storyBackgroundInfo = montageMetadata.A03) == null) {
            gradientDrawable = null;
        } else {
            ImmutableList immutableList = storyBackgroundInfo.A00;
            if (immutableList.size() >= 2) {
                gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(AbstractC10760Rg.A0Z("#", C18N.A0w(immutableList, 0))), Color.parseColor(AbstractC10760Rg.A0Z("#", C18N.A0w(immutableList, 1)))});
            }
        }
        ei6.A00 = gradientDrawable;
        if (gradientDrawable != null && !ei6.A05.A03) {
            ei6.A0F.Cxf(gradientDrawable);
        }
        C64M c64m = (C64M) ei6.A0B.get();
        FbUserSession fbUserSession2 = ei6.A01;
        VideoAttachmentData videoAttachmentDataA00 = c64m.A00(fbUserSession2, montageCardCsJ);
        VideoAttachmentData videoAttachmentData2 = videoAttachmentDataA00;
        if (videoAttachmentDataA00 != null) {
            ei6.A03 = videoAttachmentDataA00;
            if (videoAttachmentDataA00.A0C == 0 || videoAttachmentDataA00.A08 == 0) {
                ei6.A0G.Bxx(AnonymousClass001.A0T("Invalid video dimensions. Either width or height is 0."));
                return;
            }
            ImmutableList immutableListA022 = montageCardCsJ.A0C;
            if (immutableListA022 == null) {
                immutableListA022 = montageCardCsJ.A02();
            }
            MediaResource mediaResource = (MediaResource) AbstractC53412Zr.A09(immutableListA022, null);
            if (mediaResource != null) {
                boolean z2 = mediaResource.A18;
                C6J1 c6j1 = new C6J1();
                c6j1.A0Z = ei6.A03.A00();
                VideoAttachmentData videoAttachmentData3 = ei6.A03;
                c6j1.A03(videoAttachmentData3.A0K);
                c6j1.A0L = videoAttachmentData3.A0B;
                c6j1.A04 = videoAttachmentData3.A05;
                c6j1.A06 = 2;
                c6j1.A0a = z2 ? C6J3.VIDEO_ONLY : C6J3.AUDIO_VIDEO;
                VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
                HRE eis = ei6.A06;
                if (eis == null || ei6.A02 == null) {
                    RoundedCornersFrameLayout roundedCornersFrameLayout = (RoundedCornersFrameLayout) ei6.A0I.A01();
                    ei6.A07 = roundedCornersFrameLayout;
                    ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(roundedCornersFrameLayout, R.id._name_removed__res_0x7f0b185d);
                    ei6.A02 = (FbDraweeView) AbstractC07540Bh.A02(ei6.A07, R.id._name_removed__res_0x7f0b1050);
                    ei6.A0D.get();
                    C1BN.A09();
                    boolean zA1X = C18N.A1X(C1CO.A03(), 72341474196331460L);
                    int i4 = C01932._name_removed__res_0x7f1e04aa;
                    if (zA1X) {
                        i4 = C01932._name_removed__res_0x7f1e04a8;
                    }
                    viewStub.setLayoutResource(i4);
                    EI5 ei5 = ei6.A05;
                    boolean z3 = ei5.A03;
                    if (z3) {
                        HTD htd = (HTD) C272118f.A01(67301);
                        int iA07 = htd.A07();
                        int i5 = (iA07 * 16) / 9;
                        if (i5 <= htd.A05()) {
                            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(iA07, i5);
                            viewStub.setLayoutParams(layoutParams);
                            ei6.A02.setLayoutParams(layoutParams);
                            ei6.A07.setLayoutParams(new FrameLayout.LayoutParams(iA07, i5));
                            ei6.A07.setCornerRadius(r10.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
                        }
                    }
                    C30280EGi c30280EGi = (C30280EGi) C1C7.A04(fbUserSession2, 100818);
                    C272118f.A01(98439);
                    boolean zA1Z = C2Pl.A00(fbUserSession2) ? ECG.A1Z(C273418w.A0B(ei6.A04.A01), C1DM.A4d) : false;
                    View viewInflate = viewStub.inflate();
                    if (zA1X) {
                        LithoView lithoView = (LithoView) viewInflate;
                        Drawable drawable = ei6.A00;
                        if (drawable != null && z3) {
                            lithoView.setBackground(drawable);
                        }
                        CallerContext callerContext = C35202Gmn.A0C;
                        eis = new C35202Gmn(fbUserSession2, lithoView, c30280EGi, (EIR) ei6.A0C.get(), ei5.A01, zA1Z);
                    } else {
                        RichVideoPlayer richVideoPlayer = (RichVideoPlayer) viewInflate;
                        Drawable drawable2 = ei6.A00;
                        if (drawable2 != null && z3) {
                            richVideoPlayer.setBackground(drawable2);
                        }
                        CallerContext callerContext2 = EIS.A07;
                        eis = new EIS(fbUserSession2, c30280EGi, (EIR) ei6.A0C.get(), ei5.A01, richVideoPlayer, zA1Z);
                    }
                    ei6.A06 = eis;
                    eis.Cws(new EIT(ei6));
                }
                ?? r1 = ei6.A07;
                videoAttachmentData2 = r1;
                if (r1 == 0) {
                    Preconditions.checkNotNull(videoAttachmentData2);
                } else if (eis != null) {
                    FbDraweeView fbDraweeView3 = ei6.A02;
                    if (fbDraweeView3 != null) {
                        r1.setEnabled(false);
                        ei6.A06.BNo().setVisibility(0);
                        if (!ei6.A05.A02 || (i = (videoAttachmentData = ei6.A03).A08) == 0) {
                            z = false;
                        } else {
                            z = true;
                            if (Math.abs((videoAttachmentData.A0C / i) - 1.0f) / 1.0d > 0.15d) {
                            }
                        }
                        HRE hre2 = ei6.A06;
                        VideoAttachmentData videoAttachmentData4 = ei6.A03;
                        hre2.BeU(videoAttachmentData4.A0F, videoPlayerParams, videoAttachmentData4.A0C, videoAttachmentData4.A08, z);
                        if (mediaResource == null || (uri = mediaResource.A0E) == null) {
                            ei6.A02.setVisibility(8);
                            ei6.A02.A05(null);
                            return;
                        }
                        ei6.A02.setVisibility(0);
                        FbDraweeView fbDraweeView4 = ei6.A02;
                        C2F8 c2f8A01 = C2F8.A01(uri);
                        c2f8A01.A0C = IEK.A00(mediaResource);
                        C2CD c2cdA04 = c2f8A01.A04();
                        CallerContext callerContextA06 = CallerContext.A06(EI6.class);
                        C24750yX.A0G(fbDraweeView4, 0);
                        FhY.A00(callerContextA06, fbDraweeView4, C53Y.A01(c2cdA04));
                        return;
                    }
                    Preconditions.checkNotNull(fbDraweeView3);
                } else {
                    Preconditions.checkNotNull(eis);
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
