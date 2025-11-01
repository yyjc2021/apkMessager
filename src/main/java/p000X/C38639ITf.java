package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38639ITf extends AbstractC63432tz {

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

    public C38639ITf() {
        super("MediaSyncGrootVideoSyncPluginComponent");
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
        C6J9 c6j9 = this.A03;
        C6IC c6ic = this.A04;
        AnonymousClass899 anonymousClass899 = this.A06;
        C24750yX.A0I(c41681s6, abstractC36482HUz);
        AbstractC22363AkO.A0u(2, c167227rv, playerOrigin, c6i3, c6j9);
        AbstractC22360AkL.A1Q(c6ic, anonymousClass899);
        abstractC36482HUz.A0T(c6i3, playerOrigin, c167227rv, c6j9, c6ic, l6q, anonymousClass899);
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
                C38639ITf c38639ITf = (C38639ITf) c1gb;
                C167227rv c167227rv = this.A02;
                C167227rv c167227rv2 = c38639ITf.A02;
                if (c167227rv == null) {
                    if (c167227rv2 != null) {
                        return false;
                    }
                }
                L6Q l6q = this.A05;
                L6Q l6q2 = c38639ITf.A05;
                if (l6q != null) {
                    if (!l6q.equals(l6q2)) {
                        return false;
                    }
                } else if (l6q2 != null) {
                    return false;
                }
                PlayerOrigin playerOrigin = this.A01;
                PlayerOrigin playerOrigin2 = c38639ITf.A01;
                if (playerOrigin != null) {
                    if (!playerOrigin.equals(playerOrigin2)) {
                        return false;
                    }
                } else if (playerOrigin2 != null) {
                    return false;
                }
                C6I3 c6i3 = this.A00;
                C6I3 c6i32 = c38639ITf.A00;
                if (c6i3 != null) {
                    if (!c6i3.equals(c6i32)) {
                        return false;
                    }
                } else if (c6i32 != null) {
                    return false;
                }
                C6IC c6ic = this.A04;
                C6IC c6ic2 = c38639ITf.A04;
                if (c6ic != null) {
                    if (!c6ic.equals(c6ic2)) {
                        return false;
                    }
                } else if (c6ic2 != null) {
                    return false;
                }
                C6J9 c6j9 = this.A03;
                C6J9 c6j92 = c38639ITf.A03;
                if (c6j9 != null) {
                    if (!c6j9.equals(c6j92)) {
                        return false;
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                AnonymousClass899 anonymousClass899 = this.A06;
                AnonymousClass899 anonymousClass8992 = c38639ITf.A06;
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
        C39156IhY c39156IhY = new C39156IhY(context, null, 0);
        c39156IhY.A02 = C273318u.A00(66760);
        c39156IhY.A01 = -1;
        c39156IhY.A00 = -1;
        C39140IhC c39140IhCA00 = C39140IhC.A00(c39156IhY, 27);
        c39156IhY.A08 = c39140IhCA00;
        C39140IhC c39140IhCA002 = C39140IhC.A00(c39156IhY, 26);
        c39156IhY.A07 = c39140IhCA002;
        C39140IhC c39140IhCA003 = C39140IhC.A00(c39156IhY, 28);
        c39156IhY.A09 = c39140IhCA003;
        C39140IhC c39140IhCA004 = C39140IhC.A00(c39156IhY, 29);
        c39156IhY.A0A = c39140IhCA004;
        C39140IhC c39140IhCA005 = C39140IhC.A00(c39156IhY, 25);
        c39156IhY.A06 = c39140IhCA005;
        C39140IhC c39140IhCA006 = C39140IhC.A00(c39156IhY, 24);
        c39156IhY.A05 = c39140IhCA006;
        C40676JNt c40676JNt = new C40676JNt(c39156IhY);
        c39156IhY.A04 = c40676JNt;
        JXC jxc = new JXC();
        jxc.A04 = c40676JNt;
        jxc.A03 = C273518x.A00(16426);
        jxc.A02 = AbstractC165607oQ.A0P();
        jxc.A00 = -1;
        jxc.A01 = -1L;
        jxc.A05 = new KSI(jxc);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39156IhY.A03 = jxc;
        c39156IhY.A0g(c39140IhCA00, c39140IhCA002, c39140IhCA003, c39140IhCA004, c39140IhCA005, c39140IhCA006);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39156IhY;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C38639ITf c38639ITf = (C38639ITf) c1gb;
        C38639ITf c38639ITf2 = (C38639ITf) c1gb2;
        C6J9 c6j9 = c38639ITf == null ? null : c38639ITf.A03;
        C6J9 c6j92 = c38639ITf2 != null ? c38639ITf2.A03 : null;
        if (c6j9 == null) {
            return true;
        }
        if (c6j92 != null) {
            return AbstractC36440HSv.A1a(c6j9, c6j92);
        }
        return false;
    }
}
