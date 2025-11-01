package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* renamed from: X.9A2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9A2 extends ArrayAdapter {
    public MigColorScheme A00;
    public UserKey A01;
    public boolean A02;
    public boolean A03;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        boolean zA1N = AnonymousClass001.A1N(this.A03 ? 1 : 0);
        return this.A02 ? (zA1N ? 1 : 0) + 1 : zA1N ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i, View view, ViewGroup viewGroup) {
        boolean z;
        boolean z2;
        if (this.A03) {
            z = true;
            if (!this.A02 ? i != 0 : i != 1) {
                z = false;
            }
        }
        Context context = getContext();
        C24750yX.A0C(context);
        MigColorScheme migColorScheme = this.A00;
        UserKey userKey = this.A01;
        if (z) {
            C18P.A1I(migColorScheme, userKey);
            z2 = false;
        } else {
            z2 = true;
            C24750yX.A0H(migColorScheme, 1, userKey);
        }
        return new C39213IjJ(context, migColorScheme, userKey, z2);
    }
}
