package p000X;

import android.os.Build;
import com.meta.wearable.acdc.common.binderclient.BinderClient;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KPm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42887KPm implements InterfaceC44499Kxg {
    public static final Object A04 = AnonymousClass001.A0S();
    public BinderClient A00;
    public C41798Jnl A01;
    public List A02;
    public C4D0 A03;

    @Override // p000X.InterfaceC44499Kxg
    public void CmO(Function1 function1) {
        C39705ItX c39705ItX = C39705ItX.A00;
        c39705ItX.mo3i("ACDCSecureRegistrarDelegate", "Registering app...");
        if (Build.VERSION.SDK_INT >= 29) {
            C36564HYr.A00(function1, this, this.A03, 38);
        } else {
            c39705ItX.mo1e("ACDCSecureRegistrarDelegate", AbstractC10760Rg.A0i("SDK level ", " is below 29, cannot register", 28));
            AbstractC42006Jte.A05(function1, EnumC39931IxE.A0C);
        }
    }

    @Override // p000X.InterfaceC44499Kxg
    public void DGx(Function1 function1) {
        C39705ItX.A00.mo3i("ACDCSecureRegistrarDelegate", "Unregistering app...");
        C36564HYr.A00(function1, this, this.A03, 39);
    }
}
