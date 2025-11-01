package p000X;

import android.content.Context;
import android.widget.AbsSpinner;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.ISx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38631ISx extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AdapterView.OnItemSelectedListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ArrayAdapter A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public C38631ISx() {
        super("FbSpinner");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbsSpinner absSpinner = (AbsSpinner) obj;
        ArrayAdapter arrayAdapter = this.A02;
        int i = this.A00;
        AdapterView.OnItemSelectedListener onItemSelectedListener = this.A01;
        boolean z = this.A03;
        absSpinner.setAdapter((SpinnerAdapter) arrayAdapter);
        absSpinner.setSelection(i, true);
        if (onItemSelectedListener != null) {
            absSpinner.setOnItemSelectedListener(onItemSelectedListener);
        }
        if (z) {
            AbstractC165617oR.A11(absSpinner, 0);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ((AdapterView) obj).setOnItemSelectedListener(null);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38631ISx c38631ISx = (C38631ISx) c1gb;
                ArrayAdapter arrayAdapter = this.A02;
                ArrayAdapter arrayAdapter2 = c38631ISx.A02;
                if (arrayAdapter != null) {
                    if (arrayAdapter.equals(arrayAdapter2)) {
                    }
                } else if (arrayAdapter2 != null) {
                    return false;
                }
                if (this.A03 == c38631ISx.A03 && this.A00 == c38631ISx.A00) {
                    AdapterView.OnItemSelectedListener onItemSelectedListener = this.A01;
                    AdapterView.OnItemSelectedListener onItemSelectedListener2 = c38631ISx.A01;
                    if (onItemSelectedListener != null) {
                        if (!onItemSelectedListener.equals(onItemSelectedListener2)) {
                            return false;
                        }
                    } else if (onItemSelectedListener2 != null) {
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
    public Object onCreateMountContent(Context context) {
        Spinner spinner = new Spinner(context, 1);
        spinner.setBackgroundResource(C01903.abc_spinner_textfield_background_material);
        return spinner;
    }
}
