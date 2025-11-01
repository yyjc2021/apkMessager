package p000X;

import java.util.Map;

/* renamed from: X.H9u, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35974H9u implements Runnable {
    public static final String __redex_internal_original_name = "AllContactsFragment$contactsListScrollRunnable$1";
    public final /* synthetic */ F0B A00;

    public RunnableC35974H9u(F0B f0b) {
        this.A00 = f0b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Number numberA0m;
        F0B f0b = this.A00;
        Map map = f0b.A0O;
        if (map == null || !map.containsKey(f0b.A0J)) {
            return;
        }
        C32125EzP c32125EzP = f0b.A0b;
        ((C52082Sn) c32125EzP).A02 = -1;
        Map map2 = f0b.A0O;
        if (map2 == null || (numberA0m = C18N.A0m(f0b.A0J, map2)) == null) {
            return;
        }
        int iIntValue = numberA0m.intValue() + 1;
        C52082Sn.A01(c32125EzP, iIntValue, iIntValue, false);
    }
}
