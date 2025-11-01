package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149676y6 implements InterfaceC163017jl {
    public final C273418w A00;
    public final Context A01;
    public final C0X0 A02;
    public final ThreadKey A03;

    public C149676y6(Context context, C0X0 c0x0, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(threadKey, 3);
        this.A01 = context;
        this.A02 = c0x0;
        this.A03 = threadKey;
        this.A00 = C273318u.A01(context, 83162);
    }

    @Override // p000X.InterfaceC163017jl
    public void Bd3(ImmutableList immutableList) {
        ((C26181CWp) C273418w.A0D(this.A00)).A00(new MediaResourceList(immutableList), this.A02, this.A03, C18O.A0e(), "MEDIA_PICKER");
    }
}
