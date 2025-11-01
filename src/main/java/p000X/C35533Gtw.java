package p000X;

import android.view.View;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.Gtw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35533Gtw implements HO0 {
    public static volatile HeterogeneousMap A0H;
    public static volatile Boolean A0I;
    public final long A00;
    public final View.OnClickListener A01;
    public final FND A02;
    public final C32963Fg7 A03;
    public final GCM A04;
    public final GL2 A05;
    public final GCZ A06;
    public final GCN A07;
    public final HPY A08;
    public final CJ8 A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final CharSequence A0C;
    public final boolean A0D;
    public final HeterogeneousMap A0E;
    public final Boolean A0F;
    public final Set A0G;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public C35533Gtw(GS9 gs9) {
        this.A01 = gs9.A01;
        this.A0A = gs9.A0C;
        this.A03 = gs9.A03;
        this.A00 = gs9.A00;
        this.A0F = gs9.A0B;
        this.A0E = gs9.A0A;
        this.A04 = gs9.A04;
        this.A05 = gs9.A05;
        this.A06 = gs9.A06;
        this.A0D = gs9.A0G;
        this.A0B = gs9.A0D;
        CharSequence charSequence = gs9.A0E;
        ECF.A1Y(charSequence);
        this.A0C = charSequence;
        this.A09 = gs9.A09;
        this.A07 = gs9.A07;
        FND fnd = gs9.A02;
        C2N6.A07(fnd, "viewType");
        this.A02 = fnd;
        this.A08 = gs9.A08;
        this.A0G = Collections.unmodifiableSet(gs9.A0F);
        if (this.A00 == 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        CharSequence charSequence2 = this.A0C;
        if (charSequence2 == null || charSequence2.length() == 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (this.A02 == null) {
            throw AnonymousClass001.A0O();
        }
        int iA1S = AnonymousClass001.A1S(this.A03);
        int i = this.A07 != null ? iA1S + 1 : iA1S;
        int i2 = this.A04 != null ? i + 1 : i;
        if ((this.A06 != null ? i2 + 1 : i2) > 1) {
            throw AnonymousClass001.A0P("We only support one type of accessory for the view model");
        }
    }

    public static C35533Gtw A00(View.OnClickListener onClickListener, GS9 gs9) {
        gs9.A01 = onClickListener;
        return new C35533Gtw(gs9);
    }

    public static C35533Gtw A01(GS9 gs9, Object obj, int i) {
        gs9.A01 = new ViewOnClickListenerC34510Gai(obj, i);
        return new C35533Gtw(gs9);
    }

    public static C35533Gtw A02(GS9 gs9, Object obj, Object obj2, int i) {
        gs9.A01 = new ViewOnClickListenerC34508Gag(obj, obj2, i);
        return new C35533Gtw(gs9);
    }

    public HeterogeneousMap A03() {
        if (this.A0G.contains("metadataMap")) {
            return this.A0E;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = ECF.A12();
                }
            }
        }
        return A0H;
    }

    public boolean A04() {
        Boolean bool;
        if (this.A0G.contains("isEnabled")) {
            bool = this.A0F;
        } else {
            if (A0I == null) {
                synchronized (this) {
                    if (A0I == null) {
                        A0I = AnonymousClass001.A0K();
                    }
                }
            }
            bool = A0I;
        }
        return bool.booleanValue();
    }

    @Override // p000X.HO0
    public FND BO3() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C35533Gtw) {
                C35533Gtw c35533Gtw = (C35533Gtw) obj;
                if (!C24750yX.areEqual(this.A01, c35533Gtw.A01) || !C24750yX.areEqual(this.A0A, c35533Gtw.A0A) || !C24750yX.areEqual(this.A03, c35533Gtw.A03) || this.A00 != c35533Gtw.A00 || A04() != c35533Gtw.A04() || !C24750yX.areEqual(A03(), c35533Gtw.A03()) || !C24750yX.areEqual(this.A04, c35533Gtw.A04) || !C24750yX.areEqual(this.A05, c35533Gtw.A05) || !C24750yX.areEqual(this.A06, c35533Gtw.A06) || this.A0D != c35533Gtw.A0D || !C24750yX.areEqual(this.A0B, c35533Gtw.A0B) || !C24750yX.areEqual(this.A0C, c35533Gtw.A0C) || this.A09 != c35533Gtw.A09 || !C24750yX.areEqual(this.A07, c35533Gtw.A07) || this.A02 != c35533Gtw.A02 || !C24750yX.areEqual(this.A08, c35533Gtw.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, (C2N6.A04(this.A07, (C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A02((C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(A03(), C2N6.A02(C2N6.A01(C2N6.A04(this.A03, C2N6.A04(this.A0A, C2N6.A03(this.A01))), this.A00), A04()))) * 31 * 31)) * 31 * 31) + 1237, this.A0D))) * 31) + AbstractC165647oU.A08(this.A09)) * 31) + ECJ.A01(this.A02));
    }
}
