package p000X;

import com.facebook.papaya.log.LogSink;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118705iU extends LogSink {
    public final Map A00 = AnonymousClass001.A0w();

    @Override // com.facebook.papaya.log.LogSink
    public synchronized void event(long j, long j2, long j3, int i, Map map, String str) {
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            ((LogSink) itA0u.next()).event(j, j2, j3, i, map, str);
        }
    }

    @Override // com.facebook.papaya.log.LogSink
    public synchronized void log(long j, long j2, long j3, int i, String str, int i2, String str2) {
        Iterator itA0u = C18O.A0u(this.A00);
        while (itA0u.hasNext()) {
            ((LogSink) itA0u.next()).log(j, j2, j3, i, str, i2, str2);
        }
    }
}
