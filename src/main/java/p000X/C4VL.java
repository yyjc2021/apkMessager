package p000X;

import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.logginginfra.falco.Checksum;
import com.facebook.logginginfra.falco.Identity;
import com.facebook.logginginfra.falco.SetQPLConfigDirective;
import com.google.common.base.Charsets;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.4VL */
/* loaded from: classes3.dex */
public final class C4VL {
    public Checksum A00;
    public Identity A01;
    public C92044Sc A02;
    public C92404Tt A03;
    public C92094Sh A04;
    public C92054Sd A05;
    public C92864Wx A06;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0012 A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:34:0x000b, B:37:0x0012, B:39:0x0019, B:40:0x002d, B:42:0x0045, B:45:0x004c, B:47:0x0056), top: B:58:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4VL A00(C51281OpF c51281OpF, Identity identity, C1J3 c1j3, C1FT c1ft, AtomicReference atomicReference) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ObjectInputStream objectInputStreamA00 = c1j3.A00(A01(identity));
        C4VL c4vlA02 = null;
        if (atomicReference != null) {
            try {
                if (atomicReference.get() == null) {
                    int i = objectInputStreamA00.readInt();
                    if (i != 1) {
                        C18960nH.A0N("QPLConfig", C18M.A00(2202), Integer.valueOf(i));
                    } else {
                        SetQPLConfigDirective setQPLConfigDirective = (SetQPLConfigDirective) c51281OpF.A00(new C72283Tu().B82(new C58972lH(objectInputStreamA00)), "com.facebook.logginginfra.falco.SetQPLConfigDirective");
                        if (atomicReference == null || atomicReference.get() == null) {
                            C4VP c4vp = new C4VP();
                            c4vp.A00 = c1ft;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c4vlA02 = c4vp.A02(setQPLConfigDirective);
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    objectInputStreamA00.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
        objectInputStreamA00.close();
        return c4vlA02;
    }

    public static String A01(Identity identity) {
        String strValueOf;
        if (identity == null) {
            return null;
        }
        HyperThriftBase hyperThriftBaseA09 = AbstractC76803hP.A09(identity, 0);
        HyperThriftBase hyperThriftBaseA092 = AbstractC76803hP.A09(identity, 1);
        if (hyperThriftBaseA09 != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(hyperThriftBaseA09.A00(0));
            sbA0k.append("_");
            strValueOf = AnonymousClass001.A0b(hyperThriftBaseA09.A00(1), sbA0k);
        } else {
            if (hyperThriftBaseA092 == null) {
                return null;
            }
            strValueOf = (String) hyperThriftBaseA092.A00(2);
            if (strValueOf == null || strValueOf.trim().equals("")) {
                Number number = (Number) hyperThriftBaseA092.A00(0);
                if (number == null) {
                    return null;
                }
                strValueOf = String.valueOf(number.longValue());
            }
        }
        return C1J8.A00.A01(strValueOf, Charsets.UTF_8).toString();
    }
}
