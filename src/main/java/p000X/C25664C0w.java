package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.io.Serializable;

/* renamed from: X.C0w, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25664C0w extends B4N implements InterfaceC44573Kyt, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "EventExtensionFragment";
    public View A00;
    public Pi7 A01;
    public InterfaceC44599KzJ A02;
    public ThreadKey A03;
    public Integer A04;
    public FbUserSession A05;
    public final C34921ew A06 = new C34921ew(this, __redex_internal_original_name);
    public final boolean A08 = true;
    public final E9J A07 = new DL6(this);

    @Override // p000X.B4N, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        this.A05 = C18P.A0L(this);
        Parcelable parcelable = requireArguments().getParcelable("arg_thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = (ThreadKey) parcelable;
        String string = requireArguments().getString("arg_event_thread_type");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A04 = AbstractC26402Cct.A00(string);
        C27791Ba.A02(requireContext(), 82561);
        Serializable serializable = requireArguments().getSerializable("arg_creation_entrypoint");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.crossapp.graphql.facebook.enums.GraphQLEventCreationEntryPoint");
        Pi7 pi7 = (Pi7) serializable;
        this.A01 = pi7;
        if (this.A05 == null) {
            str = "fbUserSession";
        } else {
            long j = super.A00;
            if (pi7 != null) {
                D07.A00(pi7 == Pi7.A01 ? CO8.A0c : CO8.A0m, j);
                return;
            }
            str = "eventCreationEntrypoint";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Boa() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Bob() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public boolean Bqr() {
        View view = this.A00;
        if (view == null) {
            C24750yX.A0O("containerView");
            throw C0RU.createAndThrow();
        }
        AbstractC1072652a.A01(view);
        String str = super.A04;
        if (C24750yX.areEqual(str, "location")) {
            A1Z("create_event");
            return true;
        }
        if (!C24750yX.areEqual(str, "external_link")) {
            return false;
        }
        A1Z("location");
        return true;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void BrT() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void CcE() {
        Bqr();
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A02 = interfaceC44599KzJ;
    }

    @Override // p000X.B4N, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        boolean z = !C24750yX.areEqual(super.A04, "create_event");
        InterfaceC44599KzJ interfaceC44599KzJ = this.A02;
        if (interfaceC44599KzJ != null) {
            interfaceC44599KzJ.D5u(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-203100352);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(B4N.A09);
        this.A00 = frameLayoutA0K;
        C0DX.A08(-34455700, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.B4N, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKey = this.A03;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            bundle.putParcelable("arg_thread_key", threadKey);
            Integer num = this.A04;
            if (num != null) {
                bundle.putString("arg_event_thread_type", 1 - num.intValue() != 0 ? "PUBLIC_CHATS" : "COMMUNITY_MESSAGING");
                return;
            }
            str = "eventThreadType";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.B4N, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            ThreadKey threadKeyA0a = AbstractC22352AkD.A0a(bundle, "arg_thread_key");
            if (threadKeyA0a != null) {
                this.A03 = threadKeyA0a;
            }
            String string = bundle.getString("arg_event_thread_type");
            if (string != null) {
                this.A04 = AbstractC26402Cct.A00(string);
            }
        }
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        AbstractC29061Hl.A06(fbUserSessionA0L, 115343);
        ThreadKey threadKey = this.A03;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(fbUserSessionA0L, 0), AbstractC93724aA.A00(164));
        if (c62112rgA0A.isSampled()) {
            C152787Cp c152787Cp = new C152787Cp();
            c152787Cp.A07("id", C18O.A0g(threadKey));
            c152787Cp.A07("key", threadKey.toString());
            AbstractC22352AkD.A1A(EnumC77263iL.A07, c152787Cp);
            c62112rgA0A.A5q(C72M.A04, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
            c62112rgA0A.A7h(c152787Cp, "thread");
            C62112rg.A07(c62112rgA0A, "stage", 14);
            c62112rgA0A.Beo();
        }
    }
}
