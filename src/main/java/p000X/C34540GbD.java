package p000X;

import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GbD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34540GbD implements InterfaceC44411KwF {
    public final /* synthetic */ IBinder A00;
    public final /* synthetic */ InputMethodManager A01;
    public final /* synthetic */ C33766FvN A02;

    public C34540GbD(IBinder iBinder, InputMethodManager inputMethodManager, C33766FvN c33766FvN) {
        this.A01 = inputMethodManager;
        this.A00 = iBinder;
        this.A02 = c33766FvN;
    }

    @Override // p000X.InterfaceC44411KwF
    public void CNa(String str) {
        EVk eVk = this.A02.A00;
        if (Platform.stringIsNullOrEmpty(str)) {
            EVk.A03(eVk);
            return;
        }
        C32813FcY c32813FcY = eVk.A07;
        C30415EMd c30415EMd = c32813FcY.A04;
        AnonymousClass066.A00(c30415EMd);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        c32813FcY.A08 = immutableListM410of;
        G7q g7q = c32813FcY.A02;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(immutableListM410of);
        g7q.A00(ECF.A14(builder, new C52P(-1, -1)));
        c30415EMd.A0E(str);
    }

    @Override // p000X.InterfaceC44411KwF
    public boolean onQueryTextSubmit(String str) {
        this.A01.hideSoftInputFromWindow(this.A00, 0);
        return false;
    }
}
