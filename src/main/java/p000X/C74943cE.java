package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.3cE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74943cE extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $isLayoutState;
    public final /* synthetic */ String $key;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74943cE(String str, boolean z) {
        super(1);
        this.$key = str;
        this.$isLayoutState = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4BP c4bp = (C4BP) obj;
        C24750yX.A0G(c4bp, 0);
        c4bp.CpO(this.$key, this.$isLayoutState);
        return C0Es.A00;
    }
}
