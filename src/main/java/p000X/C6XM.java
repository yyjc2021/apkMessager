package p000X;

import android.os.Handler;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.widget.listview.BetterListView;
import com.google.common.base.Function;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: X.6XM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6XM extends AbstractC89334Eq implements InterfaceC36400HRa {
    public ArrayList A02;
    public final Function A05;
    public int A00 = -1;
    public int A01 = -1;
    public boolean A03 = true;
    public boolean A04 = true;
    public final ArrayList A08 = new ArrayList();
    public final ArrayList A06 = new ArrayList();
    public final HashSet A07 = new HashSet();

    public C6XM(Function function) {
        this.A05 = function;
    }

    public static int A00(Object obj) {
        if (obj instanceof InterfaceC182428iC) {
            return ((InterfaceC182428iC) obj).getCount();
        }
        if (obj instanceof InterfaceC161507hE) {
            return ((C134476Sv) ((InterfaceC161507hE) obj)).A0Q.size();
        }
        if (obj instanceof C4K7) {
            return ((C4K7) obj).getItemCount();
        }
        throw new IllegalArgumentException();
    }

    public static Object A01(Object obj, int i) {
        if (obj instanceof InterfaceC182428iC) {
            return ((C35874H5m) ((InterfaceC182428iC) obj)).A00.getItemAtPosition(i);
        }
        if (obj instanceof InterfaceC161507hE) {
            return ((C134476Sv) ((InterfaceC161507hE) obj)).A0Q.get(i);
        }
        if (obj instanceof C4K7) {
            return Long.valueOf(((C4K7) obj).getItemId(i));
        }
        throw new IllegalArgumentException();
    }

    public static void A02(C6XM c6xm, Object obj) {
        ArrayList arrayList = c6xm.A08;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC162647j4) arrayList.get(i)).CEz(obj);
        }
    }

    public static void A03(C6XM c6xm, Object obj) {
        ArrayList arrayList = c6xm.A06;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C6XP c6xp = (C6XP) arrayList.get(i);
            C24750yX.A0G(obj, 0);
            C6XO c6xo = c6xp.A00;
            c6xo.A06.remove(obj);
            Handler handler = c6xo.A02;
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(c6xo.A05, 500L);
        }
    }

    public static void A04(C6XM c6xm, Object obj, int i, int i2) {
        int i3;
        Object objApply;
        Object objApply2;
        if (c6xm.A03 && c6xm.A04) {
            C02M.A05("MessageEventMonitor.onScroll", -641521063);
            try {
                int iA00 = A00(obj);
                int i4 = c6xm.A00;
                int i5 = c6xm.A01;
                c6xm.A00 = i;
                int i6 = (i2 + i) - 1;
                c6xm.A01 = i6;
                if (i4 == i && i5 == i6) {
                    i3 = 118157784;
                } else if (i4 == -1 || i5 == -1 || i4 >= iA00 || i5 >= iA00) {
                    i3 = -393436117;
                } else {
                    for (int i7 = i4; i7 >= c6xm.A00 && i7 >= 0; i7--) {
                        Object objA01 = A01(obj, i7);
                        if (objA01 != null && (objApply2 = c6xm.A05.apply(objA01)) != null && c6xm.A07.add(objApply2)) {
                            A02(c6xm, objApply2);
                        }
                    }
                    for (int i8 = i5; i8 <= c6xm.A01 && i8 < iA00; i8++) {
                        Object objA012 = A01(obj, i8);
                        if (objA012 != null && (objApply = c6xm.A05.apply(objA012)) != null && c6xm.A07.add(objApply)) {
                            A02(c6xm, objApply);
                        }
                    }
                    Object objA013 = A01(obj, i4);
                    Object objApply3 = objA013 != null ? c6xm.A05.apply(objA013) : null;
                    while (i4 <= c6xm.A00 && i4 < iA00) {
                        Object objA014 = A01(obj, i4);
                        Object objApply4 = objA014 != null ? c6xm.A05.apply(objA014) : null;
                        if (c6xm.A05(objApply4, objApply3)) {
                            A03(c6xm, objApply3);
                        }
                        i4++;
                        objApply3 = objApply4;
                    }
                    Object objA015 = A01(obj, i5);
                    Object objApply5 = objA015 != null ? c6xm.A05.apply(objA015) : null;
                    while (i5 >= c6xm.A01 && i5 >= 0) {
                        Object objA016 = A01(obj, i5);
                        Object objApply6 = objA016 != null ? c6xm.A05.apply(objA016) : null;
                        if (c6xm.A05(objApply6, objApply5)) {
                            A03(c6xm, objApply5);
                        }
                        i5--;
                        objApply5 = objApply6;
                    }
                    i3 = 1637620384;
                }
                C02M.A00(i3);
            } catch (Throwable th) {
                C02M.A00(449666085);
                throw th;
            }
        }
    }

    @NeverInline
    private boolean A05(Object obj, Object obj2) {
        return (obj2 == null || obj2.equals(obj) || !this.A07.remove(obj2)) ? false : true;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        int i3;
        Object objApply;
        Object objApply2;
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (abstractC882949k instanceof LinearLayoutManager) {
            Object obj = recyclerView.A0H;
            if (obj instanceof InterfaceC56185Rxj) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
                InterfaceC55744Rno interfaceC55744Rno = (InterfaceC55744Rno) obj;
                C02M.A05("MessageEventMonitor.onScroll", 1985127967);
                try {
                    int itemCount = recyclerView.A0H.getItemCount();
                    int i4 = this.A00;
                    int i5 = this.A01;
                    this.A00 = linearLayoutManager.A1r();
                    int iA1t = linearLayoutManager.A1t();
                    this.A01 = iA1t;
                    if (i4 == this.A00 && i5 == iA1t) {
                        i3 = -1681398758;
                    } else if (i4 >= itemCount || i5 >= itemCount || i4 == -1 || i5 == -1) {
                        i3 = 1888369332;
                    } else {
                        for (int i6 = i4; i6 >= this.A00 && i6 >= 0; i6--) {
                            Object item = interfaceC55744Rno.getItem(i6);
                            if (item != null && (objApply2 = this.A05.apply(item)) != null && this.A07.add(objApply2)) {
                                A02(this, objApply2);
                            }
                        }
                        for (int i7 = i5; i7 <= this.A01 && i7 < itemCount; i7++) {
                            Object item2 = interfaceC55744Rno.getItem(i7);
                            if (item2 != null && (objApply = this.A05.apply(item2)) != null && this.A07.add(objApply)) {
                                A02(this, objApply);
                            }
                        }
                        Object item3 = interfaceC55744Rno.getItem(i4);
                        Object objApply3 = item3 != null ? this.A05.apply(item3) : null;
                        while (i4 <= this.A00 && i4 < itemCount) {
                            Object item4 = interfaceC55744Rno.getItem(i4);
                            if (item4 != null) {
                                Object objApply4 = this.A05.apply(item4);
                                if (A05(objApply4, objApply3)) {
                                    A03(this, objApply3);
                                }
                                objApply3 = objApply4;
                            }
                            i4++;
                        }
                        Object item5 = interfaceC55744Rno.getItem(i5);
                        Object objApply5 = item5 != null ? this.A05.apply(item5) : null;
                        while (i5 >= this.A01 && i5 >= 0) {
                            Object item6 = interfaceC55744Rno.getItem(i5);
                            if (item6 != null) {
                                Object objApply6 = this.A05.apply(item6);
                                if (A05(objApply6, objApply5)) {
                                    A03(this, objApply5);
                                }
                                objApply5 = objApply6;
                            }
                            i5--;
                        }
                        i3 = -765945039;
                    }
                    C02M.A00(i3);
                    return;
                } catch (Throwable th) {
                    C02M.A00(841765678);
                    throw th;
                }
            }
        }
        throw new IllegalStateException();
    }

    public void A08(InterfaceC162647j4 interfaceC162647j4) {
        ArrayList arrayList = this.A08;
        if (arrayList.contains(interfaceC162647j4)) {
            return;
        }
        arrayList.add(interfaceC162647j4);
    }

    @Override // p000X.InterfaceC36400HRa
    public void CRo(InterfaceC182428iC interfaceC182428iC, int i, int i2, int i3) {
        if (interfaceC182428iC != null) {
            BetterListView betterListView = ((C35874H5m) interfaceC182428iC).A00;
            if (betterListView.getAdapter() == null || betterListView.getAdapter().isEmpty()) {
                return;
            }
            A04(this, interfaceC182428iC, i, i2);
        }
    }
}
