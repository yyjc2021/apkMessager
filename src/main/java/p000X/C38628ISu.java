package p000X;

import android.R;
import android.widget.ArrayAdapter;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ISu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38628ISu extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C38628ISu() {
        super("FBDropDownComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C38724IWn c38724IWn = (C38724IWn) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        int i = c38724IWn.A01;
        int i2 = c38724IWn.A00;
        ArrayAdapter arrayAdapter = c38724IWn.A02;
        C18P.A1I(l02, c118825ig);
        C24750yX.A0G(arrayAdapter, 5);
        K1M k1m = new K1M(c41681s6, l02, c118825ig);
        int i3 = l02.getInt(63, 0);
        if (i3 != i2) {
            J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
            Integer numValueOf = Integer.valueOf(i3);
            j2gA0X.A00[1] = numValueOf;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{numValueOf}, Process.WAIT_RESULT_STOPPED);
            }
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, numValueOf);
            }
            i = i3;
        }
        C38631ISx c38631ISx = new C38631ISx();
        C38318IGt c38318IGt = new C38318IGt(c38631ISx, c41681s6, 0, 0);
        c38318IGt.A03 = new String[]{"adapter"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38318IGt.A02 = bitSetA1D;
        c38318IGt.A01 = c38631ISx;
        c38318IGt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38631ISx.A00 = i;
        c38631ISx.A01 = k1m;
        c38631ISx.A02 = arrayAdapter;
        bitSetA1D.set(0);
        c38318IGt.A01.A03 = l02.getBoolean(66, false);
        AbstractC88894Cm.A05(c38318IGt.A02, c38318IGt.A03, 1);
        c38318IGt.A0D();
        C38631ISx c38631ISx2 = c38318IGt.A01;
        C24750yX.A0C(c38631ISx2);
        return c38631ISx2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38724IWn();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38724IWn c38724IWn = (C38724IWn) abstractC64162vT;
        C118825ig c118825ig = this.A01;
        L02 l02 = this.A00;
        AbstractC22361AkM.A0y(0, c41681s6, c118825ig, l02);
        int i = l02.getInt(63, 0);
        List listAeZ = l02.AeZ(50);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(listAeZ);
        Iterator it = listAeZ.iterator();
        while (it.hasNext()) {
            arrayListA0y.add(L02.A08(AbstractC36435HSq.A14(it), "", 35));
        }
        C37273HmE c37273HmE = new C37273HmE(c41681s6.A0C, l02, c118825ig);
        c37273HmE.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        c37273HmE.addAll(arrayListA0y);
        c38724IWn.A01 = i;
        c38724IWn.A00 = i;
        c38724IWn.A02 = c37273HmE;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
