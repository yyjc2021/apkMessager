package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IUK extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A05(new ContextChain((ContextChain) null, "i", "msg.components.ZoomableImage"), "ZoomableImageSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HWS A02;

    public IUK() {
        super("ZoomableImage");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37874HzO c37874HzO = (C37874HzO) obj;
        HWS hws = this.A02;
        Uri uri = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1J(c37874HzO, hws);
        C37855Hyu c37855Hyu = (C37855Hyu) AbstractC165607oQ.A13(c41681s6.A0C, 114913);
        ((AbstractC41776JnM) c37855Hyu).A02 = uri == null ? null : AbstractC36440HSv.A0M(uri);
        ((AbstractC41776JnM) c37855Hyu).A01 = A03;
        c37874HzO.A05(c37855Hyu.A04());
        c37874HzO.A04(hws);
        c37874HzO.A07 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IUK iuk = (IUK) c1gb;
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = iuk.A01;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                HWS hws = this.A02;
                HWS hws2 = iuk.A02;
                if (hws != null) {
                    if (!hws.equals(hws2)) {
                        return false;
                    }
                } else if (hws2 != null) {
                    return false;
                }
                Uri uri = this.A00;
                Uri uri2 = iuk.A00;
                if (uri != null) {
                    if (!uri.equals(uri2)) {
                        return false;
                    }
                } else if (uri2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C37874HzO c37874HzO = new C37874HzO(context);
        c37874HzO.A00 = AbstractC36435HSq.A0a();
        c37874HzO.A01 = AbstractC36435HSq.A0a();
        c37874HzO.A07 = true;
        c37874HzO.A08 = true;
        c37874HzO.A03 = new C37860Hyz(c37874HzO, 5);
        c37874HzO.A06 = new C42663KGh(c37874HzO);
        c37874HzO.A05 = new C37217HkZ();
        HWR hwr = new HWR(context.getResources());
        hwr.A09 = InterfaceC84623wX.A05;
        c37874HzO.A03(hwr.A00);
        c37874HzO.A04(hwr.A01());
        RectF rectF = AbstractC41917Jrh.A0B;
        C41861Jqh c41861Jqh = new C41861Jqh();
        JQW jqw = new JQW();
        jqw.A01 = null;
        jqw.A00 = c41861Jqh;
        c41861Jqh.A01 = jqw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C39009Ieh c39009Ieh = new C39009Ieh();
        c39009Ieh.A08 = null;
        c39009Ieh.A09 = false;
        c39009Ieh.A06 = AbstractC36435HSq.A0a();
        c39009Ieh.A03 = AbstractC36435HSq.A0a();
        c39009Ieh.A05 = AbstractC36435HSq.A0a();
        ((AbstractC41917Jrh) c39009Ieh).A02 = AbstractC36435HSq.A0T();
        ((AbstractC41917Jrh) c39009Ieh).A00 = AbstractC36435HSq.A0T();
        ((AbstractC41917Jrh) c39009Ieh).A01 = AbstractC36435HSq.A0T();
        c39009Ieh.A0A = new float[9];
        c39009Ieh.A04 = AbstractC36435HSq.A0a();
        c39009Ieh.A07 = jqw;
        jqw.A01 = c39009Ieh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39009Ieh.A01 = AbstractC36435HSq.A0T();
        c39009Ieh.A02 = AbstractC36435HSq.A0T();
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        c39009Ieh.A00 = valueAnimatorOfFloat;
        AbstractC36437HSs.A1A(valueAnimatorOfFloat);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37874HzO.A04 = c39009Ieh;
        c39009Ieh.A08 = c37874HzO.A06;
        c37874HzO.A02 = new GestureDetector(c37874HzO.getContext(), c37874HzO.A05);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37874HzO;
    }
}
