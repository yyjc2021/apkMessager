package com.facebook.messaging.storagemanagement.mediamanager.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1071551n;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C22386Akm;
import p000X.C24426Bfb;
import p000X.C24750yX;
import p000X.C27012CnO;
import p000X.C272118f;
import p000X.C27606CyT;
import p000X.D9E;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class FullScreenMediaViewFragment extends FullScreenDialogFragment {
    public Activity A00;
    public FbUserSession A01;
    public C27606CyT A02;
    public MediaItem A03;
    public D9E A04;
    public MigColorScheme A05;
    public LithoView A06;
    public final C0K4 A07 = AnonymousClass016.A00(C0RG.A0C, new C22386Akm(this, 1));

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-20257903);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        this.A05 = AbstractC93754aD.A0Y(requireContext());
        this.A03 = (MediaItem) requireArguments().getParcelable("media_item_key");
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A04 = (D9E) C1C7.A05(fbUserSession, 82455);
        this.A02 = (C27606CyT) C272118f.A01(82306);
        C0DX.A08(1906393330, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-1748687465);
        Context contextRequireContext = requireContext();
        MediaItem mediaItem = this.A03;
        C24426Bfb c24426Bfb = null;
        if (mediaItem != null) {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = this.A05;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C27012CnO c27012CnO = (C27012CnO) this.A07.getValue();
                    C24750yX.A0G(c27012CnO, 4);
                    c24426Bfb = new C24426Bfb();
                    c24426Bfb.A00 = fbUserSession;
                    c24426Bfb.A03 = migColorScheme;
                    c24426Bfb.A02 = mediaItem;
                    c24426Bfb.A01 = c27012CnO;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        LithoView lithoViewA00 = LithoView.A00(contextRequireContext, this, c24426Bfb, new C1071551n(this));
        this.A06 = lithoViewA00;
        C0DX.A08(642822441, iA02);
        return lithoViewA00;
    }
}
