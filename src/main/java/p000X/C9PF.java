package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.9PF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22286Aj6 A01;

    public C9PF() {
        super("HaloDrawerPluginMount");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        InterfaceC22286Aj6 interfaceC22286Aj6 = this.A01;
        C24750yX.A0I(c41681s6, viewGroup);
        C24750yX.A0G(interfaceC22286Aj6, 3);
        viewGroup.removeAllViews();
        viewGroup.addView(interfaceC22286Aj6.B1r(C41681s6.A00(c41681s6)), -1, -1);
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
                C9PF c9pf = (C9PF) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c9pf.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                InterfaceC22286Aj6 interfaceC22286Aj6 = this.A01;
                InterfaceC22286Aj6 interfaceC22286Aj62 = c9pf.A01;
                if (interfaceC22286Aj6 != null) {
                    if (!interfaceC22286Aj6.equals(interfaceC22286Aj62)) {
                        return false;
                    }
                } else if (interfaceC22286Aj62 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new LinearLayout(context);
    }
}
