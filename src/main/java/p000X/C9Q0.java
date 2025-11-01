package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2CD A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2CD A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4ZN A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6I3 A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public VideoPlayerParams A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22177Ah5 A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44468KxA A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22232AiA A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC131886Ir A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44473KxF A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22209Ahk A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;
    public static final C6I3 A0P = C6I3.A0F;
    public static final C6BA A0O = C6BA.A01;
    public static final InterfaceC22209Ahk A0Q = new C21470ANy();
    public static final CallerContext A0N = CallerContext.A0B("VideoRootComponentSpec");

    public C9Q0() {
        super("VideoRootComponent");
        this.A0I = false;
        this.A07 = A0P;
        this.A06 = A0O;
        this.A0F = A0Q;
        this.A0E = null;
    }

    public static C9JU A05(C41681s6 c41681s6) {
        C9Q0 c9q0 = new C9Q0();
        C9JU c9ju = new C9JU(c9q0, c41681s6, 0, 0);
        c9ju.A03 = new String[]{"fbUserSession", "measureStrategy", "playerOrigin", "pluginSelectorFactory", "videoPlayerParams"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c9ju.A02 = bitSetA1D;
        c9ju.A01 = c9q0;
        c9ju.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ju;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1932591986) {
            InterfaceC22209Ahk interfaceC22209Ahk = ((C9Q0) c89744Gn.A00.A01).A0F;
            C24750yX.A0G(interfaceC22209Ahk, 1);
            interfaceC22209Ahk.Bn3();
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            InterfaceC22209Ahk interfaceC22209Ahk2 = ((C9Q0) c89744Gn.A00.A01).A0F;
            C24750yX.A0G(interfaceC22209Ahk2, 2);
            interfaceC22209Ahk2.C1M();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        ZonePolicy zonePolicy;
        Integer num;
        InterfaceC162707jE c188038sz;
        Boolean boolValueOf;
        PlayerOrigin playerOrigin = this.A08;
        InterfaceC44468KxA interfaceC44468KxA = this.A0B;
        InterfaceC22177Ah5 interfaceC22177Ah5 = this.A0A;
        InterfaceC22209Ahk interfaceC22209Ahk = this.A0F;
        InterfaceC44473KxF interfaceC44473KxF = this.A0E;
        C6I3 c6i3 = this.A07;
        boolean z = this.A0I;
        InterfaceC22232AiA interfaceC22232AiA = this.A0C;
        View.OnClickListener onClickListener = this.A01;
        boolean z2 = this.A0M;
        boolean z3 = this.A0K;
        String strA0O = c41681s6.A0O();
        FbUserSession fbUserSession = this.A02;
        VideoPlayerParams videoPlayerParams = this.A09;
        InterfaceC22177Ah5 interfaceC22177Ah52 = this.A0A;
        boolean z4 = this.A0J;
        Uri uri = this.A00;
        C2CD c2cd = this.A03;
        C2CD c2cd2 = this.A04;
        C4ZN c4zn = this.A05;
        boolean z5 = this.A0M;
        C6BA c6ba = this.A06;
        boolean z6 = this.A0L;
        Map map = this.A0H;
        String str = this.A0G;
        C201619hU c201619hU = new C201619hU();
        c201619hU.A08 = strA0O;
        c201619hU.A01 = fbUserSession;
        c201619hU.A06 = videoPlayerParams;
        c201619hU.A07 = interfaceC22177Ah52;
        c201619hU.A0B = z4;
        c201619hU.A00 = uri;
        c201619hU.A02 = c2cd;
        c201619hU.A03 = c2cd2;
        c201619hU.A04 = c4zn;
        c201619hU.A0D = z5;
        c201619hU.A05 = c6ba;
        c201619hU.A0C = z6;
        c201619hU.A0A = map;
        c201619hU.A09 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C6J9 c6j9A01 = (C6J9) c41681s6.A0N(c201619hU, strA0O, 0);
        if (c6j9A01 == null) {
            FbUserSession fbUserSession2 = this.A02;
            VideoPlayerParams videoPlayerParams2 = this.A09;
            InterfaceC22177Ah5 interfaceC22177Ah53 = this.A0A;
            boolean z7 = this.A0J;
            Uri uri2 = this.A00;
            C2CD c2cdA04 = this.A03;
            C2CD c2cd3 = this.A04;
            C4ZN c4zn2 = this.A05;
            boolean z8 = this.A0M;
            C6BA c6ba2 = this.A06;
            boolean z9 = this.A0L;
            Map map2 = this.A0H;
            String str2 = this.A0G;
            AbstractC93764aE.A0j(1, fbUserSession2, videoPlayerParams2, interfaceC22177Ah53);
            C24750yX.A0G(c6ba2, 10);
            ImmutableMap.Builder builderA0O = C18O.A0O();
            VideoDataSource videoDataSource = videoPlayerParams2.A0a;
            c6j9A01 = null;
            if (videoDataSource == null || videoDataSource.A07 == null) {
                Boolean boolValueOf2 = Boolean.valueOf(z7);
                MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(videoPlayerParams2);
                stringHelper.add("videoDurationMs", videoPlayerParams2.A0O);
                stringHelper.add("videoId", videoPlayerParams2.A0u);
                stringHelper.add("startPositionMs", videoPlayerParams2.A0M);
                stringHelper.add("endPositionMs", videoPlayerParams2.A0A);
                C18960nH.A0P("VideoRootComponentSpec", "Tried to create a RichVideoPlayerParams, but the videoDataSource was null. Was VideoDataSource from local storage {%s}. VideoPlayerParams {%s}", boolValueOf2, stringHelper.toString());
            } else {
                if (uri2 != null) {
                    zonePolicy = ZonePolicy.A0F;
                    num = C0RG.A0H;
                    c188038sz = new C21280AFj(uri2, c6ba2, 1);
                } else {
                    if (c2cdA04 == null) {
                        C44301x5 c44301x5 = new C44301x5();
                        interfaceC22177Ah53.CDq(c44301x5, 0, 0);
                        zonePolicy = ZonePolicy.A0F;
                        num = C0RG.A0H;
                        c188038sz = new C188038sz(1, c44301x5, c6ba2, videoPlayerParams2);
                    }
                    if (c4zn2 != null) {
                        C2F8 c2f8A02 = C2F8.A02(c2cdA04);
                        c2f8A02.A0C = c4zn2;
                        c2cdA04 = c2f8A02.A04();
                    }
                    if (c2cdA04 != null) {
                        builderA0O.put("CoverImageParamsKey", c2cdA04);
                    }
                    if (c2cd3 != null) {
                        builderA0O.put("OverlayImageParamsKey", c2cd3);
                    }
                    if (str2 != null) {
                        builderA0O.put("offlineThreadingId", str2);
                    }
                    C6J8 c6j8 = new C6J8(fbUserSession2);
                    c6j8.A02 = videoPlayerParams2;
                    c6j8.A00 = interfaceC22177Ah53.getAspectRatio();
                    c6j8.A02(A0N);
                    ImmutableMap immutableMapBuild = builderA0O.build();
                    Map map3 = c6j8.A08;
                    map3.clear();
                    map3.putAll(immutableMapBuild);
                    boolValueOf = Boolean.valueOf(z8);
                    if (boolValueOf != null) {
                        map3.put("UpdatePlayButtonAfterBlur", boolValueOf);
                        c6j8.A09.add("UpdatePlayButtonAfterBlur");
                    }
                    c6j8.A06 = z9;
                    c6j8.A03 = map2;
                    c6j9A01 = c6j8.A01();
                }
                c2cdA04 = (C2CD) AbstractC130916Dv.A01(c188038sz, zonePolicy, num);
                if (c4zn2 != null) {
                }
                if (c2cdA04 != null) {
                }
                if (c2cd3 != null) {
                }
                if (str2 != null) {
                }
                C6J8 c6j82 = new C6J8(fbUserSession2);
                c6j82.A02 = videoPlayerParams2;
                c6j82.A00 = interfaceC22177Ah53.getAspectRatio();
                c6j82.A02(A0N);
                ImmutableMap immutableMapBuild2 = builderA0O.build();
                Map map32 = c6j82.A08;
                map32.clear();
                map32.putAll(immutableMapBuild2);
                boolValueOf = Boolean.valueOf(z8);
                if (boolValueOf != null) {
                }
                c6j82.A06 = z9;
                c6j82.A03 = map2;
                c6j9A01 = c6j82.A01();
            }
            c41681s6.A0U(c201619hU, c6j9A01, strA0O, 0);
        }
        AbstractC131886Ir abstractC131886Ir = this.A0D;
        C24750yX.A0G(interfaceC22177Ah5, 3);
        C24750yX.A0G(interfaceC22209Ahk, 4);
        C24750yX.A0G(c6i3, 6);
        if (c6j9A01 == null) {
            return null;
        }
        IV7 iv7 = new IV7();
        C9JT c9jt = new C9JT(iv7, c41681s6, 0, 0);
        c9jt.A03 = new String[]{"componentGlobalKey", "measureStrategy", "playerOrigin", "pluginSelectorFactory", "richVideoPlayerParams", "videoController"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c9jt.A02 = bitSetA1D;
        c9jt.A01 = iv7;
        c9jt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0O2 = c41681s6.A0O();
        IV7 iv72 = c9jt.A01;
        iv72.A0A = strA0O2;
        BitSet bitSet = c9jt.A02;
        bitSet.set(0);
        iv72.A02 = playerOrigin;
        bitSet.set(2);
        iv72.A06 = c6j9A01;
        bitSet.set(4);
        c9jt.A0n(0.5f);
        c9jt.A0o(1.0f);
        iv72.A09 = interfaceC22209Ahk;
        bitSet.set(5);
        iv72.A03 = interfaceC22177Ah5;
        bitSet.set(1);
        if (onClickListener == null) {
            onClickListener = A88.A00;
        }
        iv72.A00 = onClickListener;
        iv72.A08 = interfaceC44473KxF;
        iv72.A04 = interfaceC44468KxA;
        bitSet.set(3);
        iv72.A01 = c6i3;
        iv72.A05 = interfaceC22232AiA;
        c9jt.A1l(c41681s6.A0C(C9Q0.class, "VideoRootComponent"));
        c9jt.A1f(c41681s6.A09(C9Q0.class, "VideoRootComponent"));
        IV7 iv73 = c9jt.A01;
        iv73.A0D = z2;
        iv73.A0C = z3;
        iv73.A0B = z;
        c9jt.A29("video_trigger");
        c9jt.A01.A07 = abstractC131886Ir;
        AbstractC88894Cm.A05(c9jt.A02, c9jt.A03, 6);
        c9jt.A0D();
        return c9jt.A01;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, Boolean.valueOf(this.A0I), Boolean.valueOf(this.A0J), this.A0H, this.A0A, this.A0G, this.A01, this.A04, this.A08, this.A0D, this.A07, this.A0B, this.A05, this.A0C, Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0M), this.A00, this.A06, this.A0F, this.A09, this.A0E};
    }
}
