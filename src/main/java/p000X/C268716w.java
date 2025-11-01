package p000X;

import java.io.Serializable;

/* renamed from: X.16w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C268716w implements Serializable {
    public static final long serialVersionUID = 0;

    /* renamed from: c */
    public Class f24c;

    private final Object readResolve() {
        Object[] enumConstants = this.f24c.getEnumConstants();
        C24750yX.A0C(enumConstants);
        return AbstractC269016z.A00((Enum[]) enumConstants);
    }
}
