package p000X;

import android.content.Context;
import android.view.OrientationEventListener;

/* renamed from: X.Oru, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51374Oru extends OrientationEventListener {
    public final /* synthetic */ R8C A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51374Oru(Context context, R8C r8c) {
        super(context, 2);
        this.A00 = r8c;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        this.A00.A00 = i;
    }
}
