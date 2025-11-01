package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.NewMessageResult;
import com.google.common.collect.ImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class F5T extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C34444GSs A03;
    public GQV A04;

    public static ImmutableSet A00(F5T f5t, C32394FEw c32394FEw) {
        List list = ((H3D) C32394FEw.A00(c32394FEw, 20)).messageMetadatas;
        C1F6 c1f6A17 = ECF.A17();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1f6A17.A08(f5t.A04.A01(((H5E) it.next()).threadKey));
        }
        return c1f6A17.build();
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("newMessageResults");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            return;
        }
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            NewMessageResult newMessageResult = (NewMessageResult) it.next();
            C34682Gda c34682GdaA0N = ECJ.A0N(this.A02);
            long j = c34199GCc.A00;
            if (newMessageResult != null) {
                c34682GdaA0N.A0E.A0B(newMessageResult, j);
                C34682Gda.A02(newMessageResult, c34682GdaA0N, false);
            }
        }
    }
}
