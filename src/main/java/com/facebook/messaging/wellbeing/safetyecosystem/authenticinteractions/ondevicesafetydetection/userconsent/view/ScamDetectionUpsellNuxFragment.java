package com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.userconsent.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.nux.MigNuxFullScreenSlidingSheet;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BSR;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C118595iC;
import p000X.C142886mD;
import p000X.C168547uP;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C29T;
import p000X.C29V;
import p000X.C2KN;
import p000X.C34417GQj;
import p000X.C36209HJl;
import p000X.C41681s6;
import p000X.CAX;
import p000X.CO9;
import p000X.EnumC34131dQ;
import p000X.FOB;
import p000X.ViewOnClickListenerC34508Gag;
import p000X.ViewOnClickListenerC34509Gah;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ScamDetectionUpsellNuxFragment extends MigNuxFullScreenSlidingSheet {
    public FbUserSession A00;
    public ThreadKey A01;
    public C34417GQj A02;
    public String A03;
    public boolean A04;
    public final C0K4 A05 = AnonymousClass016.A00(C0RG.A0C, C36209HJl.A00);

    @Override // com.facebook.mig.nux.MigNuxFullScreenSlidingSheet
    public BW5 A1S(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        String strA0P = c41681s6.A0P(2132032612);
        String strA0P2 = c41681s6.A0P(2132032611);
        CAX cax = new CAX(CO9.A0d, 1.4395604f, false);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3u;
        String strA0P3 = c41681s6.A0P(2132032616);
        String strA0P4 = c41681s6.A0P(2132032615);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA1H = AbstractC16250gj.A1H(new BSR(enumC34131dQ, c29v, c29t, strA0P3, strA0P4, null), new BSR(EnumC34131dQ.A4n, c29v, c29t, c41681s6.A0P(2132032620), c41681s6.A0P(2132032619), null), new BSR(EnumC34131dQ.A6p, c29v, c29t, c41681s6.A0P(2132032614), c41681s6.A0P(2132032613), null));
        String strA0P5 = c41681s6.A0P(2132032617);
        return new BW5(new BT7(ViewOnClickListenerC34509Gah.A00(this, 13), new ViewOnClickListenerC34508Gag(c41681s6, this, 54), strA0P5, c41681s6.A0P(2132032618)), cax, strA0P2, c41681s6.A0P(2132032605), strA0P, listA1H, true, true);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ThreadKey threadKeyA0T;
        String string;
        int iA02 = C0DX.A02(-164647929);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (threadKeyA0T = AbstractC22355AkG.A0T(bundle2)) == null) {
            IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("ThreadKey is required");
            C0DX.A08(-1471416593, iA02);
            throw illegalArgumentExceptionA0L;
        }
        this.A01 = threadKeyA0T;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (string = bundle3.getString("other_user_id")) == null) {
            string = "";
        }
        this.A03 = string;
        C118595iC c118595iC = C34417GQj.A01;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C34417GQj c34417GQj = new C34417GQj();
        c34417GQj.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c34417GQj;
        C0DX.A08(134210552, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        int iA02 = C0DX.A02(547009687);
        Context context = getContext();
        String str = "threadKey";
        if (context == null) {
            if (!this.A04) {
            }
            super.onDestroy();
            C0DX.A08(-1729653317, iA02);
            return;
        }
        C142886mD c142886mD = (C142886mD) AbstractC272018e.A07(context, 66215);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            ThreadKey threadKey = this.A01;
            if (threadKey != null) {
                c142886mD.A06(fbUserSession, threadKey);
                if (!this.A04) {
                    C34417GQj c34417GQj = this.A02;
                    if (c34417GQj == null) {
                        str = "scamDetectionLogger";
                    } else {
                        FOB fob = FOB.SCAM_DETECTION_ON_PAGE;
                        ThreadKey threadKey2 = this.A01;
                        if (threadKey2 != null) {
                            c34417GQj.A03(fob, threadKey2);
                        }
                    }
                }
                super.onDestroy();
                C0DX.A08(-1729653317, iA02);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(-659053613);
        super.onResume();
        C168547uP c168547uP = (C168547uP) this.A05.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            ThreadKey threadKey = this.A01;
            str = "threadKey";
            if (threadKey != null) {
                if (!c168547uP.A03(fbUserSession, threadKey, false)) {
                    C34417GQj c34417GQj = this.A02;
                    if (c34417GQj == null) {
                        str = "scamDetectionLogger";
                    } else {
                        FOB fob = FOB.SCAM_DETECTION_ON_PAGE;
                        ThreadKey threadKey2 = this.A01;
                        if (threadKey2 != null) {
                            c34417GQj.A03(fob, threadKey2);
                            A0z();
                        }
                    }
                }
                C0DX.A08(-673646330, iA02);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.nux.MigNuxFullScreenSlidingSheet, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C168547uP c168547uP = (C168547uP) this.A05.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            c168547uP.A02(fbUserSession, C0RG.A0C);
            C34417GQj c34417GQj = this.A02;
            if (c34417GQj == null) {
                str = "scamDetectionLogger";
            } else {
                C2KN c2kn = C2KN.A0W;
                FOB fob = FOB.SCAM_DETECTION_ON_PAGE;
                ThreadKey threadKey = this.A01;
                if (threadKey != null) {
                    c34417GQj.A02(fob, c2kn, threadKey);
                    return;
                }
                str = "threadKey";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
