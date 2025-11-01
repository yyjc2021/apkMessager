package p000X;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.F5h */
/* loaded from: classes7.dex */
public final class C32202F5h extends F6Z {
    public C0M4 A00;
    public C100654n3 A01;
    public GQV A02;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H34 h34 = (H34) C32394FEw.A00((C32394FEw) c34199GCc.A02, 13);
        if (h34.action == EnumC32564FPo.ACTION_ARCHIVED) {
            ECF.A0g(this.A00).A03(EnumC28011By.A0M, ImmutableList.m411of((Object) this.A02.A01(h34.threadKey)));
        }
    }
}
