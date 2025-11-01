package p000X;

import android.os.Bundle;
import com.facebook.drawee.view.DraweeView;

/* renamed from: X.K5o, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42386K5o implements InterfaceC76603fc {
    @Override // p000X.InterfaceC76603fc
    public /* bridge */ /* synthetic */ void ANs(Bundle bundle, Object obj) {
        DraweeView draweeView = (DraweeView) obj;
        bundle.putString("drawee_view_info", String.valueOf(draweeView));
        bundle.putString("drawee_controller", String.valueOf(draweeView.A01.A01));
    }

    @Override // p000X.InterfaceC76603fc
    public Class AYO() {
        return DraweeView.class;
    }
}
