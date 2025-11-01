package p000X;

import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187888sk implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f539$t;
    public final Object A00;

    @NeverInline
    public C187888sk(Object obj, int i) {
        this.f539$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public final /* synthetic */ ListenableFuture A8o(Object obj) {
        switch (this.f539$t) {
            case 3:
                return ((C8RR) obj).A09((FbWebrtcDataMessage) this.A00);
            case 4:
                return ((C8RR) obj).A0A((FbWebrtcDataMessage) this.A00);
            default:
                return (ListenableFuture) ((Function1) this.A00).invoke(obj);
        }
    }
}
