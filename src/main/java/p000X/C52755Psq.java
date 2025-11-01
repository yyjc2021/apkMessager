package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.Psq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52755Psq {
    public InterfaceC56076RvQ A00;
    public Map A01;

    public final void A00(Exception exc) {
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC93744aC.A1M(exc, "error", mapA0w);
        String message = exc.getMessage();
        if (message != null) {
            mapA0w.put(TraceFieldType.Error, message);
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.putAll(this.A01);
        mapA0w2.putAll(mapA0w);
        this.A00.logEvent("media_upload_backup_error", mapA0w2);
    }
}
