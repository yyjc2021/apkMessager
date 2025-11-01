package p000X;

import android.view.View;
import android.widget.AdapterView;
import com.facebook.forker.Process;
import java.util.List;

/* loaded from: classes8.dex */
public final class K1M implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ L02 A01;
    public final /* synthetic */ C118825ig A02;

    public K1M(C41681s6 c41681s6, L02 l02, C118825ig c118825ig) {
        this.A01 = l02;
        this.A02 = c118825ig;
        this.A00 = c41681s6;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
        Integer numValueOf = Integer.valueOf(i);
        j2gA0X.A00[1] = numValueOf;
        C41681s6 c41681s6 = this.A00;
        if (c41681s6.A02 != null) {
            AbstractC165617oR.A1M(c41681s6, new Object[]{numValueOf}, Process.WAIT_RESULT_STOPPED);
        }
        List listAeZ = l02.AeZ(50);
        C24750yX.A0C(listAeZ);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(AbstractC36435HSq.A15(listAeZ, i), c118825ig, 38);
        if (abstractC41993JtOA05 != null) {
            abstractC41993JtOA05.A06();
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
