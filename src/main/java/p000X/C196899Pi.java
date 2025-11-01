package p000X;

import android.content.Context;
import android.widget.Space;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.lang.ref.WeakReference;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196899Pi extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    public C196899Pi() {
        super("AutoPlayInterceptor");
    }

    public static C9JF A05(C41681s6 c41681s6) {
        C196899Pi c196899Pi = new C196899Pi();
        C9JF c9jf = new C9JF(c196899Pi, c41681s6, 0, 0);
        c9jf.A03 = new String[]{"playerOrigin", "videoId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9jf.A02 = bitSetA1D;
        c9jf.A01 = c196899Pi;
        c9jf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jf;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C24750yX.A0G(c44301x5, 4);
        c44301x5.A01 = 1;
        c44301x5.A00 = 1;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        String str = this.A01;
        PlayerOrigin playerOrigin = this.A00;
        C24750yX.A0J(str, playerOrigin);
        WeakReference weakReference = AbstractC165627oS.A0z().A07(playerOrigin, str).A0V;
        if (weakReference != null) {
            weakReference.get();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        String str = this.A01;
        PlayerOrigin playerOrigin = this.A00;
        C24750yX.A0J(str, playerOrigin);
        WeakReference weakReference = AbstractC165627oS.A0z().A07(playerOrigin, str).A0V;
        if (weakReference != null) {
            weakReference.get();
        }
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
                C196899Pi c196899Pi = (C196899Pi) c1gb;
                PlayerOrigin playerOrigin = this.A00;
                PlayerOrigin playerOrigin2 = c196899Pi.A00;
                if (playerOrigin == null) {
                    if (playerOrigin2 != null) {
                        return false;
                    }
                }
                String str = this.A01;
                String str2 = c196899Pi.A01;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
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
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new Space(context);
    }
}
