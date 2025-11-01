package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63832ur extends C0RQ implements Function0 {
    public final /* synthetic */ String $hostName;
    public final /* synthetic */ String $reason;
    public final /* synthetic */ AbstractC63262tc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C63832ur(AbstractC63262tc abstractC63262tc, String str, String str2) {
        super(0);
        this.this$0 = abstractC63262tc;
        this.$hostName = str;
        this.$reason = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (!this.this$0.A04.isMarkerOn(729361873, 2)) {
            AbstractC63262tc.A00(this.this$0, this.$hostName, this.$reason, 2);
        }
        return C0Es.A00;
    }
}
