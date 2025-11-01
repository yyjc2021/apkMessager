package p000X;

import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.LiveData;
import com.google.common.base.Preconditions;

/* renamed from: X.Nbx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48845Nbx implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ View.OnClickListener A00;
    public final /* synthetic */ CompoundButton A01;
    public final /* synthetic */ LiveData A02;
    public final /* synthetic */ LLE A03;

    public C48845Nbx(View.OnClickListener onClickListener, CompoundButton compoundButton, LiveData liveData, LLE lle) {
        this.A03 = lle;
        this.A02 = liveData;
        this.A01 = compoundButton;
        this.A00 = onClickListener;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        CompoundButton compoundButton2;
        boolean zEquals;
        NPO npo = (NPO) this.A02.getValue();
        if (!NPO.A07(npo)) {
            if (NPO.A05(npo)) {
                compoundButton2 = this.A01;
                zEquals = false;
            }
            this.A00.onClick(compoundButton);
        }
        compoundButton2 = this.A01;
        Preconditions.checkNotNull(npo);
        zEquals = AnonymousClass001.A0K().equals(npo.A01);
        compoundButton2.setChecked(zEquals);
        this.A00.onClick(compoundButton);
    }
}
