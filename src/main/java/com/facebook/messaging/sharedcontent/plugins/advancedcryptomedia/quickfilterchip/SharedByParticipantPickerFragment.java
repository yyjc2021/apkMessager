package com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.quickfilterchip;

import androidx.lifecycle.LiveData;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p000X.C0LR;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27859DAp;
import p000X.DGE;

/* loaded from: classes6.dex */
public final class SharedByParticipantPickerFragment extends MigBottomSheetDialogFragment implements C0LR {
    public C27859DAp A00;
    public Set A01;
    public Function1 A02;

    @Override // p000X.C4C1
    public void A17() {
        C27859DAp c27859DAp = this.A00;
        if (c27859DAp == null) {
            C24750yX.A0O("sharedMediaRepository");
            throw C0RU.createAndThrow();
        }
        LiveData liveDataA06 = c27859DAp.A06();
        liveDataA06.observeForever(new DGE(liveDataA06, this, 7));
    }
}
