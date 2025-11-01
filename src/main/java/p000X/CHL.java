package p000X;

import android.content.Context;

/* loaded from: classes6.dex */
public final class CHL extends DialogC36869Hee {
    public final /* synthetic */ CHM A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CHL(Context context, CHM chm, int i) {
        super(context, i);
        this.A00 = chm;
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void onBackPressed() {
        if (this.A00.A19()) {
            return;
        }
        super.onBackPressed();
    }
}
