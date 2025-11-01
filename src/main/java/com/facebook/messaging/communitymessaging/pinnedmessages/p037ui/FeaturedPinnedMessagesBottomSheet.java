package com.facebook.messaging.communitymessaging.pinnedmessages.p037ui;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18P;
import p000X.C22724AqU;
import p000X.C27374Ctn;
import p000X.C29969E3k;
import p000X.C34921ew;
import p000X.C58333TAh;
import p000X.DGL;

/* loaded from: classes6.dex */
public final class FeaturedPinnedMessagesBottomSheet extends MigBottomSheetDialogFragment {
    public C22724AqU A00;
    public C58333TAh A01;
    public MigColorScheme A02;
    public boolean A03;
    public final C34921ew A04 = new C34921ew(this, "FeaturedPinnedMessagesBottomSheet ");

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(471750739);
        super.onCreate(bundle);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-371318438, iA02);
            throw illegalStateExceptionA0O;
        }
        AbstractC272018e.A05(83081);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        DGL.A00(this, new C27374Ctn(requireContext(), fbUserSessionA0L, (ThreadKey) parcelableA0B, "ALL").A04, new C29969E3k(11, fbUserSessionA0L, this), 29);
        C0DX.A08(-1437714801, iA02);
    }
}
