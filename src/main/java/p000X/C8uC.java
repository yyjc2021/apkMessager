package p000X;

import android.graphics.PointF;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.8uC */
/* loaded from: classes5.dex */
public final class C8uC extends C1H4 {
    public final C29X A00;
    public final PlayerOrigin A01;
    public final C6IX A02;
    public final C6J9 A03;
    public final C6IC A04;
    public final C188658uq A05;
    public final Integer A06;
    public final Long A07;
    public final String A08;
    public final String A09;
    public final C167227rv A0A;

    public C8uC(C29X c29x, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, C188658uq c188658uq, Integer num, Long l, String str, String str2) {
        this.A03 = c6j9;
        this.A08 = str;
        this.A00 = c29x;
        this.A05 = c188658uq;
        this.A09 = str2;
        this.A04 = c6ic;
        this.A02 = c6ix;
        this.A0A = c167227rv;
        this.A01 = playerOrigin;
        this.A07 = l;
        this.A06 = num;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C167227rv c167227rv;
        C167327sI c167327sIA04;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C187658sI(this, 28));
        C2JI.A00(c479229a, new HUP(7, C2J4.A00(c479229a, new HUP(8, c2jgA00, this), new Object[0]), this), new Object[]{new Object()});
        C2JI.A00(c479229a, new C187658sI(this, 27), new Object[]{this.A07, this.A05});
        C6J9 c6j9 = this.A03;
        InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) C187658sI.A01(c479229a, this, new Object[]{c6j9, this.A08}, 29);
        C273418w c273418wA00 = C273518x.A00(69208);
        C24750yX.A0B(c6j9.A01);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36322997986021049L) && (c2jgA00.A00() == C6IX.A08 || (c2jgA00.A00() == C6IX.A06 && (c167227rv = this.A0A) != null && (c167327sIA04 = c167227rv.A04()) != null && c167327sIA04.A1o.get()))) {
            return null;
        }
        C03R[] c03rArrA1Q = AbstractC165647oU.A1Q();
        CallerContext callerContextA01 = CallerContext.A01(AbstractC189198vk.A00, new ContextChain((ContextChain) null, "i", "CoverImagePlugin"));
        C53G c53gA0E = AbstractC165607oQ.A0E();
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        double d = videoPlayerParams.A01;
        if (d > 0.0d) {
            double d2 = videoPlayerParams.A02;
            if (d2 > 0.0d) {
                ((HTF) c53gA0E).A00 = new PointF((float) d, (float) d2);
            }
        }
        C4ZN c4zn = (C4ZN) c6j9.A02("VideoPreviewPostprocessor");
        if (c4zn != null) {
            ((HTF) c53gA0E).A0A = c4zn;
        }
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2T(callerContextA01);
        c53eA06.A2S(interfaceC162197iL);
        c53eA06.A00.A07 = Boolean.valueOf(c6j9.A08);
        AbstractC165617oR.A1A(c53eA06);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2Q(new C189468wC(c273418wA00, this, 6));
        AbstractC49322Fi.A00(c53eA06, this.A00);
        PlayerOrigin playerOrigin = this.A01;
        if ((C24750yX.areEqual(playerOrigin, PlayerOrigin.A0Y) || C24750yX.areEqual(playerOrigin, PlayerOrigin.A0S) || C24750yX.areEqual(playerOrigin, PlayerOrigin.A0W) || C24750yX.areEqual(playerOrigin, PlayerOrigin.A0U)) && mobileConfigUnsafeContext.Ac4(36320455363740034L)) {
            Integer num = this.A06;
            c53eA06.A15(num != null ? num.intValue() : -16777216);
        }
        return new C2YA(AbstractC165617oR.A0E(c53eA06), c03rArrA1Q, null);
    }
}
