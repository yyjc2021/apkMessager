package p000X;

import com.google.common.base.Optional;
import java.io.File;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2rV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62012rV extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f133$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62012rV(String str, Object obj, int i) {
        super(1);
        this.f133$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f133$t != 0) {
            String str = (String) obj;
            C24750yX.A0G(str, 0);
            return new File((File) ((C37391jR) this.A00).A01.getValue(), AbstractC10760Rg.A0Z(this.A01, str));
        }
        C51442Pk c51442Pk = (C51442Pk) this.A00;
        ConcurrentMap concurrentMap = c51442Pk.A05;
        C24750yX.A0C(concurrentMap);
        concurrentMap.put(this.A01, Optional.fromNullable(obj));
        if (((C36251hR) c51442Pk.A04.A00.get()).A00()) {
            c51442Pk.A08.set(false);
        }
        return obj;
    }
}
