package p000X;

import android.content.Context;
import android.graphics.Canvas;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.64Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C64Q extends AbstractC36484HVb implements InterfaceC162407ig {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C64U A03;
    public C64S A04;
    public C64V A05;

    @Override // p000X.InterfaceC162407ig
    public void CUD() {
        invalidateSelf();
    }

    @Override // p000X.AbstractC36484HVb, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.draw(canvas);
        this.A05.A00(canvas, this.A04.A0L);
    }
}
