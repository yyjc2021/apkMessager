package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.CancellationSignal;
import androidx.credentials.CredentialManager;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class LEX implements CredentialManager {
    public final Context A00;

    public LEX(Context context) {
        this.A00 = context;
    }

    @Override // androidx.credentials.CredentialManager
    public /* synthetic */ Object clearCredentialState(MMN mmn, InterfaceC09350Kg interfaceC09350Kg) throws PackageManager.NameNotFoundException {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        CancellationSignal cancellationSignal = new CancellationSignal();
        c42811uKA0u.BUr(new U3P(cancellationSignal, 43));
        clearCredentialStateAsync(mmn, cancellationSignal, new LBA(0), new LET(c42811uKA0u, 0));
        Object objA0F = c42811uKA0u.A0F();
        return objA0F != C0AY.A02 ? C0Es.A00 : objA0F;
    }

    @Override // androidx.credentials.CredentialManager
    public void clearCredentialStateAsync(MMN mmn, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws PackageManager.NameNotFoundException {
        AbstractC93764aE.A0j(0, mmn, executor, interfaceC50497OVo);
        OYZ oyzA01 = new LEW(this.A00).A01(true);
        if (oyzA01 == null) {
            interfaceC50497OVo.C3M(new LKV("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            oyzA01.onClearCredential(mmn, cancellationSignal, executor, interfaceC50497OVo);
        }
    }

    @Override // androidx.credentials.CredentialManager
    public /* synthetic */ Object createCredential(Context context, MTF mtf, InterfaceC09350Kg interfaceC09350Kg) throws PackageManager.NameNotFoundException {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        CancellationSignal cancellationSignal = new CancellationSignal();
        c42811uK.BUr(new U3P(cancellationSignal, 44));
        createCredentialAsync(context, mtf, cancellationSignal, new LBA(0), new LET(c42811uK, 1));
        return c42811uK.A0F();
    }

    @Override // androidx.credentials.CredentialManager
    public void createCredentialAsync(Context context, MTF mtf, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws PackageManager.NameNotFoundException {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, mtf, executor, interfaceC50497OVo);
        OYZ oyzA01 = new LEW(this.A00).A01(true);
        if (oyzA01 == null) {
            interfaceC50497OVo.C3M(new C45014LKb("androidx.credentials.TYPE_CREATE_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            oyzA01.onCreateCredential(context, mtf, cancellationSignal, executor, interfaceC50497OVo);
        }
    }

    @Override // androidx.credentials.CredentialManager
    public PendingIntent createSettingsPendingIntent() {
        Intent intentA08 = AnonymousClass001.A08("android.settings.CREDENTIAL_PROVIDER");
        Context context = this.A00;
        AbstractC44814L6t.A11(intentA08, AbstractC10760Rg.A0Z("package:", context.getPackageName()));
        PendingIntent activity = PendingIntent.getActivity(context, 0, intentA08, 67108864);
        C24750yX.A0C(activity);
        return activity;
    }

    @Override // androidx.credentials.CredentialManager
    public /* synthetic */ Object getCredential(Context context, LEU leu, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        CancellationSignal cancellationSignal = new CancellationSignal();
        c42811uKA0u.BUr(new U3P(cancellationSignal, 45));
        getCredentialAsync(context, leu, cancellationSignal, new LBA(0), new LET(c42811uKA0u, 2));
        return c42811uKA0u.A0F();
    }

    @Override // androidx.credentials.CredentialManager
    public void getCredentialAsync(Context context, LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws PackageManager.NameNotFoundException {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, leu, executor, interfaceC50497OVo);
        OYZ oyzA01 = new LEW(context).A01(true);
        if (oyzA01 == null) {
            interfaceC50497OVo.C3M(new LKh("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            oyzA01.onGetCredential(context, leu, cancellationSignal, executor, interfaceC50497OVo);
        }
    }

    @Override // androidx.credentials.CredentialManager
    public /* synthetic */ Object prepareGetCredential(LEU leu, InterfaceC09350Kg interfaceC09350Kg) {
        return N49.A01(this, leu, interfaceC09350Kg);
    }

    @Override // androidx.credentials.CredentialManager
    public void prepareGetCredentialAsync(LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws PackageManager.NameNotFoundException {
        AbstractC93764aE.A0j(0, leu, executor, interfaceC50497OVo);
        OYZ oyzA01 = new LEW(this.A00).A01(false);
        if (oyzA01 == null) {
            interfaceC50497OVo.C3M(new LKh("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "No Credential Manager provider found"));
        } else {
            oyzA01.onPrepareCredential(leu, cancellationSignal, executor, interfaceC50497OVo);
        }
    }

    @Override // androidx.credentials.CredentialManager
    public /* synthetic */ Object getCredential(Context context, C48240Mxh c48240Mxh, InterfaceC09350Kg interfaceC09350Kg) {
        return N49.A00(context, this, c48240Mxh, interfaceC09350Kg);
    }

    @Override // androidx.credentials.CredentialManager
    public void getCredentialAsync(Context context, C48240Mxh c48240Mxh, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws PackageManager.NameNotFoundException {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, c48240Mxh, executor, interfaceC50497OVo);
        OYZ oyzA01 = new LEW(context).A01(false);
        if (oyzA01 == null) {
            interfaceC50497OVo.C3M(new LKh("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "No Credential Manager provider found"));
        } else {
            oyzA01.onGetCredential(context, c48240Mxh, cancellationSignal, executor, interfaceC50497OVo);
        }
    }
}
