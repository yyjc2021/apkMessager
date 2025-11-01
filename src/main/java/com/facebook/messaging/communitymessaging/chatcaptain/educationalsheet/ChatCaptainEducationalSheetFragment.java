package com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BTQ;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C22724AqU;
import p000X.C23116AxS;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29961E3c;
import p000X.C29971E3m;
import p000X.CL8;
import p000X.CTE;
import p000X.DGL;
import p000X.HTL;

/* loaded from: classes6.dex */
public final class ChatCaptainEducationalSheetFragment extends MigBottomSheetDialogFragment {
    public int A00;
    public ChatCaptainEducationSheetParams A01;

    @Override // p000X.C4C1
    public void A17() {
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        ChatCaptainEducationSheetParams chatCaptainEducationSheetParams = this.A01;
        if (chatCaptainEducationSheetParams == null) {
            C24750yX.A0O("params");
            throw C0RU.createAndThrow();
        }
        c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(chatCaptainEducationSheetParams.A01), String.valueOf(chatCaptainEducationSheetParams.A00), C18O.A0g(chatCaptainEducationSheetParams.A02), null, "chat_host_bottom_sheet_badge", "thread_view", "render_chat_host_bottom_sheet_badge", "thread_view", null, null));
    }

    @Override // p000X.C4C1
    public void A1C() {
        int i = Build.VERSION.SDK_INT;
        Bundle bundleRequireArguments = requireArguments();
        ChatCaptainEducationSheetParams chatCaptainEducationSheetParams = (ChatCaptainEducationSheetParams) (i >= 33 ? bundleRequireArguments.getParcelable("arg_params", ChatCaptainEducationSheetParams.class) : bundleRequireArguments.getParcelable("arg_params"));
        if (chatCaptainEducationSheetParams == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = chatCaptainEducationSheetParams;
        CTE cte = (CTE) AbstractC165617oR.A0l(this, 82560);
        ChatCaptainEducationSheetParams chatCaptainEducationSheetParams2 = this.A01;
        if (chatCaptainEducationSheetParams2 == null) {
            C24750yX.A0O("params");
            throw C0RU.createAndThrow();
        }
        long j = chatCaptainEducationSheetParams2.A00;
        ThreadKey threadKey = chatCaptainEducationSheetParams2.A02;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        FbUserSession fbUserSession = this.fbUserSession;
        C18P.A1J(threadKey, fbUserSession);
        C23116AxS c23116AxSA0N = ((HTL) C273418w.A0D(cte.A02)).A0N((Context) AbstractC93744aC.A0f(cte.A00, 66026), fbUserSession, j);
        c23116AxSA0N.A03(new BTQ(threadKey, C24750yX.A07(CL8.A04), 4), null, null, CommunityMemberListSource.A0M.value, false);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        DGL.A00(viewLifecycleOwner, c23116AxSA0N, new C29971E3m(38, mutableLiveDataA0A, cte), 14);
        c23116AxSA0N.A02();
        DGL.A00(getViewLifecycleOwner(), mutableLiveDataA0A, C29961E3c.A00(this, 44), 15);
    }
}
