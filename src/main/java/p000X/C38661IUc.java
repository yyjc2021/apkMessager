package p000X;

import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.common.InboxAdsVideo;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38661IUc extends AbstractC63432tz {
    public static final CallerContext A08 = CallerContext.A0C("InboxAdsVideoComponentSpec", "InboxAdsVideoComponentSpec");
    public static final EnumC26001CMv A09 = EnumC26001CMv.DEFAULT;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsData A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC26001CMv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsPostclickRenderState A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C38661IUc() {
        super("InboxAdsVideoCardComponent");
        this.A02 = A09;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            ((C38661IUc) c4aq).A03.A03((C65K) c89744Gn.A03[0], 0);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 474447108) {
            C4AQ c4aq2 = c89744Gn.A00.A01;
            Object obj2 = c89744Gn.A03[0];
            float f = ((C2KK) obj).A00;
            C38661IUc c38661IUc = (C38661IUc) c4aq2;
            boolean z = c38661IUc.A07;
            JVD jvd = c38661IUc.A04;
            if (f >= 100.0f && jvd != null) {
                AbstractC36438HSt.A1R(jvd, obj2, z ? 1 : 0);
                jvd.A00(obj2.toString());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c5  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C2HE c2heA0i;
        C2HE c2heA0i2;
        C2HE c2heA05;
        C26u c26uA01;
        boolean z;
        C22824AsI c22824AsIA05;
        boolean z2;
        C26u c26uA012;
        String str;
        IWN iwn = (IWN) AbstractC165617oR.A0K(c41681s6);
        MigColorScheme migColorScheme = this.A06;
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A05;
        EnumC26001CMv enumC26001CMv = this.A02;
        boolean z3 = this.A07;
        JVD jvd = this.A04;
        C6J9 c6j9 = iwn.A01;
        K4T k4t = iwn.A00;
        AbstractC272018e.A05(101264);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A15(migColorScheme.Az7());
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        IUB iub = new IUB();
        IH0 ih0 = new IH0(iub, c41681s6, 0, 0);
        ih0.A03 = new String[]{"colorScheme", "cropToFit", "richVideoPlayerParams", "videoPlaybackController"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        ih0.A02 = bitSetA1D;
        ih0.A01 = iub;
        ih0.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iub.A02 = migColorScheme;
        bitSetA1D.set(0);
        iub.A03 = c6j9;
        bitSetA1D.set(2);
        iub.A00 = k4t;
        bitSetA1D.set(3);
        iub.A01 = jvd;
        iub.A04 = inboxAdsPostclickRenderState.A09;
        bitSetA1D.set(1);
        iub.A05 = z3;
        c26uA014.A2O(ih0);
        InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsData);
        String str2 = inboxAdsMediaInfoA00.A0H;
        if (str2 == null || AbstractC36438HSt.A1a(str2)) {
            c2heA0i = null;
        } else {
            c2heA0i = AbstractC22359AkK.A0i(c41681s6, str2, false);
            c2heA0i.A2d();
            c2heA0i.A2U();
            c2heA0i.A2p(migColorScheme);
            c2heA0i.A2A("inbox_ad_postclick_headline");
            c2heA0i.A1a(c41681s6.A0F(C38661IUc.class, "InboxAdsVideoCardComponent", new Object[]{C65K.A0D}));
        }
        String str3 = inboxAdsMediaInfoA00.A0D;
        if (str3 == null || AbstractC36438HSt.A1a(str3)) {
            c2heA0i2 = null;
        } else {
            c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, str3, false);
            c2heA0i2.A2Z();
            c2heA0i2.A2V();
            c2heA0i2.A2p(migColorScheme);
            c2heA0i2.A2A("inbox_ad_postclick_card_description");
            c2heA0i2.A1a(c41681s6.A0F(C38661IUc.class, "InboxAdsVideoCardComponent", new Object[]{C65K.A02}));
        }
        AdCallToAction adCallToAction = inboxAdsMediaInfoA00.A04;
        if (adCallToAction == null || (str = adCallToAction.A01) == null || AbstractC36438HSt.A1a(str) || C65H.A00(inboxAdsMediaInfoA00) || !inboxAdsMediaInfoA00.A0J) {
            c2heA05 = null;
        } else {
            c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2v(false);
            c2heA05.A2q(str);
            c2heA05.A2Z();
            c2heA05.A2V();
            c2heA05.A2g(1);
            c2heA05.A2p(migColorScheme);
            c2heA05.A2A("inbox_ad_postclick_normalized_domain");
            c2heA05.A1a(c41681s6.A0F(C38661IUc.class, "InboxAdsVideoCardComponent", new Object[]{C65K.A0J}));
        }
        int i = 2;
        if (c2heA0i2 != null) {
            if (c2heA0i != null) {
                i = 1;
                c2heA0i.A2g(1);
            }
            c2heA0i2.A2g(i);
        } else {
            if (c2heA0i == null) {
                if (c2heA05 == null) {
                    c26uA01 = null;
                }
                if (inboxAdsPostclickRenderState.A07) {
                    z = inboxAdsPostclickRenderState.A08;
                }
                if (adCallToAction != null || z) {
                    c22824AsIA05 = null;
                } else {
                    c22824AsIA05 = C22825AsJ.A05(c41681s6);
                    c22824AsIA05.A2L("");
                    c22824AsIA05.A2T(adCallToAction.A00());
                    c22824AsIA05.A2R(migColorScheme);
                    c22824AsIA05.A2A("inbox_ad_postclick_cta");
                    AbstractC36436HSr.A1P(c22824AsIA05, c41681s6, C38661IUc.class, "InboxAdsVideoCardComponent", new Object[]{C65K.A05});
                    c22824AsIA05.A0L();
                }
                if (c26uA01 == null || c22824AsIA05 != null) {
                    if (c26uA01 != null) {
                        z2 = true;
                        if (c22824AsIA05 == null) {
                        }
                        c26uA012 = C26D.A01(c41681s6, null, 0);
                        if (z2) {
                            c26uA01 = C26D.A01(c41681s6, null, 0);
                            c26uA01.A0K();
                        }
                        c26uA012.A2O(c26uA01);
                        c26uA012.A2O(c22824AsIA05);
                        c26uA012.A1s(AnonymousClass277.ALL, 12.0f);
                        c26uA012.A0K();
                    } else if (c22824AsIA05 != null) {
                        c26uA01.A0r(12.0f);
                        c26uA01.A0K();
                    }
                    z2 = false;
                    c26uA012 = C26D.A01(c41681s6, null, 0);
                    if (z2) {
                    }
                    c26uA012.A2O(c26uA01);
                    c26uA012.A2O(c22824AsIA05);
                    c26uA012.A1s(AnonymousClass277.ALL, 12.0f);
                    c26uA012.A0K();
                } else {
                    c26uA012 = null;
                }
                c26uA014.A2O(c26uA012);
                c26uA014.A0K();
                c26uA013.A2O(c26uA014);
                c26uA013.A0K();
                EnumC26001CMv.A01(c26uA013, c41681s6, enumC26001CMv, migColorScheme);
                return c26uA013.A00;
            }
            c2heA0i.A2g(2);
        }
        c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2O(c2heA0i);
        c26uA01.A2O(c2heA0i2);
        c26uA01.A2O(c2heA05);
        if (inboxAdsPostclickRenderState.A07) {
        }
        if (adCallToAction != null) {
            c22824AsIA05 = null;
        }
        if (c26uA01 == null) {
            if (c26uA01 != null) {
            }
            z2 = false;
            c26uA012 = C26D.A01(c41681s6, null, 0);
            if (z2) {
            }
            c26uA012.A2O(c26uA01);
            c26uA012.A2O(c22824AsIA05);
            c26uA012.A1s(AnonymousClass277.ALL, 12.0f);
            c26uA012.A0K();
        }
        c26uA014.A2O(c26uA012);
        c26uA014.A0K();
        c26uA013.A2O(c26uA014);
        c26uA013.A0K();
        EnumC26001CMv.A01(c26uA013, c41681s6, enumC26001CMv, migColorScheme);
        return c26uA013.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWN();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) throws JSONException {
        String string;
        IWN iwn = (IWN) abstractC64162vT;
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = this.A05;
        InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsData);
        InboxAdsVideo inboxAdsVideo = inboxAdsMediaInfoA00.A06;
        Preconditions.checkNotNull(inboxAdsVideo);
        RectF rectF = new RectF(VideoDataSource.A0D);
        EnumC90224Ix enumC90224Ix = EnumC90224Ix.A03;
        VideoDataSource videoDataSource = new VideoDataSource(rectF, inboxAdsVideo.A05, inboxAdsVideo.A00(), C4DM.A05, enumC90224Ix, inboxAdsVideo.A0A);
        C6J1 c6j1 = new C6J1();
        c6j1.A03(inboxAdsVideo.A0B);
        c6j1.A0Z = videoDataSource;
        c6j1.A0N = inboxAdsVideo.A02;
        c6j1.A27 = inboxAdsVideo.A0F;
        c6j1.A0C = inboxAdsVideo.A04;
        c6j1.A1m = true;
        String str = inboxAdsMediaInfoA00.A0C;
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("ei", str);
            string = jSONObjectA15.toString();
        } catch (Exception unused) {
            string = null;
        }
        c77173i9.A0i(string);
        c6j1.A0c = c77173i9;
        int i = inboxAdsVideo.A01;
        int i2 = inboxAdsVideo.A03;
        c6j1.A0K = i;
        c6j1.A0A = i2;
        c6j1.A05 = inboxAdsVideo.A00;
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        double dMax = inboxAdsPostclickRenderState.A09 ? Math.max(inboxAdsPostclickRenderState.A00, inboxAdsMediaInfoA00.A00) : inboxAdsMediaInfoA00.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        new VideoPlayerParams(new C6J1());
        CallerContext callerContext = A08;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        InboxAdsImage inboxAdsImage = inboxAdsVideo.A07;
        if (inboxAdsImage != null) {
            builderA0O.put("CoverImageParamsKey", C2CD.A00(inboxAdsImage.A00()));
        }
        ImmutableMap immutableMapBuild = builderA0O.build();
        mapA0w.clear();
        mapA0w.putAll(immutableMapBuild);
        C6J9 c6j9A00 = C6J8.A00(fbUserSession, callerContext, videoPlayerParams, mapA0w, hashSetA0x, dMax);
        K4T k4t = (K4T) C272118f.A01(98689);
        k4t.A03 = inboxAdsVideo;
        k4t.A02 = fbUserSession;
        iwn.A00 = k4t;
        iwn.A01 = c6j9A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A06, this.A02, this.A01, this.A00, AbstractC93734aB.A10(), this.A05, this.A04, Boolean.valueOf(this.A07)};
    }
}
