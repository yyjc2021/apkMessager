package p000X;

import android.view.View;
import android.view.ViewStub;

/* renamed from: X.Gaq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewStubOnInflateListenerC34518Gaq implements ViewStub.OnInflateListener {
    public final /* synthetic */ View.OnClickListener A00;
    public final /* synthetic */ C30469EOt A01;

    public ViewStubOnInflateListenerC34518Gaq(View.OnClickListener onClickListener, C30469EOt c30469EOt) {
        this.A01 = c30469EOt;
        this.A00 = onClickListener;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        C30469EOt c30469EOt = this.A01;
        C24750yX.A0F(view);
        C30469EOt.A00(this.A00, view, c30469EOt);
    }
}
