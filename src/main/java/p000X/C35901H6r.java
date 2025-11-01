package p000X;

import android.content.Intent;
import com.facebook.common.util.TriState;

/* renamed from: X.H6r */
/* loaded from: classes7.dex */
public final class C35901H6r implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        return (intent == null || intent.getCategories() == null || !intent.getCategories().contains(AbstractC93724aA.A00(11)) || intent.getAction() != AnonymousClass000.A00(12)) ? TriState.UNSET : TriState.YES;
    }
}
