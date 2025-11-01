package p000X;

import java.io.Serializable;
import java.lang.reflect.Field;
import redex.C$StoreFenceHelper;

/* renamed from: X.RJs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54712RJs implements Serializable {
    public static final long serialVersionUID = 2;
    public String lowerEndpoint = "lowerEndpoint";
    public String upperEndpoint = "upperEndpoint";
    public String lowerBoundType = "lowerBoundType";
    public String upperBoundType = "upperBoundType";

    public C54712RJs() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static Field A00(C54712RJs c54712RJs, String str) {
        try {
            return c54712RJs.getClass().getField(str);
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
}
