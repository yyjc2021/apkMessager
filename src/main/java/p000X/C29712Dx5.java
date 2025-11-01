package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dx5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29712Dx5 extends C0RQ implements Function1 {
    public final /* synthetic */ long $albumId;
    public final /* synthetic */ long $entryPoint;
    public final /* synthetic */ long $serverThreadKey;
    public final /* synthetic */ C27358CtM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29712Dx5(C27358CtM c27358CtM, long j, long j2, long j3) {
        super(1);
        this.this$0 = c27358CtM;
        this.$serverThreadKey = j;
        this.$albumId = j2;
        this.$entryPoint = j3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C27358CtM.A00(this.this$0, AbstractC22355AkG.A0x(obj), this.$serverThreadKey, this.$albumId, this.$entryPoint);
        return C0Es.A00;
    }
}
