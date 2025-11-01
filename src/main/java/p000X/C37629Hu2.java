package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.litho.LithoView;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.media.viewer.adapter.MediaPagerAdapter$MediaSaveState;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.messaging.sharedimage.sharedmediareactions.SharedMediaWithReactions;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaSourceAttributionData;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.CoverImagePlugin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.widget.FbImageView;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hu2 */
/* loaded from: classes8.dex */
public final class C37629Hu2 extends C0X5 {
    public C0X0 A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public J4J A05;
    public MediaPagerAdapter$MediaSaveState A06;
    public JVP A07;
    public JMN A08;
    public JMO A09;
    public MediaViewerTheme A0A;
    public ThreadKey A0B;
    public ThreadSummary A0C;
    public InterfaceC147926v3 A0D;
    public ImmutableList A0E;
    public Integer A0F;
    public Integer A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public int A0M;
    public Integer A0N;
    public Map A0O;
    public boolean A0P;

    private final int A00(int i) {
        ImmutableList immutableList = this.A0E;
        if (immutableList == null) {
            throw AnonymousClass001.A0O();
        }
        if (((MediaMessageItem) immutableList.get(i)).Ayd().A0R == C5VO.A0I || ((MediaMessageItem) immutableList.get(i)).Ayd().A0R == C5VO.A07) {
            return 1;
        }
        CallerContext callerContext = C39099IgW.A03;
        MediaMessageItem mediaMessageItem = (MediaMessageItem) AbstractC93744aC.A0g(immutableList, i);
        C24750yX.A0G(mediaMessageItem, 0);
        return ((mediaMessageItem instanceof DefaultPhotoMessageItem) && AbstractC177428Va.A01(((DefaultPhotoMessageItem) mediaMessageItem).A00)) ? 2 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6J9 A01(FbUserSession fbUserSession, MediaResource mediaResource, Boolean bool, Boolean bool2, Integer num, String str, String str2, int i, int i2, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        boolean z7;
        Uri uriA04 = mediaResource.A0G;
        if (!z3 && uriA04 != null && C24750yX.A03(uriA04).length() > 0 && C24750yX.areEqual(uriA04.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
            String strA0Y = AbstractC18140lj.A0Y(C24750yX.A03(uriA04), AbstractC10760Rg.A0Z(uriA04.getScheme(), "://"), "content://");
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0Y);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        C45V c45v = new C45V();
        c45v.A03 = uriA04;
        c45v.A04 = C4DM.A05;
        if (str != null) {
            c45v.A07 = str;
        }
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        EnumC132026Jf enumC132026Jf = z2 ? EnumC132026Jf.A02 : EnumC132026Jf.A03;
        C6J1 c6j1 = new C6J1();
        c6j1.A0Z = videoDataSource;
        c6j1.A0n = mediaResource.A0z;
        c6j1.A0N = (int) mediaResource.A08;
        c6j1.A2C = z;
        c6j1.A1W = z;
        c6j1.A14 = z6;
        c6j1.A10 = z6;
        c6j1.A0T = j;
        c6j1.A02(enumC132026Jf, TraceFieldType.TransportType);
        if (str2 != null) {
            c6j1.A02(str2, "thread_id");
        }
        String strA02 = mediaResource.A02();
        if (strA02 != null) {
            c6j1.A0s = strA02;
        }
        if (bool != null) {
            c6j1.A02(bool, AbstractC93724aA.A00(1251));
        }
        if (bool2 != null) {
            c6j1.A02(bool2, AbstractC93724aA.A00(1252));
        }
        if (num != null) {
            c6j1.A02(Integer.valueOf(num.intValue()), AbstractC165597oP.A00(206));
        }
        Float f = mediaResource.A0e;
        if (f != null) {
            c6j1.A02(String.valueOf(f.floatValue()), AbstractC165597oP.A00(760));
        }
        if (uriA04 == null || C24750yX.A03(uriA04).length() <= 0) {
            z7 = false;
        } else {
            z7 = true;
            if (!C24750yX.areEqual(uriA04.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
            }
        }
        if (z2 && z7 && z3 && !z4) {
            FbVpsController fbVpsController = (FbVpsController) C272118f.A01(49291);
            if (!fbVpsController.A0K()) {
                fbVpsController.A0E((C50942OhO) C1C7.A05(fbUserSession, 147562));
            }
            c6j1.A1O = true;
        }
        C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession, new VideoPlayerParams(c6j1));
        c6j8A0k.A00 = i / i2;
        c6j8A0k.A05 = z5;
        Uri uri = mediaResource.A0F;
        if (uri != null) {
            c6j8A0k.A04(C2CD.A00(uri), "CoverImageParamsKey");
        }
        return c6j8A0k.A01();
    }

    public static void A02() {
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604472962194642L);
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604472962260179L);
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604472962325716L);
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604472962456789L);
    }

    private final void A03() throws Resources.NotFoundException {
        J4J j4j = this.A05;
        if (j4j != null) {
            View view = j4j.A01;
            if (view instanceof C37312HnF) {
                C37312HnF c37312HnF = (C37312HnF) view;
                C167327sI c167327sIA00 = C37312HnF.A00(c37312HnF);
                if (c167327sIA00 != null) {
                    c167327sIA00.Cgd(EnumC105054wK.A2g);
                }
                C167327sI c167327sIA002 = C37312HnF.A00(c37312HnF);
                if (c167327sIA002 != null) {
                    c167327sIA002.Cub(EnumC105054wK.A2g, 0);
                }
                ((C37312HnF) j4j.A01).A05 = null;
            } else if (view instanceof C39099IgW) {
                ((RichVideoPlayer) view).Cgd(EnumC105054wK.A2g);
                ((C39099IgW) j4j.A01).A02 = null;
            } else if (view instanceof C39100IgX) {
                ((RichVideoPlayer) view).Cgd(EnumC105054wK.A2g);
                C39100IgX c39100IgX = (C39100IgX) j4j.A01;
                c39100IgX.A05 = null;
                c39100IgX.A07.A02 = null;
            }
            C39238IkA c39238IkA = j4j.A02;
            if (c39238IkA != null && (c39238IkA.A0c || c39238IkA.A0U != null)) {
                c39238IkA.A06(false);
            }
            this.A05 = null;
        }
    }

    @Override // p000X.C0X5
    public int A0D() {
        ImmutableList immutableList = this.A0E;
        if (immutableList != null) {
            return immutableList.size();
        }
        return 0;
    }

    @Override // p000X.C0X5
    public int A0E(Object obj) {
        String strAyR;
        String str;
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof C39238IkA)) {
            return -2;
        }
        C39238IkA c39238IkA = (C39238IkA) obj;
        int iA0D = A0D();
        for (int i = 0; i < iA0D; i++) {
            MediaMessageItem mediaMessageItemA0J = A0J(i);
            if (mediaMessageItemA0J != null && (strAyR = mediaMessageItemA0J.AyR()) != null && (str = c39238IkA.A0W) != null && str.equalsIgnoreCase(strAyR)) {
                c39238IkA.setTag(AbstractC10760Rg.A0V("position_", i));
                return i;
            }
        }
        return -2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:834:0x07a3, code lost:
    
        if (r3 == null) goto L835;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1007:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x0d40  */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x0d50  */
    /* JADX WARN: Removed duplicated region for block: B:1034:0x0d58  */
    /* JADX WARN: Removed duplicated region for block: B:1041:0x0d7e  */
    /* JADX WARN: Removed duplicated region for block: B:1048:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:1057:0x0dd0  */
    /* JADX WARN: Removed duplicated region for block: B:1064:0x0df6  */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x0e1a  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x0ed5  */
    /* JADX WARN: Removed duplicated region for block: B:1116:0x0ef1  */
    /* JADX WARN: Removed duplicated region for block: B:1119:0x0ef9  */
    /* JADX WARN: Removed duplicated region for block: B:1139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x033e A[PHI: r13
      0x033e: PHI (r13v1 java.lang.String) = 
      (r13v0 java.lang.String)
      (r13v0 java.lang.String)
      (r13v0 java.lang.String)
      (r13v16 java.lang.String)
      (r13v22 java.lang.String)
     binds: [B:656:0x0263, B:658:0x026c, B:667:0x0316, B:698:0x0420, B:674:0x033c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:835:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:842:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:902:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:915:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:951:0x0bdb  */
    /* JADX WARN: Removed duplicated region for block: B:961:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x0c51  */
    /* JADX WARN: Removed duplicated region for block: B:967:0x0c55  */
    /* JADX WARN: Removed duplicated region for block: B:968:0x0c5a  */
    /* JADX WARN: Removed duplicated region for block: B:972:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:982:0x0c94  */
    /* JADX WARN: Removed duplicated region for block: B:985:0x0c9c  */
    /* JADX WARN: Removed duplicated region for block: B:994:0x0cc2  */
    /* JADX WARN: Type inference failed for: r0v105, types: [X.IgW, com.facebook.video.player.FbVideoView, com.facebook.video.player.RichVideoPlayer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v146, types: [X.IgX, android.view.View, com.facebook.video.player.FbVideoView, com.facebook.video.player.RichVideoPlayer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v148, types: [X.HnF, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v2, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r5v77, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r6v30, types: [android.view.LayoutInflater] */
    @Override // p000X.C0X5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0F(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        C194979Hm c194979Hm;
        IFJ ifj;
        String str;
        boolean z;
        Integer num;
        int i2;
        Integer num2;
        Drawable c1729685v;
        Integer numValueOf;
        Uri uri;
        ImageAttachmentUris imageAttachmentUris;
        String str2;
        int i3;
        int i4;
        C39242IkF c39242IkF;
        RoundedCornersFrameLayout roundedCornersFrameLayout;
        CharSequence charSequence;
        RoundedCornersFrameLayout roundedCornersFrameLayout2;
        FbImageView fbImageView;
        boolean z2;
        String strAyR;
        Boolean boolA0q;
        Boolean boolA0q2;
        SharedMedia sharedMedia;
        C193859Dd c193859DdA00;
        ThreadKey threadKey;
        boolean zA1J;
        boolean z3;
        ThreadKey threadKey2;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        boolean zA1X;
        long j2;
        ThreadKey threadKey3;
        ThreadKey threadKey4;
        ThreadKey threadKey5;
        AnonymousClass636 anonymousClass636;
        AnonymousClass636 anonymousClass6362;
        C24750yX.A0G(viewGroup, 0);
        ImmutableList immutableList = this.A0E;
        if (immutableList == null) {
            return AnonymousClass001.A0S();
        }
        if (i == 0 && this.A0F == null) {
            this.A0F = 0;
        }
        MediaMessageItem mediaMessageItem = (MediaMessageItem) immutableList.get(i);
        int size = immutableList.size();
        MediaPagerAdapter$MediaSaveState mediaPagerAdapter$MediaSaveState = this.A06;
        Boolean boolValueOf = null;
        if (C24750yX.areEqual(mediaPagerAdapter$MediaSaveState != null ? mediaPagerAdapter$MediaSaveState.A02 : null, mediaMessageItem.AzM())) {
            MediaPagerAdapter$MediaSaveState mediaPagerAdapter$MediaSaveState2 = this.A06;
            ifj = mediaPagerAdapter$MediaSaveState2 != null ? mediaPagerAdapter$MediaSaveState2.A00 : null;
            c194979Hm = mediaPagerAdapter$MediaSaveState2 != null ? mediaPagerAdapter$MediaSaveState2.A01 : null;
            this.A06 = null;
        } else {
            c194979Hm = null;
            ifj = null;
        }
        Context contextA0B = AbstractC93734aB.A0B(viewGroup);
        FbUserSession fbUserSession = this.A02;
        C0X0 c0x0 = this.A00;
        LifecycleOwner lifecycleOwner = this.A01;
        boolean z4 = this.A0J;
        ThreadKey threadKey6 = this.A0B;
        MediaViewerTheme mediaViewerTheme = this.A0A;
        C157927ar c157927ar = C157927ar.A00;
        Integer num3 = this.A0G;
        boolean zA00 = c157927ar.A00(fbUserSession, threadKey6, num3);
        ThreadSummary threadSummary = this.A0C;
        AbstractC93764aE.A0k(2, fbUserSession, c0x0, lifecycleOwner);
        C24750yX.A0G(mediaViewerTheme, 9);
        C39238IkA c39238IkA = new C39238IkA(contextA0B);
        c39238IkA.A07 = fbUserSession;
        c39238IkA.A05 = c0x0;
        c39238IkA.A06 = lifecycleOwner;
        c39238IkA.A0P = mediaMessageItem;
        c39238IkA.A0e = z4;
        c39238IkA.A0c = false;
        c39238IkA.A0N = threadKey6;
        c39238IkA.A0M = mediaViewerTheme;
        c39238IkA.A0d = zA00;
        c39238IkA.A0O = threadSummary;
        c39238IkA.A0f = mediaMessageItem.BY4();
        c39238IkA.A08 = CallerContext.A0B("MediaMessageView");
        c39238IkA.A0B = C273318u.A00(67609);
        c39238IkA.A0C = C273518x.A00(16710);
        c39238IkA.A0A = C273518x.A00(67762);
        c39238IkA.A0D = new C194979Hm(AnonymousClass001.A1S(c39238IkA.A0U), false, 5);
        c39238IkA.A01 = mediaMessageItem.B3e();
        c39238IkA.A02 = mediaMessageItem.B3h();
        Context context = c39238IkA.getContext();
        c39238IkA.A00 = AbstractC165627oS.A04(context);
        MediaMessageItem mediaMessageItem2 = c39238IkA.A0P;
        c39238IkA.A0W = mediaMessageItem2.AyR();
        Uri uriBJV = mediaMessageItem2.BJV();
        if (uriBJV == null) {
            uriBJV = mediaMessageItem2.AsZ();
        }
        c39238IkA.A03 = uriBJV;
        c39238IkA.A0X = mediaMessageItem2.BDX();
        C53F c53f = C53F.A0P;
        C53G c53gA00 = C53T.A00(c53f);
        ((HTF) c53gA00).A0A = ((C85Z) C273418w.A0D(c39238IkA.A0B)).A00();
        c53gA00.A01(InterfaceC84623wX.A01);
        MediaResource mediaResourceAyd = c39238IkA.A0P.Ayd();
        if (mediaResourceAyd.A0y != null && mediaResourceAyd.A03()) {
            c53gA00.A06(AbstractC22352AkD.A06(context.getColor(C01872._name_removed__res_0x7f180258)));
        }
        c39238IkA.A0b = c39238IkA.A0P.BZv();
        c39238IkA.A09 = AbstractC22352AkD.A0G(c53gA00);
        MediaMessageItem mediaMessageItem3 = c39238IkA.A0P;
        Message messageAzZ = mediaMessageItem3.AzZ();
        if (messageAzZ != null && (threadKey5 = messageAzZ.A0V) != null && c39238IkA.A0e) {
            if (threadKey5.A1T()) {
                HighlightsTabMetadata highlightsTabMetadata = mediaMessageItem3.Ayd().A0b;
                if (highlightsTabMetadata == null || (anonymousClass6362 = highlightsTabMetadata.A01) == null) {
                    anonymousClass6362 = AnonymousClass636.A09;
                }
                if (anonymousClass6362 != AnonymousClass636.A09) {
                    anonymousClass6362.A00();
                }
            }
            if (threadKey5.A15()) {
                HighlightsTabMetadata highlightsTabMetadata2 = c39238IkA.A0P.Ayd().A0b;
                if (highlightsTabMetadata2 == null || (anonymousClass636 = highlightsTabMetadata2.A01) == null) {
                    anonymousClass636 = AnonymousClass636.A09;
                }
                if (anonymousClass636 != AnonymousClass636.A09) {
                    anonymousClass636.A00();
                }
            }
        }
        Message messageAzZ2 = c39238IkA.A0P.AzZ();
        boolean zA0b = false;
        if (c39238IkA.A0b && c39238IkA.A0e && messageAzZ2 != null && !messageAzZ2.A2H) {
            if (AbstractC31971Xk.A00(context)) {
                C273418w.A0D(c39238IkA.A0A);
                if (C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367842078L)) {
                    ThreadSummary threadSummary2 = c39238IkA.A0O;
                    Attachment attachment = null;
                    if (threadSummary2 == null || (threadKey3 = threadSummary2.A0i) == null || !threadKey3.A17() || (threadKey4 = threadSummary2.A0g) == null) {
                        zA1J = false;
                        if (AbstractC182408iA.A05(messageAzZ2)) {
                            ImmutableList immutableList2 = messageAzZ2.A10;
                            if (immutableList2 != null) {
                                Iterator it = immutableList2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    ?? next = it.next();
                                    String str3 = ((Attachment) next).A0H;
                                    if (str3 != null && !AbstractC18130li.A0Q(str3) && str3.equals(c39238IkA.A0P.AyR())) {
                                        attachment = next;
                                        break;
                                    }
                                }
                                attachment = attachment;
                            }
                            ThreadKey threadKey7 = c39238IkA.A0N;
                            C273418w.A0D(c39238IkA.A0A);
                            FbUserSession fbUserSession2 = c39238IkA.A07;
                            if (threadKey7 == null || !threadKey7.A15()) {
                                z3 = false;
                                if (!c39238IkA.A0P.BWc() || ((attachment != null && attachment.A0Q) || z3)) {
                                    Capabilities capabilities = messageAzZ2.A0i;
                                    threadKey2 = c39238IkA.A0N;
                                    if (threadKey2 == null) {
                                        ThreadKey threadKey8 = c39238IkA.A0N;
                                        if (threadKey8 == null) {
                                            if (z3) {
                                                C273418w.A0D(c39238IkA.A0A);
                                                if (!C18N.A1X(C1CO.A0B(fbUserSession2, 0), 36324634367252247L) || c39238IkA.A0P.BWc()) {
                                                    C272118f.A01(16759);
                                                    boolean zA0B = C2A7.A0B(fbUserSession2, messageAzZ2);
                                                    C34781ei c34781ei = (C34781ei) C273418w.A0D(c39238IkA.A0A);
                                                    if (zA0B) {
                                                        interfaceC90164IoA08 = C1CO.A0B(fbUserSession2, 0);
                                                        zA0b = false;
                                                        if (threadKey7 != null) {
                                                            if (c34781ei.A1T(AbstractC93744aC.A0n(threadKey7))) {
                                                                j = 36324634366662416L;
                                                            } else if (threadKey7.A1R() || threadKey7.A13()) {
                                                                j = 36324634366334731L;
                                                            } else if (!threadKey7.A15()) {
                                                                if (!zA1J) {
                                                                    zA1J = threadKey7.A1J();
                                                                    if (!zA1J || threadKey7.A1P()) {
                                                                    }
                                                                }
                                                            }
                                                            zA0b = C18N.A1X(interfaceC90164IoA08, j);
                                                        }
                                                    } else {
                                                        C24750yX.A0G(fbUserSession2, 0);
                                                        zA0b = false;
                                                        if (threadKey7 != null) {
                                                            if (threadKey7.A1R()) {
                                                                interfaceC90164IoA08 = C1CO.A08();
                                                                j = 36324634366400268L;
                                                                zA0b = C18N.A1X(interfaceC90164IoA08, j);
                                                            } else {
                                                                zA0b = threadKey7.A15() ? C34781ei.A0b(fbUserSession2) : !zA1J ? C18N.A1X(C1CO.A08(), 36324634367317784L) : C18N.A1X(C1CO.A08(), 36324634367317784L);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (threadKey8.A15()) {
                                            C273418w.A0D(c39238IkA.A0A);
                                            if (!C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367907615L) || (capabilities != null && capabilities.A00(278))) {
                                                if (threadKey8.A15()) {
                                                    C273418w.A0D(c39238IkA.A0A);
                                                    if (!C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367448858L) || (capabilities != null && capabilities.A00(256))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else if (threadKey2.A1R()) {
                                        C273418w.A0D(c39238IkA.A0A);
                                        if (!C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367907615L) || (capabilities != null && capabilities.A00(278))) {
                                            if (threadKey2.A1R()) {
                                                C273418w.A0D(c39238IkA.A0A);
                                                if (!C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367383321L) || (capabilities != null && capabilities.A00(256))) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                z3 = true;
                                if (!C34781ei.A0b(fbUserSession2)) {
                                }
                                if (!c39238IkA.A0P.BWc()) {
                                    Capabilities capabilities2 = messageAzZ2.A0i;
                                    threadKey2 = c39238IkA.A0N;
                                    if (threadKey2 == null) {
                                    }
                                }
                            }
                        } else if (AbstractC182408iA.A08(messageAzZ2)) {
                            C273418w.A0D(c39238IkA.A0A);
                            FbUserSession fbUserSession3 = c39238IkA.A07;
                            ThreadKey threadKey9 = c39238IkA.A0N;
                            InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSession3, 0);
                            if (threadKey9 != null) {
                                if (threadKey9.A15()) {
                                    j2 = 36321052377171099L;
                                } else if (threadKey9.A1R()) {
                                    j2 = 36321052377105562L;
                                } else if (threadKey9.A13()) {
                                    j2 = 36321052377302172L;
                                } else if (zA1J || threadKey9.A1J() || threadKey9.A1P()) {
                                    zA1X = C18N.A1X(C1CO.A08(), 36324634367317784L);
                                    if (zA1X) {
                                        zA0b = true;
                                    }
                                }
                                zA1X = C18N.A1X(interfaceC90164IoA0B, j2);
                                if (zA1X) {
                                }
                            }
                        }
                    } else {
                        zA1J = true;
                        if (!C1289065j.A01(AbstractC165617oR.A0j(threadKey4), threadSummary2.A06)) {
                        }
                        if (AbstractC182408iA.A05(messageAzZ2)) {
                        }
                    }
                }
            }
        }
        c39238IkA.A0Z = zA0b;
        Message messageAzZ3 = c39238IkA.A0P.AzZ();
        boolean zA1X2 = false;
        if (messageAzZ3 != null && (threadKey = messageAzZ3.A0V) != null) {
            boolean zA13 = threadKey.A13();
            C273418w.A0D(c39238IkA.A0A);
            zA1X2 = C18N.A1X(AbstractC93734aB.A0o(c39238IkA.A07, 0), zA13 ? 72341001750124835L : 72341001750649126L);
        }
        c39238IkA.A0Y = zA1X2;
        c39238IkA.A0a = AnonymousClass001.A1S(c39238IkA.A0P.Ayd().A0T);
        C170217xE c170217xE = (C170217xE) AbstractC29061Hl.A06(c39238IkA.A07, 68562);
        Message messageAzZ4 = c39238IkA.A0P.AzZ();
        WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = messageAzZ4 != null ? messageAzZ4.A0x : null;
        String strA0t = null;
        if (wearablesAttributionMessageMetadata != null && C18N.A1X(C1CO.A03(), 72343050449528270L) && (c193859DdA00 = c170217xE.A00.A00(wearablesAttributionMessageMetadata)) != null) {
            strA0t = c193859DdA00.A0t(115008749);
        }
        c39238IkA.A0V = strA0t;
        c39238IkA.setContentView(C01932._name_removed__res_0x7f1e06dd);
        c39238IkA.A0Q = (FbLinearLayout) AbstractC07540Bh.A02(c39238IkA, R.id._name_removed__res_0x7f0b0d82);
        c39238IkA.A04 = (RelativeLayout) AbstractC07540Bh.A02(c39238IkA, R.id._name_removed__res_0x7f0b0d81);
        c39238IkA.A0I = (LithoView) AbstractC07540Bh.A02(c39238IkA, R.id._name_removed__res_0x7f0b0d92);
        RelativeLayout relativeLayout = c39238IkA.A04;
        String str4 = "mediaMessageContainer";
        if (relativeLayout != null) {
            K0K.A00(relativeLayout, c39238IkA, 5);
            RelativeLayout relativeLayout2 = c39238IkA.A04;
            if (relativeLayout2 != null) {
                c39238IkA.A0T = (RoundedCornersFrameLayout) AbstractC07540Bh.A02(relativeLayout2, R.id._name_removed__res_0x7f0b1355);
                c39238IkA.A0E = new LithoView(context);
                FbImageView fbImageView2 = new FbImageView(context);
                c39238IkA.A0R = fbImageView2;
                C18Q.A0L(context, fbImageView2, C01872._name_removed__res_0x7f180258);
                AbstractC22355AkG.A15(fbImageView2, -1);
                K09.A01(fbImageView2, c39238IkA, 96);
                RoundedCornersFrameLayout roundedCornersFrameLayout3 = new RoundedCornersFrameLayout(context);
                c39238IkA.A0S = roundedCornersFrameLayout3;
                roundedCornersFrameLayout3.setLayoutParams(C39238IkA.A00(c39238IkA));
                if (!c39238IkA.A0c) {
                    boolean z5 = c39238IkA.A0U != null;
                    if (z5) {
                        c39238IkA.A06(false);
                    } else {
                        c39238IkA.A05();
                    }
                    LithoView lithoView = new LithoView(context);
                    c39238IkA.A0H = lithoView;
                    C41681s6 c41681s6 = lithoView.A0A;
                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A0R();
                    c26uA01.A1v(AnonymousClass277.ALL, 0.0f);
                    c26uA01.A2R(C28u.FLEX_END);
                    C2GG c2ggA05 = C2GF.A05(c41681s6);
                    C45761zk c45761zkA0D = AbstractC165617oR.A0D(c39238IkA.A0C);
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4G;
                    EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
                    c2ggA05.A2S(c45761zkA0D.A05(enumC34131dQ, enumC45771zl));
                    c2ggA05.A2R(C01872._name_removed__res_0x7f1801a0);
                    c2ggA05.A0R();
                    AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
                    c2ggA05.A23(anonymousClass277, 2132344837);
                    c2ggA05.A1N(2132344837);
                    c2ggA05.A1a(AbstractC165607oQ.A0b(new C22554AnZ(c39238IkA, 48)));
                    c26uA01.A2O(c2ggA05);
                    lithoView.A11(c26uA01.A00);
                    RelativeLayout relativeLayout3 = c39238IkA.A04;
                    if (relativeLayout3 != null) {
                        LithoView lithoView2 = (LithoView) AbstractC07540Bh.A02(relativeLayout3, R.id._name_removed__res_0x7f0b129a);
                        C24750yX.A0G(lithoView2, 0);
                        c39238IkA.A0J = lithoView2;
                        boolean z6 = c39238IkA.A0a;
                        if (z6) {
                            MediaSourceAttributionData mediaSourceAttributionData = c39238IkA.A0P.Ayd().A0T;
                            if (mediaSourceAttributionData != null) {
                                MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
                                LithoView lithoView3 = c39238IkA.A0I;
                                if (lithoView3 == null) {
                                    str4 = "mediaSourcePillView";
                                    C24750yX.A0O(str4);
                                } else {
                                    ThreadKey threadKey10 = c39238IkA.A0N;
                                    FbUserSession fbUserSession4 = c39238IkA.A07;
                                    C18P.A1J(migColorSchemeA0Y, fbUserSession4);
                                    C24505Bgs c24505Bgs = new C24505Bgs();
                                    c24505Bgs.A02 = migColorSchemeA0Y;
                                    c24505Bgs.A01 = threadKey10;
                                    c24505Bgs.A00 = fbUserSession4;
                                    c24505Bgs.A03 = mediaSourceAttributionData;
                                    c24505Bgs.A04 = AnonymousClass016.A00(C0RG.A0C, new C29680DwZ(c24505Bgs, 23));
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView3.A11(c24505Bgs);
                                }
                            }
                            c39238IkA.A08(true);
                            if (!z6) {
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c39238IkA.A0L = new JQ6(this, c39238IkA);
                            if (this.A0L) {
                            }
                            if (mediaMessageItem instanceof SharedMediaWithReactions) {
                            }
                            num = this.A0F;
                            if (num == null) {
                            }
                        } else {
                            if (!z6) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                if (c39238IkA.A0Z) {
                                    C273418w.A0D(c39238IkA.A0A);
                                    if (C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367186710L)) {
                                        arrayListA0t.add(C39238IkA.A01(c39238IkA));
                                    } else {
                                        LithoView lithoView4 = new LithoView(context);
                                        c39238IkA.A0G = lithoView4;
                                        C26u c26uA0h = AbstractC36436HSr.A0h(lithoView4.A0A, null, 0);
                                        c26uA0h.A0R();
                                        c26uA0h.A2U();
                                        c26uA0h.A2S(EnumC49622Gn.FLEX_END);
                                        lithoView4.A11(AbstractC165607oQ.A0X(c26uA0h, C39238IkA.A01(c39238IkA)));
                                    }
                                }
                                if (!arrayListA0t.isEmpty()) {
                                    if (!arrayListA0t.isEmpty()) {
                                        LithoView lithoView5 = new LithoView(context);
                                        c39238IkA.A0F = lithoView5;
                                        C41681s6 c41681s62 = lithoView5.A0A;
                                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s62, null);
                                        anonymousClass273A01.A0K();
                                        anonymousClass273A01.A0R();
                                        anonymousClass273A01.A2U();
                                        anonymousClass273A01.A2V();
                                        int iMin = Math.min(2, arrayListA0t.size());
                                        for (int i5 = 0; i5 < iMin; i5++) {
                                            Object obj = arrayListA0t.get(i5);
                                            C24750yX.A0C(obj);
                                            C26u c26uA012 = C26D.A01(c41681s62, null, 0);
                                            c26uA012.A2P((C1GB) obj);
                                            c26uA012.A1t(AnonymousClass277.START, 16.0f);
                                            c26uA012.A1t(anonymousClass277, 16.0f);
                                            anonymousClass273A01.A2O(c26uA012);
                                        }
                                        lithoView5.A11(anonymousClass273A01.A00);
                                    }
                                    FbLinearLayout fbLinearLayout = c39238IkA.A0Q;
                                    if (fbLinearLayout == null) {
                                        str4 = "mediaMessageLayout";
                                        C24750yX.A0O(str4);
                                    } else {
                                        fbLinearLayout.addView(c39238IkA.A0F);
                                    }
                                }
                                CharSequence charSequence2 = c39238IkA.A0V;
                                if (charSequence2 != null && charSequence2.length() != 0) {
                                    String strValueOf = String.valueOf(charSequence2);
                                    if (c39238IkA.A0K == null) {
                                        LithoView lithoView6 = new LithoView(context);
                                        c39238IkA.A0K = lithoView6;
                                        MigColorScheme migColorSchemeA0Y2 = AbstractC93754aD.A0Y(context);
                                        MediaMessageItem mediaMessageItem4 = c39238IkA.A0P;
                                        if ((mediaMessageItem4 instanceof SharedMedia) && (sharedMedia = (SharedMedia) mediaMessageItem4) != null) {
                                            FbUserSession fbUserSession5 = c39238IkA.A07;
                                            MediaViewerTheme mediaViewerTheme2 = c39238IkA.A0M;
                                            boolean z7 = c39238IkA.A0b;
                                            String str5 = sharedMedia.A04;
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            String str6 = sharedMedia.A06;
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            String strA02 = sharedMedia.A03.A02();
                                            if (strA02 == null) {
                                                strA02 = "";
                                            }
                                            AbstractC22363AkO.A1U(fbUserSession5, migColorSchemeA0Y2, mediaViewerTheme2, strValueOf);
                                            INY iny = new INY();
                                            iny.A00 = fbUserSession5;
                                            iny.A02 = migColorSchemeA0Y2;
                                            iny.A01 = mediaViewerTheme2;
                                            iny.A03 = strValueOf;
                                            iny.A07 = z7;
                                            iny.A04 = str5;
                                            iny.A05 = str6;
                                            iny.A06 = strA02;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView6.A11(iny);
                                        }
                                    }
                                }
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c39238IkA.A0L = new JQ6(this, c39238IkA);
                            if (this.A0L) {
                                A0L(contextA0B, c194979Hm, c39238IkA, mediaMessageItem);
                            } else {
                                this.A0L = false;
                                JVP jvp = this.A07;
                                if (jvp != null) {
                                    jvp.A00(false);
                                }
                            }
                            if (mediaMessageItem instanceof SharedMediaWithReactions) {
                                str = null;
                                z = false;
                            } else {
                                str = ((SharedMediaWithReactions) mediaMessageItem).A01;
                                z = true;
                            }
                            num = this.A0F;
                            if (num == null) {
                                int iIntValue = num.intValue();
                                Integer num4 = this.A0N;
                                if (num4 == null) {
                                    i2 = 0;
                                    int iA08 = C18N.A08(C1CO.A03(), 72622554037617753L);
                                    num2 = this.A0N;
                                    if (num2 != null) {
                                        int iIntValue2 = num2.intValue();
                                        if (iA08 > 0) {
                                            int i6 = iIntValue2 - iA08;
                                            if (i - iIntValue2 > 0) {
                                                i6 = iIntValue2 + iA08;
                                            }
                                            MediaMessageItem mediaMessageItem5 = (MediaMessageItem) AbstractC12100Xa.A0a(immutableList, i6);
                                            if (mediaMessageItem5 != null) {
                                                ThreadKey threadKey11 = this.A0B;
                                                boolean z8 = true;
                                                if (!threadKey11.A15() && !threadKey11.A1D()) {
                                                    z8 = false;
                                                }
                                                boolean zA1X3 = C18N.A1X(C1CO.A03(), 72341079059732965L);
                                                if (z8 && zA1X3 && mediaMessageItem5.Ayd().A0R == C5VO.A0I) {
                                                    String strA0k = C18O.A0k(C1CO.A03(), 72904029013475665L);
                                                    MediaResource mediaResourceAyd2 = mediaMessageItem5.Ayd();
                                                    String strA022 = mediaResourceAyd2.A02();
                                                    String strA03 = C24750yX.A03(mediaResourceAyd2.A0G);
                                                    if (strA022 != null && !AbstractC202589jF.A00(strA0k)) {
                                                        ((C189208vl) C272118f.A01(69570)).A02(PlayerOrigin.A0S, EnumC51004OiO.A0R, C88d.A0B, EnumC189278vs.A0l, strA022, strA03, "", AbstractC93724aA.A00(1613), false, true);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (A00(i) != 1) {
                                        if (((C40900JXd) C273418w.A0D(this.A03)).A00(threadKey6)) {
                                            JMO jmo = this.A09;
                                            boolean zA1P = AnonymousClass001.A1P(immutableList.size(), 1);
                                            ?? c37312HnF = new C37312HnF(contextA0B, null, 0);
                                            c37312HnF.A07 = threadKey6;
                                            c37312HnF.A06 = jmo;
                                            c37312HnF.A0B = num3;
                                            c37312HnF.A0D = zA1P;
                                            c37312HnF.A00 = fbUserSession;
                                            c37312HnF.A03 = C273518x.A00(66885);
                                            c37312HnF.A02 = C273518x.A00(16759);
                                            c37312HnF.A01 = C273318u.A00(83242);
                                            c37312HnF.A0A = (C188728ux) C272118f.A01(69208);
                                            Integer num5 = c37312HnF.A0B;
                                            c37312HnF.A08 = (num5 == C0RG.A00 || num5 == C0RG.A0Y) ? PlayerOrigin.A0W : num5 == C0RG.A01 ? PlayerOrigin.A0U : PlayerOrigin.A0S;
                                            c37312HnF.A04 = (LithoView) AbstractC07540Bh.A02(LayoutInflater.from(contextA0B).inflate(C01932._name_removed__res_0x7f1e03fb, c37312HnF, true), R.id._name_removed__res_0x7f0b0982);
                                            c37312HnF.A09 = new C6IC(null, AbstractC165627oS.A0N());
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c37312HnF.A05 = new JMI(this);
                                            MediaResource mediaResourceAyd3 = mediaMessageItem.Ayd();
                                            int iB3h = mediaMessageItem.B3h();
                                            int iB3e = mediaMessageItem.B3e();
                                            Message messageAzZ5 = mediaMessageItem.AzZ();
                                            Integer numValueOf2 = Integer.valueOf(i2);
                                            C24750yX.A0G(mediaResourceAyd3, 1);
                                            c37312HnF.A0C = mediaResourceAyd3.A02();
                                            ThreadKey threadKey12 = c37312HnF.A07;
                                            if (threadKey12 != null) {
                                                boolean z9 = threadKey12.A15();
                                                boolean zA1X4 = C18N.A1X(C1CO.A08(), 36322997983858351L);
                                                ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322997984382642L);
                                                String strA0n = threadKey12 != null ? AbstractC93744aC.A0n(threadKey12) : null;
                                                A02();
                                                if (messageAzZ5 != null) {
                                                    C273418w.A0G(c37312HnF.A02);
                                                    boolValueOf = Boolean.valueOf(C2A7.A0B(fbUserSession, messageAzZ5));
                                                    boolA0q2 = AbstractC22353AkE.A0q(AbstractC29281Ij.A0A(messageAzZ5.A1q));
                                                } else {
                                                    boolA0q2 = null;
                                                }
                                                ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622554037879898L);
                                                C6J9 c6j9A01 = A01(fbUserSession, mediaResourceAyd3, boolValueOf, boolA0q2, numValueOf2, str, strA0n, iB3h, iB3e, C18N.A0B(C1CO.A08(), 36604472964619480L), true, z9, zA1X4, z, c37312HnF.A0D, C18N.A1X(C1CO.A08(), 36322997987856071L));
                                                C189248vp c189248vp = (C189248vp) C272118f.A01(67588);
                                                FbVpsController fbVpsController = (FbVpsController) C272118f.A01(49291);
                                                if (C18N.A1X(C1CO.A03(), 72341079061371374L) && fbVpsController.A0K()) {
                                                    VideoPlayerParams videoPlayerParams = c6j9A01.A03;
                                                    C24750yX.A0B(videoPlayerParams);
                                                    C189248vp.A00(fbUserSession, C6I3.A09, c37312HnF.A08, videoPlayerParams, c189248vp, EnumC141916kS.UNSPECIFIED, C18N.A1X(C1CO.A03(), 72341079061305837L));
                                                }
                                                GestureDetector gestureDetector = new GestureDetector(c37312HnF.getContext(), new C37216HkY(c37312HnF, 5));
                                                if (!c37312HnF.A0G) {
                                                    c37312HnF.A0G = true;
                                                    String str7 = c37312HnF.A0C;
                                                    if (str7 != null) {
                                                        c37312HnF.A09.Cm7(new C39291IlP(fbUserSession, c37312HnF, str7));
                                                    }
                                                }
                                                PlayerOrigin playerOrigin = c37312HnF.A08;
                                                C39106Ige c39106Ige = new C39106Ige(c37312HnF);
                                                C6IC c6ic = c37312HnF.A09;
                                                C24750yX.A0G(playerOrigin, 4);
                                                INL inl = new INL();
                                                inl.A01 = fbUserSession;
                                                inl.A02 = threadKey12;
                                                inl.A03 = playerOrigin;
                                                inl.A05 = c6j9A01;
                                                inl.A00 = gestureDetector;
                                                inl.A04 = c39106Ige;
                                                inl.A06 = c6ic;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c37312HnF.A04.A10(inl);
                                                c39242IkF = c37312HnF;
                                            }
                                        } else {
                                            ?? c39100IgX = new C39100IgX(contextA0B, null, 0);
                                            c39100IgX.A01 = fbUserSession;
                                            c39100IgX.A0B = num3;
                                            C39144IhK c39144IhK = new C39144IhK(contextA0B, fbUserSession, threadKey6);
                                            c39100IgX.A07 = c39144IhK;
                                            CallerContext callerContext = C39100IgX.A0G;
                                            CoverImagePlugin coverImagePlugin = new CoverImagePlugin(contextA0B, callerContext);
                                            c39100IgX.A08 = coverImagePlugin;
                                            c39100IgX.A02 = C273318u.A00(83242);
                                            boolean zA1U = AnonymousClass001.A1U(AbstractC272018e.A07(contextA0B, 98486));
                                            if (threadKey6 != null) {
                                                boolean z10 = threadKey6.A15();
                                                c39100IgX.A0D = z10;
                                                c39100IgX.A03 = C273518x.A00(16759);
                                                c39100IgX.A04 = C273518x.A00(69201);
                                                c39100IgX.A0C = threadKey6 != null ? AbstractC93744aC.A0n(threadKey6) : null;
                                                c39100IgX.A09 = (C188728ux) C272118f.A01(69208);
                                                c39100IgX.A00 = new GestureDetector(contextA0B, new C37216HkY(c39100IgX, 6));
                                                c39100IgX.A0E = ((C40900JXd) C273418w.A0D(c39100IgX.A02)).A01(threadKey6);
                                                Integer num6 = c39100IgX.A0B;
                                                c39100IgX.A0O((num6 == C0RG.A00 || num6 == C0RG.A0Y) ? PlayerOrigin.A0V : num6 == C0RG.A01 ? PlayerOrigin.A0T : (threadKey6 == null || !threadKey6.A15()) ? PlayerOrigin.A0Z : PlayerOrigin.A0R);
                                                c39100IgX.A0K(C6I3.A09);
                                                if (!coverImagePlugin.A00) {
                                                    coverImagePlugin.A00 = true;
                                                    ImageView imageView = ((HWW) coverImagePlugin).A00;
                                                    if (imageView != null) {
                                                        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                                                    }
                                                }
                                                c39100IgX.A0R(coverImagePlugin);
                                                c39100IgX.A0R(new LoadingSpinnerPlugin(contextA0B));
                                                c39100IgX.A0R(c39144IhK);
                                                if (zA1U) {
                                                    c39100IgX.A0R(new C39158Ihb(contextA0B));
                                                }
                                                c39100IgX.setOnTouchListener(new ViewOnTouchListenerC42255K0m(c39100IgX, 6));
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c39100IgX.A05 = new JMJ(this);
                                                c39100IgX.A07.A02 = new JMU(c39100IgX);
                                                c39100IgX.A06 = this.A09;
                                                if (!this.A0J) {
                                                    c39100IgX.BSK();
                                                }
                                                MediaResource mediaResourceAyd4 = mediaMessageItem.Ayd();
                                                int iB3h2 = mediaMessageItem.B3h();
                                                int iB3e2 = mediaMessageItem.B3e();
                                                Message messageAzZ6 = mediaMessageItem.AzZ();
                                                Integer numValueOf3 = Integer.valueOf(i2);
                                                C24750yX.A0G(mediaResourceAyd4, 0);
                                                FbUserSession fbUserSession6 = c39100IgX.A01;
                                                boolean z11 = c39100IgX.A0D;
                                                boolean zA1X5 = C18N.A1X(C1CO.A0B(fbUserSession6, 0), 36322997983858351L);
                                                ((MobileConfigUnsafeContext) C1CO.A0B(c39100IgX.A01, 0)).Ac4(36322997984382642L);
                                                String str8 = c39100IgX.A0C;
                                                A02();
                                                if (messageAzZ6 != null) {
                                                    C273418w.A0G(c39100IgX.A03);
                                                    boolValueOf = Boolean.valueOf(C2A7.A0B(fbUserSession6, messageAzZ6));
                                                    boolA0q = AbstractC22353AkE.A0q(AbstractC29281Ij.A0A(messageAzZ6.A1q));
                                                } else {
                                                    boolA0q = null;
                                                }
                                                ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622554037879898L);
                                                C6J9 c6j9A012 = A01(fbUserSession6, mediaResourceAyd4, boolValueOf, boolA0q, numValueOf3, str, str8, iB3h2, iB3e2, -1L, false, z11, zA1X5, z, false, false);
                                                if (c39100IgX.A0A == null) {
                                                    C39290IlO c39290IlO = new C39290IlO(c39100IgX, c6j9A012.A03());
                                                    c39100IgX.A0A = c39290IlO;
                                                    C6IC c6ic2 = c39100IgX.A0B;
                                                    if (c6ic2 != null) {
                                                        c6ic2.Cm7(c39290IlO);
                                                    }
                                                }
                                                c39100IgX.A0P(c6j9A012);
                                                EnumC105054wK enumC105054wK = EnumC105054wK.A2f;
                                                c39100IgX.D1c(enumC105054wK, false);
                                                ImageView imageViewA0F = c39100IgX.A0F();
                                                if (imageViewA0F != null) {
                                                    AbstractC1286864n.A01(mediaResourceAyd4.A0F, imageViewA0F, HTG.A01(InterfaceC84623wX.A05, C53T.A00(c53f)), callerContext);
                                                }
                                                c39100IgX.A08.A0k(true);
                                                c39242IkF = c39100IgX;
                                                if (ifj != null) {
                                                    c39100IgX.Cub(enumC105054wK, ifj.A00);
                                                    c39242IkF = c39100IgX;
                                                    if (ifj.A01) {
                                                        c39100IgX.ChJ(enumC105054wK);
                                                        c39242IkF = c39100IgX;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (A00(i) == 2) {
                                        ?? c39099IgW = new C39099IgW(contextA0B, null, 0);
                                        c39099IgW.A00 = C273318u.A01(contextA0B, 66532);
                                        c39099IgW.A01 = AbstractC165607oQ.A0J();
                                        c39099IgW.A0O(PlayerOrigin.A0a);
                                        c39099IgW.A0K(C6I3.A0B);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c39099IgW.A02 = new JMK(this);
                                        boolean z12 = mediaMessageItem instanceof DefaultPhotoMessageItem;
                                        c39242IkF = c39099IgW;
                                        if (z12) {
                                            DefaultPhotoMessageItem defaultPhotoMessageItem = (DefaultPhotoMessageItem) mediaMessageItem;
                                            ImageAttachmentData imageAttachmentData = defaultPhotoMessageItem.A00;
                                            MediaResource mediaResource = imageAttachmentData.A09;
                                            if (mediaResource != null) {
                                                boolValueOf = mediaResource.A0F;
                                                uri = mediaResource.A0E;
                                            } else {
                                                uri = null;
                                            }
                                            if (mediaResource != null) {
                                                Uri uri2 = mediaResource.A0G;
                                                if (AbstractC177428Va.A00(uri2) && uri2 != null) {
                                                    ImageAttachmentData imageAttachmentData2 = defaultPhotoMessageItem.A00;
                                                    i3 = imageAttachmentData2.A03;
                                                    i4 = imageAttachmentData2.A02;
                                                    str2 = null;
                                                } else if (imageAttachmentData.A07 != C8VT.MP4 || (imageAttachmentUris = imageAttachmentData.A05) == null || (uri2 = imageAttachmentUris.A02) == null || C0CU.A02(uri2)) {
                                                    String str9 = imageAttachmentData.A0C;
                                                    c39242IkF = c39099IgW;
                                                    if (str9 != null) {
                                                        C273418w.A0J(c39099IgW.A01, new C49937O4w(6, imageAttachmentData, boolValueOf, mediaMessageItem, uri, fbUserSession, c39099IgW), ((C177928Xo) C273418w.A0D(c39099IgW.A00)).A00(fbUserSession, C39099IgW.A03, str9, "video/mp4", Math.max(imageAttachmentData.A03, imageAttachmentData.A02)));
                                                        c39242IkF = c39099IgW;
                                                    }
                                                } else {
                                                    str2 = imageAttachmentData.A0C;
                                                    ImageAttachmentData imageAttachmentData3 = defaultPhotoMessageItem.A00;
                                                    i3 = imageAttachmentData3.A03;
                                                    i4 = imageAttachmentData3.A02;
                                                }
                                                C39099IgW.A00(uri2, boolValueOf, uri, fbUserSession, c39099IgW, str2, i3, i4);
                                                c39242IkF = c39099IgW;
                                            }
                                        }
                                    } else {
                                        C39242IkF c39242IkF2 = new C39242IkF(contextA0B, null, 0);
                                        c39242IkF2.A01 = fbUserSession;
                                        c39242IkF2.A0D = threadKey6;
                                        c39242IkF2.A03 = C273518x.A00(67673);
                                        c39242IkF2.A04 = C273518x.A00(66543);
                                        c39242IkF2.A07 = C273318u.A00(49282);
                                        c39242IkF2.A06 = ECF.A0X();
                                        c39242IkF2.A08 = C273518x.A00(16440);
                                        c39242IkF2.A05 = C273318u.A00(67991);
                                        C53G c53gA002 = C53T.A00(c53f);
                                        c39242IkF2.A02 = c53gA002;
                                        c39242IkF2.A0G = true;
                                        c39242IkF2.A0E = QuickPerformanceLoggerProvider.getQPLInstance();
                                        c39242IkF2.setContentView(C01932._name_removed__res_0x7f1e05a7);
                                        ImageView imageViewA0P = AbstractC36436HSr.A0P(c39242IkF2, R.id._name_removed__res_0x7f0b11c1);
                                        imageViewA0P.setImageDrawable(((C45761zk) C272118f.A01(16710)).A0B(EnumC34131dQ.A5m, enumC45771zl, -1));
                                        C62O c62oA0T = AbstractC22353AkE.A0T();
                                        c62oA0T.setCornerRadius(128.0f);
                                        c62oA0T.setAlpha(153);
                                        c62oA0T.setColor(-16777216);
                                        imageViewA0P.setBackground(c62oA0T);
                                        imageViewA0P.setVisibility(AbstractC165627oS.A01(c39242IkF2.A0F ? 1 : 0));
                                        imageViewA0P.setPadding(20, 20, 20, 20);
                                        c39242IkF2.A00 = imageViewA0P;
                                        if (C18N.A1X(C1CO.A03(), 72340525009540502L)) {
                                            C41731sB c41731sB = AbstractC22352AkD.A0L(contextA0B).A0E;
                                            C24750yX.A0C(c41731sB);
                                            c1729685v = new C1729685v(fbUserSession, c41731sB);
                                        } else {
                                            C8k6 c8k6 = new C8k6(contextA0B, (C113465Tw) C273418w.A0D(c39242IkF2.A07));
                                            c8k6.A00 = c8k6.A05.getColor(C01872._name_removed__res_0x7f180055);
                                            c8k6.invalidateSelf();
                                            c8k6.A03 = false;
                                            c8k6.A01 = -1;
                                            c8k6.invalidateSelf();
                                            c8k6.setLevel((int) (0.05f * 10000.0f));
                                            c8k6.invalidateSelf();
                                            c1729685v = c8k6;
                                        }
                                        c53gA002.A0C = c1729685v;
                                        c39242IkF2.A0C = (ZoomablePhotoMessageVitoView) AbstractC07540Bh.A02(c39242IkF2, R.id._name_removed__res_0x7f0b112c);
                                        c53gA002.A01 = 0;
                                        C42662KGg c42662KGg = new C42662KGg();
                                        C42661KGf c42661KGf = new C42661KGf(c39242IkF2);
                                        synchronized (c42662KGg) {
                                            c42662KGg.A00.add(c42661KGf);
                                        }
                                        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = c39242IkF2.A0C;
                                        if (zoomablePhotoMessageVitoView != null) {
                                            zoomablePhotoMessageVitoView.A02 = c42662KGg;
                                            zoomablePhotoMessageVitoView.A01.A04.A02 = 3.0f;
                                            zoomablePhotoMessageVitoView.A00 = new C37212HkU(c39242IkF2);
                                        }
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        ThreadSummary threadSummary3 = this.A0C;
                                        if (threadSummary3 != null) {
                                            Long l = threadSummary3.A1Y;
                                            InterfaceC147926v3 interfaceC147926v3 = this.A0D;
                                            MediaResource mediaResourceAyd5 = mediaMessageItem.Ayd();
                                            C24750yX.A0G(mediaResourceAyd5, 0);
                                            Uri uri3 = mediaResourceAyd5.A0G;
                                            String str10 = mediaResourceAyd5.A0y;
                                            if (str10 == null) {
                                                str10 = "";
                                            }
                                            C83A c83aA01 = AnonymousClass839.A01(uri3, str10, mediaResourceAyd5.A0Q.equals(EnumC113715Vc.A04));
                                            int iOrdinal = mediaResourceAyd5.A0R.ordinal();
                                            int i7 = 2;
                                            if (iOrdinal == 0) {
                                                numValueOf = Integer.valueOf(i7);
                                                c83aA01.A01 = numValueOf;
                                                c83aA01.A00 = Boolean.valueOf(mediaResourceAyd5.A16);
                                                c83aA01.A06 = AbstractC93724aA.A00(863);
                                                ThreadKey threadKey13 = threadSummary3.A0i;
                                                c83aA01.A05 = threadKey13.A15() ? l : Long.valueOf(threadKey13.A04);
                                                c83aA01.A04 = l;
                                                this.A0O = interfaceC147926v3.AyY(fbUserSession, null, new C83B(c83aA01), size);
                                            } else if (iOrdinal != 1) {
                                                numValueOf = null;
                                                c83aA01.A01 = numValueOf;
                                                c83aA01.A00 = Boolean.valueOf(mediaResourceAyd5.A16);
                                                c83aA01.A06 = AbstractC93724aA.A00(863);
                                                ThreadKey threadKey132 = threadSummary3.A0i;
                                                c83aA01.A05 = threadKey132.A15() ? l : Long.valueOf(threadKey132.A04);
                                                c83aA01.A04 = l;
                                                this.A0O = interfaceC147926v3.AyY(fbUserSession, null, new C83B(c83aA01), size);
                                            } else {
                                                i7 = 4;
                                                numValueOf = Integer.valueOf(i7);
                                                c83aA01.A01 = numValueOf;
                                                c83aA01.A00 = Boolean.valueOf(mediaResourceAyd5.A16);
                                                c83aA01.A06 = AbstractC93724aA.A00(863);
                                                ThreadKey threadKey1322 = threadSummary3.A0i;
                                                c83aA01.A05 = threadKey1322.A15() ? l : Long.valueOf(threadKey1322.A04);
                                                c83aA01.A04 = l;
                                                this.A0O = interfaceC147926v3.AyY(fbUserSession, null, new C83B(c83aA01), size);
                                            }
                                        }
                                        if (C24750yX.areEqual(mediaMessageItem.Ayd().A0y, EnumC118355hZ.A02.value) || C24750yX.areEqual(mediaMessageItem.Ayd().A0y, EnumC118355hZ.A08.value)) {
                                            boolean z13 = this.A0H;
                                            c39242IkF2.A0F = z13;
                                            if (z13) {
                                                K09.A01(c39242IkF2.A00, c39242IkF2, 91);
                                                C39242IkF.A00(c39242IkF2, false);
                                            }
                                        }
                                        c39242IkF2.A01(mediaMessageItem, this.A0O, this.A0K, c157927ar.A00(fbUserSession, threadKey6, num3));
                                        c39242IkF2.A0B = this.A08;
                                        c39242IkF2.A09 = new JQ7(this, i);
                                        c39242IkF = c39242IkF2;
                                    }
                                    roundedCornersFrameLayout = c39238IkA.A0T;
                                    if (roundedCornersFrameLayout == null) {
                                        roundedCornersFrameLayout.addView(c39242IkF);
                                        if (!c39238IkA.A0c) {
                                            boolean z14 = c39238IkA.A0U != null;
                                            if (z14) {
                                                FbImageView fbImageView3 = c39238IkA.A0R;
                                                if (fbImageView3 != null) {
                                                    AbstractC1286864n.A01(c39238IkA.A03, fbImageView3, c39238IkA.A09, c39238IkA.A08);
                                                    int i8 = fbImageView3.getVisibility() != 0 ? 0 : 8;
                                                    c39242IkF.setVisibility(i8);
                                                }
                                            }
                                            RoundedCornersFrameLayout roundedCornersFrameLayout4 = c39238IkA.A0S;
                                            String str11 = "blurFrameLayout";
                                            if (roundedCornersFrameLayout4 != null) {
                                                FbImageView fbImageView4 = c39238IkA.A0R;
                                                if (fbImageView4 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                roundedCornersFrameLayout4.addView(fbImageView4);
                                                RoundedCornersFrameLayout roundedCornersFrameLayout5 = c39238IkA.A0S;
                                                if (roundedCornersFrameLayout5 != null) {
                                                    LithoView lithoView7 = c39238IkA.A0E;
                                                    if (lithoView7 == null) {
                                                        str11 = "blurredMediaInfoView";
                                                    } else {
                                                        roundedCornersFrameLayout5.addView(lithoView7);
                                                        RoundedCornersFrameLayout roundedCornersFrameLayout6 = c39238IkA.A0T;
                                                        if (roundedCornersFrameLayout6 != null) {
                                                            RoundedCornersFrameLayout roundedCornersFrameLayout7 = c39238IkA.A0S;
                                                            if (roundedCornersFrameLayout7 != null) {
                                                                roundedCornersFrameLayout6.addView(roundedCornersFrameLayout7);
                                                                if (c39238IkA.A0f) {
                                                                    RoundedCornersFrameLayout roundedCornersFrameLayout8 = c39238IkA.A0T;
                                                                    if (roundedCornersFrameLayout8 != null) {
                                                                        LithoView lithoView8 = c39238IkA.A0H;
                                                                        if (lithoView8 == null) {
                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                        }
                                                                        roundedCornersFrameLayout8.addView(lithoView8);
                                                                        charSequence = c39238IkA.A0V;
                                                                        if (charSequence != null) {
                                                                        }
                                                                        if (c39238IkA.A0Z) {
                                                                            C273418w.A0D(c39238IkA.A0A);
                                                                            if (!C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367186710L)) {
                                                                            }
                                                                        }
                                                                        fbImageView = c39238IkA.A0R;
                                                                        z2 = false;
                                                                        if (fbImageView != null) {
                                                                            z2 = true;
                                                                        }
                                                                        c39238IkA.A07(!z2);
                                                                        c39238IkA.setTag(AbstractC10760Rg.A0V("position_", i));
                                                                        if (this.A0J) {
                                                                        }
                                                                        viewGroup.addView(c39238IkA);
                                                                        strAyR = mediaMessageItem.AyR();
                                                                        if (strAyR == null) {
                                                                        }
                                                                        if (this.A0G == C0RG.A0u) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    charSequence = c39238IkA.A0V;
                                                                    if (charSequence != null || charSequence.length() == 0 || (lithoView = c39238IkA.A0K) == null) {
                                                                        if (c39238IkA.A0Z && c39238IkA.A0G != null) {
                                                                            C273418w.A0D(c39238IkA.A0A);
                                                                            if (!C18N.A1X(C1CO.A0B(c39238IkA.A07, 0), 36324634367186710L)) {
                                                                                roundedCornersFrameLayout2 = c39238IkA.A0T;
                                                                                if (roundedCornersFrameLayout2 != null) {
                                                                                    LithoView lithoView9 = c39238IkA.A0G;
                                                                                    if (lithoView9 == null) {
                                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                                    }
                                                                                    roundedCornersFrameLayout2.addView(lithoView9);
                                                                                }
                                                                            }
                                                                        }
                                                                        fbImageView = c39238IkA.A0R;
                                                                        z2 = false;
                                                                        if (fbImageView != null && fbImageView.getVisibility() == 0) {
                                                                            z2 = true;
                                                                        }
                                                                        c39238IkA.A07(!z2);
                                                                        c39238IkA.setTag(AbstractC10760Rg.A0V("position_", i));
                                                                        if (this.A0J) {
                                                                            Resources resources = viewGroup.getResources();
                                                                            int iA0A = AbstractC36436HSr.A0A(resources);
                                                                            c39238IkA.setPadding(iA0A, iA0A, iA0A, AbstractC40421JDq.A00(resources, this.A0I));
                                                                        }
                                                                        viewGroup.addView(c39238IkA);
                                                                        strAyR = mediaMessageItem.AyR();
                                                                        if (strAyR == null) {
                                                                            strAyR = "";
                                                                        }
                                                                        if (this.A0G == C0RG.A0u) {
                                                                            return c39238IkA;
                                                                        }
                                                                        C36507HWh c36507HWh = (C36507HWh) AbstractC29061Hl.A06(this.A02, 82005);
                                                                        HUZ huz = new HUZ(c39238IkA, C36507HWh.A02, AbstractC93724aA.A00(1402), strAyR);
                                                                        long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(strAyR));
                                                                        CO2 co2 = CO2.A0C;
                                                                        KKC kkc = new KKC();
                                                                        kkc.A00 = jA0A;
                                                                        kkc.A01 = co2;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c36507HWh.A00(kkc, huz);
                                                                        return c39238IkA;
                                                                    }
                                                                    roundedCornersFrameLayout2 = c39238IkA.A0T;
                                                                }
                                                            }
                                                        }
                                                        C24750yX.A0O("roundedCornersView");
                                                    }
                                                }
                                            }
                                            C24750yX.A0O(str11);
                                        }
                                    } else {
                                        C24750yX.A0O("roundedCornersView");
                                    }
                                } else {
                                    int iIntValue3 = num4.intValue();
                                    if (iIntValue3 > i) {
                                        i2 = iIntValue - 1;
                                    } else {
                                        i2 = iIntValue + 1;
                                        if (iIntValue3 >= i) {
                                        }
                                    }
                                    int iA082 = C18N.A08(C1CO.A03(), 72622554037617753L);
                                    num2 = this.A0N;
                                    if (num2 != null) {
                                    }
                                    if (A00(i) != 1) {
                                    }
                                    roundedCornersFrameLayout = c39238IkA.A0T;
                                    if (roundedCornersFrameLayout == null) {
                                    }
                                }
                            }
                        }
                    } else {
                        C24750yX.A0O(str4);
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) throws Resources.NotFoundException {
        C39238IkA c39238IkA;
        JVP jvp;
        View view;
        C24750yX.A0G(obj, 2);
        if (obj instanceof C39238IkA) {
            c39238IkA = (C39238IkA) obj;
            obj = c39238IkA.A04();
            FbImageView fbImageView = c39238IkA.A0R;
            if (fbImageView != null && fbImageView.getVisibility() == 0 && (jvp = this.A07) != null) {
                C40995JaQ c40995JaQ = jvp.A00;
                MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
                if (mediaMessageItemA03 == null || !AbstractC41818JoB.A02(c40995JaQ.A04, mediaMessageItemA03)) {
                    JMM jmm = c40995JaQ.A0A;
                    if (jmm != null) {
                        C41971Jsi c41971Jsi = jmm.A00.A0T;
                        if (c41971Jsi != null) {
                            view = c41971Jsi.A03;
                            view.setVisibility(8);
                        }
                        C24750yX.A0O("mediaViewOverlayController");
                        throw C0RU.createAndThrow();
                    }
                } else {
                    JMM jmm2 = c40995JaQ.A0A;
                    if (jmm2 != null) {
                        C41971Jsi c41971Jsi2 = jmm2.A00.A0T;
                        if (c41971Jsi2 != null) {
                            C40235J5y c40235J5y = c41971Jsi2.A0m;
                            if (c40235J5y != null) {
                                c40235J5y.A01.setVisibility(8);
                            }
                            C40236J5z c40236J5z = c41971Jsi2.A0o;
                            if (c40236J5z != null) {
                                view = c40236J5z.A01;
                                view.setVisibility(8);
                            }
                        }
                        C24750yX.A0O("mediaViewOverlayController");
                        throw C0RU.createAndThrow();
                    }
                }
            }
        } else {
            c39238IkA = null;
        }
        J4J j4j = this.A05;
        if ((j4j != null ? j4j.A01 : null) != obj) {
            A03();
        }
        if (obj instanceof C39099IgW) {
            ((RichVideoPlayer) obj).ChJ(EnumC105054wK.A09);
        }
        if (this.A0P && (obj instanceof InterfaceC44576Kyw)) {
            ((InterfaceC44576Kyw) obj).ChY(this.A0M);
        }
        if (obj instanceof View) {
            View view2 = (View) obj;
            C24750yX.A0G(view2, 2);
            J4J j4j2 = new J4J();
            j4j2.A00 = i;
            j4j2.A01 = view2;
            j4j2.A02 = c39238IkA;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A05 = j4j2;
            this.A0P = false;
            this.A0M = 0;
        }
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) throws Resources.NotFoundException {
        AbstractC93754aD.A1K(viewGroup, obj);
        J4J j4j = this.A05;
        if (j4j != null && j4j.A01 == obj) {
            A03();
        }
        viewGroup.removeView((View) obj);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, view, obj);
        if (view == obj) {
            return zA0Q;
        }
        return false;
    }

    public final MediaMessageItem A0J(int i) {
        this.A0N = Integer.valueOf(i);
        ImmutableList immutableList = this.A0E;
        if (immutableList == null || i >= immutableList.size()) {
            return null;
        }
        return (MediaMessageItem) immutableList.get(i);
    }

    public final void A0K(int i) {
        J4J j4j = this.A05;
        if (j4j == null) {
            this.A0P = true;
            this.A0M = i;
            return;
        }
        this.A0P = false;
        this.A0M = 0;
        KeyEvent.Callback callback = j4j.A01;
        if (callback instanceof InterfaceC44576Kyw) {
            ((InterfaceC44576Kyw) callback).ChY(i);
        }
    }

    public final void A0L(Context context, C194979Hm c194979Hm, C39238IkA c39238IkA, MediaMessageItem mediaMessageItem) throws Resources.NotFoundException {
        C24750yX.A0G(context, 0);
        C1282862g c1282862gA00 = mediaMessageItem instanceof SharedMedia ? ((AbstractC188088tg) C273418w.A0D(this.A04)).A00(context, C0RG.A0C, mediaMessageItem) : null;
        boolean zA02 = ((C182088hX) C28231Dh.A01(context, 68367)).A02(this.A0C);
        if (zA02 || c1282862gA00 != null) {
            if (c194979Hm != null) {
                if (c194979Hm.A00) {
                    boolean z = c194979Hm.A01;
                    C1282862g c1282862gA01 = ((AbstractC188088tg) C273418w.A0D(this.A04)).A01(context, mediaMessageItem, z);
                    c39238IkA.A0c = z;
                    c39238IkA.A0U = c1282862gA01;
                    if (z || c1282862gA01 != null) {
                        c39238IkA.A06(false);
                        return;
                    }
                }
            } else if (zA02) {
                c39238IkA.setVisibility(8);
                mediaMessageItem.AEy(context, this.A02, new C40881JWk(context, this, c39238IkA, mediaMessageItem));
                return;
            } else {
                c39238IkA.A0c = false;
                c39238IkA.A0U = c1282862gA00;
                if (c1282862gA00 != null) {
                    c39238IkA.A06(true);
                    return;
                }
            }
        }
        c39238IkA.A05();
    }
}
