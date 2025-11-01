package p000X;

import com.google.common.base.Function;

/* renamed from: X.H7b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35911H7b implements Function {
    public static final C35911H7b A00 = new C35911H7b();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            throw AnonymousClass001.A0O();
        }
        if (bool.booleanValue()) {
            return GSH.success(null);
        }
        C18960nH.A0F("EndCallRequestHandler", "Unable to handle end call because it's not in a call now.");
        return GSH.error(FN3.A0X);
    }
}
