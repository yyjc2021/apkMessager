package p000X;

import com.facebook.messaging.model.messages.Message;
import com.google.common.base.Predicate;

/* renamed from: X.H7k, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35920H7k implements Predicate {
    public final /* synthetic */ GKY A00;
    public final /* synthetic */ String A01;

    public C35920H7k(GKY gky, String str) {
        this.A00 = gky;
        this.A01 = str;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return this.A01.equals(((Message) obj).A1q);
    }
}
