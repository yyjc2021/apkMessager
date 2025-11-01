package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C271017t;

/* loaded from: classes.dex */
public final class BackStackState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C271017t(2);
    public List A00;
    public List A01;

    public ArrayList A00(C0X0 c0x0, Map map) {
        List list = this.A00;
        HashMap map2 = new HashMap(list.size());
        for (Object obj : list) {
            Fragment fragment = (Fragment) map.get(obj);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundle = (Bundle) c0x0.A0U.A02.remove(obj);
                if (bundle != null) {
                    ClassLoader classLoader = c0x0.A05.A01.getClassLoader();
                    Fragment fragmentA00 = ((FragmentState) bundle.getParcelable("state")).A00(c0x0.A0c(), classLoader);
                    fragmentA00.mSavedFragmentState = bundle;
                    if (bundle.getBundle("savedInstanceState") == null) {
                        fragmentA00.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle2 = bundle.getBundle("arguments");
                    if (bundle2 != null) {
                        bundle2.setClassLoader(classLoader);
                    }
                    fragmentA00.setArguments(bundle2);
                    map2.put(fragmentA00.mWho, fragmentA00);
                }
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((BackStackRecordState) it.next()).A02(c0x0, map2));
        }
        return arrayListA0t;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.A00);
        parcel.writeTypedList(this.A01);
    }
}
