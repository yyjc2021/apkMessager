package p000X;

import android.app.Person;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.location.platform.api.Location;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.63O, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C63O {
    public Uri A00;
    public Bundle A01 = C18N.A0G();
    public String A02;
    public final long A03;
    public final C125715vs A04;
    public final CharSequence A05;

    public C63O(C125715vs c125715vs, CharSequence charSequence, long j) {
        this.A05 = charSequence;
        this.A03 = j;
        this.A04 = c125715vs;
    }

    public static ArrayList A00(Parcelable[] parcelableArr) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                C63O c63o = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        C63O c63o2 = new C63O(bundle.containsKey("person") ? C125715vs.A00(bundle.getBundle("person")) : bundle.containsKey("sender_person") ? AbstractC125775vy.A01((Person) bundle.getParcelable("sender_person")) : bundle.containsKey("sender") ? new C125715vs(null, bundle.getCharSequence("sender"), null, null, false, false) : null, bundle.getCharSequence("text"), bundle.getLong("time"));
                        if (bundle.containsKey("type") && bundle.containsKey(TraceFieldType.Uri)) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable(TraceFieldType.Uri);
                            c63o2.A02 = string;
                            c63o2.A00 = uri;
                        }
                        if (bundle.containsKey(Location.EXTRAS)) {
                            c63o2.A01.putAll(bundle.getBundle(Location.EXTRAS));
                        }
                        c63o = c63o2;
                    }
                } catch (ClassCastException unused) {
                }
                if (c63o != null) {
                    arrayListA0u.add(c63o);
                }
            }
        }
        return arrayListA0u;
    }

    public static Bundle[] A01(List list) {
        Bundle[] bundleArr = new Bundle[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C63O c63o = (C63O) list.get(i);
            Bundle bundleA0G = C18N.A0G();
            CharSequence charSequence = c63o.A05;
            if (charSequence != null) {
                bundleA0G.putCharSequence("text", charSequence);
            }
            bundleA0G.putLong("time", c63o.A03);
            C125715vs c125715vs = c63o.A04;
            if (c125715vs != null) {
                bundleA0G.putCharSequence("sender", c125715vs.A01);
                bundleA0G.putParcelable("sender_person", AbstractC125775vy.A00(c125715vs));
            }
            String str = c63o.A02;
            if (str != null) {
                bundleA0G.putString("type", str);
            }
            Uri uri = c63o.A00;
            if (uri != null) {
                bundleA0G.putParcelable(TraceFieldType.Uri, uri);
            }
            bundleA0G.putBundle(Location.EXTRAS, c63o.A01);
            bundleArr[i] = bundleA0G;
        }
        return bundleArr;
    }
}
