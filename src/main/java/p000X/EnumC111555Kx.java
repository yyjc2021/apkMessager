package p000X;

import com.facebook.proxygen.TraceEventType;

/* renamed from: X.5Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC111555Kx implements AnonymousClass088 {
    PUSH(TraceEventType.Push),
    SYNC("sync"),
    IN_APP_PUSH("in_app_push"),
    IN_APP_SYNC("in_app_sync");

    public final String mValue;

    EnumC111555Kx(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
