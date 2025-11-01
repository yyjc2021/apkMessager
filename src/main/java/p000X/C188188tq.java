package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.List;

/* renamed from: X.8tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188188tq extends AbstractC63432tz {
    public static final C6BA A0J = C6BA.A01;

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6I3 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22177Ah5 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC188128tk A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AH3 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6IC A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C188658uq A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Long A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    public C188188tq() {
        super("VaultedGrootComponent");
        this.A01 = A0J;
    }

    private C6J9 A05(C41681s6 c41681s6) {
        VideoDataSource videoDataSource;
        final String strA0O = c41681s6.A0O();
        final C6J9 c6j9 = this.A07;
        final C6BA c6ba = this.A01;
        Object obj = new Object(c6ba, c6j9, strA0O) { // from class: X.8tr
            public final C6BA A00;
            public final C6J9 A01;
            public final String A02;

            {
                this.A02 = strA0O;
                this.A01 = c6j9;
                this.A00 = c6ba;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
            
                if (r1.equals(r0) == false) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C188198tr)) {
                        C188198tr c188198tr = (C188198tr) obj2;
                        if (C24750yX.areEqual(this.A02, c188198tr.A02)) {
                            C6J9 c6j92 = this.A01;
                            C6J9 c6j93 = c188198tr.A01;
                            if (c6j92 == null) {
                                if (c6j93 != null) {
                                    return false;
                                }
                            }
                            C6BA c6ba2 = this.A00;
                            C6BA c6ba3 = c188198tr.A00;
                            if (c6ba2 != null) {
                                if (!c6ba2.equals(c6ba3)) {
                                    return false;
                                }
                            } else if (c6ba3 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return AbstractC165637oT.A07(this, this.A02, this.A01, this.A00);
            }
        };
        C6J9 c6j92 = (C6J9) c41681s6.A0N(obj, strA0O, 0);
        if (c6j92 != null) {
            return c6j92;
        }
        final C6J9 c6j93 = this.A07;
        final C6BA c6ba2 = this.A01;
        C18O.A1K(c6j93, 0, c6ba2);
        VideoPlayerParams videoPlayerParams = c6j93.A03;
        final String strValueOf = String.valueOf((videoPlayerParams == null || (videoDataSource = videoPlayerParams.A0a) == null) ? null : videoDataSource.A07);
        C6J9 c6j94 = (C6J9) AbstractC165627oS.A13(new InterfaceC162707jE() { // from class: X.8uK
            @Override // p000X.InterfaceC162707jE
            public /* bridge */ /* synthetic */ Object get() {
                VideoDataSource videoDataSource2;
                C6BA c6ba3 = c6ba2;
                String strA18 = AbstractC165607oQ.A18(c6ba3, strValueOf);
                C6J9 c6j95 = c6j93;
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(c6ba3.AMf(strA18));
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C6J1 c6j1 = new C6J1();
                VideoPlayerParams videoPlayerParams2 = c6j95.A03;
                if (videoPlayerParams2 != null) {
                    c6j1.A00(videoPlayerParams2);
                    videoDataSource2 = videoPlayerParams2.A0a;
                } else {
                    videoDataSource2 = null;
                }
                C45V c45vA00 = C4NU.A00(videoDataSource2);
                c45vA00.A03 = uriA04;
                c6j1.A0Z = new VideoDataSource(c45vA00);
                VideoPlayerParams videoPlayerParams3 = new VideoPlayerParams(c6j1);
                C6J8 c6j8 = new C6J8(c6j95.A01);
                c6j8.A03(c6j95);
                c6j8.A02 = videoPlayerParams3;
                return c6j8.A01();
            }
        }, ZonePolicy.A0F);
        c41681s6.A0U(obj, c6j94, strA0O, 0);
        return c6j94;
    }

    @Override // p000X.AbstractC63432tz
    public void A0X(C41681s6 c41681s6, String str) {
        if (str.equals("prefetch")) {
            C6J9 c6j9A05 = A05(c41681s6);
            C24750yX.A0G(c6j9A05, 0);
            C189208vl c189208vl = (C189208vl) C272118f.A01(69570);
            FbUserSession fbUserSession = c6j9A05.A01;
            C24750yX.A0B(fbUserSession);
            VideoPlayerParams videoPlayerParams = c6j9A05.A03;
            C24750yX.A0B(videoPlayerParams);
            c189208vl.A01(fbUserSession, PlayerOrigin.A0Y, null, videoPlayerParams, C88d.A0C, EnumC189278vs.A1G, true);
            return;
        }
        if (str.equals("warmup")) {
            PlayerOrigin playerOrigin = this.A03;
            C6I3 c6i3 = this.A02;
            C6J9 c6j9A052 = A05(c41681s6);
            C24750yX.A0G(c6j9A052, 2);
            if (((FbVpsController) C272118f.A01(49291)).A0K()) {
                C189248vp c189248vp = (C189248vp) C272118f.A01(67588);
                FbUserSession fbUserSession2 = c6j9A052.A01;
                C24750yX.A0B(fbUserSession2);
                VideoPlayerParams videoPlayerParams2 = c6j9A052.A03;
                C24750yX.A0B(videoPlayerParams2);
                if (playerOrigin == null) {
                    playerOrigin = PlayerOrigin.A0Y;
                }
                if (c6i3 == null) {
                    c6i3 = C6I3.A0F;
                }
                C189248vp.A00(fbUserSession2, c6i3, playerOrigin, videoPlayerParams2, c189248vp, EnumC141916kS.UNSPECIFIED, C18N.A1X(C1CO.A03(), 72341079061240300L));
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AbstractC188128tk abstractC188128tk = this.A05;
        PlayerOrigin playerOrigin = this.A03;
        List list = this.A0C;
        boolean z = this.A0F;
        float f = this.A00;
        C6I3 c6i3 = this.A02;
        InterfaceC22177Ah5 interfaceC22177Ah5 = this.A04;
        boolean z2 = this.A0G;
        AH3 ah3 = this.A06;
        boolean z3 = this.A0I;
        C188658uq c188658uq = this.A09;
        String str = this.A0B;
        boolean z4 = this.A0H;
        C6J9 c6j9A05 = A05(c41681s6);
        C6IC c6ic = this.A08;
        Long l = this.A0A;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c6j9A05, 16);
        C273418w c273418wA00 = C273518x.A00(67588);
        FbUserSession fbUserSession = c6j9A05.A01;
        C24750yX.A0B(fbUserSession);
        if (C18N.A1X(C1CO.A08(), 36322997987069634L) && c6j9A05.A03 != null) {
            ((C4C8) AbstractC272018e.A05(16425)).Chn(new RunnableC21650AUw(c273418wA00, c6i3, playerOrigin, c6j9A05));
        }
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(fbUserSession);
        c88zA05.A2T(abstractC188128tk);
        C88Y c88y = c88zA05.A01;
        c88y.A0E = ah3;
        if (playerOrigin == null) {
            playerOrigin = PlayerOrigin.A0m;
        }
        c88zA05.A2S(playerOrigin);
        c88zA05.A2R(c6i3);
        c88y.A0M = list;
        c88zA05.A2W(z);
        c88zA05.A2U(c6j9A05);
        c88zA05.A2V(false);
        c88zA05.A2P(f);
        c88y.A0B = interfaceC22177Ah5;
        c88y.A0W = z3;
        c88y.A0S = z2;
        c88zA05.A1a(null);
        c88y.A0V = z4;
        c88y.A0K = l;
        c88y.A0I = c188658uq;
        c88y.A0L = str;
        c88y.A0G = c6ic;
        C88Y c88yA2N = c88zA05.A2N();
        boolean z5 = this.A0D;
        boolean z6 = this.A0E;
        C6J9 c6j9A052 = A05(c41681s6);
        C24750yX.A0G(c6j9A052, 3);
        C24750yX.A0B(c6j9A052.A01);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36322997987135171L);
        if (z6 && !zA1X) {
            C3RD c3rd = (C3RD) AbstractC272018e.A05(67589);
            long jA0B = C18N.A0B(C1CO.A03(), 72622554037486679L);
            int iA08 = C18N.A08(C1CO.A03(), 72622554037552216L);
            c3rd.A01 = C18N.A08(C1CO.A08(), 36604472964095191L);
            if (iA08 > 0 && jA0B != -1) {
                Context contextA00 = C41681s6.A00(c41681s6);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                AbstractC165637oT.A0C(contextA00).getMemoryInfo(memoryInfo);
                if (memoryInfo.availMem >= jA0B * 1000000000) {
                    c3rd.A01 = iA08;
                }
            }
            C1GB.registerWorkingRange(c41681s6, "warmup", c3rd, c41681s6.A02, c41681s6.A0O());
        }
        if (z5) {
            C3RD c3rd2 = (C3RD) AbstractC272018e.A05(67589);
            c3rd2.A01 = C18N.A08(C1CO.A03(), 72622554036569172L);
            C1GB.registerWorkingRange(c41681s6, "prefetch", c3rd2, c41681s6.A02, c41681s6.A0O());
        }
        return c88yA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0A, Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), this.A06, this.A0C, this.A05, this.A04, C18N.A0g(), this.A0B, this.A08, null, this.A03, this.A02, this.A07, Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), this.A01, this.A09, Float.valueOf(this.A00)};
    }
}
