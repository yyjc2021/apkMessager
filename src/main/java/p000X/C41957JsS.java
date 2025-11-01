package p000X;

import android.content.Context;
import android.text.Editable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.JsS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41957JsS {
    public static final JZ1 A0P = new JZ1(null, 16.0f, 550);
    public final int A00;
    public final Context A01;
    public final C40350JAt A02;
    public final JZS A03;
    public final J9M A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;
    public final C0K4 A0J;
    public final C0K4 A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final JP9 A0N;
    public final C0K4 A0O;

    public C41957JsS(Context context, C40350JAt c40350JAt, JZS jzs, J9M j9m, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A01 = context;
        this.A0M = z6;
        this.A00 = i;
        this.A03 = jzs;
        this.A02 = c40350JAt;
        this.A04 = j9m;
        this.A0L = z7;
        Integer num = C0RG.A01;
        this.A05 = C43749KkX.A00(num, this, 9);
        this.A06 = C43749KkX.A00(num, this, 10);
        this.A0I = C43749KkX.A00(num, this, 15);
        this.A0G = C43749KkX.A00(num, this, 14);
        this.A0A = C43749KkX.A00(num, this, 12);
        this.A0K = C43749KkX.A00(num, this, 17);
        this.A0C = AnonymousClass016.A00(num, C43566KhX.A00);
        this.A0O = AnonymousClass016.A00(num, new C43362KeA(i3, 5));
        this.A07 = AnonymousClass016.A00(num, new C43362KeA(-1, 4));
        this.A0F = AnonymousClass016.A00(num, C43567KhY.A00);
        this.A0D = AnonymousClass016.A00(num, new C43368KeG(this, i2, 0));
        this.A0E = AnonymousClass016.A00(num, new C43368KeG(this, i2, 1));
        this.A0B = C43749KkX.A00(num, this, 13);
        this.A0J = C43749KkX.A00(num, this, 16);
        this.A08 = AnonymousClass016.A00(num, new C43387KeZ(this, z3, z, z2, z4, z5));
        this.A0H = AnonymousClass016.A00(num, new C22430AlU(30, this, true));
        this.A09 = C43749KkX.A00(num, this, 11);
        this.A0N = new JP9();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) {
        boolean z;
        StringBuilder sbA0n;
        String strA00 = C18M.A00(456);
        if (!AbstractC18140lj.A0d(str, strA00, true)) {
            z = AbstractC18140lj.A0d(str, "https://", true);
        }
        if (AbstractC18140lj.A0d(str, "www.", true)) {
            if (!z) {
                sbA0n = AnonymousClass001.A0n(strA00);
                return AnonymousClass001.A0e(str, sbA0n);
            }
            return str;
        }
        if (!z) {
            sbA0n = AnonymousClass001.A0k();
            sbA0n.append("http://www.");
            return AnonymousClass001.A0e(str, sbA0n);
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c4, code lost:
    
        r12 = r11.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        if (r1 > r10) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ca, code lost:
    
        if (r11.A00 <= r2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ce, code lost:
    
        if (r12.A03 != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d2, code lost:
    
        if (r12.A05 != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d5, code lost:
    
        r3 = r11.A00;
        r14 = r12.ALt(new p000X.JTX(r20, null, r10, r3, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f0, code lost:
    
        if (r12.A01 != p000X.C0RG.A04) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f2, code lost:
    
        r20.setSpan(r14.get(r6), r10, r3, 33);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fb, code lost:
    
        r7.addAll(r12.A00.AjT(r20, r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0106, code lost:
    
        if (r12.A05 == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0108, code lost:
    
        r8.addFirst(java.lang.Integer.valueOf(r2));
        r2 = 1;
        r1 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0118, code lost:
    
        if (r11.A03.size() >= 2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x011a, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x011b, code lost:
    
        r2 = r3 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011e, code lost:
    
        r1 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0126, code lost:
    
        if (r1.hasNext() == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0128, code lost:
    
        r20.setSpan(r1.next(), r10, r3, 33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0130, code lost:
    
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Editable editable, C41957JsS c41957JsS) {
        List listA1H;
        C24750yX.A0G(editable, 0);
        JP9 jp9 = c41957JsS.A0N;
        List<KLF> list = (List) c41957JsS.A09.getValue();
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(list, 2);
        for (KLF klf : list) {
            Matcher matcher = klf.A02.matcher(editable);
            C24750yX.A0C(matcher);
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                if (klf.A04) {
                    boolean z = klf.A06;
                    C79563mq c79563mq = new C79563mq(matcher.start(1), matcher.end(1));
                    listA1H = z ? AbstractC16250gj.A1H(c79563mq, new C79563mq(matcher.start(matcher.groupCount()), matcher.end(matcher.groupCount()))) : C24750yX.A07(c79563mq);
                } else {
                    listA1H = C17700kr.A00;
                }
                JAE jae = new JAE();
                jae.A01 = iStart;
                jae.A00 = iEnd;
                jae.A02 = klf;
                jae.A03 = listA1H;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0v.add(jae);
            }
        }
        Collections.sort(arrayListA0v, jp9.A00);
        int length = editable.length();
        LinkedList linkedListA11 = C18N.A11();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA0v.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            JAE jae2 = (JAE) it.next();
            while (true) {
                int i3 = jae2.A01;
                if (i3 <= length) {
                    break;
                } else {
                    if (linkedListA11.isEmpty()) {
                        throw AnonymousClass001.A0P(C18M.A00(849));
                    }
                    length = AnonymousClass001.A01(linkedListA11.removeFirst());
                }
            }
        }
        Comparator comparatorReverseOrder = Collections.reverseOrder();
        C24750yX.A0C(comparatorReverseOrder);
        for (C79563mq c79563mq2 : AbstractC12100Xa.A0s(arrayListA0t, comparatorReverseOrder)) {
            int i4 = c79563mq2.A00;
            if (i4 <= editable.length()) {
                editable.delete(c79563mq2.A01, i4);
            }
        }
        int length2 = editable.length();
        int i5 = 0;
        while (i5 < length2 && AbstractC36437HSs.A1a(editable, i5)) {
            i5++;
        }
        int i6 = length2;
        while (i6 > i5 && AbstractC36437HSs.A1a(editable, i6 - 1)) {
            i6--;
        }
        if (i6 < length2) {
            editable.delete(i6, length2);
        }
        if (i5 > 0) {
            editable.delete(0, i5);
        }
    }
}
