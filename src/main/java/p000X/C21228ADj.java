package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.Set;

/* renamed from: X.ADj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21228ADj implements InterfaceC21880Abz {
    public static volatile Point A08;
    public static volatile Rect A09;
    public int A00;
    public Point A01;
    public Rect A02;
    public Rect A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public Point A00() {
        if (this.A04.contains("mediaGridSize")) {
            return this.A01;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = new Point();
                }
            }
        }
        return A08;
    }

    public Rect A01() {
        if (this.A04.contains("windowInsetsPadding")) {
            return this.A03;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = new Rect();
                }
            }
        }
        return A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21228ADj) {
                C21228ADj c21228ADj = (C21228ADj) obj;
                if (!C24750yX.areEqual(this.A02, c21228ADj.A02) || this.A05 != c21228ADj.A05 || this.A06 != c21228ADj.A06 || this.A07 != c21228ADj.A07 || !C24750yX.areEqual(A00(), c21228ADj.A00()) || this.A00 != c21228ADj.A00 || !C24750yX.areEqual(A01(), c21228ADj.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), (C2N6.A04(A00(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A02), this.A05), this.A06), this.A07)) * 31) + this.A00);
    }
}
