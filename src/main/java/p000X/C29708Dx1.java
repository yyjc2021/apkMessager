package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dx1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29708Dx1 extends C0RQ implements Function1 {
    public final /* synthetic */ String $conditionName;
    public final /* synthetic */ String $overrideExperiment;
    public final /* synthetic */ String $overrideGroup;
    public final /* synthetic */ String $qeName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29708Dx1(String str, String str2, String str3, String str4) {
        super(1);
        this.$qeName = str;
        this.$overrideExperiment = str2;
        this.$conditionName = str3;
        this.$overrideGroup = str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        if (C24750yX.areEqual(this.$qeName, this.$overrideExperiment)) {
            z = C24750yX.areEqual(this.$conditionName, this.$overrideGroup);
        }
        return Boolean.valueOf(z);
    }
}
