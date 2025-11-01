package p000X;

import android.view.View;

/* renamed from: X.IZb */
/* loaded from: classes8.dex */
public abstract class AbstractViewOnClickListenerC38781IZb extends KDK implements View.OnClickListener {
    public final View A00;
    public final C38783IZd A01;
    public final /* synthetic */ IZK A02;

    public AbstractViewOnClickListenerC38781IZb(View view, IZK izk) {
        this.A02 = izk;
        this.A00 = view;
        view.setOnClickListener(this);
        izk.A03.get();
        this.A01 = new C38783IZd(view);
    }
}
