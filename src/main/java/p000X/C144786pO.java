package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* renamed from: X.6pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144786pO implements C4Z5, InterfaceC22138AgO {
    public BSh A00;
    public ImmutableMap A01;
    public Integer A02;
    public String A03;
    public final C52082Sn A04;
    public final Map A05;

    public C144786pO(C52082Sn c52082Sn) {
        C24750yX.A0G(c52082Sn, 1);
        this.A04 = c52082Sn;
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        this.A01 = immutableMap;
        this.A05 = new LinkedHashMap();
    }

    @Override // p000X.C4Z5
    public void BuK(View view) {
    }

    @Override // p000X.C4Z5
    public void BuL(View view) {
        C24750yX.A0G(view, 0);
        Map map = this.A05;
        View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) map.get(view);
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
            map.remove(view);
        }
    }

    @Override // p000X.InterfaceC22138AgO
    public void C47(String str) {
        View viewA17;
        C24750yX.A0G(str, 0);
        Map map = this.A05;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            ((View) entryA13.getKey()).removeOnLayoutChangeListener((View.OnLayoutChangeListener) entryA13.getValue());
        }
        map.clear();
        this.A03 = null;
        this.A00 = null;
        this.A02 = -1;
        Number number = (Number) this.A01.get(str);
        if (number != null) {
            int iIntValue = number.intValue();
            RecyclerView recyclerViewA02 = this.A04.A02();
            AbstractC882949k abstractC882949k = null;
            if (iIntValue >= 0) {
                if (recyclerViewA02 != null) {
                    try {
                        abstractC882949k = recyclerViewA02.A0K;
                    } catch (NullPointerException e) {
                        C18P.A0O().softReport("MessageExpansionScrollHandler", "Failed to find view", e);
                        return;
                    }
                }
                if (!(abstractC882949k instanceof LinearLayoutManager) || abstractC882949k == null || (viewA17 = abstractC882949k.A17(iIntValue)) == null) {
                    return;
                }
                BSh bSh = new BSh(viewA17.getBottom(), viewA17.getTop(), viewA17.getHeight(), 1);
                this.A03 = str;
                this.A00 = bSh;
            }
        }
    }

    @Override // p000X.InterfaceC22138AgO
    public void CHD(List list) {
        LinearLayoutManager linearLayoutManager;
        int iIntValue;
        View viewA17;
        List list2;
        if (list == null || list.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            linkedHashMap.put(((AbstractC187088rA) ((C131016Ek) ((InterfaceC21908AcS) it.next())).A00).A08, Integer.valueOf(i + 2));
            i++;
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMap);
        this.A01 = immutableMapCopyOf;
        String str = this.A03;
        Integer num = str != null ? (Integer) immutableMapCopyOf.get(str) : null;
        this.A02 = num;
        if (this.A03 != null && num != null && this.A00 != null) {
            C52082Sn c52082Sn = this.A04;
            RecyclerView recyclerViewA02 = c52082Sn.A02();
            if (recyclerViewA02 != null && (list2 = recyclerViewA02.A0R) != null) {
                list2.remove(this);
            }
            RecyclerView recyclerViewA022 = c52082Sn.A02();
            if (recyclerViewA022 != null) {
                recyclerViewA022.A1H(this);
            }
            RecyclerView recyclerViewA023 = c52082Sn.A02();
            AbstractC882949k abstractC882949k = recyclerViewA023 != null ? recyclerViewA023.A0K : null;
            if ((abstractC882949k instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) abstractC882949k) != null) {
                int iA1r = linearLayoutManager.A1r();
                int iA1t = linearLayoutManager.A1t();
                if (iA1r != -1 && iA1t != -1) {
                    C066307b c066307b = new C066307b(iA1r, iA1t);
                    Integer num2 = this.A02;
                    if (num2 != null && c066307b.A00(num2.intValue()) && (viewA17 = linearLayoutManager.A17((iIntValue = num2.intValue()))) != null) {
                        Map map = this.A05;
                        View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) map.get(viewA17);
                        if (onLayoutChangeListener != null) {
                            viewA17.removeOnLayoutChangeListener(onLayoutChangeListener);
                            map.remove(viewA17);
                        }
                        DFO dfo = new DFO(linearLayoutManager, this, iIntValue);
                        map.put(viewA17, dfo);
                        viewA17.addOnLayoutChangeListener(dfo);
                    }
                }
            }
        }
        LinkedHashSet<View> linkedHashSet = new LinkedHashSet();
        Map map2 = this.A05;
        for (View view : map2.keySet()) {
            if (!view.isAttachedToWindow()) {
                linkedHashSet.add(view);
            }
        }
        for (View view2 : linkedHashSet) {
            C24750yX.A0G(view2, 0);
            View.OnLayoutChangeListener onLayoutChangeListener2 = (View.OnLayoutChangeListener) map2.get(view2);
            if (onLayoutChangeListener2 != null) {
                view2.removeOnLayoutChangeListener(onLayoutChangeListener2);
                map2.remove(view2);
            }
        }
    }
}
