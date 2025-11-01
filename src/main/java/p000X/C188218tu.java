package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.util.BitSet;
import java.util.List;
import java.util.Map;

/* renamed from: X.8tu */
/* loaded from: classes5.dex */
public final class C188218tu extends C1H4 {
    public static final CallerContext A0W = CallerContext.A0B("VideoMessageGrootComponent");
    public static final E94 A0X = new E94() { // from class: X.8vI
        @Override // p000X.E94
        public final boolean CUf(View view, String str, int i) {
            return false;
        }
    };
    public final FbUserSession A00;
    public final C2CD A01;
    public final C4ZN A02;
    public final HV7 A03;
    public final C6BA A04;
    public final EnumC132026Jf A05;
    public final PlayerOrigin A06;
    public final C6J9 A07;
    public final C6IC A08;
    public final VideoAttachment A09;
    public final InterfaceC22189AhI A0A;
    public final C188738uz A0B;
    public final E94 A0C;
    public final C140766iF A0D;
    public final Boolean A0E;
    public final String A0F;
    public final List A0G;
    public final Map A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final int A0N;
    public final C6I3 A0O;
    public final C188658uq A0P;
    public final Long A0Q;
    public final List A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    public C188218tu(FbUserSession fbUserSession, C2CD c2cd, C4ZN c4zn, HV7 hv7, C6BA c6ba, C6I3 c6i3, EnumC132026Jf enumC132026Jf, PlayerOrigin playerOrigin, C6J9 c6j9, C6IC c6ic, C188658uq c188658uq, VideoAttachment videoAttachment, InterfaceC22189AhI interfaceC22189AhI, C188738uz c188738uz, E94 e94, C140766iF c140766iF, Boolean bool, Long l, String str, List list, List list2, Map map, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        AbstractC165617oR.A1X(c188738uz, 3, e94);
        this.A00 = fbUserSession;
        this.A09 = videoAttachment;
        this.A0B = c188738uz;
        this.A06 = playerOrigin;
        this.A0R = list;
        this.A0G = list2;
        this.A0D = c140766iF;
        this.A01 = c2cd;
        this.A04 = c6ba;
        this.A0O = c6i3;
        this.A05 = enumC132026Jf;
        this.A0K = true;
        this.A0L = z;
        this.A0M = z2;
        this.A0C = e94;
        this.A0A = interfaceC22189AhI;
        this.A03 = hv7;
        this.A0U = z3;
        this.A0H = map;
        this.A0J = z4;
        this.A0I = z5;
        this.A02 = c4zn;
        this.A0P = c188658uq;
        this.A0F = str;
        this.A0E = bool;
        this.A0V = z6;
        this.A08 = c6ic;
        this.A0Q = l;
        this.A0N = i;
        this.A0T = z7;
        this.A0S = z8;
        this.A07 = c6j9;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawable;
        C24750yX.A0G(c479229a, 0);
        VideoAttachment videoAttachment = this.A09;
        C140766iF c140766iF = this.A0D;
        C188738uz c188738uz = this.A0B;
        C2CD c2cd = this.A01;
        C6BA c6ba = this.A04;
        Integer num = null;
        C6J9 c6j9 = (C6J9) C187728sQ.A00(c479229a, this, new Object[]{videoAttachment, c140766iF, c188738uz, c2cd, c6ba, this.A05, null, this.A07}, 42);
        String strA03 = c6j9.A03();
        C03G c03g = new C03G();
        c03g.element = new C188248tx(strA03, 0);
        C2JI.A00(c479229a, new C188018sx(27, c03g, this), new Object[]{new Object()});
        int i = videoAttachment.A06;
        int i2 = videoAttachment.A03;
        C273418w.A0G(c188738uz.A00);
        C188158tn c188158tn = new C188158tn(i, i2);
        Object objA00 = C2J4.A00(c479229a, new HU8(7, c6j9, c479229a, this), new Object[]{this.A0C, c6j9});
        C1282862g c1282862g = (C1282862g) C188018sx.A01(c479229a, this, new Object[]{this.A0A}, 28);
        C78673l8 c78673l8 = null;
        if (c1282862g != null) {
            drawable = c1282862g.A00;
            num = c1282862g.A06;
        } else {
            drawable = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C188268tz c188268tz = new C188268tz(c41681s6, new C188188tq());
        C188258ty c188258ty = new C188258ty(this.A0U);
        C188188tq c188188tq = c188268tz.A01;
        c188188tq.A05 = c188258ty;
        BitSet bitSet = c188268tz.A02;
        bitSet.set(1);
        c188188tq.A03 = this.A06;
        bitSet.set(3);
        c188188tq.A02 = this.A0O;
        c188188tq.A0C = this.A0R;
        bitSet.set(0);
        c188188tq.A0F = true;
        bitSet.set(5);
        bitSet.set(2);
        c188188tq.A00 = c188158tn.getAspectRatio();
        bitSet.set(6);
        c188188tq.A04 = c188158tn;
        c188188tq.A0G = true;
        c188268tz.A1i(AbstractC165607oQ.A0b(new C22394Aku(40, c6j9, this, objA00)));
        c188268tz.A1a(AbstractC879047q.A01(c41681s6.A0C, true) ? AbstractC165607oQ.A0b(new C22394Aku(41, c6j9, this, objA00)) : null);
        c188188tq.A01 = c6ba;
        c188268tz.A1R(drawable);
        c188188tq.A07 = c6j9;
        bitSet.set(4);
        c188188tq.A09 = this.A0P;
        c188188tq.A0B = this.A0F;
        c188188tq.A0H = this.A0V;
        c188188tq.A08 = this.A08;
        c188188tq.A0A = this.A0Q;
        c188188tq.A0E = this.A0T;
        c188188tq.A0D = this.A0S;
        if (num != null) {
            c188268tz.A16(num.intValue());
        } else {
            c188268tz.A15(this.A0N);
        }
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c188268tz.A2N());
        if (videoAttachment.A0J) {
            EnumC78663l7 enumC78663l7 = EnumC78663l7.A0f;
            Integer num2 = C0RG.A0C;
            Integer num3 = C0RG.A0l;
            C29Y c29y = C29X.A02;
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num4 = C0RG.A0Y;
            C29X c29xA01 = C61692qy.A01(null, num4, c2gd, 1);
            long jA02 = C8t6.A02(num4);
            c78673l8 = new C78673l8(AbstractC120875mq.A00(AbstractC165637oT.A0U(C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A15, 1, jA02), C0RG.A1O, 0, jA02), AbstractC480029j.A08(c2h4A0V, 2132023450), 0), 0.7f), enumC78663l7, num2, num3);
        }
        c2h4A0V.A00(c78673l8);
        return new C2YA(C2H5.A0T(c41681s6, c2h4A0V), c03rArrA1Q, null);
    }
}
