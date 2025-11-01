package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.H7v, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35931H7v implements InterfaceC878647k {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C32185F4k A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C35931H7v(Context context, FbUserSession fbUserSession, C32185F4k c32185F4k, String str, boolean z, boolean z2) {
        this.A02 = c32185F4k;
        this.A01 = fbUserSession;
        this.A03 = str;
        this.A04 = z;
        this.A05 = z2;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        String.valueOf(obj);
        return ((C34667GdL) C1C7.A04(this.A01, 99468)).A03(this.A00, this.A03, this.A04, this.A05);
    }
}
