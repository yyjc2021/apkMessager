package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R;

/* renamed from: X.KCa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42554KCa implements InterfaceC22103Afl {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ IYt A01;
    public final /* synthetic */ C39199Iix A02;
    public final /* synthetic */ CircularArtPickerView A03;
    public final /* synthetic */ CompositionInfo A04;

    public C42554KCa(FbUserSession fbUserSession, IYt iYt, C39199Iix c39199Iix, CircularArtPickerView circularArtPickerView, CompositionInfo compositionInfo) {
        this.A03 = circularArtPickerView;
        this.A01 = iYt;
        this.A04 = compositionInfo;
        this.A02 = c39199Iix;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    @Override // p000X.InterfaceC22103Afl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C1X(EffectItem effectItem) {
        BaseItem baseItem;
        CircularArtPickerView circularArtPickerView = this.A03;
        if (circularArtPickerView.A0D != null) {
            long jA01 = effectItem.A01();
            View view = circularArtPickerView.A02;
            if (jA01 == ((view == null || (baseItem = (BaseItem) view.getTag(R.id._name_removed__res_0x7f0b0ed9)) == null) ? -1L : baseItem.A01())) {
                this.A01.A02(new C42556KCc(3, this.A04, this, effectItem), effectItem);
            } else {
                this.A01.A04(String.valueOf(effectItem.A01()));
            }
        }
        CircularArtPickerView.A02(this.A00, this.A02, circularArtPickerView, effectItem);
    }

    @Override // p000X.InterfaceC22103Afl
    public void C1d(EffectItem effectItem, Throwable th) {
        CircularArtPickerView circularArtPickerView = this.A03;
        CircularArtPickerView.A02(this.A00, this.A02, circularArtPickerView, effectItem);
    }
}
