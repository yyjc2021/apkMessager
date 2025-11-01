package p000X;

import android.text.TextUtils;
import android.util.Base64;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC55972ek {
    public static final String A00(long j, List list) {
        C24750yX.A0G(list, 1);
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append(';');
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] address = ((InetAddress) it.next()).getAddress();
            C24750yX.A0C(address);
            String strEncodeToString = Base64.encodeToString(address, 3);
            C24750yX.A0C(strEncodeToString);
            arrayList.add(strEncodeToString);
        }
        String strJoin = TextUtils.join(";", arrayList);
        C24750yX.A0C(strJoin);
        sb.append(strJoin);
        return sb.toString();
    }
}
