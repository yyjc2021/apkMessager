package com.facebook.presence.note.presentation.fetch;

import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationSerialized;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC18180ln;
import p000X.AbstractC22356AkH;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BT0;
import p000X.BT2;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C28995Dkl;
import p000X.C31523Eo9;
import p000X.C31524EoA;
import p000X.C36168HHh;
import p000X.C47R;
import p000X.C5I4;
import p000X.C5IA;
import p000X.C5IC;
import p000X.C5L7;
import p000X.C79363mS;
import p000X.C84783ws;
import p000X.Eo8;
import p000X.HLE;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class NoteEasterEggCreationTriggerFetcher {
    public FbUserSession A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0109  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        Long lA0g;
        if (C28995Dkl.A00(39, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 39);
            }
        }
        Object objA00 = c28995Dkl.A02;
        Object objA0y = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31524EoA.class, null, "MessengerNotesEasterEggTriggersQuery", null, "fbandroid", null, -542250259, 0, 751518713L, 751518713L, false, true)));
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
            if (objA00 != objA0y) {
            }
            return objA0y;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 == null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0c = ht4.A0c(-1551588842, C31523Eo9.class, 197462876);
        objA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            C24750yX.A0F(ht4A0V);
            String strA0m = ht4A0V.A0m();
            BT2 bt2 = null;
            if (strA0m != null && (lA0g = AbstractC18180ln.A0g(strA0m)) != null) {
                long jLongValue = lA0g.longValue();
                String strA0t = ht4A0V.A0t(-1840838931);
                if (strA0t != null) {
                    try {
                        C5IC c5icA00 = C5IA.A00(HLE.A00, C5I4.A03);
                        C47R[] c47rArr = NotePresentationSerialized.A04;
                        NotePresentation notePresentationA00 = ((NotePresentationSerialized) c5icA00.A00(strA0t, C36168HHh.A00)).A00();
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0V, Eo8.class, -135475059, -2128587349);
                        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x);
                        Iterator<E> it2 = immutableListA0x.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                            C24750yX.A0F(ht4A0V2);
                            arrayListA1S.add(new BT0(ht4A0V2.getBooleanValue(1538066813), ht4A0V2.A0t(108392519), 10));
                        }
                        bt2 = new BT2(notePresentationA00, arrayListA1S, jLongValue);
                    } catch (C79363mS e) {
                        Log.e("NoteEasterEggCreationTriggerFetcher", "Failed to deserialize easter egg", e);
                    }
                }
            }
            if (bt2 != null) {
                objA0y.add(bt2);
            }
        }
        return objA0y;
    }
}
