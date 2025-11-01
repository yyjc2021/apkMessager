package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;

/* renamed from: X.HUm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36471HUm extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6I3 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HUa A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L6Q A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AnonymousClass899 A05;

    public C36471HUm() {
        super("LoadingSpinnerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C6J9 c6j9 = this.A02;
        if (c6j9 != null) {
            Object objA02 = c6j9.A02("VideoPluginAspectRatioOverride");
            float fA00 = objA02 instanceof Float ? C18N.A00(objA02) : (float) c6j9.A00;
            if (c44301x5 == null) {
                C24750yX.A0F(c44301x5);
            }
            AbstractC53732aN.A03(c44301x5, fA00, i, i2);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C6IC c6ic;
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        L6Q l6q = this.A04;
        C6J9 c6j9 = this.A02;
        HUa hUa = this.A03;
        C18O.A1N(abstractC36482HUz, 1, hUa);
        if (c6j9 == null || (c6ic = hUa.A00) == null) {
            return;
        }
        abstractC36482HUz.A0a(c6j9, c6ic, l6q);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C0NH c0nh;
        String str;
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        C6J9 c6j9 = this.A02;
        PlayerOrigin playerOrigin = this.A01;
        C6I3 c6i3 = this.A00;
        HUa hUa = this.A03;
        AnonymousClass899 anonymousClass899 = this.A05;
        C24750yX.A0G(abstractC36482HUz, 1);
        C6IC c6ic = hUa != null ? hUa.A00 : null;
        if (c6ic == null) {
            c0nh = (C0NH) C272118f.A01(65727);
            str = "event bus is null";
        } else {
            if (anonymousClass899 != null) {
                if (c6j9 != null) {
                    abstractC36482HUz.A0e(c6ic);
                    abstractC36482HUz.A09 = anonymousClass899;
                    abstractC36482HUz.A0V(c6i3, playerOrigin, c6j9, null);
                    return;
                }
                return;
            }
            c0nh = (C0NH) C272118f.A01(65727);
            str = "videoPlaybackStatusProvider is null";
        }
        c0nh.DBI("LoadingSpinnerComponentSpec", str);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36437HSs.A0o(obj).A0P();
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36437HSs.A0o(obj).A0R();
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
                C36471HUm c36471HUm = (C36471HUm) c1gb;
                HUa hUa = this.A03;
                HUa hUa2 = c36471HUm.A03;
                if (hUa == null) {
                    if (hUa2 != null) {
                        return false;
                    }
                }
                L6Q l6q = this.A04;
                L6Q l6q2 = c36471HUm.A04;
                if (l6q != null) {
                    if (!l6q.equals(l6q2)) {
                        return false;
                    }
                } else if (l6q2 != null) {
                    return false;
                }
                PlayerOrigin playerOrigin = this.A01;
                PlayerOrigin playerOrigin2 = c36471HUm.A01;
                if (playerOrigin != null) {
                    if (!playerOrigin.equals(playerOrigin2)) {
                        return false;
                    }
                } else if (playerOrigin2 != null) {
                    return false;
                }
                C6I3 c6i3 = this.A00;
                C6I3 c6i32 = c36471HUm.A00;
                if (c6i3 != null) {
                    if (!c6i3.equals(c6i32)) {
                        return false;
                    }
                } else if (c6i32 != null) {
                    return false;
                }
                C6J9 c6j9 = this.A02;
                C6J9 c6j92 = c36471HUm.A02;
                if (c6j9 != null) {
                    if (!c6j9.equals(c6j92)) {
                        return false;
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                AnonymousClass899 anonymousClass899 = this.A05;
                AnonymousClass899 anonymousClass8992 = c36471HUm.A05;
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

    @Override // p000X.AbstractC63432tz, p000X.C4E5
    public boolean ADZ() {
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
        return new LoadingSpinnerPlugin(context, C01932._name_removed__res_0x7f1e038f);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C36471HUm c36471HUm = (C36471HUm) c1gb;
        C36471HUm c36471HUm2 = (C36471HUm) c1gb2;
        C6J9 c6j9 = c36471HUm == null ? null : c36471HUm.A02;
        C6J9 c6j92 = c36471HUm2 != null ? c36471HUm2.A02 : null;
        if (c6j9 == null) {
            return true;
        }
        if (c6j92 != null) {
            return !AbstractC54002ao.A01(c6j9.A03(), c6j92.A03());
        }
        return false;
    }
}
