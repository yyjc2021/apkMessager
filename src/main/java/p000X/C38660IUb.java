package p000X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.IUb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38660IUb extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("MessengerExternalMediaImageComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53V A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MessengerExternalMediaResource A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C38660IUb() {
        super("MessengerExternalMediaImageComponent");
        this.A05 = true;
        this.A00 = -1;
        this.A01 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableList immutableList;
        C38716IWf c38716IWf = (C38716IWf) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A02;
        MessengerExternalMediaResource messengerExternalMediaResource = this.A04;
        int i = this.A00;
        int i2 = this.A01;
        boolean z = this.A06;
        C53V c53v = this.A03;
        boolean z2 = this.A05;
        Drawable drawable = c38716IWf.A01;
        Drawable drawable2 = c38716IWf.A00;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93744aC.A1L(drawable, 9, drawable2);
        if (messengerExternalMediaResource == null || (immutableList = messengerExternalMediaResource.A03) == null || immutableList.isEmpty() || immutableList.get(0) == 0) {
            return null;
        }
        MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
        Uri uri = mediaResourceA0r.A0G;
        C2F8 c2f8A01 = C2F8.A01(uri);
        C2CA c2ca = new C2CA();
        c2ca.A08 = true;
        c2ca.A00 = C18N.A08(C1CO.A08(), 36597308955037473L);
        c2f8A01.A04 = new C2C8(c2ca);
        C2CD c2cdA04 = c2f8A01.A04();
        int i3 = mediaResourceA0r.A00;
        float f = i3 == 0 ? 1.0f : mediaResourceA0r.A04 / i3;
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2T(A07);
        c53eA06.A2S(C5LL.A04(C5LL.A01(uri, null), C53Y.A01(c2cdA04), null));
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = c53v;
        c53gA0E.A0J = z2;
        c53gA0E.A01 = MapboxConstants.ANIMATION_DURATION;
        c53gA0E.A07(drawable2);
        c53gA0E.A05(drawable2);
        c53gA0E.A0C = drawable;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2O(f);
        c53eA06.A2L(mediaResourceA0r.A0i);
        c53eA06.A00.A07 = Boolean.valueOf(z);
        if (i != -1) {
            c53eA06.A19(i);
        }
        if (i2 != -1) {
            c53eA06.A1J(i2);
        }
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c53eA06, AbstractC22360AkL.A0V(null, new C22405Al5(mediaResourceA0r, 47)));
        return c53eA06.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38716IWf();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Drawable.ConstantState constantState;
        C38716IWf c38716IWf = (C38716IWf) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        Context context = c41681s6.A0C;
        Drawable drawable = context.getDrawable(C01892.fbui_white_spinner);
        if (drawable == null || (constantState = drawable.getConstantState()) == null) {
            throw AnonymousClass001.A0O();
        }
        Matrix matrix = C111655Li.A03;
        Hz7 hz7 = new Hz7(constantState.newDrawable(), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(context.getColor(C01872._name_removed__res_0x7f1800de));
        c38716IWf.A01 = hz7;
        c38716IWf.A00 = colorDrawableA06;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A05), Integer.valueOf(MapboxConstants.ANIMATION_DURATION), this.A02, this.A03, Boolean.valueOf(this.A06), this.A04, Integer.valueOf(this.A00), Integer.valueOf(this.A01), null, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), null};
    }
}
