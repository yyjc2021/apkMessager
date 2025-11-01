package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;

/* renamed from: X.O1e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49852O1e implements OV8 {
    public LayoutInflater A00;
    public final JA4 A01;
    public final Context A02;

    public C49852O1e(Context context, int i) {
        C24750yX.A0G(context, 1);
        JA4 ja4A01 = C95914eP.A01();
        this.A01 = ja4A01;
        C03G c03gA0x = AbstractC22352AkD.A0x();
        c03gA0x.element = context;
        if (i != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            c03gA0x.element = contextThemeWrapper;
            context = contextThemeWrapper;
        }
        ja4A01.A01(context);
        LHM lhm = new LHM(this, c03gA0x);
        this.A02 = lhm;
        this.A00 = LayoutInflater.from(lhm);
    }

    @Override // p000X.OV8
    public Context getContext() {
        return this.A02;
    }
}
