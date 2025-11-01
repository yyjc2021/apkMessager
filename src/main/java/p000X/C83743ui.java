package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.3ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83743ui implements Serializable {
    public static final C83743ui A00 = new C83743ui(Collections.emptySet(), false, false, false, true);
    public static final long serialVersionUID = 1;
    public final boolean _allowGetters;
    public final boolean _allowSetters;
    public final boolean _ignoreUnknown;
    public final Set _ignored;
    public final boolean _merge;

    public C83743ui(Set set, boolean z, boolean z2, boolean z3, boolean z4) {
        this._ignored = set == null ? Collections.emptySet() : set;
        this._ignoreUnknown = z;
        this._allowGetters = z2;
        this._allowSetters = z3;
        this._merge = z4;
    }

    @NeverInline
    public static C83743ui A00(Set set, boolean z, boolean z2, boolean z3, boolean z4) {
        C83743ui c83743ui = A00;
        return (z == c83743ui._ignoreUnknown && z2 == c83743ui._allowGetters && z3 == c83743ui._allowSetters && z4 == c83743ui._merge && (set == null || set.size() == 0)) ? c83743ui : new C83743ui(set, z, z2, z3, z4);
    }

    public static boolean A01(C83743ui c83743ui, C83743ui c83743ui2) {
        return c83743ui._ignoreUnknown == c83743ui2._ignoreUnknown && c83743ui._merge == c83743ui2._merge && c83743ui._allowGetters == c83743ui2._allowGetters && c83743ui._allowSetters == c83743ui2._allowSetters && c83743ui._ignored.equals(c83743ui2._ignored);
    }

    public Set A02() {
        return this._allowGetters ? Collections.emptySet() : this._ignored;
    }

    public boolean equals(Object obj) {
        return obj == this || (obj != null && obj.getClass() == getClass() && A01(this, (C83743ui) obj));
    }

    public int hashCode() {
        return this._ignored.size() + (this._ignoreUnknown ? 1 : -3) + (this._allowGetters ? 3 : -7) + (this._allowSetters ? 7 : -11) + (this._merge ? 11 : -13);
    }

    public Object readResolve() {
        Set set = this._ignored;
        boolean z = this._ignoreUnknown;
        boolean z2 = this._allowGetters;
        boolean z3 = this._allowSetters;
        boolean z4 = this._merge;
        C83743ui c83743ui = A00;
        return (z == c83743ui._ignoreUnknown && z2 == c83743ui._allowGetters && z3 == c83743ui._allowSetters && z4 == c83743ui._merge && (set == null || set.size() == 0)) ? c83743ui : this;
    }

    public String toString() {
        return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", this._ignored, Boolean.valueOf(this._ignoreUnknown), Boolean.valueOf(this._allowGetters), Boolean.valueOf(this._allowSetters), Boolean.valueOf(this._merge));
    }
}
