package p000X;

import android.util.JsonWriter;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class N65 {
    public static final void A00(JsonWriter jsonWriter) throws IOException {
        List list = ((C3LT) C272118f.A01(131762)).A03;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((C78023jr) it.next()).A00;
            C24750yX.A0B(str);
            hashSetA0x.add(str);
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(hashSetA0x);
        Collections.sort(arrayListA0v);
        jsonWriter.beginObject();
        Iterator it2 = arrayListA0v.iterator();
        while (it2.hasNext()) {
            jsonWriter.name(AnonymousClass001.A0h(it2));
            jsonWriter.value(StrictModeDI.empty);
        }
        jsonWriter.endObject();
    }
}
