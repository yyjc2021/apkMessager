package com.facebook.messaging.sharedalbum.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0LR;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C22540AnK;
import p000X.C22605AoO;
import p000X.C22928Au0;
import p000X.C24750yX;
import p000X.C24796BlZ;
import p000X.C26999CnB;
import p000X.C273318u;
import p000X.C273418w;
import p000X.Cy5;
import p000X.DGL;
import p000X.DialogC36869Hee;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class SharedAlbumBottomSheetFragment extends MigBottomSheetDialogFragment implements C0LR {
    public Parcelable A00;
    public ThreadKey A01;
    public Cy5 A02;
    public SharedAlbumsViewState A03;
    public Integer A04;
    public String A06;
    public String A07;
    public String A08;
    public final C273418w A0C = AbstractC165607oQ.A0J();
    public final C273418w A0D = AbstractC22354AkF.A0N();
    public final C273418w A0E = AbstractC22354AkF.A0V(this);
    public final C273418w A0B = C273318u.A02(this, 81979);
    public final C273418w A0A = C273318u.A00(164118);
    public final C273418w A09 = C273318u.A00(83174);
    public final C273418w A0F = C273318u.A02(this, 101088);
    public final C0K4 A0H = C22605AoO.A00(C0RG.A0C, this, 14);
    public String A05 = "";
    public final Function0 A0I = C22605AoO.A01(this, 15);
    public final C26999CnB A0G = new C26999CnB(this);
    public final C22928Au0 A0J = new C22928Au0(this, 4);

    public static final C24796BlZ A06(SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment, SharedAlbumsViewState sharedAlbumsViewState, Integer num) {
        String str;
        sharedAlbumBottomSheetFragment.A1V().A0G(sharedAlbumBottomSheetFragment.A0J);
        FbUserSession fbUserSession = sharedAlbumBottomSheetFragment.fbUserSession;
        ThreadKey threadKey = sharedAlbumBottomSheetFragment.A01;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(sharedAlbumBottomSheetFragment.A0E);
        Parcelable parcelable = sharedAlbumBottomSheetFragment.A00;
        String str2 = sharedAlbumBottomSheetFragment.A08;
        if (str2 == null) {
            str = "id";
        } else {
            String str3 = sharedAlbumBottomSheetFragment.A06;
            if (str3 != null) {
                String str4 = sharedAlbumBottomSheetFragment.A05;
                C26999CnB c26999CnB = sharedAlbumBottomSheetFragment.A0G;
                C18P.A1J(fbUserSession, migColorSchemeA0o);
                AbstractC22360AkL.A1Q(str4, c26999CnB);
                C24796BlZ c24796BlZ = new C24796BlZ();
                c24796BlZ.A01 = fbUserSession;
                c24796BlZ.A02 = threadKey;
                c24796BlZ.A05 = migColorSchemeA0o;
                c24796BlZ.A00 = parcelable;
                c24796BlZ.A09 = str2;
                c24796BlZ.A08 = str3;
                c24796BlZ.A07 = str4;
                c24796BlZ.A03 = c26999CnB;
                c24796BlZ.A04 = sharedAlbumsViewState;
                c24796BlZ.A06 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24796BlZ;
            }
            str = "creatorName";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-126156374);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        C0M4 c0m4 = this.A0D.A00;
        String strA0z = ((User) c0m4.get()).A0a.firstName;
        if (strA0z == null) {
            strA0z = AbstractC22353AkE.A0z((User) c0m4.get());
            C24750yX.A0C(strA0z);
        }
        this.A06 = strA0z;
        this.A05 = (String) this.A0H.getValue();
        this.A00 = bundleRequireArguments.getParcelable("extra_data");
        String string = bundleRequireArguments.getString("id");
        if (string != null) {
            this.A08 = string;
            Parcelable parcelable = bundleRequireArguments.getParcelable("thread_key");
            if (parcelable != null) {
                this.A01 = (ThreadKey) parcelable;
                String string2 = bundleRequireArguments.getString("entry_point");
                if (string2 != null) {
                    this.A07 = string2;
                    C273418w.A0G(this.A0A);
                    Context contextRequireContext = requireContext();
                    ThreadKey threadKey = this.A01;
                    if (threadKey != null) {
                        Cy5 cy5 = new Cy5(contextRequireContext, threadKey);
                        this.A02 = cy5;
                        cy5.A01();
                        Cy5 cy52 = this.A02;
                        if (cy52 == null) {
                            C24750yX.A0O("presenter");
                            throw C0RU.createAndThrow();
                        }
                        DGL.A00(this, cy52.A00, C22540AnK.A01(this, 21), 102);
                        C0DX.A08(-1085985883, iA02);
                        return;
                    }
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 151249813;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 402351508;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1262540072;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1140524513;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(340970730);
        super.onDestroyView();
        Cy5 cy5 = this.A02;
        if (cy5 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        cy5.A00();
        this.A03 = null;
        this.A04 = null;
        C0DX.A08(1936001956, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        Cy5 cy5 = this.A02;
        if (cy5 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        cy5.A00();
        this.A03 = null;
        this.A04 = null;
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialog = this.mDialog;
        if (dialog instanceof DialogC36869Hee) {
            C24750yX.A0K(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            ((DialogC36869Hee) dialog).A07 = true;
            Dialog dialog2 = this.mDialog;
            C24750yX.A0K(dialog2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            dialog2.setCancelable(true);
        }
    }
}
