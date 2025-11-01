package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.GqI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35336GqI implements HNY {
    public FbUserSession A00;
    public C30424EMn A01;
    public C35393GrH A02;
    public Predicate A03;
    public Predicate A04;

    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        ImmutableList.Builder builderA0i = ECI.A0i(immutableList);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (this.A04.apply(next)) {
                arrayListA0t.add(next);
            }
        }
        return ECI.A0k(builderA0i, arrayListA0t);
    }

    public String toString() {
        return "RestrictedUserFilter";
    }
}
