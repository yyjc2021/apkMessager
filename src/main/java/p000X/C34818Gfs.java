package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.Gfs */
/* loaded from: classes7.dex */
public final class C34818Gfs implements InterfaceC44506Kxo {
    public FbUserSession A00;
    public C34819Gft A01;
    public C32770FbH A02;
    public C1Ae A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public Map A08;
    public boolean A09;

    @Override // p000X.InterfaceC44506Kxo
    public void ByW(Context context, LifecycleOwner lifecycleOwner) {
        this.A01.ByW(context, lifecycleOwner);
    }

    @Override // p000X.InterfaceC44506Kxo
    public View Byl(Context context, LifecycleOwner lifecycleOwner, C40588JKe c40588JKe) {
        return this.A01.Byl(context, lifecycleOwner, c40588JKe);
    }

    @Override // p000X.InterfaceC44506Kxo
    public void Cxb(C34200GCd c34200GCd) {
        this.A01.A02 = c34200GCd;
    }
}
