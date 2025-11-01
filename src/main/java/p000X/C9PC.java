package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.threadview.ThreadViewVideoStateButton;

/* renamed from: X.9PC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    public C9PC() {
        super("M4ReplyVideoStateButton");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ThreadViewVideoStateButton threadViewVideoStateButton = (ThreadViewVideoStateButton) obj;
        C18P.A1I(threadViewVideoStateButton, this.A00);
        threadViewVideoStateButton.A0V();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ((C9PC) c1gb).A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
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
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new ThreadViewVideoStateButton(context);
    }
}
