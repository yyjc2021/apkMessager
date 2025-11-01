package p000X;

import android.view.View;

/* renamed from: X.2Jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ViewOnLongClickListenerC50402Jw implements View.OnLongClickListener {
    public C89744Gn A00;

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        C24750yX.A0G(view, 0);
        C89744Gn c89744Gn = this.A00;
        if (c89744Gn == null) {
            return false;
        }
        AbstractC42311tU.A00();
        C208549vb c208549vb = new C208549vb();
        c208549vb.A00 = view;
        Object objA00 = c89744Gn.A00(c208549vb);
        return (objA00 instanceof Boolean) && AnonymousClass001.A1U(objA00);
    }
}
