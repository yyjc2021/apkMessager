package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.RJm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54707RJm implements Serializable {
    public static final long serialVersionUID = 1;
    public final Set _toIgnore;
    public final Set _toInclude;

    @NeverInline
    public C54707RJm(Set set, Set set2) {
        this._toIgnore = set == null ? Collections.emptySet() : set;
        this._toInclude = set2;
    }

    @NeverInline
    public boolean A00(Object obj) {
        Set set = this._toInclude;
        return !(set == null || set.contains(obj)) || this._toIgnore.contains(obj);
    }
}
