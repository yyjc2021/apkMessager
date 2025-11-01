package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KGm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42668KGm implements InterfaceC09600Lq {

    /* renamed from: $t */
    public final int f2418$t;
    public final Object A00;

    public C42668KGm(Object obj, int i) {
        this.f2418$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        return this.f2418$t != 0 ? AbstractC16250gj.A1D(new IntentFilter("Armadillo.ACTION_FOREGROUND_SESSION_CHANGED")) : AnonymousClass001.A0v(Arrays.asList(new IntentFilter(C18M.A00(67))));
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        if (this.f2418$t == 0) {
            C41888Jr9.A00((C41888Jr9) this.A00);
        } else {
            C24750yX.A0G(intent, 1);
            ((Function1) this.A00).invoke(intent.getStringExtra("Armadillo.EXTRA_FOREGROUND_USER_ID"));
        }
    }
}
