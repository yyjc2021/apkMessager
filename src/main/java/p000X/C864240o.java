package p000X;

import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.40o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C864240o {
    public final C864340p A00;
    public final AbstractC90994Mq A01;
    public final String A02;

    public C864240o(AbstractC90994Mq abstractC90994Mq, String str) {
        if (str == null) {
            throw AnonymousClass001.A0L("Name may not be null");
        }
        if (abstractC90994Mq == null) {
            throw AnonymousClass001.A0L("Body may not be null");
        }
        this.A02 = str;
        this.A01 = abstractC90994Mq;
        this.A00 = new C864340p();
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=\"");
        sb.append(str);
        sb.append("\"");
        String strA02 = abstractC90994Mq.A02();
        if (strA02 != null) {
            sb.append("; filename=\"");
            sb.append(strA02);
            sb.append("\"");
        }
        A00("Content-Disposition", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(abstractC90994Mq.A00);
        if (abstractC90994Mq.A01() != null) {
            sb2.append("; charset=");
            sb2.append(abstractC90994Mq.A01());
        }
        A00("Content-Type", sb2.toString());
        A00("Content-Transfer-Encoding", abstractC90994Mq.A03());
    }

    private void A00(String str, String str2) {
        C864340p c864340p = this.A00;
        C40s c40s = new C40s(str, str2);
        String lowerCase = c40s.A00.toLowerCase(Locale.US);
        Map map = c864340p.A01;
        List linkedList = (List) map.get(lowerCase);
        if (linkedList == null) {
            linkedList = new LinkedList();
            map.put(lowerCase, linkedList);
        }
        linkedList.add(c40s);
        c864340p.A00.add(c40s);
    }
}
