package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.ITg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38640ITg extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6I3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A02;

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

    public C38640ITg() {
        super("AnimatedGifPlayButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C6J9 c6j9 = this.A03;
        C18P.A1K(c44301x5, c6j9);
        AbstractC36439HSu.A1Q(c44301x5, c6j9, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C0NH c0nh;
        String str;
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        C6J9 c6j9 = this.A03;
        PlayerOrigin playerOrigin = this.A02;
        C6I3 c6i3 = this.A01;
        C6IC c6ic = this.A04;
        AnonymousClass899 anonymousClass899 = this.A06;
        L6Q l6q = this.A05;
        AbstractC93764aE.A0k(1, abstractC36482HUz, c6j9, playerOrigin);
        C24750yX.A0G(c6i3, 5);
        if (c6ic == null) {
            c0nh = (C0NH) C272118f.A01(65727);
            str = "event bus is null";
        } else if (anonymousClass899 != null) {
            abstractC36482HUz.A0U(c6i3, playerOrigin, c6j9, c6ic, l6q, anonymousClass899);
            return;
        } else {
            c0nh = (C0NH) C272118f.A01(65727);
            str = "videoPlaybackStatusProvider is null";
        }
        c0nh.DBI("AnimatedGifPlayButtonComponentSpec", str);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36437HSs.A0o(obj).A0L();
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
                C38640ITg c38640ITg = (C38640ITg) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c38640ITg.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                L6Q l6q = this.A05;
                L6Q l6q2 = c38640ITg.A05;
                if (l6q != null) {
                    if (!l6q.equals(l6q2)) {
                        return false;
                    }
                } else if (l6q2 != null) {
                    return false;
                }
                PlayerOrigin playerOrigin = this.A02;
                PlayerOrigin playerOrigin2 = c38640ITg.A02;
                if (playerOrigin != null) {
                    if (!playerOrigin.equals(playerOrigin2)) {
                        return false;
                    }
                } else if (playerOrigin2 != null) {
                    return false;
                }
                C6I3 c6i3 = this.A01;
                C6I3 c6i32 = c38640ITg.A01;
                if (c6i3 != null) {
                    if (!c6i3.equals(c6i32)) {
                        return false;
                    }
                } else if (c6i32 != null) {
                    return false;
                }
                C6IC c6ic = this.A04;
                C6IC c6ic2 = c38640ITg.A04;
                if (c6ic != null) {
                    if (!c6ic.equals(c6ic2)) {
                        return false;
                    }
                } else if (c6ic2 != null) {
                    return false;
                }
                C6J9 c6j9 = this.A03;
                C6J9 c6j92 = c38640ITg.A03;
                if (c6j9 != null) {
                    if (!c6j9.equals(c6j92)) {
                        return false;
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                AnonymousClass899 anonymousClass899 = this.A06;
                AnonymousClass899 anonymousClass8992 = c38640ITg.A06;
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
        return new C39154IhV(AbstractC93764aE.A08(context), context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C38640ITg c38640ITg = (C38640ITg) c1gb;
        C38640ITg c38640ITg2 = (C38640ITg) c1gb2;
        C6J9 c6j9 = c38640ITg == null ? null : c38640ITg.A03;
        C6J9 c6j92 = c38640ITg2 != null ? c38640ITg2.A03 : null;
        return c6j9 == null || c6j92 == null || !AbstractC54002ao.A01(c6j9.A03(), c6j92.A03());
    }
}
