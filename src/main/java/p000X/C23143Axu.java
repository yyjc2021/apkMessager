package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;

/* renamed from: X.Axu */
/* loaded from: classes6.dex */
public final class C23143Axu extends ViewModel {
    public LifecycleOwner A00;
    public SavedStateHandle A01;
    public C2ON A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public AiThreadIdentifier A07;
    public C34781ei A08;
    public EnumC28021Bz A09;
    public C23154Ay6 A0A;
    public InterfaceC43091uq A0B;
    public InterfaceC17500kW A0C;
    public C0WC A0D;
    public C0WC A0E;
    public C0WF A0F;

    public static C23924BRb A00(C23143Axu c23143Axu) {
        return ((BQV) c23143Axu.A0D.getValue()).A01;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A0A.A05();
    }
}
