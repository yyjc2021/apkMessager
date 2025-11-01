package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Fdv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32881Fdv {
    public MessagesCollection A00;
    public ThreadKey A01;
    public List A02;

    public final MessagesCollection A00() {
        ImmutableList immutableListA02;
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = this.A01;
        c5t1.A02 = true;
        List list = this.A02;
        if (list.isEmpty()) {
            immutableListA02 = ImmutableList.m410of();
        } else {
            ArrayList arrayListA0r = C18O.A0r(list);
            ImmutableList immutableList = this.A00.A01;
            C24750yX.A0C(immutableList);
            ImmutableMap.Builder builderA15 = ECF.A15();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(c4ggA0e);
                String str = messageA0h.A1f;
                if (str != null) {
                    builderA15.put(str, messageA0h);
                }
            }
            ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA15);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object obj = immutableMapA0R.get(it.next());
                if (obj != null) {
                    arrayListA0r.add(obj);
                }
            }
            C0VB.A02(arrayListA0r, new C36123HFn());
            immutableListA02 = C1C4.A02(ImmutableList.builder(), arrayListA0r);
        }
        c5t1.A01(immutableListA02);
        return c5t1.A00();
    }
}
