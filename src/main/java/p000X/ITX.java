package p000X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.base.Objects;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITX extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass899 A04;

    public ITX() {
        super("MediaSyncGrootVideoControlPluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        AbstractC36439HSu.A1Q(c44301x5, this.A02, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C38991Ie5 c38991Ie5 = (C38991Ie5) obj;
        PlayerOrigin playerOrigin = this.A01;
        C6J9 c6j9 = this.A02;
        C6IC c6ic = this.A03;
        AnonymousClass899 anonymousClass899 = this.A04;
        c38991Ie5.A09 = playerOrigin;
        c38991Ie5.A0B = c6j9;
        c38991Ie5.A0C = c6ic;
        c38991Ie5.A0I = anonymousClass899;
        if (c6ic != null) {
            c6ic.Cm7(c38991Ie5.A0E);
            c38991Ie5.A0C.Cm7(c38991Ie5.A0H);
            c38991Ie5.A0C.Cm7(c38991Ie5.A0F);
            c38991Ie5.A0C.Cm7(c38991Ie5.A0D);
        }
        C38991Ie5.A02(c38991Ie5);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C38991Ie5 c38991Ie5 = (C38991Ie5) obj;
        C6IC c6ic = c38991Ie5.A0C;
        if (c6ic != null) {
            c6ic.A0B(c38991Ie5.A0E);
            c38991Ie5.A0C.A0B(c38991Ie5.A0H);
            c38991Ie5.A0C.A0B(c38991Ie5.A0F);
            c38991Ie5.A0C.A0B(c38991Ie5.A0D);
        }
        c38991Ie5.A09 = null;
        c38991Ie5.A0B = null;
        c38991Ie5.A0C = null;
        c38991Ie5.A0I = null;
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
                ITX itx = (ITX) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = itx.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                PlayerOrigin playerOrigin = this.A01;
                PlayerOrigin playerOrigin2 = itx.A01;
                if (playerOrigin != null) {
                    if (!playerOrigin.equals(playerOrigin2)) {
                        return false;
                    }
                } else if (playerOrigin2 != null) {
                    return false;
                }
                C6IC c6ic = this.A03;
                C6IC c6ic2 = itx.A03;
                if (c6ic != null) {
                    if (!c6ic.equals(c6ic2)) {
                        return false;
                    }
                } else if (c6ic2 != null) {
                    return false;
                }
                C6J9 c6j9 = this.A02;
                C6J9 c6j92 = itx.A02;
                if (c6j9 != null) {
                    if (!c6j9.equals(c6j92)) {
                        return false;
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                AnonymousClass899 anonymousClass899 = this.A04;
                AnonymousClass899 anonymousClass8992 = itx.A04;
                if (anonymousClass899 != null) {
                    if (!anonymousClass899.equals(anonymousClass8992)) {
                        return false;
                    }
                } else if (anonymousClass8992 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C38991Ie5 c38991Ie5 = new C38991Ie5(context, null, 0);
        HandlerC37147HjR handlerC37147HjR = new HandlerC37147HjR(Looper.getMainLooper());
        handlerC37147HjR.A00 = AbstractC93734aB.A1C(c38991Ie5);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38991Ie5.A08 = handlerC37147HjR;
        c38991Ie5.A0H = new C39140IhC(c38991Ie5, 19);
        c38991Ie5.A0F = new C39140IhC(c38991Ie5, 20);
        c38991Ie5.A0E = new C39140IhC(c38991Ie5, 21);
        c38991Ie5.A0D = new C39140IhC(c38991Ie5, 22);
        c38991Ie5.A0G = new C39140IhC(c38991Ie5, 23);
        c38991Ie5.A07 = AbstractC36436HSr.A0a();
        Context context2 = c38991Ie5.getContext();
        c38991Ie5.A06 = AbstractC22352AkD.A0J(context2, 114961);
        c38991Ie5.A0A = C6IX.A0C;
        View.inflate(context, C01932._name_removed__res_0x7f1e03e3, c38991Ie5);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context2, 66204);
        AbstractC165617oR.A11(c38991Ie5, migColorScheme.Abd());
        ViewGroup viewGroup = (ViewGroup) AbstractC07540Bh.A02(c38991Ie5, R.id._name_removed__res_0x7f0b05ae);
        c38991Ie5.A01 = viewGroup;
        viewGroup.setLayoutDirection(0);
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(c38991Ie5, R.id._name_removed__res_0x7f0b14a9);
        c38991Ie5.A04 = glyphView;
        glyphView.setVisibility(0);
        AbstractC36436HSr.A1F(c38991Ie5.A04, EnumC34131dQ.A6O, AbstractC36435HSq.A0q(c38991Ie5.A07));
        K09.A01(c38991Ie5.A04, c38991Ie5, 126);
        c38991Ie5.A04.A00(migColorScheme.BOc());
        GlyphView glyphView2 = (GlyphView) AbstractC07540Bh.A02(c38991Ie5, R.id._name_removed__res_0x7f0b14ab);
        c38991Ie5.A05 = glyphView2;
        glyphView2.setVisibility(0);
        AbstractC36436HSr.A1F(c38991Ie5.A05, EnumC34131dQ.A3I, AbstractC36435HSq.A0q(c38991Ie5.A07));
        K09.A01(c38991Ie5.A05, c38991Ie5, StringTreeSet.OFFSET_BASE_ENCODING);
        c38991Ie5.A05.A00(migColorScheme.BOc());
        ImageButton imageButton = (ImageButton) AbstractC07540Bh.A02(c38991Ie5, R.id._name_removed__res_0x7f0b182f);
        c38991Ie5.A03 = imageButton;
        AbstractC36436HSr.A1F(imageButton, EnumC34131dQ.A5m, AbstractC36435HSq.A0q(c38991Ie5.A07));
        c38991Ie5.A03.setColorFilter(migColorScheme.BOc());
        K09.A01(c38991Ie5.A03, c38991Ie5, 128);
        ImageButton imageButton2 = (ImageButton) AbstractC07540Bh.A02(c38991Ie5, R.id._name_removed__res_0x7f0b182e);
        c38991Ie5.A02 = imageButton2;
        K09.A01(imageButton2, c38991Ie5, 129);
        AbstractC36436HSr.A1F(c38991Ie5.A02, EnumC34131dQ.A5U, AbstractC36435HSq.A0q(c38991Ie5.A07));
        c38991Ie5.A02.setColorFilter(migColorScheme.BOc());
        c38991Ie5.setVisibility(8);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38991Ie5;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        ITX itx = (ITX) c1gb;
        ITX itx2 = (ITX) c1gb2;
        C6J9 c6j9 = itx == null ? null : itx.A02;
        C6J9 c6j92 = itx2 != null ? itx2.A02 : null;
        if (c6j9 == null) {
            return true;
        }
        if (c6j92 == null) {
            return false;
        }
        return !Objects.equal(c6j9.A03(), c6j92.A03());
    }
}
