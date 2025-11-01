package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.plugins.subtitle.SubtitlePlugin;

/* renamed from: X.ITi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38642ITi extends AbstractC63432tz {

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

    public C38642ITi() {
        super("MediaSyncGrootSubtitlePluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C6J9 c6j9 = this.A03;
        C18P.A1K(c44301x5, c6j9);
        AbstractC36439HSu.A1Q(c44301x5, c6j9, i, View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        C167227rv c167227rv = this.A02;
        PlayerOrigin playerOrigin = this.A01;
        C6I3 c6i3 = this.A00;
        C6J9 c6j9 = this.A03;
        C6IC c6ic = this.A04;
        AnonymousClass899 anonymousClass899 = this.A06;
        L6Q l6q = this.A05;
        C24750yX.A0G(abstractC36482HUz, 1);
        AbstractC22363AkO.A1V(c167227rv, playerOrigin, c6i3, c6j9, c6ic);
        C24750yX.A0G(anonymousClass899, 7);
        abstractC36482HUz.A0T(c6i3, playerOrigin, c167227rv, c6j9, c6ic, l6q, anonymousClass899);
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
                C38642ITi c38642ITi = (C38642ITi) c1gb;
                L6Q l6q = this.A05;
                L6Q l6q2 = c38642ITi.A05;
                if (l6q == null) {
                    if (l6q2 != null) {
                        return false;
                    }
                }
                PlayerOrigin playerOrigin = this.A01;
                PlayerOrigin playerOrigin2 = c38642ITi.A01;
                if (playerOrigin != null) {
                    if (!playerOrigin.equals(playerOrigin2)) {
                        return false;
                    }
                } else if (playerOrigin2 != null) {
                    return false;
                }
                C6I3 c6i3 = this.A00;
                C6I3 c6i32 = c38642ITi.A00;
                if (c6i3 != null) {
                    if (!c6i3.equals(c6i32)) {
                        return false;
                    }
                } else if (c6i32 != null) {
                    return false;
                }
                C6IC c6ic = this.A04;
                C6IC c6ic2 = c38642ITi.A04;
                if (c6ic != null) {
                    if (!c6ic.equals(c6ic2)) {
                        return false;
                    }
                } else if (c6ic2 != null) {
                    return false;
                }
                C6J9 c6j9 = this.A03;
                C6J9 c6j92 = c38642ITi.A03;
                if (c6j9 != null) {
                    if (!c6j9.equals(c6j92)) {
                        return false;
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                AnonymousClass899 anonymousClass899 = this.A06;
                AnonymousClass899 anonymousClass8992 = c38642ITi.A06;
                if (anonymousClass899 != null) {
                    if (!anonymousClass899.equals(anonymousClass8992)) {
                        return false;
                    }
                } else if (anonymousClass8992 != null) {
                    return false;
                }
                C167227rv c167227rv = this.A02;
                C167227rv c167227rv2 = c38642ITi.A02;
                if (c167227rv != null) {
                    if (!c167227rv.equals(c167227rv2)) {
                        return false;
                    }
                } else if (c167227rv2 != null) {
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
        return new SubtitlePlugin(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C38642ITi c38642ITi = (C38642ITi) c1gb;
        C38642ITi c38642ITi2 = (C38642ITi) c1gb2;
        C6J9 c6j9 = c38642ITi == null ? null : c38642ITi.A03;
        C6J9 c6j92 = c38642ITi2 != null ? c38642ITi2.A03 : null;
        if (c6j9 == null) {
            return true;
        }
        if (c6j92 != null) {
            return AbstractC36440HSv.A1a(c6j9, c6j92);
        }
        return false;
    }
}
