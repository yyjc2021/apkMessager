package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.9PO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PO extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C82W A01;

    public C9PO() {
        super("GeneratedStickerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C141146iw c141146iw = (C141146iw) obj;
        FbUserSession fbUserSession = this.A00;
        C82W c82w = this.A01;
        C18Q.A0W(c141146iw, fbUserSession, c82w);
        c141146iw.A05(fbUserSession, c82w);
        c141146iw.A04();
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C141146iw c141146iw = (C141146iw) obj;
        C24750yX.A0G(c141146iw, 1);
        C64U c64u = c141146iw.A01;
        if (c64u != null) {
            C64W.A01(c64u);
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
                C9PO c9po = (C9PO) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c9po.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                C82W c82w = this.A01;
                C82W c82w2 = c9po.A01;
                if (c82w != null) {
                    if (!c82w.equals(c82w2)) {
                        return false;
                    }
                } else if (c82w2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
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
        return new C141146iw(context, null);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C9PO c9po = (C9PO) c1gb;
        C9PO c9po2 = (C9PO) c1gb2;
        C82W c82w = c9po == null ? null : c9po.A01;
        C82W c82w2 = c9po2 != null ? c9po2.A01 : null;
        return (c82w == null || c82w2 == null) ? !C24750yX.areEqual(c82w, c82w2) : C24750yX.areEqual(c82w.A06, c82w2.A06);
    }
}
