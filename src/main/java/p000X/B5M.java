package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;

/* loaded from: classes6.dex */
public final class B5M extends C62082rd implements C0LR {
    public static final C27411Cua A07 = new C27411Cua();
    public static final String __redex_internal_original_name = "PromptResponsesFragment";
    public FbUserSession A00;
    public LithoView A01;
    public PromptArgs A02;
    public CYZ A03;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A05 = AbstractC22354AkF.A0I();
    public final C273418w A04 = C273518x.A00(68618);

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -669006345);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A01 = AbstractC22360AkL.A0Q(this);
        this.A00 = C18P.A0L(this);
        this.A03 = (CYZ) AbstractC22356AkH.A0l(this, 82388);
        LithoView lithoView = this.A01;
        C24750yX.A0K(lithoView, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        C0DX.A08(-611962008, iA05);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-852780095);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(-316588912, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x012b  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        ThreadKey threadKeyA07;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        String string = bundle2 != null ? bundle2.getString("prompt_title") : null;
        Bundle bundle3 = this.mArguments;
        long j = bundle3 != null ? bundle3.getLong("prompt_expiration_in_ms") : 0L;
        Bundle bundle4 = this.mArguments;
        String string2 = bundle4 != null ? bundle4.getString("prompt_id") : null;
        Bundle bundle5 = this.mArguments;
        if (bundle5 != null) {
            long j2 = bundle5.getLong("thread_id");
            threadKeyA07 = Long.valueOf(j2) != null ? ThreadKey.A07(j2) : null;
        }
        Bundle bundle6 = this.mArguments;
        boolean z = bundle6 != null ? bundle6.getBoolean("is_viewer_creator") : false;
        Bundle bundle7 = this.mArguments;
        String string3 = bundle7 != null ? bundle7.getString("message_id") : null;
        Bundle bundle8 = this.mArguments;
        boolean z2 = bundle8 != null ? bundle8.getBoolean("is_viewer_acting_as_page") : false;
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0 || threadKeyA07 == null) {
            return;
        }
        this.A02 = new PromptArgs(threadKeyA07, string, string2, string3, j, z, z2);
        CYZ cyz = this.A03;
        String str = "presenter";
        if (cyz != null) {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                Context contextRequireContext = requireContext();
                PromptArgs promptArgs = this.A02;
                if (promptArgs == null) {
                    str = "promptArgs";
                } else {
                    cyz.A06 = promptArgs;
                    C22G c22gA0G = AbstractC22357AkI.A0G(cyz.A03);
                    MutableLiveData mutableLiveData = cyz.A02;
                    c22gA0G.A00(mutableLiveData, AnonymousClass001.A0w());
                    C22G c22gA0G2 = AbstractC22357AkI.A0G(cyz.A03);
                    MutableLiveData mutableLiveData2 = cyz.A01;
                    c22gA0G2.A00(mutableLiveData2, false);
                    String str2 = promptArgs.A03;
                    CTg cTg = (CTg) C273418w.A0D(cyz.A04);
                    C24750yX.A0G(str2, 2);
                    LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(Transformations.map(AbstractC26594CgJ.A00(contextRequireContext, fbUserSession, C273418w.A0E(cTg.A02), new C29103DnC(str2, 4), E34.A00), E35.A00));
                    C30002E4r c30002E4r = new C30002E4r(5, cyz, promptArgs, fbUserSession);
                    C18O.A1K(mutableLiveData, 0, mutableLiveData2);
                    MediatorLiveData mediatorLiveData = new MediatorLiveData();
                    C22534AnD c22534AnD = new C22534AnD(30, c30002E4r, mutableLiveData, mutableLiveData2, liveDataDistinctUntilChanged, mediatorLiveData);
                    DGL.A01(mutableLiveData, mediatorLiveData, new C187238rR(c22534AnD, 48), 123);
                    DGL.A01(mutableLiveData2, mediatorLiveData, new C187238rR(c22534AnD, 49), 123);
                    DGL.A01(liveDataDistinctUntilChanged, mediatorLiveData, new C187118rD(c22534AnD, 0), 123);
                    cyz.A00 = mediatorLiveData;
                    CYZ cyz2 = this.A03;
                    if (cyz2 != null) {
                        LiveData liveData = cyz2.A00;
                        if (liveData != null) {
                            DGL.A00(this, liveData, C22404Al4.A0B(this, 32), 101);
                            return;
                        }
                        str = "viewerState";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
