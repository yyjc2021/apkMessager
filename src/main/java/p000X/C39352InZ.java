package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import redex.C$StoreFenceHelper;

/* renamed from: X.InZ */
/* loaded from: classes8.dex */
public final class C39352InZ extends AbstractC22836AsU {
    public C39352InZ(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    public static Integer A05(C118825ig c118825ig, HTZ htz, int i) {
        HTZ htzB0l = htz.B0l(i);
        if (htzB0l != null) {
            return Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l, 0));
        }
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        C37310HnD c37310HnD = new C37310HnD(context);
        SwitchCompat switchCompat = new SwitchCompat(context, null);
        c37310HnD.A00 = switchCompat;
        c37310HnD.addView(switchCompat, -2, -2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37310HnD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x001b  */
    @Override // p000X.AbstractC22836AsU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        boolean z;
        boolean z2 = htz.getBoolean(35, false);
        if (!htz.getBoolean(51, false)) {
            z = htz.getBoolean(58, false);
        }
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        EAR ear = (EAR) view;
        C37310HnD c37310HnD = (C37310HnD) ear;
        c37310HnD.A00.setChecked(z2);
        view.setEnabled(htz.getBoolean(38, true));
        if (z || interfaceC44543KyPA0A != null) {
            c37310HnD.A00.setOnCheckedChangeListener(new K1Q(view, this, c118825ig, htz, interfaceC44543KyPA0A, z, z2));
        }
        Context context = c118825ig.A00;
        HTZ htzB0l = htz.B0l(40);
        Integer numValueOf = htzB0l == null ? null : Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l, 0));
        Integer numA05 = A05(c118825ig, htz, 41);
        Integer numA052 = A05(c118825ig, htz, 43);
        Integer numA053 = A05(c118825ig, htz, 48);
        Integer numA054 = A05(c118825ig, htz, 42);
        Integer numA055 = A05(c118825ig, htz, 46);
        Integer numA056 = A05(c118825ig, htz, 45);
        Integer numA057 = A05(c118825ig, htz, 50);
        Integer numA058 = A05(c118825ig, htz, 44);
        Integer numA059 = A05(c118825ig, htz, 49);
        if (numA052 == null && numA054 == null) {
            if (numA053 == null) {
                numA053 = numValueOf;
            }
            if (numA055 == null) {
                numA055 = numA05;
            }
            ColorStateList colorStateListA00 = AbstractC41828JoL.A00(context, numValueOf, numA05, numA053, numA055);
            SwitchCompat switchCompat = c37310HnD.A00;
            switchCompat.A0B = colorStateListA00;
            switchCompat.A0L = true;
            SwitchCompat.A03(switchCompat);
        } else {
            ColorStateList colorStateListA002 = AbstractC41828JoL.A00(context, numA052, numA054, numA053, numA055);
            SwitchCompat switchCompat2 = c37310HnD.A00;
            switchCompat2.A0B = colorStateListA002;
            switchCompat2.A0L = true;
            SwitchCompat.A03(switchCompat2);
        }
        if (numA056 == null && numA058 == null) {
            if (numA057 == null) {
                numA057 = numValueOf;
            }
            if (numA059 == null) {
                numA059 = numA05;
            }
            ColorStateList colorStateListA01 = AbstractC41828JoL.A01(context, numValueOf, numA05, numA057, numA059);
            SwitchCompat switchCompat3 = c37310HnD.A00;
            switchCompat3.A0C = colorStateListA01;
            switchCompat3.A0M = true;
            SwitchCompat.A04(switchCompat3);
        } else {
            ColorStateList colorStateListA012 = AbstractC41828JoL.A01(context, numA056, numA058, numA057, numA059);
            SwitchCompat switchCompat4 = c37310HnD.A00;
            switchCompat4.A0C = colorStateListA012;
            switchCompat4.A0M = true;
            SwitchCompat.A04(switchCompat4);
        }
        ear.D5V(htz.Ap7(59, 1.0f));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        ((EAR) view).D5V(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        ((C37310HnD) ((EAR) view)).A00.setOnCheckedChangeListener(null);
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        C37310HnD c37310HnD = new C37310HnD(context);
        SwitchCompat switchCompat = new SwitchCompat(context, null);
        c37310HnD.A00 = switchCompat;
        c37310HnD.addView(switchCompat, -2, -2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37310HnD;
    }
}
