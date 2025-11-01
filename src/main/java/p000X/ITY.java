package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes8.dex */
public final class ITY extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public QuickPromotionDefinition A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC50471OUi A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public NM5 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Runnable A04;

    public ITY() {
        super("QuickPromotionNativeTemplateListenerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C42495K9t();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        QuickPromotionDefinition quickPromotionDefinition = this.A01;
        NM5 nm5 = this.A03;
        InterfaceC50471OUi interfaceC50471OUi = this.A02;
        Runnable runnable = this.A04;
        C24750yX.A0I(c41681s6, fbUserSession);
        C24750yX.A0G(runnable, 5);
        C124825uC c124825uC = (C124825uC) C1C7.A05(fbUserSession, 98887);
        C0NH c0nhA0O = C18P.A0O();
        C119205jg c119205jg = (C119205jg) AbstractC272018e.A05(115634);
        C49201Njf c49201Njf = new C49201Njf(1, quickPromotionDefinition, runnable, c0nhA0O, nm5);
        ((C42495K9t) AbstractC63432tz.A0C(c41681s6)).A01 = new C49202Njg(fbUserSession, c0nhA0O, c119205jg, c124825uC, quickPromotionDefinition, interfaceC50471OUi);
        ((C42495K9t) AbstractC63432tz.A0C(c41681s6)).A00 = c49201Njf;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        C42495K9t c42495K9t = (C42495K9t) interfaceC44101Kr7;
        C42495K9t c42495K9t2 = (C42495K9t) interfaceC44101Kr72;
        c42495K9t.A00 = c42495K9t2.A00;
        c42495K9t.A01 = c42495K9t2.A01;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C24750yX.A0G(c44301x5, 4);
        c44301x5.A00 = 1;
        c44301x5.A01 = 1;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C4FJ c4fj = ((C42495K9t) AbstractC63432tz.A0C(c41681s6)).A01;
        C4FJ c4fj2 = ((C42495K9t) AbstractC63432tz.A0C(c41681s6)).A00;
        AbstractC93764aE.A0j(0, c41681s6, c4fj, c4fj2);
        AbstractC62972t5 abstractC62972t5 = (AbstractC62972t5) AbstractC22356AkH.A0m(c41681s6, 100793);
        abstractC62972t5.A00("quick_promotion_record_action", c4fj);
        abstractC62972t5.A00("quick_promotion_close_action", c4fj2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C4FJ c4fj = ((C42495K9t) AbstractC63432tz.A0C(c41681s6)).A01;
        C4FJ c4fj2 = ((C42495K9t) AbstractC63432tz.A0C(c41681s6)).A00;
        AbstractC93764aE.A0j(0, c41681s6, c4fj, c4fj2);
        AbstractC62972t5 abstractC62972t5 = (AbstractC62972t5) AbstractC22356AkH.A0m(c41681s6, 100793);
        abstractC62972t5.A01("quick_promotion_record_action", c4fj);
        abstractC62972t5.A01("quick_promotion_close_action", c4fj2);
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
                ITY ity = (ITY) c1gb;
                InterfaceC50471OUi interfaceC50471OUi = this.A02;
                InterfaceC50471OUi interfaceC50471OUi2 = ity.A02;
                if (interfaceC50471OUi == null) {
                    if (interfaceC50471OUi2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ity.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                Runnable runnable = this.A04;
                Runnable runnable2 = ity.A04;
                if (runnable != null) {
                    if (!runnable.equals(runnable2)) {
                        return false;
                    }
                } else if (runnable2 != null) {
                    return false;
                }
                QuickPromotionDefinition quickPromotionDefinition = this.A01;
                QuickPromotionDefinition quickPromotionDefinition2 = ity.A01;
                if (quickPromotionDefinition != null) {
                    if (!quickPromotionDefinition.equals(quickPromotionDefinition2)) {
                        return false;
                    }
                } else if (quickPromotionDefinition2 != null) {
                    return false;
                }
                NM5 nm5 = this.A03;
                NM5 nm52 = ity.A03;
                if (nm5 != null) {
                    if (!nm5.equals(nm52)) {
                        return false;
                    }
                } else if (nm52 != null) {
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
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C36473HUo();
    }
}
