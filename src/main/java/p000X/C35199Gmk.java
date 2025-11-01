package p000X;

import android.content.Context;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import org.json.JSONException;

/* renamed from: X.Gmk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35199Gmk implements InterfaceC30079E7q {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MontageViewerFragment A01;

    public C35199Gmk(Context context, MontageViewerFragment montageViewerFragment) {
        this.A01 = montageViewerFragment;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC30079E7q
    public void CTR(Message message, String str) throws JSONException, NumberFormatException {
        MontageViewerFragment montageViewerFragment = this.A01;
        MontageViewerFragment.A0H(this.A00, AbstractC27681Czq.A00(str), message, montageViewerFragment);
    }
}
