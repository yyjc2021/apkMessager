package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E44 extends C0RQ implements Function2 {
    public final /* synthetic */ String $emoji;
    public final /* synthetic */ String $quicksnapBucketId;
    public final /* synthetic */ String $quicksnapId;
    public final /* synthetic */ C25068Bpx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E44(C25068Bpx c25068Bpx, String str, String str2, String str3) {
        super(2);
        this.this$0 = c25068Bpx;
        this.$quicksnapBucketId = str;
        this.$quicksnapId = str2;
        this.$emoji = str3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        float fA00 = C18N.A00(obj);
        float fA002 = C18N.A00(obj2);
        C08R c08r = this.this$0.A07;
        String str = this.$quicksnapBucketId;
        String str2 = this.$quicksnapId;
        String str3 = this.$emoji;
        if (str3 == null) {
            throw AnonymousClass001.A0O();
        }
        c08r.invoke(str, str2, str3, Float.valueOf(fA00), Float.valueOf(fA002));
        return C0Es.A00;
    }
}
