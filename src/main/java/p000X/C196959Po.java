package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Po */
/* loaded from: classes5.dex */
public final class C196959Po extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_OFFSET)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22140AgQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C196959Po() {
        super("ConfettiBubbleComponent");
    }

    public static C186948qs A05(C41681s6 c41681s6) {
        C196959Po c196959Po = new C196959Po();
        C186948qs c186948qs = new C186948qs(c196959Po, c41681s6, 0, 0);
        c186948qs.A03 = new String[]{"celebrationEffectsCoordinator", "cornerRadius", "instanceId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c186948qs.A02 = bitSetA1D;
        c186948qs.A01 = c196959Po;
        c186948qs.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c186948qs;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C1932699w c1932699w = (C1932699w) obj;
        String str = this.A02;
        InterfaceC22140AgQ interfaceC22140AgQ = this.A01;
        int i = this.A00;
        C18Q.A0W(c1932699w, str, interfaceC22140AgQ);
        C56352S2h c56352S2h = c1932699w.A00;
        if (!C24750yX.areEqual(c56352S2h.A02, str)) {
            c56352S2h.A02 = str;
            c56352S2h.A0E.clear();
            c56352S2h.invalidateSelf();
        }
        c1932699w.A00.A00(i);
        interfaceC22140AgQ.ABl(c1932699w, str);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C1932699w c1932699w = (C1932699w) obj;
        String str = this.A02;
        InterfaceC22140AgQ interfaceC22140AgQ = this.A01;
        C18Q.A0W(c1932699w, str, interfaceC22140AgQ);
        interfaceC22140AgQ.DGO(c1932699w, str);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C196959Po c196959Po = (C196959Po) c1gb;
                InterfaceC22140AgQ interfaceC22140AgQ = this.A01;
                InterfaceC22140AgQ interfaceC22140AgQ2 = c196959Po.A01;
                if (interfaceC22140AgQ != null) {
                    if (interfaceC22140AgQ.equals(interfaceC22140AgQ2)) {
                    }
                } else if (interfaceC22140AgQ2 != null) {
                    return false;
                }
                if (this.A00 == c196959Po.A00) {
                    String str = this.A02;
                    String str2 = c196959Po.A02;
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
        C1932699w c1932699w = new C1932699w(context, null, 0);
        C56352S2h c56352S2h = new C56352S2h(context, C17700kr.A00, 180.0f, 0.4f, 4000L);
        c1932699w.setBackground(c56352S2h);
        c1932699w.A00 = c56352S2h;
        c1932699w.A01 = new C41617JkX(c1932699w, new C190138xS(c1932699w, 4));
        c1932699w.A02 = new AR0(c1932699w);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1932699w;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C196959Po c196959Po = (C196959Po) c1gb;
        C196959Po c196959Po2 = (C196959Po) c1gb2;
        String str = c196959Po == null ? null : c196959Po.A02;
        String str2 = c196959Po2 == null ? null : c196959Po2.A02;
        Integer numValueOf = c196959Po == null ? null : Integer.valueOf(c196959Po.A00);
        return str == null || !str.equals(str2) || numValueOf == null || !numValueOf.equals(c196959Po2 != null ? Integer.valueOf(c196959Po2.A00) : null);
    }
}
