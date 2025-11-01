package p000X;

import android.content.Intent;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarFragment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.7dJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC159237dJ implements C4H4 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
        String strAYw;
        Map mapAYu;
        if (!(this instanceof C5EX)) {
            ((C5EZ) this).A00.A00(false);
            return;
        }
        C5EX c5ex = (C5EX) this;
        C24750yX.A0G(abstractC48312Ay, 0);
        if (abstractC48312Ay instanceof InterfaceC55632eC) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("source_module_class", C03T.A00(abstractC48312Ay.getClass()));
        if (abstractC48312Ay instanceof InterfaceC83863v3) {
            strAYw = ((InterfaceC83863v3) abstractC48312Ay).AYw();
            if ((abstractC48312Ay instanceof InterfaceC83873v4) && (mapAYu = ((InterfaceC83873v4) abstractC48312Ay).AYu()) != null) {
                if (C18N.A1X(AbstractC93744aC.A0L(c5ex.A02), 36314167531020416L)) {
                    Iterator itA12 = AnonymousClass001.A12(mapAYu);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        mapA0w.put(AbstractC10760Rg.A0Z("_source_", AnonymousClass001.A0j(entryA13)), entryA13.getValue());
                    }
                } else {
                    mapA0w.putAll(mapAYu);
                }
            }
        } else {
            strAYw = "dialog";
        }
        C5EY c5ey = c5ex.A00;
        C24750yX.A0G(strAYw, 0);
        Iterator it = c5ey.A00.iterator();
        while (it.hasNext()) {
            ((C1SJ) it.next()).A0F(strAYw, mapA0w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) {
        String strAYw;
        Map mapAYu;
        if (!(this instanceof C5EZ)) {
            if (this instanceof C5EX) {
                C5EX c5ex = (C5EX) this;
                C24750yX.A0G(abstractC48312Ay, 0);
                if (abstractC48312Ay instanceof InterfaceC55632eC) {
                    return;
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("dest_module_class", C03T.A00(abstractC48312Ay.getClass()));
                mapA0w.put("dest_fragment_hash", Integer.valueOf(abstractC48312Ay.hashCode()));
                if (abstractC48312Ay instanceof InterfaceC83863v3) {
                    strAYw = ((InterfaceC83863v3) abstractC48312Ay).AYw();
                    if ((abstractC48312Ay instanceof InterfaceC83873v4) && (mapAYu = ((InterfaceC83873v4) abstractC48312Ay).AYu()) != null) {
                        mapA0w.putAll(mapAYu);
                    }
                } else {
                    strAYw = "dialog";
                }
                C5EY c5ey = c5ex.A00;
                C24750yX.A0G(strAYw, 0);
                Iterator it = c5ey.A00.iterator();
                while (it.hasNext()) {
                    ((C1SJ) it.next()).A0G(strAYw, mapA0w, true);
                }
                return;
            }
            return;
        }
        C24750yX.A0G(abstractC48312Ay, 0);
        C143536nK c143536nK = ((C5EZ) this).A00;
        ReactionsBarFragment reactionsBarFragment = abstractC48312Ay instanceof ReactionsBarFragment ? (ReactionsBarFragment) abstractC48312Ay : null;
        RecyclerView recyclerViewA02 = c143536nK.A05.A02();
        if (recyclerViewA02 != null) {
            recyclerViewA02.suppressLayout(true);
        }
        c143536nK.A04 = true;
        if (reactionsBarFragment != null) {
            ReactionsBarFragment reactionsBarFragment2 = reactionsBarFragment.A0G;
            if (reactionsBarFragment2 != null) {
                c143536nK.A00 = AbstractC93734aB.A1C(reactionsBarFragment2);
                c143536nK.A03 = true;
            }
            C200609fB c200609fB = reactionsBarFragment.A06;
            if (c200609fB != null) {
                c143536nK.A01 = AbstractC93734aB.A1C(c200609fB);
                c200609fB.A05 = false;
                c200609fB.A03 = false;
                c200609fB.A04 = true;
                c200609fB.A00 = Float.NEGATIVE_INFINITY;
                c200609fB.A01 = Float.NEGATIVE_INFINITY;
            }
        }
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
        if (this instanceof C5EX) {
            C24750yX.A0G(motionEvent, 0);
            ((C5EX) this).A01.Caf(motionEvent);
        }
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
