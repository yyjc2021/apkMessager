package p000X;

import android.view.View;
import java.lang.ref.Reference;
import java.util.ListIterator;

/* renamed from: X.OwV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51625OwV extends OGP {
    public static final String __redex_internal_original_name = "MapConfig$TriggerListenersDispatchable";

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        ListIterator listIterator = AbstractC85703yw.A09.listIterator();
        while (listIterator.hasNext()) {
            Object obj = (InterfaceC55527Rjs) ((Reference) listIterator.next()).get();
            if (obj != null) {
                ((View) obj).invalidate();
            } else {
                listIterator.remove();
            }
        }
    }
}
