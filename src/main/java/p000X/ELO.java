package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class ELO {
    public C44811xz A00;
    public final TET A01 = new TET();
    public final ArrayList A02 = AnonymousClass001.A0t();
    public final Predicate A06 = new EEX(this, 24);
    public final Function A05 = ECW.A00(this, 47);
    public final C4M3 A04 = new C30272EGa(this, 3);
    public final Context A03 = FbInjector.A00();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.ELO) */
    public static synchronized void A00(ELO elo) {
        synchronized (elo) {
            if (elo.A00 == null) {
                AbstractC272018e.A05(115473);
                elo.A00 = new C44811xz(null, elo.A04);
            }
        }
    }

    public ImmutableList A01() {
        ArrayList arrayList = this.A02;
        if (arrayList.isEmpty()) {
            return null;
        }
        return AbstractC88604Ay.A01(arrayList).A04(this.A06).A03(this.A05).A05();
    }
}
