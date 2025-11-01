package p000X;

import android.widget.AutoCompleteTextView;

/* renamed from: X.KVd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43029KVd implements Runnable {
    public static final String __redex_internal_original_name = "DropdownMenuEndIconDelegate$1$1";
    public final /* synthetic */ AutoCompleteTextView A00;
    public final /* synthetic */ C39313Imm A01;

    public RunnableC43029KVd(AutoCompleteTextView autoCompleteTextView, C39313Imm c39313Imm) {
        this.A01 = c39313Imm;
        this.A00 = autoCompleteTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zIsPopupShowing = this.A00.isPopupShowing();
        C39325Imz c39325Imz = this.A01.A00;
        C39325Imz.A02(c39325Imz, zIsPopupShowing);
        c39325Imz.A0B = zIsPopupShowing;
    }
}
