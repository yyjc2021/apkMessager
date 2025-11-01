package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.plugins.receiver.xma.GenericXmaMemoryMedia;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.plugins.label.GenericXmaInformTreatmentLabel;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.plugins.warningscreen.GenericXmaWarningScreen;
import com.facebook.messaging.xma.template.plugins.core.media.blurredimage.GenericXmaBlurredSingleImage;
import com.facebook.messaging.xma.template.plugins.core.media.blurredvideo.GenericXmaBlurredSinglePlayable;
import com.facebook.messaging.xma.template.plugins.core.media.dxmalive.DxmaLiveMedia;
import com.facebook.messaging.xma.template.plugins.core.media.earlyaccess.GenericXmaEarlyAccessImage;
import com.facebook.messaging.xma.template.plugins.core.media.grid.GenericXmaGridMedia;
import com.facebook.messaging.xma.template.plugins.core.media.image.GenericXmaSingleImageMedia;
import com.facebook.messaging.xma.template.plugins.core.media.placeholder.GenericXmaPlaceholder;
import com.facebook.messaging.xma.template.plugins.core.media.playbuttonimage.GenericXmaVideoThumbnailWithPlayButton;
import com.facebook.messaging.xma.template.plugins.core.media.profileimage.GenericXmaProfileImageWithBlurredBackgroundMedia;
import com.facebook.messaging.xma.template.plugins.core.media.video.GenericXmaSinglePlayableMedia;
import com.facebook.messaging.xma.template.plugins.core.media.video.autoplay.GenericXmaAutoPlayableVideo;
import com.facebook.messaging.xma.template.plugins.core.media.youtube.GenericXmaYoutubePlayer;
import com.facebook.payments.p2p.messenger.plugins.xmacustommediarenderer.previewimagewithtextoverlay.P2pXmaPreviewImageWithTextOverlayImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183118jZ {
    public GenericXmaMemoryMedia A00;
    public GenericXmaInformTreatmentLabel A01;
    public GenericXmaWarningScreen A02;
    public GenericXmaBlurredSingleImage A03;
    public GenericXmaBlurredSinglePlayable A04;
    public DxmaLiveMedia A05;
    public GenericXmaEarlyAccessImage A06;
    public GenericXmaGridMedia A07;
    public GenericXmaSingleImageMedia A08;
    public GenericXmaPlaceholder A09;
    public GenericXmaVideoThumbnailWithPlayButton A0A;
    public GenericXmaProfileImageWithBlurredBackgroundMedia A0B;
    public GenericXmaSinglePlayableMedia A0C;
    public GenericXmaYoutubePlayer A0D;
    public P2pXmaPreviewImageWithTextOverlayImplementation A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public GenericXmaAutoPlayableVideo A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public final FbUserSession A0W;
    public final InterfaceC187048r6 A0Y;
    public final InterfaceC22305AjS A0Z;
    public final C181488gO A0b;
    public final Float A0c;
    public final Context A0d;
    public final C183098jX A0e;
    public final C4H2 A0X = C1Y9.A02;
    public final C1YE A0a = C1YE.A01;

    public C183118jZ(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, C183098jX c183098jX, Float f) {
        this.A0d = context;
        this.A0b = c181488gO;
        this.A0Z = interfaceC22305AjS;
        this.A0W = fbUserSession;
        this.A0Y = interfaceC187048r6;
        this.A0c = f;
        this.A0e = c183098jX;
    }

    public static boolean A00(C183118jZ c183118jZ) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c183118jZ.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.memories.receiver.xma.GenericXmaMemoryMedia");
            try {
                try {
                    Boolean boolBZU = c183118jZ.A0X.BZU("com.facebook.messaging.memories.plugins.receiver.MemoriesReceiverKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC205019o3.A00 != i || (bool = AbstractC205019o3.A01) == null) ? AbstractC205019o3.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        C181488gO c181488gO = c183118jZ.A0b;
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        Float f = c183118jZ.A0c;
                        AbstractC93764aE.A0j(1, fbUserSession, c181488gO, interfaceC22305AjS);
                        GenericXmaMemoryMedia genericXmaMemoryMedia = new GenericXmaMemoryMedia();
                        genericXmaMemoryMedia.A00 = fbUserSession;
                        genericXmaMemoryMedia.A02 = c181488gO;
                        genericXmaMemoryMedia.A01 = interfaceC22305AjS;
                        genericXmaMemoryMedia.A03 = f;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A00 = genericXmaMemoryMedia;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0K = obj;
                } catch (Exception e) {
                    c183118jZ.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0K != C1Y5.A03;
    }

    public static boolean A01(C183118jZ c183118jZ) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c183118jZ.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.wellbeing.harmfulcontent.informtreatment.label.GenericXmaInformTreatmentLabel");
            try {
                try {
                    Boolean boolBZU = c183118jZ.A0X.BZU("com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.plugins.WellbeingHarmfulcontentInformtreatmentKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC205049o6.A00 != i || (bool = AbstractC205049o6.A01) == null) ? AbstractC205049o6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        C181488gO c181488gO = c183118jZ.A0b;
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        AbstractC93764aE.A0j(1, interfaceC22305AjS, c181488gO, fbUserSession);
                        GenericXmaInformTreatmentLabel genericXmaInformTreatmentLabel = new GenericXmaInformTreatmentLabel();
                        genericXmaInformTreatmentLabel.A01 = interfaceC22305AjS;
                        genericXmaInformTreatmentLabel.A02 = c181488gO;
                        genericXmaInformTreatmentLabel.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A01 = genericXmaInformTreatmentLabel;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0L = obj;
                } catch (Exception e) {
                    c183118jZ.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0L != C1Y5.A03;
    }

    public static boolean A02(C183118jZ c183118jZ) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c183118jZ.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.wellbeing.harmfulcontent.informtreatment.warningscreen.GenericXmaWarningScreen");
            try {
                try {
                    Boolean boolBZU = c183118jZ.A0X.BZU("com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.plugins.WellbeingHarmfulcontentInformtreatmentKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC205049o6.A00 != i || (bool = AbstractC205049o6.A01) == null) ? AbstractC205049o6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        C181488gO c181488gO = c183118jZ.A0b;
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        AbstractC93764aE.A0j(1, interfaceC22305AjS, c181488gO, fbUserSession);
                        GenericXmaWarningScreen genericXmaWarningScreen = new GenericXmaWarningScreen();
                        genericXmaWarningScreen.A01 = interfaceC22305AjS;
                        genericXmaWarningScreen.A02 = c181488gO;
                        genericXmaWarningScreen.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A02 = genericXmaWarningScreen;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0M = obj;
                } catch (Exception e) {
                    c183118jZ.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0M != C1Y5.A03;
    }

    public static boolean A03(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.blurredimage.GenericXmaBlurredSingleImage");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        C181488gO c181488gO = c183118jZ.A0b;
                        InterfaceC187048r6 interfaceC187048r6 = c183118jZ.A0Y;
                        Float f = c183118jZ.A0c;
                        AbstractC93764aE.A0j(1, fbUserSession, interfaceC22305AjS, c181488gO);
                        GenericXmaBlurredSingleImage genericXmaBlurredSingleImage = new GenericXmaBlurredSingleImage();
                        genericXmaBlurredSingleImage.A00 = fbUserSession;
                        genericXmaBlurredSingleImage.A02 = interfaceC22305AjS;
                        genericXmaBlurredSingleImage.A03 = c181488gO;
                        genericXmaBlurredSingleImage.A01 = interfaceC187048r6;
                        genericXmaBlurredSingleImage.A04 = f;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A03 = genericXmaBlurredSingleImage;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0N = obj;
                } catch (Exception e) {
                    c183118jZ.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0N != C1Y5.A03;
    }

    public static boolean A04(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.blurredvideo.GenericXmaBlurredSinglePlayable");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        C181488gO c181488gO = c183118jZ.A0b;
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        AbstractC93764aE.A0j(1, interfaceC22305AjS, c181488gO, fbUserSession);
                        GenericXmaBlurredSinglePlayable genericXmaBlurredSinglePlayable = new GenericXmaBlurredSinglePlayable();
                        ((GenericXmaSinglePlayableMedia) genericXmaBlurredSinglePlayable).A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        genericXmaBlurredSinglePlayable.A01 = interfaceC22305AjS;
                        genericXmaBlurredSinglePlayable.A02 = c181488gO;
                        genericXmaBlurredSinglePlayable.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A04 = genericXmaBlurredSinglePlayable;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0O = obj;
                } catch (Exception e) {
                    c183118jZ.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0O != C1Y5.A03;
    }

    public static boolean A05(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.dxmalive.DxmaLiveMedia");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        Float f = c183118jZ.A0c;
                        C181488gO c181488gO = c183118jZ.A0b;
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        AbstractC93764aE.A0k(1, interfaceC22305AjS, c181488gO, fbUserSession);
                        DxmaLiveMedia dxmaLiveMedia = new DxmaLiveMedia();
                        dxmaLiveMedia.A02 = interfaceC22305AjS;
                        dxmaLiveMedia.A04 = f;
                        dxmaLiveMedia.A03 = c181488gO;
                        dxmaLiveMedia.A00 = fbUserSession;
                        dxmaLiveMedia.A01 = C273318u.A00(67609);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A05 = dxmaLiveMedia;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0P = obj;
                } catch (Exception e) {
                    c183118jZ.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0P != C1Y5.A03;
    }

    public static boolean A06(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.earlyaccess.GenericXmaEarlyAccessImage");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        Float f = c183118jZ.A0c;
                        C24750yX.A0H(fbUserSession, 1, interfaceC22305AjS);
                        GenericXmaEarlyAccessImage genericXmaEarlyAccessImage = new GenericXmaEarlyAccessImage();
                        genericXmaEarlyAccessImage.A00 = fbUserSession;
                        genericXmaEarlyAccessImage.A01 = interfaceC22305AjS;
                        genericXmaEarlyAccessImage.A02 = f;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A06 = genericXmaEarlyAccessImage;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0Q = obj;
                } catch (Exception e) {
                    c183118jZ.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0Q != C1Y5.A03;
    }

    public static boolean A07(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.placeholder.GenericXmaPlaceholder");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        Context context = c183118jZ.A0d;
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        C24750yX.A0H(context, 1, fbUserSession);
                        GenericXmaPlaceholder genericXmaPlaceholder = new GenericXmaPlaceholder();
                        genericXmaPlaceholder.A00 = context;
                        genericXmaPlaceholder.A01 = fbUserSession;
                        genericXmaPlaceholder.A03 = AbstractC165607oQ.A0N();
                        genericXmaPlaceholder.A02 = AbstractC165607oQ.A0M();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A09 = genericXmaPlaceholder;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0R = obj;
                } catch (Exception e) {
                    c183118jZ.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0R != C1Y5.A03;
    }

    public static boolean A08(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.profileimage.GenericXmaProfileImageWithBlurredBackgroundMedia");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        C24750yX.A0G(fbUserSession, 1);
                        GenericXmaProfileImageWithBlurredBackgroundMedia genericXmaProfileImageWithBlurredBackgroundMedia = new GenericXmaProfileImageWithBlurredBackgroundMedia();
                        genericXmaProfileImageWithBlurredBackgroundMedia.A00 = fbUserSession;
                        genericXmaProfileImageWithBlurredBackgroundMedia.A01 = C273318u.A00(67609);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A0B = genericXmaProfileImageWithBlurredBackgroundMedia;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0S = obj;
                } catch (Exception e) {
                    c183118jZ.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0S != C1Y5.A03;
    }

    public static boolean A09(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.video.GenericXmaSinglePlayableMedia");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        C24750yX.A0G(fbUserSession, 1);
                        GenericXmaSinglePlayableMedia genericXmaSinglePlayableMedia = new GenericXmaSinglePlayableMedia();
                        genericXmaSinglePlayableMedia.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A0C = genericXmaSinglePlayableMedia;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0T = obj;
                } catch (Exception e) {
                    c183118jZ.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0T != C1Y5.A03;
    }

    public static boolean A0A(C183118jZ c183118jZ) {
        Object obj;
        if (c183118jZ.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("messaging.xma.template.core.media.video.autoplay.GenericXmaAutoPlayableVideo");
            try {
                try {
                    if (AbstractC165647oU.A1N(c183118jZ.A0X, c1ye, atomicIntegerA15)) {
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        C24750yX.A0G(fbUserSession, 1);
                        GenericXmaAutoPlayableVideo genericXmaAutoPlayableVideo = new GenericXmaAutoPlayableVideo();
                        genericXmaAutoPlayableVideo.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A0J = genericXmaAutoPlayableVideo;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0U = obj;
                } catch (Exception e) {
                    c183118jZ.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0U != C1Y5.A03;
    }

    public static boolean A0B(C183118jZ c183118jZ) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c183118jZ.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c183118jZ.A0a;
            c1ye.A02("payments.p2p.messenger.xmacustommediarenderer.previewimagewithtextoverlay.P2pXmaPreviewImageWithTextOverlayImplementation");
            try {
                try {
                    Boolean boolBZU = c183118jZ.A0X.BZU("com.facebook.payments.p2p.messenger.plugins.xmacustommediarenderer.XmaCustomMediaRendererKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC199349bK.A00;
                        if (i2 != i || (bool = AbstractC199349bK.A01) == null) {
                            if (AbstractC199349bK.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("payments.p2p.messenger.xmacustommediarenderer.XmaCustomMediaRendererKillSwitch");
                                try {
                                    try {
                                        AbstractC199349bK.A01 = Boolean.valueOf(!C18N.A1X(C1CO.A08(), 36312651412673924L));
                                        AbstractC199349bK.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC199349bK.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        InterfaceC22305AjS interfaceC22305AjS = c183118jZ.A0Z;
                        FbUserSession fbUserSession = c183118jZ.A0W;
                        C24750yX.A0H(interfaceC22305AjS, 1, fbUserSession);
                        P2pXmaPreviewImageWithTextOverlayImplementation p2pXmaPreviewImageWithTextOverlayImplementation = new P2pXmaPreviewImageWithTextOverlayImplementation();
                        p2pXmaPreviewImageWithTextOverlayImplementation.A01 = interfaceC22305AjS;
                        p2pXmaPreviewImageWithTextOverlayImplementation.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c183118jZ.A0E = p2pXmaPreviewImageWithTextOverlayImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c183118jZ.A0V = obj;
                } catch (Exception e2) {
                    c183118jZ.A0V = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c183118jZ.A0V != C1Y5.A03;
    }
}
