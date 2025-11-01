package p000X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QOs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53574QOs {
    public Pe9 A01;
    public String A02;
    public String A03;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0K;
    public boolean A0N;
    public boolean A0O;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public Set A04 = AnonymousClass001.A0x();
    public int A00 = -16777216;
    public boolean A0B = true;
    public boolean A0C = true;
    public boolean A0D = true;
    public boolean A0E = true;
    public boolean A0F = true;
    public boolean A0G = true;
    public boolean A0H = true;
    public boolean A0I = true;
    public boolean A0J = true;
    public boolean A0L = true;
    public boolean A0M = true;
    public boolean A0P = true;
    public boolean A0T = true;
    public boolean A0U = true;

    public void A00(Pe9 pe9) {
        this.A01 = pe9;
        C2N6.A07(pe9, "musicDisableReason");
        if (this.A04.contains("musicDisableReason")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("musicDisableReason");
    }
}
