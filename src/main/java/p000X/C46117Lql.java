package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.Lql, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46117Lql extends C0JW {

    /* renamed from: $t */
    public final int f2764$t;
    public Object A00;
    public String A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C46117Lql(int i) {
        this(null, null, 1, false, true);
        this.f2764$t = i;
        if (i != 0) {
            this.f2764$t = 1;
        } else {
            this.f2764$t = 0;
            this(null, null, 0, false, true);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C46117Lql(Number number, String str, DefaultConstructorMarker defaultConstructorMarker, int i, int i2, boolean z, boolean z2) {
        this(null, null, 1, false, true);
        this.f2764$t = 1;
    }

    public C46117Lql(Object obj, String str, int i, boolean z, boolean z2) {
        this.f2764$t = i;
        this.A03 = z;
        this.A02 = z2;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C46117Lql() {
        this(null, null, 0, false, true);
        this.f2764$t = 0;
    }
}
