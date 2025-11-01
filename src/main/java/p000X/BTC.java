package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes6.dex */
public final class BTC extends C0JW {

    /* renamed from: $t */
    public final int f1105$t;
    public boolean A00;
    public boolean A01;
    public final Object A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTC(ImmutableList immutableList) {
        this(immutableList, false, false);
        this.f1105$t = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        BTC btc;
        switch (this.f1105$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof BTC) {
                    return false;
                }
                btc = (BTC) obj;
                if (btc.f1105$t != i || !C24750yX.areEqual(this.A02, btc.A02) || this.A01 != btc.A01) {
                    return false;
                }
                return this.A00 != btc.A00;
            case 1:
            case 2:
            default:
                return super.equals(obj);
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (obj instanceof BTC) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTC)) {
                    return false;
                }
                btc = (BTC) obj;
                if (btc.f1105$t != 4 || !C24750yX.areEqual(this.A02, btc.A02)) {
                    return false;
                }
                if (this.A00 != btc.A00) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA00;
        switch (this.f1105$t) {
            case 0:
            case 3:
                iA00 = AbstractC93734aB.A00(C18N.A06(this.A02), this.A01);
                break;
            case 1:
            case 2:
            default:
                return super.hashCode();
            case 4:
                iA00 = AnonymousClass001.A00(this.A02);
                break;
        }
        return AbstractC93734aB.A00(iA00 * 31, this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BTC(C6F9 c6f9, boolean z) {
        boolean z2;
        this.f1105$t = 4;
        this.A02 = c6f9;
        this.A00 = z;
        if (c6f9 != null) {
            z2 = z;
        }
        this.A01 = z2;
    }

    public BTC(ImmutableList immutableList, boolean z, boolean z2) {
        this.f1105$t = 3;
        this.A02 = immutableList;
        this.A01 = z;
        this.A00 = z2;
    }

    public BTC(Object obj, int i, boolean z, boolean z2) {
        this.f1105$t = i;
        this.A00 = z;
        this.A01 = z2;
        this.A02 = obj;
    }

    public BTC(List list, boolean z, boolean z2) {
        this.f1105$t = 0;
        this.A02 = list;
        this.A01 = z;
        this.A00 = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTC(int i) {
        this((List) C17700kr.A00, false, false);
        this.f1105$t = i;
        this.f1105$t = 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTC() {
        this((List) C17700kr.A00, true, false);
        this.f1105$t = 0;
    }
}
