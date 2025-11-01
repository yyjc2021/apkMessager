package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.6YD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YD implements C2YB {
    public final C6Y4 A00;
    public final MigColorScheme A01;

    public C6YD(C6Y4 c6y4, MigColorScheme migColorScheme) {
        this.A00 = c6y4;
        this.A01 = migColorScheme;
    }

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C6YC c6yc = (C6YC) obj;
        C24750yX.A0I(c41681s6, c6yc);
        Context contextA00 = C41681s6.A00(c41681s6);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
        BZD bzdA06 = C25495BxX.A06(c41681s6);
        bzdA06.A2P(fbUserSessionA08);
        bzdA06.A2Q(this.A01);
        ImmutableList immutableList = c6yc.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = ((C6YA) it.next()).A08;
            if (charSequence != null) {
                arrayListA0t.add(charSequence);
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            arrayListA1S.add(C83G.A01(it2.next().toString()));
        }
        bzdA06.A01.A0P = arrayListA1S;
        C53762aQ c53762aQ = (C53762aQ) AbstractC272018e.A05(65553);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableList);
        Iterator<E> it3 = immutableList.iterator();
        while (it3.hasNext()) {
            C18N.A1L(((C6YA) it3.next()).A0A, arrayListA1S2);
        }
        bzdA06.A01.A0I = c53762aQ.A02(arrayListA1S2);
        String string = contextA00.getString(2132017933, AnonymousClass001.A1Z(immutableList.size()));
        C24750yX.A0C(string);
        C25495BxX c25495BxX = bzdA06.A01;
        c25495BxX.A0H = string;
        c25495BxX.A00 = new GaF(3, c6yc, fbUserSessionA08, c41681s6, this);
        C25495BxX c25495BxXA2N = bzdA06.A2N();
        C24750yX.A0C(c25495BxXA2N);
        return c25495BxXA2N;
    }
}
