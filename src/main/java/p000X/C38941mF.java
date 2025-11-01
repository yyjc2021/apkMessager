package p000X;

import com.fasterxml.jackson.databind.node.JsonNodeCreator;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.math.BigInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1mF */
/* loaded from: classes2.dex */
public final class C38941mF implements JsonNodeCreator, Serializable {
    public static final C38941mF A00 = new C38941mF(false);
    public static final long serialVersionUID = 1;

    @Deprecated
    public final boolean _cfgBigDecimalExact;

    public C38941mF(boolean z) {
        this._cfgBigDecimalExact = false;
    }

    public C77173i9 A00() {
        return new C77173i9(this);
    }

    public C2L6 A01() {
        return new C2L6(this);
    }

    @NeverInline
    public AbstractC90344Jm A02(BigInteger bigInteger) {
        if (bigInteger == null) {
            return C105504xM.A00;
        }
        C92014Rm c92014Rm = new C92014Rm();
        c92014Rm._value = bigInteger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92014Rm;
    }

    public C38941mF() {
        this(false);
    }
}
