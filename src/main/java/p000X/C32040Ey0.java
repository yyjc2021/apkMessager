package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageCard;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ey0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32040Ey0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C127185yz A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FV3 A02;

    public C32040Ey0() {
        super("MessageMontageTileComponent");
    }

    public static C31831Eu6 A05(C41681s6 c41681s6) {
        C32040Ey0 c32040Ey0 = new C32040Ey0();
        C31831Eu6 c31831Eu6 = new C31831Eu6(c32040Ey0, c41681s6, 0, 0);
        c31831Eu6.A03 = new String[]{"fbUserSession", "montageTileDataContainer"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c31831Eu6.A02 = bitSetA1D;
        c31831Eu6.A01 = c32040Ey0;
        c31831Eu6.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31831Eu6;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C34949Gi2();
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        C24750yX.A0G(c49852Hm, 1);
        int iA05 = c49852Hm.A05();
        int iA00 = c49852Hm.A00();
        C44301x5 c44301x5 = new C44301x5();
        c44301x5.A01 = iA05;
        c44301x5.A00 = iA00;
        ((C34949Gi2) interfaceC49842Hl).A00 = c44301x5;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        ((C34949Gi2) interfaceC49842Hl).A00 = ((C34949Gi2) interfaceC49842Hl2).A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C64Q c64q = (C64Q) obj;
        C24750yX.A0G(c64q, 1);
        C64W.A00(c64q.A03);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C64Q c64q = (C64Q) obj;
        FbUserSession fbUserSession = this.A00;
        FV3 fv3 = this.A02;
        C127185yz c127185yz = this.A01;
        C44301x5 c44301x5 = ((C34949Gi2) interfaceC49842Hl).A00;
        C18Q.A0W(c64q, fbUserSession, fv3);
        C24750yX.A0G(c44301x5, 5);
        int i = c44301x5.A01;
        int i2 = c44301x5.A00;
        C64S c64s = c64q.A04;
        c64s.A03 = i;
        c64s.A02 = i2;
        MontageCard montageCard = fv3.A01;
        if (montageCard != null) {
            c64s.A0D(fbUserSession, montageCard, false, true);
        } else {
            c64s.A0C(fbUserSession, fv3.A00);
        }
        C64S c64s2 = c64q.A04;
        C64S.A05(AbstractC1282962h.A00(c127185yz), AbstractC1282962h.A01(c127185yz, true), c64s2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C64Q c64q = (C64Q) obj;
        C24750yX.A0G(c64q, 1);
        C64W.A01(c64q.A03);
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
                C32040Ey0 c32040Ey0 = (C32040Ey0) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32040Ey0.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                FV3 fv3 = this.A02;
                FV3 fv32 = c32040Ey0.A02;
                if (fv3 != null) {
                    if (!fv3.equals(fv32)) {
                        return false;
                    }
                } else if (fv32 != null) {
                    return false;
                }
                C127185yz c127185yz = this.A01;
                C127185yz c127185yz2 = c32040Ey0.A01;
                if (c127185yz != null) {
                    if (!c127185yz.equals(c127185yz2)) {
                        return false;
                    }
                } else if (c127185yz2 != null) {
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
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22355AkG.A0H(436).A0p(context, AbstractC93764aE.A08(context));
    }
}
