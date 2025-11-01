package p000X;

import android.net.Uri;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AA7 implements C4AW {
    public final /* synthetic */ C178118Zb A00;
    public final /* synthetic */ ABJ A01;

    public AA7(C178118Zb c178118Zb, ABJ abj) {
        this.A01 = abj;
        this.A00 = c178118Zb;
    }

    @Override // p000X.C47S
    public boolean BWW() {
        return false;
    }

    @Override // p000X.C4AW
    public void dispose() {
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        ABJ abj = this.A01;
        Uri uri = abj.A00;
        if (uri != null) {
            uri.equals(null);
        }
        abj.A00 = null;
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Uri uri = (Uri) obj;
        ABJ abj = this.A01;
        Uri uri2 = abj.A00;
        if (uri2 != null) {
            uri2.equals(uri);
        }
        abj.A00 = uri;
        C178118Zb c178118Zb = this.A00;
        Set set = C178118Zb.A0A;
        c178118Zb.A00 = null;
    }
}
