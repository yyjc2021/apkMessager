package p000X;

import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes5.dex */
public final class ALY implements InterfaceC44562Kyi {
    public final C4G6 A00;
    public final List A01;
    public final Map A02;

    public ALY(C4G6 c4g6) {
        C24750yX.A0G(c4g6, 1);
        ImmutableMultimap immutableMultimapA08 = ImmutableMultimap.A08(c4g6);
        C24750yX.A0C(immutableMultimapA08);
        this.A00 = immutableMultimapA08;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Set setKeySet = c4g6.keySet();
        C24750yX.A0C(setKeySet);
        ArrayList arrayListA1R = AnonymousClass177.A1R(setKeySet);
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0F(strA0h);
            arrayListA1R.add(new Reaction(strA0h, C0RG.A00));
        }
        arrayListA0t.addAll(arrayListA1R);
        C0VB.A02(arrayListA0t, new C170787yB(AbstractC184558m9.A00(c4g6)));
        this.A01 = arrayListA0t;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            String str = ((Reaction) it2.next()).A01;
            Iterator it3 = c4g6.AWR(str).iterator();
            while (it3.hasNext()) {
                it3.next();
                Number number = (Number) linkedHashMapA10.get(str);
                int iIntValue = 1;
                if (number != null) {
                    iIntValue = number.intValue() + 1;
                }
                C18N.A1N(str, linkedHashMapA10, iIntValue);
            }
        }
        this.A02 = linkedHashMapA10;
    }

    @Override // p000X.InterfaceC44562Kyi
    public ImmutableMap B8e() {
        return AbstractC165607oQ.A0y(this.A02);
    }

    @Override // p000X.InterfaceC44562Kyi
    public C4G6 B8r(int i) {
        ImmutableMultimap immutableMultimapA00;
        List list = this.A01;
        if (i > list.size()) {
            immutableMultimapA00 = ImmutableListMultimap.A00();
        } else {
            C131236Fl c131236Fl = new C131236Fl();
            Collection collectionAS3 = this.A00.AS3();
            C24750yX.A0C(collectionAS3);
            Iterator it = collectionAS3.iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                C24750yX.A0F(entryA13);
                Object key = entryA13.getKey();
                Reactor reactor = (Reactor) entryA13.getValue();
                if (i == 0 || C24750yX.areEqual(((Reaction) list.get(i - 1)).A01, key)) {
                    if (!AbstractC18130li.A0Q(reactor.A01) && !AbstractC18130li.A0Q(reactor.A00)) {
                        c131236Fl.A02(key, reactor);
                    }
                }
            }
            immutableMultimapA00 = c131236Fl.A00();
        }
        C24750yX.A0C(immutableMultimapA00);
        return immutableMultimapA00;
    }

    @Override // p000X.InterfaceC44562Kyi
    public int BHe(String str) {
        int i = 0;
        if (AbstractC18130li.A0Q(str)) {
            return 0;
        }
        Iterator it = this.A01.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (C24750yX.areEqual(((Reaction) it.next()).A01, str)) {
                break;
            }
            i++;
        }
        return i + 1;
    }

    @Override // p000X.InterfaceC44562Kyi
    public /* synthetic */ void BeI(int i) {
    }
}
