package p000X;

import com.facebook.rsys.crypto.gen.CryptoParticipantIdentity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.D2w */
/* loaded from: classes6.dex */
public final class C27761D2w {
    public C27052Co3 A00;
    public Function0 A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final List A00(String str, ArrayList arrayList) {
        ?? A1S = C17700kr.A00;
        if (arrayList != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (C24750yX.areEqual(str, ((CryptoParticipantIdentity) next).participantId)) {
                    arrayListA0t.add(next);
                }
            }
            A1S = AnonymousClass177.A1S(arrayListA0t);
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                A1S.add(((CryptoParticipantIdentity) it2.next()).publicIdentityKey);
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(A1S);
        for (byte[] bArr : A1S) {
            arrayListA1S.add((bArr == null || bArr.length == 0) ? "" : AbstractC33410FpB.A00(bArr));
        }
        return arrayListA1S;
    }
}
