package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.3vw */
/* loaded from: classes3.dex */
public final class C84293vw {
    public int A00;
    public C84343w1 A03;
    public C84293vw A04;
    public boolean A06;
    public final C91044Mv A07;
    public final Integer A08;
    public HashSet A05 = null;
    public int A02 = 0;
    public int A01 = Integer.MIN_VALUE;

    public C84293vw(C91044Mv c91044Mv, Integer num) {
        this.A07 = c91044Mv;
        this.A08 = num;
    }

    public static void A00(C4T7 c4t7, ArrayList arrayList, Iterator it, int i) {
        C4TA.A00(((C84293vw) it.next()).A07, c4t7, arrayList, i);
    }

    public int A01() {
        if (this.A06) {
            return this.A00;
        }
        return 0;
    }

    public int A02() {
        C84293vw c84293vw;
        if (this.A07.A0R == 8) {
            return 0;
        }
        int i = this.A01;
        return (i == Integer.MIN_VALUE || (c84293vw = this.A04) == null || c84293vw.A07.A0R != 8) ? this.A02 : i;
    }

    public void A03() {
        HashSet hashSet;
        C84293vw c84293vw = this.A04;
        if (c84293vw != null && (hashSet = c84293vw.A05) != null) {
            hashSet.remove(this);
            if (this.A04.A05.size() == 0) {
                this.A04.A05 = null;
            }
        }
        this.A05 = null;
        this.A04 = null;
        this.A02 = 0;
        this.A01 = Integer.MIN_VALUE;
        this.A06 = false;
        this.A00 = 0;
    }

    public void A04() {
        C84343w1 c84343w1 = this.A03;
        if (c84343w1 == null) {
            this.A03 = new C84343w1(C0RG.A00);
        } else {
            c84343w1.A00();
        }
    }

    public void A05(C4T7 c4t7, ArrayList arrayList, int i) {
        HashSet hashSet = this.A05;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                A00(c4t7, arrayList, it, i);
            }
        }
    }

    public boolean A06() {
        C84293vw c84293vw;
        HashSet hashSet = this.A05;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            C84293vw c84293vw2 = (C84293vw) it.next();
            switch (c84293vw2.A08.intValue()) {
                case 1:
                    c84293vw = c84293vw2.A07.A0f;
                    break;
                case 2:
                    c84293vw = c84293vw2.A07.A0a;
                    break;
                case 3:
                    c84293vw = c84293vw2.A07.A0e;
                    break;
                case 4:
                    c84293vw = c84293vw2.A07.A0g;
                    break;
                default:
                    c84293vw = null;
                    break;
            }
            if (c84293vw.A04 != null) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String str;
        String str2 = this.A07.A0n;
        switch (this.A08.intValue()) {
            case 1:
                str = "LEFT";
                break;
            case 2:
                str = "TOP";
                break;
            case 3:
                str = "RIGHT";
                break;
            case 4:
                str = "BOTTOM";
                break;
            case 5:
                str = "BASELINE";
                break;
            case 6:
                str = "CENTER";
                break;
            case 7:
                str = "CENTER_X";
                break;
            default:
                str = "CENTER_Y";
                break;
        }
        return AbstractC10760Rg.A0k(str2, ":", str);
    }
}
