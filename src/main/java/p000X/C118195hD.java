package p000X;

import com.facebook.papaya.client.type.PapayaRestrictions;
import java.util.Map;

/* renamed from: X.5hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118195hD {
    public final Map A00 = AnonymousClass001.A0w();

    public final PapayaRestrictions A00() {
        PapayaRestrictions papayaRestrictions = new PapayaRestrictions();
        papayaRestrictions.A00.putAll(this.A00);
        return papayaRestrictions;
    }

    public final void A01(EnumC118205hE enumC118205hE, long j) {
        this.A00.put(enumC118205hE, Long.valueOf(j));
    }
}
