package p000X;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.QAo */
/* loaded from: classes10.dex */
public abstract class AbstractC53287QAo {
    public static byte[] A00(List list, long j) {
        ArrayList<? extends Parcelable> arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(AbstractC54616RDy.A00(it.next()));
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelableArrayList("c", arrayListA0r);
        bundleA0G.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundleA0G);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
