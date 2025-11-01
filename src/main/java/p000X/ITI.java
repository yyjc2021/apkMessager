package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITI extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_OFFSET)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44472KxE A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public ITI() {
        super("BigFlare");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        InterfaceC76573fZ interfaceC76573fZ;
        C37111Hii c37111Hii = (C37111Hii) obj;
        String str = this.A02;
        InterfaceC44472KxE interfaceC44472KxE = this.A01;
        int i = this.A00;
        C18Q.A0W(c37111Hii, str, interfaceC44472KxE);
        if (!C24750yX.areEqual(c37111Hii.A07, str)) {
            c37111Hii.A07 = str;
            c37111Hii.A09 = false;
            Object obj2 = c37111Hii.A02;
            if (obj2 != null && (obj2 instanceof InterfaceC76573fZ) && (interfaceC76573fZ = (InterfaceC76573fZ) obj2) != null) {
                interfaceC76573fZ.stop();
            }
        }
        c37111Hii.A03.removeMessages(1);
        if (c37111Hii.A00 != i) {
            c37111Hii.A00 = i;
            if (c37111Hii.A02 != null) {
                c37111Hii.A08 = true;
                c37111Hii.invalidateSelf();
            }
        }
        interfaceC44472KxE.ABj(c37111Hii, str);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37111Hii c37111Hii = (C37111Hii) obj;
        String str = this.A02;
        InterfaceC44472KxE interfaceC44472KxE = this.A01;
        C18Q.A0W(c37111Hii, str, interfaceC44472KxE);
        interfaceC44472KxE.DGN(c37111Hii, str);
        c37111Hii.A03.sendEmptyMessage(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ITI iti = (ITI) c1gb;
                if (this.A00 == iti.A00) {
                    InterfaceC44472KxE interfaceC44472KxE = this.A01;
                    InterfaceC44472KxE interfaceC44472KxE2 = iti.A01;
                    if (interfaceC44472KxE == null) {
                        if (interfaceC44472KxE2 != null) {
                            return false;
                        }
                    }
                    String str = this.A02;
                    String str2 = iti.A02;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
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
        C40698JOq c40698JOq = (C40698JOq) C272118f.A01(115333);
        C37111Hii c37111Hii = new C37111Hii();
        c37111Hii.A01 = context;
        c37111Hii.A07 = "";
        c37111Hii.A06 = C0RG.A00;
        c37111Hii.A04 = new JOo(c37111Hii);
        HandlerC37152HjW handlerC37152HjW = new HandlerC37152HjW();
        handlerC37152HjW.A00 = AbstractC93734aB.A1C(c37111Hii);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37111Hii.A03 = handlerC37152HjW;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37111Hii.A05 = c40698JOq;
        return c37111Hii;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        ITI iti = (ITI) c1gb;
        ITI iti2 = (ITI) c1gb2;
        return (C24750yX.areEqual(iti == null ? null : iti.A02, iti2 == null ? null : iti2.A02) && C24750yX.areEqual(iti == null ? null : Integer.valueOf(iti.A00), iti2 != null ? Integer.valueOf(iti2.A00) : null)) ? false : true;
    }
}
