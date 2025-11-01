package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100574ms implements InterfaceC76223ei {
    public final /* synthetic */ String A00;
    public final /* synthetic */ Function0 A01;

    @NeverInline
    public C100574ms(String str, Function0 function0) {
        this.A00 = str;
        this.A01 = function0;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        if (set.contains(this.A00)) {
            this.A01.invoke();
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
