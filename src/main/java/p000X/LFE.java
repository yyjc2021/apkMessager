package p000X;

import android.content.Context;
import android.credentials.ClearCredentialStateRequest;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialRequest;
import android.credentials.Credential;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.credentials.PrepareGetCredentialResponse;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.facebook.orca.R$drawable.C01903;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LFE implements OYZ {
    public final CredentialManager A00;

    public LFE(Context context) {
        this.A00 = (CredentialManager) context.getSystemService("credential");
    }

    private final GetCredentialRequest A00(LEU leu) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundleA0G.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", leu.A02);
        bundleA0G.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", leu.A00);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(bundleA0G);
        for (LEV lev : leu.A01) {
            builder.addCredentialOption(new CredentialOption.Builder(lev.A02, lev.A01, lev.A00).setIsSystemProviderRequired(lev.A05).setAllowedProviders(lev.A03).build());
        }
        GetCredentialRequest getCredentialRequestBuild = builder.build();
        C24750yX.A0C(getCredentialRequestBuild);
        return getCredentialRequestBuild;
    }

    public static final MO9 A01(GetCredentialResponse getCredentialResponse) throws MM2 {
        AbstractC46779MPl lks;
        Credential credential = getCredentialResponse.getCredential();
        C24750yX.A0C(credential);
        String type = credential.getType();
        C24750yX.A0C(type);
        Bundle data = credential.getData();
        C24750yX.A0C(data);
        try {
            if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                try {
                    String string = data.getString("androidx.credentials.BUNDLE_KEY_ID");
                    String string2 = data.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                    C24750yX.A0F(string);
                    C24750yX.A0F(string2);
                    lks = new LKP(data, string, string2);
                } catch (Exception unused) {
                    throw new MM2();
                }
            } else {
                if (!type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    throw new MM2();
                }
                try {
                    String string3 = data.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                    C24750yX.A0F(string3);
                    lks = new LKO(string3, data);
                } catch (Exception unused2) {
                    throw new MM2();
                }
            }
        } catch (MM2 unused3) {
            lks = new LKS();
            lks.A01 = type;
            lks.A00 = data;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (type.length() <= 0) {
                throw AnonymousClass001.A0L("type should not be empty");
            }
        }
        MO9 mo9 = new MO9();
        mo9.A00 = lks;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mo9;
    }

    public static final MTG A02(PrepareGetCredentialResponse prepareGetCredentialResponse) {
        C48240Mxh c48240Mxh = new C48240Mxh(prepareGetCredentialResponse.getPendingGetCredentialHandle());
        NNF nnf = new NNF();
        nnf.A03(prepareGetCredentialResponse);
        nnf.A01 = c48240Mxh;
        Function0 function0 = nnf.A03;
        Function0 function02 = nnf.A02;
        Function1 function1 = nnf.A04;
        MTG mtg = new MTG();
        mtg.A00 = c48240Mxh;
        mtg.A02 = function0;
        mtg.A01 = function02;
        mtg.A03 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mtg;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final MMD A03(CreateCredentialException createCredentialException) throws MM2 {
        String type = createCredentialException.getType();
        switch (type.hashCode()) {
            case -2055374133:
                if (type.equals("android.credentials.CreateCredentialException.TYPE_USER_CANCELED")) {
                    return new LKY("android.credentials.CreateCredentialException.TYPE_USER_CANCELED", createCredentialException.getMessage());
                }
                break;
            case 1316905704:
                if (type.equals("android.credentials.CreateCredentialException.TYPE_UNKNOWN")) {
                    return new LKc("android.credentials.CreateCredentialException.TYPE_UNKNOWN", createCredentialException.getMessage());
                }
                break;
            case 2092588512:
                if (type.equals("android.credentials.CreateCredentialException.TYPE_INTERRUPTED")) {
                    return new LKZ("android.credentials.CreateCredentialException.TYPE_INTERRUPTED", createCredentialException.getMessage());
                }
                break;
            case 2131915191:
                if (type.equals("android.credentials.CreateCredentialException.TYPE_NO_CREATE_OPTIONS")) {
                    return new C45013LKa("android.credentials.CreateCredentialException.TYPE_NO_CREATE_OPTIONS", createCredentialException.getMessage());
                }
                break;
        }
        String type2 = createCredentialException.getType();
        C24750yX.A0C(type2);
        boolean zA0W = C24750yX.A0W("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", 1, type2);
        String type3 = createCredentialException.getType();
        C24750yX.A0C(type3);
        String message = createCredentialException.getMessage();
        if (!zA0W) {
            return new LKd(type3, message);
        }
        try {
            if (!AbstractC18130li.A0V(type3, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false)) {
                throw new MM2();
            }
            try {
                new LL3(new LFZ(), null);
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_ABORT_ERROR", type3)) {
                    return LL3.A00(new LFV(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_CONSTRAINT_ERROR", type3)) {
                    return LL3.A00(new LFW(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_DATA_CLONE_ERROR", type3)) {
                    return LL3.A00(new C45018LKm(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_DATA_ERROR", type3)) {
                    return LL3.A00(new LFX(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_ENCODING_ERROR", type3)) {
                    return LL3.A00(new LFb(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR", type3)) {
                    return LL3.A00(new C45019LKn(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR", type3)) {
                    return LL3.A00(new C45020LKo(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_CHARACTER_ERROR", type3)) {
                    return LL3.A00(new C45021LKp(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR", type3)) {
                    return LL3.A00(new C45022LKq(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR", type3)) {
                    return LL3.A00(new C45023LKr(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_STATE_ERROR", type3)) {
                    return LL3.A00(new LFc(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NAMESPACE_ERROR", type3)) {
                    return LL3.A00(new C45024LKs(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NETWORK_ERROR", type3)) {
                    return LL3.A00(new LFd(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR", type3)) {
                    return LL3.A00(new C45025LKt(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_ALLOWED_ERROR", type3)) {
                    return LL3.A00(new C44975LFe(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_FOUND_ERROR", type3)) {
                    return LL3.A00(new C45026LKu(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_READABLE_ERROR", type3)) {
                    return LL3.A00(new LFY(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_SUPPORTED_ERROR", type3)) {
                    return LL3.A00(new LFf(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_OPERATION_ERROR", type3)) {
                    return LL3.A00(new C45027LKv(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_OPT_OUT_ERROR", type3)) {
                    return LL3.A00(new C45028LKw(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR", type3)) {
                    return LL3.A00(new C45029LKx(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_READ_ONLY_ERROR", type3)) {
                    return LL3.A00(new C45030LKy(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_SECURITY_ERROR", type3)) {
                    return LL3.A00(new LFg(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_SYNTAX_ERROR", type3)) {
                    return LL3.A00(new C45031LKz(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_TIMEOUT_ERROR", type3)) {
                    return LL3.A00(new LFh(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR", type3)) {
                    return LL3.A00(new LL0(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_UNKNOWN_ERROR", type3)) {
                    return LL3.A00(new LFZ(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_VERSION_ERROR", type3)) {
                    return LL3.A00(new LL1(), message);
                }
                if (A05("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR", type3)) {
                    return LL3.A00(new LL2(), message);
                }
                throw new MM2();
            } catch (MM2 unused) {
                return new LKd(type3, message);
            }
        } catch (MM2 unused2) {
            return new LKd(type3, message);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final MME A04(GetCredentialException getCredentialException) throws MM2 {
        String type = getCredentialException.getType();
        switch (type.hashCode()) {
            case -781118336:
                if (type.equals("android.credentials.GetCredentialException.TYPE_UNKNOWN")) {
                    return new C45017LKl("android.credentials.GetCredentialException.TYPE_UNKNOWN", getCredentialException.getMessage());
                }
                break;
            case -45448328:
                if (type.equals("android.credentials.GetCredentialException.TYPE_INTERRUPTED")) {
                    return new LKg("android.credentials.GetCredentialException.TYPE_INTERRUPTED", getCredentialException.getMessage());
                }
                break;
            case 580557411:
                if (type.equals("android.credentials.GetCredentialException.TYPE_USER_CANCELED")) {
                    return new LKf("android.credentials.GetCredentialException.TYPE_USER_CANCELED", getCredentialException.getMessage());
                }
                break;
            case 627896683:
                if (type.equals("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL")) {
                    return new C45015LKj("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL", getCredentialException.getMessage());
                }
                break;
        }
        String type2 = getCredentialException.getType();
        C24750yX.A0C(type2);
        boolean zA0W = C24750yX.A0W("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", 1, type2);
        String type3 = getCredentialException.getType();
        C24750yX.A0C(type3);
        String message = getCredentialException.getMessage();
        if (!zA0W) {
            return new C45016LKk(type3, message);
        }
        try {
            if (!C24750yX.A0W("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", 1, type3)) {
                throw new MM2();
            }
            try {
                new LL4(new LFZ(), null);
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_ABORT_ERROR", type3)) {
                    return new LL4(new LFV(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_CONSTRAINT_ERROR", type3)) {
                    return new LL4(new LFW(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_DATA_CLONE_ERROR", type3)) {
                    return new LL4(new C45018LKm(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_DATA_ERROR", type3)) {
                    return new LL4(new LFX(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_ENCODING_ERROR", type3)) {
                    return new LL4(new LFb(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR", type3)) {
                    return new LL4(new C45019LKn(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR", type3)) {
                    return new LL4(new C45020LKo(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_CHARACTER_ERROR", type3)) {
                    return new LL4(new C45021LKp(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR", type3)) {
                    return new LL4(new C45022LKq(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR", type3)) {
                    return new LL4(new C45023LKr(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_INVALID_STATE_ERROR", type3)) {
                    return new LL4(new LFc(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NAMESPACE_ERROR", type3)) {
                    return new LL4(new C45024LKs(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NETWORK_ERROR", type3)) {
                    return new LL4(new LFd(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR", type3)) {
                    return new LL4(new C45025LKt(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_ALLOWED_ERROR", type3)) {
                    return new LL4(new C44975LFe(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_FOUND_ERROR", type3)) {
                    return new LL4(new C45026LKu(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_READABLE_ERROR", type3)) {
                    return new LL4(new LFY(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_NOT_SUPPORTED_ERROR", type3)) {
                    return new LL4(new LFf(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_OPERATION_ERROR", type3)) {
                    return new LL4(new C45027LKv(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_OPT_OUT_ERROR", type3)) {
                    return new LL4(new C45028LKw(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR", type3)) {
                    return new LL4(new C45029LKx(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_READ_ONLY_ERROR", type3)) {
                    return new LL4(new C45030LKy(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_SECURITY_ERROR", type3)) {
                    return new LL4(new LFg(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_SYNTAX_ERROR", type3)) {
                    return new LL4(new C45031LKz(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_TIMEOUT_ERROR", type3)) {
                    return new LL4(new LFh(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR", type3)) {
                    return new LL4(new LL0(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_UNKNOWN_ERROR", type3)) {
                    return new LL4(new LFZ(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_VERSION_ERROR", type3)) {
                    return new LL4(new LL1(), message);
                }
                if (A05("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/", "androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR", type3)) {
                    return new LL4(new LL2(), message);
                }
                throw new MM2();
            } catch (MM2 unused) {
                return new C45016LKk(type3, message);
            }
        } catch (MM2 unused2) {
            return new C45016LKk(type3, message);
        }
    }

    public static boolean A05(String str, String str2, String str3) {
        return str3.equals(AbstractC10760Rg.A0Z(str, str2));
    }

    @Override // p000X.OYZ
    public boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.A00 != null;
    }

    @Override // p000X.OYZ
    public void onClearCredential(MMN mmn, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws Throwable {
        C56252Rz4 c56252Rz4 = new C56252Rz4(interfaceC50497OVo, 23);
        CredentialManager credentialManager = this.A00;
        if (credentialManager == null) {
            c56252Rz4.invoke();
        } else {
            credentialManager.clearCredentialState(new ClearCredentialStateRequest(C18N.A0G()), cancellationSignal, executor, new C48754NRl(interfaceC50497OVo));
        }
    }

    @Override // p000X.OYZ
    public void onCreateCredential(Context context, MTF mtf, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws Throwable {
        int i;
        C56252Rz4 c56252Rz4 = new C56252Rz4(interfaceC50497OVo, 24);
        CredentialManager credentialManager = this.A00;
        if (credentialManager == null) {
            c56252Rz4.invoke();
            return;
        }
        C48757NRp c48757NRp = new C48757NRp(mtf, interfaceC50497OVo, this);
        String str = mtf.A03;
        Bundle bundle = mtf.A01;
        C46822MRm c46822MRm = mtf.A02;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", c46822MRm.A01);
        CharSequence charSequence = c46822MRm.A00;
        if (!TextUtils.isEmpty(charSequence)) {
            bundleA0G.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", charSequence);
        }
        String str2 = c46822MRm.A02;
        if (!TextUtils.isEmpty(str2)) {
            bundleA0G.putString("androidx.credentials.BUNDLE_KEY_DEFAULT_PROVIDER", str2);
        }
        if (mtf instanceof LKK) {
            i = C01903.ic_password;
        } else {
            boolean z = mtf instanceof LKJ;
            i = C01903.ic_other_sign_in;
            if (z) {
                i = C01903.ic_passkey;
            }
        }
        bundleA0G.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, i));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundleA0G);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder(str, bundle, mtf.A00).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        C24750yX.A0C(alwaysSendAppInfoToProvider);
        CreateCredentialRequest createCredentialRequestBuild = alwaysSendAppInfoToProvider.build();
        C24750yX.A0C(createCredentialRequestBuild);
        credentialManager.createCredential(context, createCredentialRequestBuild, cancellationSignal, executor, c48757NRp);
    }

    @Override // p000X.OYZ
    public void onGetCredential(Context context, C48240Mxh c48240Mxh, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws Throwable {
        C56252Rz4 c56252Rz4 = new C56252Rz4(interfaceC50497OVo, 25);
        CredentialManager credentialManager = this.A00;
        if (credentialManager == null) {
            c56252Rz4.invoke();
            return;
        }
        NRm nRm = new NRm(interfaceC50497OVo, this);
        PrepareGetCredentialResponse.PendingGetCredentialHandle pendingGetCredentialHandleA00 = c48240Mxh.A00();
        C24750yX.A0F(pendingGetCredentialHandleA00);
        credentialManager.getCredential(context, pendingGetCredentialHandleA00, cancellationSignal, executor, nRm);
    }

    @Override // p000X.OYZ
    public void onPrepareCredential(LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws Throwable {
        C56252Rz4 c56252Rz4 = new C56252Rz4(interfaceC50497OVo, 27);
        CredentialManager credentialManager = this.A00;
        if (credentialManager == null) {
            c56252Rz4.invoke();
        } else {
            credentialManager.prepareGetCredential(A00(leu), cancellationSignal, executor, new C48755NRn(interfaceC50497OVo, this));
        }
    }

    @Override // p000X.OYZ
    public void onGetCredential(Context context, LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) throws Throwable {
        C56252Rz4 c56252Rz4 = new C56252Rz4(interfaceC50497OVo, 26);
        CredentialManager credentialManager = this.A00;
        if (credentialManager == null) {
            c56252Rz4.invoke();
        } else {
            credentialManager.getCredential(context, A00(leu), cancellationSignal, executor, new LFi(interfaceC50497OVo, this));
        }
    }
}
