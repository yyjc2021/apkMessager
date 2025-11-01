package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.attachments.media.model.PlatformMediaAttachmentItem;
import com.facebook.messaging.business.attachments.media.model.PlatformMediaAttachmentVideoData;
import com.facebook.messaging.business.attachments.media.views.PlatformMediaAttachmentVideoView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITB extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public ITB() {
        super("PlatformMediaAttachmentRendererPlugin");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        float f = this.A00;
        C24750yX.A0G(c44301x5, 4);
        AbstractC53732aN.A03(c44301x5, f, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0092  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Uri uriA04;
        PlatformMediaAttachmentItem platformMediaAttachmentItem;
        C38847Ib6 c38847Ib6;
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        String str;
        PlatformMediaAttachmentVideoData platformMediaAttachmentVideoData;
        ImmutableList immutableList;
        String str2;
        PlatformMediaAttachmentItem platformMediaAttachmentItem2;
        TextView textViewA0D;
        TextView textViewA0D2;
        String str3;
        View view = (View) obj;
        FbUserSession fbUserSession = this.A04;
        boolean z = this.A09;
        String str4 = this.A05;
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A01;
        String str5 = this.A06;
        String str6 = this.A07;
        float f = this.A00;
        boolean z2 = this.A08;
        AbstractC165637oT.A11(1, view, fbUserSession, str4);
        AbstractC165637oT.A1O(str5, str6);
        String str7 = null;
        int i4 = 0;
        double d = 0.0d;
        double d2 = 0.0d;
        String str8 = null;
        String str9 = null;
        double d3 = 0.0d;
        if (z) {
            if (str6.length() != 0) {
                try {
                    uriA04 = C0C4.A04(str6);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
            }
            PlatformMediaAttachmentVideoData platformMediaAttachmentVideoData2 = new PlatformMediaAttachmentVideoData();
            platformMediaAttachmentVideoData2.A07 = str9;
            platformMediaAttachmentVideoData2.A04 = str7;
            platformMediaAttachmentVideoData2.A03 = i4;
            platformMediaAttachmentVideoData2.A02 = d3;
            platformMediaAttachmentVideoData2.A00 = d;
            platformMediaAttachmentVideoData2.A06 = str8;
            platformMediaAttachmentVideoData2.A01 = d2;
            platformMediaAttachmentVideoData2.A05 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            platformMediaAttachmentItem = new PlatformMediaAttachmentItem();
            platformMediaAttachmentItem.A06 = str4;
            platformMediaAttachmentItem.A01 = uriA04;
            platformMediaAttachmentItem.A00 = f;
            platformMediaAttachmentItem.A04 = ImmutableList.copyOf((Collection) C17700kr.A00);
            platformMediaAttachmentItem.A03 = platformMediaAttachmentVideoData2;
            platformMediaAttachmentItem.A08 = null;
            platformMediaAttachmentItem.A05 = null;
            platformMediaAttachmentItem.A0A = true;
            platformMediaAttachmentItem.A09 = z2;
            platformMediaAttachmentItem.A07 = null;
            platformMediaAttachmentItem.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38847Ib6 = (C38847Ib6) view;
            if (!platformMediaAttachmentItem.equals(c38847Ib6.A03)) {
                C0M4 c0m4 = c38847Ib6.A02;
                C18N.A0V(c0m4).markerStart(508638871);
                c38847Ib6.A03 = platformMediaAttachmentItem;
                if (platformMediaAttachmentItem.A01 != null) {
                    c38847Ib6.A07.A03();
                    boolean z3 = platformMediaAttachmentItem.A09;
                    C43961wV c43961wV = c38847Ib6.A06;
                    c43961wV.A04();
                    ImageViewWithAspectRatio imageViewWithAspectRatio = (ImageViewWithAspectRatio) c43961wV.A01();
                    imageViewWithAspectRatio.setVisibility(0);
                    imageViewWithAspectRatio.setBackgroundResource(C01872._name_removed__res_0x7f180000);
                    PlatformMediaAttachmentItem platformMediaAttachmentItem3 = c38847Ib6.A03;
                    if (platformMediaAttachmentItem3 != null) {
                        float f2 = platformMediaAttachmentItem3.A00;
                        if (f2 == 0.0f) {
                            f2 = 1.91f;
                        }
                        imageViewWithAspectRatio.A00(f2);
                        PlatformMediaAttachmentItem platformMediaAttachmentItem4 = c38847Ib6.A03;
                        if (platformMediaAttachmentItem4 != null) {
                            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(platformMediaAttachmentItem4.A01, null);
                            C53G c53gA0P = AbstractC165627oS.A0P();
                            c53gA0P.A0J = true;
                            AbstractC1286864n.A05(imageViewWithAspectRatio, AbstractC22352AkD.A0G(c53gA0P), interfaceC162197iLA01, C38847Ib6.A08);
                        }
                        if (!AbstractC31971Xk.A00(c38847Ib6.getContext()) && !z3) {
                            K09.A01(imageViewWithAspectRatio, c38847Ib6, 34);
                        }
                        c38847Ib6.A00.setVisibility(0);
                        quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                        str = "image";
                    }
                } else {
                    if (platformMediaAttachmentItem.A03 != null) {
                        c38847Ib6.A06.A03();
                        C43961wV c43961wV2 = c38847Ib6.A07;
                        PlatformMediaAttachmentVideoView platformMediaAttachmentVideoView = (PlatformMediaAttachmentVideoView) c43961wV2.A01();
                        PlatformMediaAttachmentItem platformMediaAttachmentItem5 = c38847Ib6.A03;
                        if (platformMediaAttachmentItem5 != null && (platformMediaAttachmentVideoData = platformMediaAttachmentItem5.A03) != null) {
                            RichVideoPlayer richVideoPlayer = platformMediaAttachmentVideoView.A06;
                            richVideoPlayer.A0J();
                            platformMediaAttachmentVideoView.A02 = platformMediaAttachmentVideoData;
                            richVideoPlayer.A0U(true);
                            platformMediaAttachmentVideoView.A01 = platformMediaAttachmentVideoData.A01;
                            PlatformMediaAttachmentVideoData platformMediaAttachmentVideoData3 = platformMediaAttachmentVideoView.A02;
                            double d4 = platformMediaAttachmentVideoData3.A02;
                            double d5 = platformMediaAttachmentVideoData3.A00;
                            double d6 = 0.0d;
                            if (d4 != 0.0d && d5 != 0.0d) {
                                d6 = d4 / d5;
                            }
                            platformMediaAttachmentVideoView.A00 = d6;
                            String str10 = platformMediaAttachmentVideoData.A07;
                            VideoDataSource videoDataSource = null;
                            if (str10 != null) {
                                try {
                                    Uri uriA042 = C0C4.A04(str10);
                                    if (uriA042 != null) {
                                        RectF rectF = VideoDataSource.A0D;
                                        C45V c45v = new C45V();
                                        c45v.A03 = uriA042;
                                        c45v.A04 = C4DM.A02;
                                        videoDataSource = new VideoDataSource(c45v);
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                }
                            }
                            C6J1 c6j1 = new C6J1();
                            c6j1.A0Z = videoDataSource;
                            c6j1.A0N = platformMediaAttachmentVideoData.A03;
                            String str11 = platformMediaAttachmentVideoData.A04;
                            if (str11 == null) {
                                str11 = "";
                            }
                            c6j1.A0s = str11;
                            c6j1.A0v = false;
                            c6j1.A27 = false;
                            VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
                            C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession, videoPlayerParams);
                            double d7 = platformMediaAttachmentVideoView.A01;
                            if (d7 == 0.0d || d7 < platformMediaAttachmentVideoView.A00) {
                                d7 = platformMediaAttachmentVideoView.A00;
                            }
                            c6j8A0k.A00 = d7;
                            c6j8A0k.A04(C2CD.A01(platformMediaAttachmentVideoData.A06), "CoverImageParamsKey");
                            c6j8A0k.A02(PlatformMediaAttachmentVideoView.A07);
                            C6J9 c6j9A01 = c6j8A0k.A01();
                            platformMediaAttachmentVideoView.A05 = videoPlayerParams;
                            K0A.A02(richVideoPlayer, fbUserSession, platformMediaAttachmentVideoView, 21);
                            richVideoPlayer.D1c(EnumC105054wK.A24, true);
                            richVideoPlayer.setVisibility(0);
                            richVideoPlayer.A0P(c6j9A01);
                        }
                        c43961wV2.A04();
                        c38847Ib6.A00.setVisibility(0);
                        quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                        str = "video";
                    }
                    immutableList = platformMediaAttachmentItem.A04;
                    if (immutableList != null || (str3 = platformMediaAttachmentItem.A06) == null || immutableList.isEmpty()) {
                        c38847Ib6.A04.A03();
                    } else {
                        C43961wV c43961wV3 = c38847Ib6.A04;
                        ((CallToActionContainerView) c43961wV3.A01()).A0H(EnumC32459FLb.A0O, str3, immutableList);
                        c43961wV3.A04();
                    }
                    c38847Ib6.A05.A01().setVisibility(AbstractC36437HSs.A0D(c38847Ib6.A01));
                    PlatformMediaAttachmentItem platformMediaAttachmentItem6 = c38847Ib6.A03;
                    str2 = platformMediaAttachmentItem6 == null ? platformMediaAttachmentItem6.A07 : "";
                    if (!TextUtils.isEmpty(str2)) {
                        TextView textViewA08 = ECG.A08(c38847Ib6, R.id._name_removed__res_0x7f0b11ae);
                        c38847Ib6.A01 = textViewA08;
                        textViewA08.setText(str2);
                        c38847Ib6.A01.setVisibility(0);
                    }
                    platformMediaAttachmentItem2 = c38847Ib6.A03;
                    if (platformMediaAttachmentItem2 != null && !TextUtils.isEmpty(platformMediaAttachmentItem2.A08) && !TextUtils.isEmpty(c38847Ib6.A03.A05)) {
                        View viewA01 = c38847Ib6.A05.A01();
                        viewA01.setVisibility(0);
                        textViewA0D = ECF.A0D(viewA01, R.id._name_removed__res_0x7f0b11ad);
                        textViewA0D2 = ECF.A0D(viewA01, R.id._name_removed__res_0x7f0b11ab);
                        if (textViewA0D != null) {
                            PlatformMediaAttachmentItem platformMediaAttachmentItem7 = c38847Ib6.A03;
                            textViewA0D.setText(platformMediaAttachmentItem7 != null ? platformMediaAttachmentItem7.A08 : "");
                        }
                        if (textViewA0D2 != null) {
                            PlatformMediaAttachmentItem platformMediaAttachmentItem8 = c38847Ib6.A03;
                            textViewA0D2.setText(platformMediaAttachmentItem8 != null ? platformMediaAttachmentItem8.A05 : "");
                        }
                    }
                    C18N.A0V(c0m4).markerEnd(508638871, (short) 2);
                }
                quickPerformanceLoggerA0V.markerAnnotate(508638871, "attachment type", str);
                immutableList = platformMediaAttachmentItem.A04;
                if (immutableList != null) {
                    c38847Ib6.A04.A03();
                    c38847Ib6.A05.A01().setVisibility(AbstractC36437HSs.A0D(c38847Ib6.A01));
                    PlatformMediaAttachmentItem platformMediaAttachmentItem62 = c38847Ib6.A03;
                    if (platformMediaAttachmentItem62 == null) {
                    }
                    if (!TextUtils.isEmpty(str2)) {
                    }
                    platformMediaAttachmentItem2 = c38847Ib6.A03;
                    if (platformMediaAttachmentItem2 != null) {
                        View viewA012 = c38847Ib6.A05.A01();
                        viewA012.setVisibility(0);
                        textViewA0D = ECF.A0D(viewA012, R.id._name_removed__res_0x7f0b11ad);
                        textViewA0D2 = ECF.A0D(viewA012, R.id._name_removed__res_0x7f0b11ab);
                        if (textViewA0D != null) {
                        }
                        if (textViewA0D2 != null) {
                        }
                    }
                    C18N.A0V(c0m4).markerEnd(508638871, (short) 2);
                }
            }
            c38847Ib6.setVisibility(0);
        }
        str9 = str6;
        str7 = str4;
        i4 = i;
        d3 = i2;
        d = i3;
        str8 = str5;
        d2 = f;
        uriA04 = null;
        PlatformMediaAttachmentVideoData platformMediaAttachmentVideoData22 = new PlatformMediaAttachmentVideoData();
        platformMediaAttachmentVideoData22.A07 = str9;
        platformMediaAttachmentVideoData22.A04 = str7;
        platformMediaAttachmentVideoData22.A03 = i4;
        platformMediaAttachmentVideoData22.A02 = d3;
        platformMediaAttachmentVideoData22.A00 = d;
        platformMediaAttachmentVideoData22.A06 = str8;
        platformMediaAttachmentVideoData22.A01 = d2;
        platformMediaAttachmentVideoData22.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        platformMediaAttachmentItem = new PlatformMediaAttachmentItem();
        platformMediaAttachmentItem.A06 = str4;
        platformMediaAttachmentItem.A01 = uriA04;
        platformMediaAttachmentItem.A00 = f;
        platformMediaAttachmentItem.A04 = ImmutableList.copyOf((Collection) C17700kr.A00);
        platformMediaAttachmentItem.A03 = platformMediaAttachmentVideoData22;
        platformMediaAttachmentItem.A08 = null;
        platformMediaAttachmentItem.A05 = null;
        platformMediaAttachmentItem.A0A = true;
        platformMediaAttachmentItem.A09 = z2;
        platformMediaAttachmentItem.A07 = null;
        platformMediaAttachmentItem.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38847Ib6 = (C38847Ib6) view;
        if (!platformMediaAttachmentItem.equals(c38847Ib6.A03)) {
        }
        c38847Ib6.setVisibility(0);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ITB itb = (ITB) c1gb;
                String str = this.A05;
                String str2 = itb.A05;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (this.A08 == itb.A08) {
                    FbUserSession fbUserSession = this.A04;
                    FbUserSession fbUserSession2 = itb.A04;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A09 == itb.A09 && Float.compare(this.A00, itb.A00) == 0 && this.A01 == itb.A01 && this.A02 == itb.A02 && this.A03 == itb.A03) {
                        String str3 = this.A06;
                        String str4 = itb.A06;
                        if (str3 != null) {
                            if (!str3.equals(str4)) {
                                return false;
                            }
                        } else if (str4 != null) {
                            return false;
                        }
                        String str5 = this.A07;
                        String str6 = itb.A07;
                        if (str5 != null) {
                            if (!str5.equals(str6)) {
                                return false;
                            }
                        } else if (str6 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C38847Ib6 c38847Ib6 = new C38847Ib6(context, null, 0);
        c38847Ib6.A01 = null;
        c38847Ib6.A03 = null;
        c38847Ib6.A02 = C271818c.A00(16494);
        c38847Ib6.A0E(C01932._name_removed__res_0x7f1e05ae);
        c38847Ib6.setOrientation(1);
        c38847Ib6.A00 = AbstractC07540Bh.A02(c38847Ib6, R.id._name_removed__res_0x7f0b11ac);
        c38847Ib6.A06 = AbstractC93754aD.A0e(c38847Ib6, R.id._name_removed__res_0x7f0b11a9);
        c38847Ib6.A07 = AbstractC93754aD.A0e(c38847Ib6, R.id._name_removed__res_0x7f0b11af);
        c38847Ib6.A04 = AbstractC93754aD.A0e(c38847Ib6, R.id._name_removed__res_0x7f0b11aa);
        c38847Ib6.A05 = AbstractC93754aD.A0e(c38847Ib6, R.id._name_removed__res_0x7f0b11a7);
        c38847Ib6.A02 = C271818c.A00(16494);
        c38847Ib6.A02 = C271818c.A00(16494);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38847Ib6;
    }
}
