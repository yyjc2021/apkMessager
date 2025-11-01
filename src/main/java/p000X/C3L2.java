package p000X;

import com.facebook.papaya.mldw.DataValue;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3L2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3L2 {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;

    @NeverInline
    public static final void A00(C3L2 c3l2, String str, String str2, String str3) {
        if (((InterfaceC88444Ad) C273418w.A0D(c3l2.A01)).BY7()) {
            ((InterfaceC88444Ad) C273418w.A0D(c3l2.A01)).AW1().Bez(str, str2, str3);
        }
    }

    public static final void A01(ImmutableMap.Builder builder, Object obj, String str, String str2) {
        long jA01;
        Long lValueOf;
        DataValue dataValue;
        Float fValueOf;
        if (obj instanceof String) {
            dataValue = new DataValue((String) obj);
        } else {
            if (obj instanceof Double) {
                DataValue dataValue2 = DataValue.$redex_init_class;
                fValueOf = Float.valueOf((float) ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                fValueOf = (Float) obj;
            } else {
                if (obj instanceof Long) {
                    lValueOf = (Long) obj;
                } else {
                    if (obj instanceof Integer) {
                        DataValue dataValue3 = DataValue.$redex_init_class;
                        jA01 = AnonymousClass001.A01(obj);
                    } else if (!(obj instanceof Boolean)) {
                        C18960nH.A0N("MLDWFalcoHost", "Event %s has an unsupported property %s", str, str2);
                        return;
                    } else {
                        DataValue dataValue4 = DataValue.$redex_init_class;
                        jA01 = AnonymousClass001.A1U(obj) ? 1L : 0L;
                    }
                    lValueOf = Long.valueOf(jA01);
                }
                dataValue = new DataValue(lValueOf);
            }
            dataValue = new DataValue(fValueOf);
        }
        builder.put(str2, dataValue);
    }
}
