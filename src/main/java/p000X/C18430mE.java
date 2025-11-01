package p000X;

import java.io.Serializable;
import java.util.regex.Pattern;

/* renamed from: X.0mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18430mE implements Serializable {
    public static final long serialVersionUID = 0;
    public int flags;
    public String pattern;

    private final Object readResolve() {
        Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
        C24750yX.A0C(patternCompile);
        return new C03L(patternCompile);
    }
}
