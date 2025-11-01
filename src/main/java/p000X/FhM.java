package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import libraries.access.src.main.base.common.FXDeviceItem;

/* loaded from: classes7.dex */
public abstract class FhM {
    public static final ArrayList A00(String str, List list) {
        String strName;
        ArrayList arrayListA15 = ECG.A15(str);
        if (list.isEmpty()) {
            arrayListA15.add("No Data Found");
        } else {
            arrayListA15.add("");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FXDeviceItem fXDeviceItem = (FXDeviceItem) it.next();
                MHI mhi = fXDeviceItem.A03;
                if (mhi == null || (strName = mhi.name()) == null) {
                    strName = "No Data Found";
                }
                arrayListA15.add(strName);
                String str2 = fXDeviceItem.A02;
                if (str2 == null || str2.length() == 0) {
                    arrayListA15.add("No Data Found");
                } else {
                    arrayListA15.add(str2);
                }
                Long l = fXDeviceItem.A01;
                if (l != null) {
                    arrayListA15.add("CREATED_TIMESTAMP");
                    arrayListA15.add(String.valueOf(l));
                }
            }
        }
        return arrayListA15;
    }
}
