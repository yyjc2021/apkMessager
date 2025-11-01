package p000X;

import android.R;
import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class Ca0 {
    public static final Spinner A00(Context context, C40942JYw c40942JYw) {
        Spinner spinner = new Spinner(context);
        String str = c40942JYw.A00;
        List listA07 = C24750yX.A07(AbstractC10760Rg.A0Z(str, ": original"));
        List list = c40942JYw.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC10760Rg.A0k(str, ": ", (String) AbstractC22353AkE.A12(it).first));
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(context, R.layout.simple_spinner_dropdown_item, AbstractC12100Xa.A0e(arrayListA1R, listA07)));
        spinner.setOnItemSelectedListener(new C27935DFi(context, c40942JYw, 0));
        return spinner;
    }
}
