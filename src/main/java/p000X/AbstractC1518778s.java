package p000X;

import android.net.Uri;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.78s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1518778s {
    public final Uri A00;
    public final C061204t A01;
    public final String A02;
    public final C56n A03;
    public final C56Y A04;

    public AbstractC1518778s(C56Y c56y) {
        this.A00 = Uri.EMPTY;
        this.A03 = null;
        this.A04 = c56y;
        this.A02 = "";
        this.A01 = null;
    }

    public static void A00(Object obj, AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        if (obj == ((AbstractC1518778s) next).A04) {
            abstractCollection.add(next);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC1518778s)) {
            return false;
        }
        AbstractC1518778s abstractC1518778s = (AbstractC1518778s) obj;
        return C24750yX.areEqual(this.A00, abstractC1518778s.A00) && C24750yX.areEqual(this.A03, abstractC1518778s.A03) && C24750yX.areEqual(this.A01, abstractC1518778s.A01) && C24750yX.areEqual(this.A02, abstractC1518778s.A02);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A00, this.A03, this.A04, this.A01});
    }

    public AbstractC1518778s(C061204t c061204t, String str, String str2, C56n c56n, C56Y c56y) {
        Uri uriA04 = C0C4.A04(str);
        C24750yX.A0C(uriA04);
        this.A00 = uriA04;
        this.A03 = c56n;
        this.A04 = c56y;
        this.A02 = str2;
        this.A01 = c061204t;
    }
}
