package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.Axs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23141Axs extends ViewModel {
    public final LiveData A00;
    public final MutableLiveData A01;
    public final MutableLiveData A02;
    public final MutableLiveData A03;
    public final C273418w A04 = AbstractC22354AkF.A0F();
    public final LiveData A05;
    public final LiveData A06;

    public C23141Axs() {
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(ImmutableList.m410of());
        this.A02 = mutableLiveDataA0B;
        this.A05 = mutableLiveDataA0B;
        MutableLiveData mutableLiveDataA0B2 = AbstractC22352AkD.A0B(ImmutableList.m410of());
        this.A03 = mutableLiveDataA0B2;
        this.A06 = mutableLiveDataA0B2;
        MutableLiveData mutableLiveDataA0B3 = AbstractC22352AkD.A0B(C18N.A0g());
        this.A01 = mutableLiveDataA0B3;
        this.A00 = mutableLiveDataA0B3;
    }

    public final void A00(NotesAudienceControlType notesAudienceControlType, ImmutableSet immutableSet) {
        if (immutableSet != null) {
            AbstractC22357AkI.A0G(this.A04).A00(this.A03, immutableSet.asList());
        }
        boolean z = false;
        if (notesAudienceControlType != NotesAudienceControlType.A03 || immutableSet == null || !immutableSet.isEmpty()) {
            ImmutableCollection immutableCollection = (ImmutableCollection) this.A05.getValue();
            if (!C24750yX.areEqual(immutableCollection != null ? AbstractC12100Xa.A0x(immutableCollection) : null, immutableSet != null ? AbstractC12100Xa.A0x(immutableSet) : null)) {
                z = true;
            }
        }
        AbstractC22357AkI.A0G(this.A04).A00(this.A01, Boolean.valueOf(z));
    }
}
