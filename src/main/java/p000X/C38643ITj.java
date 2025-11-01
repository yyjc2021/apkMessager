package p000X;

import android.content.Context;
import android.text.TextPaint;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38643ITj extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_TEXT)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C45441zC A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44355KvI A03;
    public C45441zC[] A04;

    public C38643ITj() {
        super("DynamicTimeComponent");
        this.A01 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C42487K9l();
    }

    @Override // p000X.AbstractC63432tz
    public void A0Q(int i, Object obj) {
        if (i == 0) {
            C37349HoT c37349HoT = (C37349HoT) obj;
            C45441zC c45441zC = this.A02;
            long jA07 = AnonymousClass001.A07(c45441zC != null ? c45441zC.A00 : null);
            C24750yX.A0G(c37349HoT, 0);
            String strAVV = c37349HoT.A02.AVV(jA07);
            c37349HoT.setText(strAVV);
            if (strAVV.length() != 0) {
                TextPaint textPaint = c37349HoT.A01;
                textPaint.setTextSize(c37349HoT.A00);
                float fMeasureText = textPaint.measureText(strAVV);
                float f = c37349HoT.A00;
                float maxWidth = (r1 * c37349HoT.getMaxWidth()) / fMeasureText;
                if (f > maxWidth) {
                    f = maxWidth;
                }
                c37349HoT.setTextSize(0, f);
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        C24750yX.A0G(c49852Hm, 1);
        Integer numValueOf = Integer.valueOf(c49852Hm.A05());
        Integer numValueOf2 = Integer.valueOf(c49852Hm.A00());
        C42487K9l c42487K9l = (C42487K9l) interfaceC49842Hl;
        c42487K9l.A01 = numValueOf;
        c42487K9l.A00 = numValueOf2;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        C42487K9l c42487K9l = (C42487K9l) interfaceC49842Hl;
        C42487K9l c42487K9l2 = (C42487K9l) interfaceC49842Hl2;
        c42487K9l.A00 = c42487K9l2.A00;
        c42487K9l.A01 = c42487K9l2.A01;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C45441zC[] A0j() {
        return this.A04;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37349HoT c37349HoT = (C37349HoT) obj;
        int i = this.A00;
        int i2 = this.A01;
        InterfaceC44355KvI interfaceC44355KvI = this.A03;
        C42487K9l c42487K9l = (C42487K9l) interfaceC49842Hl;
        int iIntValue = c42487K9l.A01.intValue();
        int iIntValue2 = c42487K9l.A00.intValue();
        C24750yX.A0G(c37349HoT, 1);
        if (interfaceC44355KvI != null) {
            c37349HoT.A02 = interfaceC44355KvI;
        }
        c37349HoT.setHeight(iIntValue2);
        c37349HoT.setWidth(iIntValue);
        c37349HoT.A00 = i;
        c37349HoT.setTextColor(i2);
        c37349HoT.setMaxLines(1);
        c37349HoT.setSingleLine();
        c37349HoT.setGravity(17);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38643ITj c38643ITj = (C38643ITj) c1gb;
                if (this.A00 == c38643ITj.A00) {
                    C45441zC c45441zC = this.A02;
                    C45441zC c45441zC2 = c38643ITj.A02;
                    if (c45441zC != null) {
                        if (c45441zC.equals(c45441zC2)) {
                        }
                    } else if (c45441zC2 != null) {
                        return false;
                    }
                    if (this.A01 == c38643ITj.A01) {
                        InterfaceC44355KvI interfaceC44355KvI = this.A03;
                        InterfaceC44355KvI interfaceC44355KvI2 = c38643ITj.A03;
                        if (interfaceC44355KvI != null) {
                            if (!interfaceC44355KvI.equals(interfaceC44355KvI2)) {
                                return false;
                            }
                        } else if (interfaceC44355KvI2 != null) {
                            return false;
                        }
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C37349HoT c37349HoT = new C37349HoT(context);
        c37349HoT.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190030);
        c37349HoT.A01 = new TextPaint();
        c37349HoT.A02 = new C42695KHn();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37349HoT;
    }
}
