package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class G13 {
    public C1Ae A00;
    public C51S A01;

    public static final ImmutableList A00(Bundle bundle, G13 g13, String str) {
        ImmutableList immutableListM410of;
        C51S c51s;
        List listA07;
        if (bundle.containsKey(str)) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
            if (parcelableArrayList != null) {
                immutableListM410of = ImmutableList.copyOf((Collection) parcelableArrayList);
            } else {
                String[] stringArray = bundle.getStringArray(str);
                if (stringArray != null) {
                    c51s = g13.A01;
                    listA07 = AbstractC061004r.A0D(stringArray);
                } else {
                    String string = bundle.getString(str);
                    if (string != null) {
                        c51s = g13.A01;
                        listA07 = C24750yX.A07(string);
                    }
                    immutableListM410of = ImmutableList.m410of();
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = listA07.iterator();
                while (it.hasNext()) {
                    ThreadKey threadKeyA0S = ECG.A0S(c51s, C18N.A0a(AnonymousClass001.A0h(it)));
                    if (threadKeyA0S == null) {
                        throw AnonymousClass001.A0O();
                    }
                    builder.add((Object) threadKeyA0S);
                }
                immutableListM410of = builder.build();
            }
        } else {
            immutableListM410of = ImmutableList.m410of();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
