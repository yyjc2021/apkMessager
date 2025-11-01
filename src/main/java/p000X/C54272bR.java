package p000X;

import android.text.Editable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;

/* renamed from: X.2bR */
/* loaded from: classes2.dex */
public final class C54272bR {
    public final Comparator A00 = C54282bS.A00;

    public static final ArrayList A00(Editable editable, List list) {
        List listA1H;
        boolean zA0V = C24750yX.A0V(editable, list);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C54312bV c54312bV = (C54312bV) it.next();
            Matcher matcher = c54312bV.A02.matcher(editable);
            C24750yX.A0C(matcher);
            int i = 100;
            while (true) {
                i--;
                if (i <= 0 || !matcher.find()) {
                    break;
                }
                int iStart = matcher.start();
                int iEnd = matcher.end();
                if (c54312bV.A03) {
                    boolean z = c54312bV.A05;
                    C79563mq c79563mq = new C79563mq(matcher.start(zA0V ? 1 : 0), matcher.end(zA0V ? 1 : 0));
                    listA1H = z ? AbstractC16250gj.A1H(c79563mq, new C79563mq(matcher.start(matcher.groupCount()), matcher.end(matcher.groupCount()))) : C24750yX.A07(c79563mq);
                } else {
                    listA1H = C17700kr.A00;
                }
                arrayListA0t.add(new C79573mr(c54312bV, listA1H, iStart, iEnd));
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0046, code lost:
    
        if (r1 > r8) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0048, code lost:
    
        r3 = r9.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x004a, code lost:
    
        if (r3 > r2) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x004c, code lost:
    
        r10 = r9.A02;
        r12 = r10.ALt(new p000X.JTX(r21, r22, r8, r3, r24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0065, code lost:
    
        if (r10.A01 != p000X.C0RG.A04) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0067, code lost:
    
        r21.setSpan(r12.get(r4), r8, r3, 33);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0070, code lost:
    
        r5.addAll(r10.A00.AjS(r21, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x007b, code lost:
    
        if (r10.A04 == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x007d, code lost:
    
        r6.addFirst(java.lang.Integer.valueOf(r2));
        r2 = 1;
        r1 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008d, code lost:
    
        if (r9.A03.size() >= 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008f, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0090, code lost:
    
        r2 = r3 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0093, code lost:
    
        r1 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x009b, code lost:
    
        if (r1.hasNext() == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x009d, code lost:
    
        r21.setSpan(r1.next(), r8, r3, 33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00a5, code lost:
    
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList A01(Editable editable, Integer num, List list, boolean z) {
        C24750yX.A0G(list, 2);
        ArrayList arrayListA00 = A00(editable, list);
        Collections.sort(arrayListA00, this.A00);
        int length = editable.length();
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListA00.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            C79573mr c79573mr = (C79573mr) it.next();
            while (true) {
                int i3 = c79573mr.A01;
                if (i3 <= length) {
                    break;
                }
                if (linkedList.isEmpty()) {
                    throw AnonymousClass001.A0P("Start index of range is beyond end of text");
                }
                length = AnonymousClass001.A01(linkedList.removeFirst());
            }
        }
        return arrayList;
    }
}
