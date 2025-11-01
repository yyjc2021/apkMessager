package com.facebook.messaging.sharedcontent.plugins.media.quickfilterchip;

import androidx.lifecycle.LiveData;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p000X.C0LR;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C26196CYc;
import p000X.DGE;

/* loaded from: classes6.dex */
public final class OmSharedByParticipantPickerFragment extends MigBottomSheetDialogFragment implements C0LR {
    public C26196CYc A00;
    public Set A01;
    public Function1 A02;

    @Override // p000X.C4C1
    public void A17() {
        C26196CYc c26196CYc = this.A00;
        if (c26196CYc == null) {
            C24750yX.A0O("sharedMediaRepository");
            throw C0RU.createAndThrow();
        }
        LiveData liveData = c26196CYc.A02;
        liveData.observeForever(new DGE(liveData, this, 10));
    }
}
