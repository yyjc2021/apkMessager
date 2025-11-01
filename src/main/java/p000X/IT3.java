package p000X;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class IT3 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C42700KHs A02;

    public IT3() {
        super("MessengerExternalMediaStickerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        Sticker sticker;
        float f;
        IWD iwd = (IWD) AbstractC165617oR.A0K(c41681s6);
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        FbUserSession fbUserSession = this.A01;
        C42700KHs c42700KHs = this.A02;
        int i = this.A00;
        Drawable drawable = iwd.A00;
        C18O.A1O(fbUserSession, 2, drawable);
        C271918d c271918dA00 = C271918d.A00(49501);
        CallerContext callerContextA05 = CallerContext.A05(contextChain, "MessengerExternalMediaStickerComponentSpec");
        if (c42700KHs != null && (sticker = c42700KHs.A00) != null) {
            C2CD[] c2cdArrA06 = ((C143076mW) c271918dA00.get()).A06(fbUserSession, sticker, new C82W(null, null, null, 255, -1, false, false, true, false, false));
            C24750yX.A0C(c2cdArrA06);
            int length = c2cdArrA06.length;
            if (length != 0) {
                MessengerExternalMediaResource messengerExternalMediaResource = c42700KHs.A01;
                if (messengerExternalMediaResource != null) {
                    ImmutableList immutableList = messengerExternalMediaResource.A03;
                    if (immutableList.isEmpty() || immutableList.get(0) == 0) {
                        f = 1.0f;
                    } else {
                        MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
                        f = mediaResourceA0r.A04 / mediaResourceA0r.A00;
                    }
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(length);
                for (C2CD c2cd : c2cdArrA06) {
                    arrayListA0u.add(C53Y.A01(c2cd));
                }
                InterfaceC162197iL[] interfaceC162197iLArr = (InterfaceC162197iL[]) arrayListA0u.toArray(new InterfaceC162197iL[0]);
                C53E c53eA06 = C53C.A06(c41681s6);
                c53eA06.A2T(callerContextA05);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A0J = true;
                c53gA0E.A0C = drawable;
                c53gA0E.A01 = MapboxConstants.ANIMATION_DURATION;
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                InterfaceC162197iL[] interfaceC162197iLArr2 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr, interfaceC162197iLArr.length);
                C24750yX.A0G(interfaceC162197iLArr2, 0);
                c53eA06.A2S(new AnonymousClass541(interfaceC162197iLArr2));
                c53eA06.A2O(f);
                c53eA06.A19(i);
                c53eA06.A0D();
                return c53eA06.A00;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWD();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Drawable.ConstantState constantState;
        IWD iwd = (IWD) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        Drawable drawable = c41681s6.A0C.getDrawable(C01892.fbui_white_spinner);
        if (drawable == null || (constantState = drawable.getConstantState()) == null) {
            throw AnonymousClass001.A0O();
        }
        Matrix matrix = C111655Li.A03;
        iwd.A00 = new Hz7(constantState.newDrawable(), 0);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(MapboxConstants.ANIMATION_DURATION), this.A01, AbstractC93734aB.A10(), null, this.A02, Integer.valueOf(this.A00)};
    }
}
