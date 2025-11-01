package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.SavedStateHandle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.Awu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23088Awu extends AndroidViewModel {
    public Application A00;
    public SavedStateHandle A01;
    public FbUserSession A02;
    public C27583Cy1 A03;
    public EbPasskeySetupApi A04;
    public UserFlowLogger A05;
    public InterfaceC43091uq A06;
    public InterfaceC17500kW A07;
    public InterfaceC17500kW A08;
    public InterfaceC17500kW A09;
    public C0WC A0A;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A03 = null;
    }
}
