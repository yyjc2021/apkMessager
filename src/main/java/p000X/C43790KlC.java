package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.KlC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43790KlC extends C0RQ implements Function1 {
    public final /* synthetic */ LEE $cacheKeyInputs;
    public final /* synthetic */ C39357Ine $cacheSummary;
    public final /* synthetic */ C36878Hen $cacheTtl;
    public final /* synthetic */ Function1 $callback;
    public final /* synthetic */ long $currentTimestampMs;
    public final /* synthetic */ long $diskReadStartTs;
    public final /* synthetic */ LEF $queryPurpose;
    public final /* synthetic */ C36729HcH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43790KlC(LEE lee, LEF lef, C39357Ine c39357Ine, C36729HcH c36729HcH, C36878Hen c36878Hen, Function1 function1, long j, long j2) {
        super(1);
        this.$callback = function1;
        this.this$0 = c36729HcH;
        this.$cacheKeyInputs = lee;
        this.$cacheTtl = c36878Hen;
        this.$queryPurpose = lef;
        this.$currentTimestampMs = j;
        this.$diskReadStartTs = j2;
        this.$cacheSummary = c39357Ine;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        J97 j97 = (J97) obj;
        C24750yX.A0G(j97, 0);
        Function1 function1 = this.$callback;
        C36729HcH c36729HcH = this.this$0;
        C03R c03rA00 = C36729HcH.A00(this.$cacheKeyInputs, this.$queryPurpose, this.$cacheSummary, c36729HcH, this.$cacheTtl, j97, this.$currentTimestampMs, this.$diskReadStartTs);
        function1.invoke(c03rA00 != null ? new C36966HgG(c03rA00) : null);
        return C0Es.A00;
    }
}
