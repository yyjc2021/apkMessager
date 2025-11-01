package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.widget.FbImageView;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38636ITc extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6I3 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167227rv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L6Q A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass899 A06;

    public C38636ITc() {
        super("InboxAdsPostClickVideoSoundToggleComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C6J9 c6j9 = this.A03;
        C18P.A1K(c44301x5, c6j9);
        AbstractC36439HSu.A1Q(c44301x5, c6j9, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        C167227rv c167227rv = this.A02;
        L6Q l6q = this.A05;
        PlayerOrigin playerOrigin = this.A01;
        C6I3 c6i3 = this.A00;
        C6IC c6ic = this.A04;
        C6J9 c6j9 = this.A03;
        AnonymousClass899 anonymousClass899 = this.A06;
        C24750yX.A0I(c41681s6, abstractC36482HUz);
        AbstractC22363AkO.A0u(2, c167227rv, playerOrigin, c6i3, c6ic);
        AbstractC22360AkL.A1Q(c6j9, anonymousClass899);
        abstractC36482HUz.A04 = c167227rv;
        abstractC36482HUz.A0T(c6i3, playerOrigin, c167227rv, c6j9, c6ic, l6q, anonymousClass899);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36482HUz abstractC36482HUzA0o = AbstractC36437HSs.A0o(obj);
        abstractC36482HUzA0o.A04 = null;
        abstractC36482HUzA0o.A0L();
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
                C38636ITc c38636ITc = (C38636ITc) c1gb;
                C167227rv c167227rv = this.A02;
                C167227rv c167227rv2 = c38636ITc.A02;
                if (c167227rv == null) {
                    if (c167227rv2 != null) {
                        return false;
                    }
                }
                L6Q l6q = this.A05;
                L6Q l6q2 = c38636ITc.A05;
                if (l6q != null) {
                    if (!l6q.equals(l6q2)) {
                        return false;
                    }
                } else if (l6q2 != null) {
                    return false;
                }
                PlayerOrigin playerOrigin = this.A01;
                PlayerOrigin playerOrigin2 = c38636ITc.A01;
                if (playerOrigin != null) {
                    if (!playerOrigin.equals(playerOrigin2)) {
                        return false;
                    }
                } else if (playerOrigin2 != null) {
                    return false;
                }
                C6I3 c6i3 = this.A00;
                C6I3 c6i32 = c38636ITc.A00;
                if (c6i3 != null) {
                    if (!c6i3.equals(c6i32)) {
                        return false;
                    }
                } else if (c6i32 != null) {
                    return false;
                }
                C6IC c6ic = this.A04;
                C6IC c6ic2 = c38636ITc.A04;
                if (c6ic != null) {
                    if (!c6ic.equals(c6ic2)) {
                        return false;
                    }
                } else if (c6ic2 != null) {
                    return false;
                }
                C6J9 c6j9 = this.A03;
                C6J9 c6j92 = c38636ITc.A03;
                if (c6j9 != null) {
                    if (!c6j9.equals(c6j92)) {
                        return false;
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                AnonymousClass899 anonymousClass899 = this.A06;
                AnonymousClass899 anonymousClass8992 = c38636ITc.A06;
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
        C24750yX.A0G(context, 0);
        C39155IhW c39155IhW = new C39155IhW(context, null, 0);
        c39155IhW.A01 = C271818c.A00(65892);
        c39155IhW.A00 = C271818c.A00(16431);
        c39155IhW.A03 = (C115545c3) C272118f.A01(66680);
        c39155IhW.A0D(C01932._name_removed__res_0x7f1e02a7);
        FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(c39155IhW, R.id._name_removed__res_0x7f0b14f5);
        c39155IhW.A06 = fbImageView;
        C39140IhC c39140IhC = new C39140IhC(c39155IhW, 6);
        c39155IhW.A04 = c39140IhC;
        AbstractC36436HSr.A1R(c39140IhC, c39155IhW);
        C39141IhD c39141IhD = new C39141IhD(AbstractC93754aD.A0N(context), c39155IhW);
        c39155IhW.A05 = c39141IhD;
        AbstractC36436HSr.A1R(c39141IhD, c39155IhW);
        K09.A01(fbImageView, c39155IhW, 44);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39155IhW;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C38636ITc c38636ITc = (C38636ITc) c1gb;
        C38636ITc c38636ITc2 = (C38636ITc) c1gb2;
        C6J9 c6j9 = c38636ITc == null ? null : c38636ITc.A03;
        C6J9 c6j92 = c38636ITc2 != null ? c38636ITc2.A03 : null;
        if (c6j9 == null || c6j92 == null) {
            return true;
        }
        return AbstractC36440HSv.A1a(c6j9, c6j92);
    }
}
