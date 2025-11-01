package p000X;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.2bL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54212bL {
    public static final C54222bM A0O = new C54222bM(550, 16.0f);
    public Set A00;
    public final int A01;
    public final Context A02;
    public final C127105yr A03;
    public final C127095yq A04;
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
    public final C0K4 A0L;
    public final boolean A0M;
    public final C54272bR A0N;

    public C54212bL(Context context, C127105yr c127105yr, C127095yq c127095yq, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A01 = i;
        this.A04 = c127095yq;
        this.A03 = c127105yr;
        this.A0M = z7;
        Integer num = C0RG.A01;
        this.A05 = AnonymousClass016.A00(num, new C61762r5(this, 22));
        this.A06 = AnonymousClass016.A00(num, new C61762r5(this, 23));
        this.A0I = AnonymousClass016.A00(num, new C61762r5(this, 28));
        this.A0G = AnonymousClass016.A00(num, new C61762r5(this, 27));
        this.A0A = AnonymousClass016.A00(num, new C61762r5(this, 25));
        this.A0L = AnonymousClass016.A00(num, new C61762r5(this, 30));
        this.A0C = AnonymousClass016.A00(num, C54232bN.A00);
        this.A0K = AnonymousClass016.A00(num, new C61752r4(i3, 1));
        this.A07 = AnonymousClass016.A00(num, new C61752r4(i4, 0));
        this.A0F = AnonymousClass016.A00(num, C54252bP.A00);
        this.A0D = AnonymousClass016.A00(num, new C61842rE(this, i2, i5, i6, 0));
        this.A0E = AnonymousClass016.A00(num, new C61842rE(this, i2, i5, i6, 1));
        this.A0B = AnonymousClass016.A00(num, new C61762r5(this, 26));
        this.A0J = AnonymousClass016.A00(num, new C61762r5(this, 29));
        this.A08 = AnonymousClass016.A00(num, new C54262bQ(this, z4, z, z2, z5, z6));
        this.A0H = AnonymousClass016.A00(num, new C61852rF(18, this, z3));
        this.A09 = AnonymousClass016.A00(num, new C61762r5(this, 24));
        this.A0N = new C54272bR();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) {
        boolean z;
        StringBuilder sbA0n;
        if (!AbstractC18140lj.A0d(str, "http://", true)) {
            z = AbstractC18140lj.A0d(str, "https://", true);
        }
        if (AbstractC18140lj.A0d(str, "www.", true)) {
            if (!z) {
                sbA0n = AnonymousClass001.A0n("http://");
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

    public final Editable A01(CharSequence charSequence) {
        int i;
        C24750yX.A0G(charSequence, 0);
        Editable editableNewEditable = Editable.Factory.getInstance().newEditable(charSequence);
        C24750yX.A0F(editableNewEditable);
        ArrayList arrayListA00 = C54272bR.A00(editableNewEditable, (List) this.A08.getValue());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((C79573mr) it.next()).A03.iterator();
            while (it2.hasNext()) {
                arrayListA0t.add(it2.next());
            }
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it3 = arrayListA0t.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (hashSetA0x.add(Integer.valueOf(((C79563mq) next).A01))) {
                arrayListA0t2.add(next);
            }
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0t2);
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator it4 = arrayListA0v.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (hashSetA0x2.add(Integer.valueOf(((C79563mq) next2).A00))) {
                arrayListA0t3.add(next2);
            }
        }
        ArrayList arrayListA0v2 = AnonymousClass001.A0v(arrayListA0t3);
        C0VB.A02(arrayListA0v2, C0DJ.A00);
        Iterator it5 = arrayListA0v2.iterator();
        while (it5.hasNext()) {
            C79563mq c79563mq = (C79563mq) it5.next();
            int i2 = c79563mq.A01;
            if (i2 >= 0 && i2 < (i = c79563mq.A00) && i <= editableNewEditable.length()) {
                editableNewEditable.delete(i2, i);
            }
        }
        return editableNewEditable;
    }

    public final void A02(Editable editable) {
        ArrayList arrayListA01 = this.A0N.A01(editable, null, (List) this.A08.getValue(), true);
        Iterator it = arrayListA01.iterator();
        while (it.hasNext()) {
            C79563mq c79563mq = (C79563mq) it.next();
            C54312bV c54312bV = (C54312bV) this.A0K.getValue();
            int i = c79563mq.A01;
            int i2 = c79563mq.A00;
            editable.setSpan(c54312bV.ALt(new JTX(editable, null, i, i2, true)).get(0), i, i2, 33);
        }
        arrayListA01.isEmpty();
    }

    public final void A03(Editable editable) {
        if (this.A00 == null && editable.length() > 0) {
            List list = (List) this.A08.getValue();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("2. List Item");
            C0GJ c0gj = new C0GJ();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C54312bV) it.next()).ALt(new JTX(spannableStringBuilder, null, 0, 11, true)).iterator();
                while (it2.hasNext()) {
                    c0gj.add(it2.next().getClass());
                }
            }
            this.A00 = AbstractC061104s.A01(C65912yf.class, C0MC.A04(c0gj));
        }
        Set set = this.A00;
        if (set != null) {
            Iterator it3 = set.iterator();
            while (it3.hasNext()) {
                Object[] spans = editable.getSpans(0, editable.length(), (Class) it3.next());
                if (spans != null) {
                    C09U c09u = new C09U(spans);
                    while (c09u.hasNext()) {
                        editable.removeSpan(c09u.next());
                    }
                }
            }
        }
    }

    public final void A04(Editable editable, Integer num, boolean z) {
        ArrayList arrayListA01 = this.A0N.A01(editable, num, (List) this.A09.getValue(), z);
        Comparator comparatorReverseOrder = Collections.reverseOrder();
        C24750yX.A0C(comparatorReverseOrder);
        for (C79563mq c79563mq : AbstractC12100Xa.A0s(arrayListA01, comparatorReverseOrder)) {
            int i = c79563mq.A00;
            if (i <= editable.length()) {
                editable.delete(c79563mq.A01, i);
            }
        }
        int length = editable.length();
        int i2 = 0;
        while (i2 < length && Character.isWhitespace(editable.charAt(i2))) {
            i2++;
        }
        int i3 = length;
        while (i3 > i2 && Character.isWhitespace(editable.charAt(i3 - 1))) {
            i3--;
        }
        if (i3 < length) {
            editable.delete(i3, length);
        }
        if (i2 > 0) {
            editable.delete(0, i2);
        }
    }
}
