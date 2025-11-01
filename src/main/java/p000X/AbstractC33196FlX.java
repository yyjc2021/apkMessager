package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.FlX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33196FlX {
    public static final ImmutableList A00(ImmutableList immutableList) {
        C272118f.A01(68038);
        ImmutableList immutableListSubList = immutableList.subList(0, Math.min(8, immutableList.size()));
        C24750yX.A0C(immutableListSubList);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListSubList);
        Iterator<E> it = immutableListSubList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(String.valueOf(((MontageBucketPreview) it.next()).A03.A00));
        }
        return C18N.A0d(arrayListA1R);
    }
}
