package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* renamed from: X.12A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C12A extends AnonymousClass121 {
    @Override // p000X.AnonymousClass121
    public synchronized JSONObject A02(boolean z) {
        JSONObject jSONObjectA15;
        jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA10 = AnonymousClass001.A10(this.A01);
        long jLongValue = 0;
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            int iOrdinal = ((AnonymousClass129) entryA13.getKey()).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                jLongValue += ((AtomicLong) entryA13.getValue()).longValue();
                jSONObjectA15.putOpt(((InterfaceC256211y) entryA13.getKey()).Av1(), entryA13.getValue());
            } else {
                switch (iOrdinal) {
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        if (z) {
                            jSONObjectA15.putOpt(((InterfaceC256211y) entryA13.getKey()).Av1(), Long.valueOf(((AtomicLong) entryA13.getValue()).getAndSet(0L)));
                        } else {
                            jSONObjectA15.putOpt(((InterfaceC256211y) entryA13.getKey()).Av1(), entryA13.getValue());
                            continue;
                        }
                }
                jSONObjectA15.putOpt(((InterfaceC256211y) entryA13.getKey()).Av1(), entryA13.getValue());
            }
        }
        jSONObjectA15.putOpt(AnonymousClass129.MqttTotalDurationMs.mJsonKey, Long.valueOf(jLongValue));
        return jSONObjectA15;
    }

    public C12A() {
        super("lc");
    }
}
