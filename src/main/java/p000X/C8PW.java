package p000X;

import android.util.LongSparseArray;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.systrace.Systrace;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.8PW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8PW {
    public final LongSparseArray A00;
    public final Map A01;

    public C8PW(Map map) {
        C24750yX.A0G(map, 1);
        this.A00 = new LongSparseArray();
        this.A01 = map;
    }

    public static final void A00(InterfaceC881448s interfaceC881448s, Object obj) {
        Class clsB0o = interfaceC881448s.B0o();
        C24750yX.A0C(clsB0o);
        Class<?> cls = obj.getClass();
        if (!clsB0o.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0P(C18N.A0x(Locale.US, "Expected McfRef object of type '%s' but actual was '%s'", Arrays.copyOf(new Object[]{clsB0o, cls}, 2)));
        }
    }

    public final Object A01(InterfaceC881448s interfaceC881448s) {
        long jBLZ;
        Object obj;
        if (Systrace.A0F(32L)) {
            C02M.A05(AbstractC10760Rg.A0Z(interfaceC881448s.B0o().getSimpleName(), ".getTypeId"), -545611888);
            try {
                jBLZ = interfaceC881448s.BLZ();
                C02M.A00(163716412);
            } catch (Throwable th) {
                C02M.A00(995584626);
                throw th;
            }
        } else {
            jBLZ = interfaceC881448s.BLZ();
        }
        LongSparseArray longSparseArray = this.A00;
        synchronized (longSparseArray) {
            obj = longSparseArray.get(jBLZ);
        }
        if (obj != null) {
            A00(interfaceC881448s, obj);
            return obj;
        }
        McfReference mcfReference = (McfReference) this.A01.get(Long.valueOf(jBLZ));
        if (mcfReference == null) {
            return null;
        }
        Object objAIL = interfaceC881448s.AIL(mcfReference);
        C24750yX.A0C(objAIL);
        A00(interfaceC881448s, objAIL);
        synchronized (longSparseArray) {
            longSparseArray.put(jBLZ, objAIL);
        }
        return objAIL;
    }
}
