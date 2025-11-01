package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.savedstate.SavedStateRegistry;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ta4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58631Ta4 implements UAR, InterfaceC09720Mh {
    public LifecycleRegistry A00;
    public SavedStateRegistry A01;
    public AnonymousClass076 A02;
    public /* synthetic */ UAR A03;

    @Override // p000X.UAR
    public boolean ADP(Object obj) {
        return this.A03.ADP(obj);
    }

    @Override // p000X.UAR
    public Object AHz(String str) {
        return this.A03.AHz(str);
    }

    @Override // p000X.UAR
    public Map ChA() {
        return this.A03.ChA();
    }

    @Override // p000X.UAR
    public U7Y Cmc(String str, Function0 function0) {
        return this.A03.Cmc(str, function0);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public /* bridge */ /* synthetic */ Lifecycle getLifecycle() {
        return this.A00;
    }

    @Override // p000X.InterfaceC09720Mh
    public SavedStateRegistry getSavedStateRegistry() {
        return this.A01;
    }
}
