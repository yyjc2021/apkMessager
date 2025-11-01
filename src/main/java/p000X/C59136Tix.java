package p000X;

import com.facebook.proxygen.AnalyticsLogger;
import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* renamed from: X.Tix */
/* loaded from: classes11.dex */
public final class C59136Tix implements AnalyticsLogger {
    public C11Q A00;
    public C255211o A01;
    public C256712d A02;
    public C14L A03;

    @Override // com.facebook.proxygen.AnalyticsLogger
    public void reportEvent(Map map, String str, String str2) {
        if (this.A03 != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (sbA0k.length() > 0) {
                map.put("settings", sbA0k.toString());
            }
        }
        C11Q c11q = this.A00;
        if (c11q != null) {
            map.put(TraceFieldType.NetworkType, C11P.A00(c11q.A02));
        }
        this.A01.A0H(str, map);
    }
}
