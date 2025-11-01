package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.GqE */
/* loaded from: classes7.dex */
public final class C35332GqE implements HNY {
    public FbUserSession A00;
    public C30424EMn A01;
    public Predicate A02;

    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        ImmutableList.Builder builderA0j = ECG.A0j(immutableList, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            G4C g4c = (G4C) it.next();
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList immutableList2 = g4c.A01;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator<E> it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (this.A02.apply(next)) {
                    arrayListA0t2.add(next);
                }
            }
            ImmutableList immutableListA02 = C1C4.A02(builder, arrayListA0t2);
            C24750yX.A0F(immutableListA02);
            if (!immutableListA02.isEmpty()) {
                arrayListA0t.add(new G4C(g4c.A00, immutableListA02, null, g4c.A03, false));
            }
        }
        return ECI.A0k(builderA0j, arrayListA0t);
    }
}
