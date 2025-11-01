package p000X;

import java.util.Map;

/* renamed from: X.6Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130496Cd extends C0JW {
    public static final C130496Cd A01 = new C130496Cd(C05A.A0E());
    public final Map A00;

    public C130496Cd(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130496Cd) && C24750yX.areEqual(this.A00, ((C130496Cd) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C130496Cd() {
        this(C05A.A0E());
    }
}
