package p000X;

import android.os.Bundle;

/* loaded from: classes7.dex */
public abstract class F3Z extends AbstractC34230GDr {
    public C33897Fxm A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.AbstractC34230GDr
    public void A03(Bundle bundle) {
        bundle.putBoolean("has_next_page_key", this.A02);
        bundle.putBoolean("is_loading", this.A03);
    }
}
