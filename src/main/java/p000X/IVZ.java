package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVZ extends AbstractC63432tz {
    public static final C40901JXe A06 = new C40901JXe();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass899 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public IVZ() {
        super("VideoMutePluginComponent");
    }

    public static IJL A05(C41681s6 c41681s6) {
        IVZ ivz = new IVZ();
        IJL ijl = new IJL(ivz, c41681s6, 0, 0);
        ijl.A03 = new String[]{"fbUserSession", "isAudioTrackMissing", "playerEventBus", "playerOrigin", "videoId", "videoPlaybackStatusProvider"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        ijl.A02 = bitSetA1D;
        ijl.A01 = ivz;
        ijl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ijl;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -2146468131) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            IVZ ivz = (IVZ) c4aq;
            C6IC c6ic = ivz.A02;
            AnonymousClass899 anonymousClass899 = ivz.A03;
            String str = ivz.A04;
            PlayerOrigin playerOrigin = ivz.A01;
            boolean z = ivz.A05;
            FbUserSession fbUserSession = ivz.A00;
            AbstractC93764aE.A13(c41681s6, c6ic, anonymousClass899);
            C24750yX.A0G(playerOrigin, 4);
            AbstractC22360AkL.A1P(fbUserSession, view);
            if (z && C18N.A1X(C1CO.A08(), 36325557784500854L)) {
                Context context = c41681s6.A0C;
                ((C93834aM) AbstractC165607oQ.A13(context, 67082)).A03(view, AbstractC93754aD.A0Z(context, 66203), c41681s6.A0P(2132034508));
                return null;
            }
            boolean z2 = !anonymousClass899.A0A(playerOrigin, str);
            c6ic.A0A(new C6IT(EnumC105054wK.A2g, z2));
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22360AkL.A0S(Boolean.valueOf(z2)), "updateState:VideoMutePluginComponent.updateInternalMuteState");
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWF iwf = (IWF) AbstractC165617oR.A0K(c41681s6);
        boolean z = this.A05;
        FbUserSession fbUserSession = this.A00;
        boolean z2 = iwf.A00;
        String strA0O = c41681s6.A0O();
        FbUserSession fbUserSession2 = this.A00;
        J8J j8j = new J8J();
        j8j.A01 = strA0O;
        j8j.A00 = fbUserSession2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawableA03 = (Drawable) c41681s6.A0N(j8j, strA0O, 0);
        if (drawableA03 == null) {
            drawableA03 = C45801zo.A03.A03(AbstractC22358AkJ.A0E(c41681s6), AbstractC93754aD.A0O().A0B(EnumC34131dQ.A0p, EnumC45771zl.SIZE_88, -1), -1);
            c41681s6.A0U(j8j, drawableA03, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        FbUserSession fbUserSession3 = this.A00;
        J8I j8i = new J8I();
        j8i.A01 = strA0O2;
        j8i.A00 = fbUserSession3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawableA032 = (Drawable) c41681s6.A0N(j8i, strA0O2, 1);
        if (drawableA032 == null) {
            drawableA032 = C45801zo.A03.A03(AbstractC22358AkJ.A0E(c41681s6), AbstractC93754aD.A0O().A0B(EnumC34131dQ.A0o, EnumC45771zl.SIZE_88, -1), -1);
            c41681s6.A0U(j8i, drawableA032, strA0O2, 1);
        }
        String strA0O3 = c41681s6.A0O();
        FbUserSession fbUserSession4 = this.A00;
        J8K j8k = new J8K();
        j8k.A01 = strA0O3;
        j8k.A00 = fbUserSession4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawableA033 = (Drawable) c41681s6.A0N(j8k, strA0O3, 2);
        if (drawableA033 == null) {
            drawableA033 = C45801zo.A03.A03(AbstractC22358AkJ.A0E(c41681s6), AbstractC93754aD.A0O().A09(EnumC34131dQ.A5N), -1);
            c41681s6.A0U(j8k, drawableA033, strA0O3, 2);
        }
        C24750yX.A0G(fbUserSession, 2);
        if (drawableA03 == null || drawableA032 == null || drawableA033 == null) {
            return null;
        }
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, 0);
        c26uA0g.A0E();
        c26uA0g.A0z(C8t6.A00(C0RG.A0C));
        AbstractC22354AkF.A1H(c26uA0g, c41681s6, IVZ.class, "VideoMutePluginComponent", -2146468131);
        c26uA0g.A0a(49.0f);
        c26uA0g.A0p(49.0f);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A16(C01903.video_button_oval_background);
        c49312FhA05.A0G();
        if (z && C18N.A1X(C1CO.A08(), 36325557784500854L)) {
            drawableA03 = drawableA033;
        } else if (z2) {
            drawableA03 = drawableA032;
        }
        c49312FhA05.A2S(drawableA03);
        c49312FhA05.A0a(29.0f);
        c49312FhA05.A0p(29.0f);
        c49312FhA05.A0z(C8t6.A00(C0RG.A0Y));
        c49312FhA05.A17(2132035257);
        return AbstractC165607oQ.A0X(c26uA0g, c49312FhA05.A2N());
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWF();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        AnonymousClass899 anonymousClass899 = this.A03;
        String str = this.A04;
        PlayerOrigin playerOrigin = this.A01;
        C18O.A1N(anonymousClass899, 3, playerOrigin);
        ((IWF) abstractC64162vT).A00 = anonymousClass899.A0A(playerOrigin, str);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A05), this.A02, this.A01, this.A04, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
