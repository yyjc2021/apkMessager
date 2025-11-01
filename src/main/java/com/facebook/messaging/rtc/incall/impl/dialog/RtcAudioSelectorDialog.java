package com.facebook.messaging.rtc.incall.impl.dialog;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rsys.call.gen.CallModel;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.AbstractC79973nY;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0DX;
import p000X.C174148Bf;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C190518y8;
import p000X.C195729Kt;
import p000X.C1C7;
import p000X.C1GB;
import p000X.C21054A0g;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27288Cs2;
import p000X.C40601pw;
import p000X.C41681s6;
import p000X.C4JB;
import p000X.C80113nm;
import p000X.C8BY;
import p000X.C8C9;
import p000X.C8R2;
import p000X.C9U0;
import p000X.InterfaceC186898qn;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class RtcAudioSelectorDialog extends MigBottomSheetDialogFragment {
    public final C4JB A00 = new C190518y8(this, 2);

    @Override // p000X.C4C1
    public void A19() {
        FbUserSession fbUserSession = this.fbUserSession;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        ((C40601pw) C1C7.A05(fbUserSession, 68132)).A03(this.A00);
    }

    @Override // p000X.C4C1
    public void A1A() {
        FbUserSession fbUserSession = this.fbUserSession;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        ((C40601pw) C1C7.A05(fbUserSession, 68132)).A02(this.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087 A[PHI: r3
      0x0087: PHI (r3v3 X.0kr) = (r3v8 X.0kr), (r3v9 X.0kr) binds: [B:5:0x0021, B:27:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A1c(C41681s6 c41681s6) {
        C8C9 c8c9;
        C8C9 c8c9AhZ;
        C17700kr c17700kr;
        CallModel callModelA0i;
        C174148Bf c174148Bf = (C174148Bf) C272118f.A01(66853);
        C03G c03g = new C03G();
        C17700kr c17700kr2 = C17700kr.A00;
        if (c174148Bf.A01()) {
            C9U0 c9u0 = (C9U0) AbstractC272018e.A05(66759);
            C17700kr c17700kr3 = c17700kr2;
            if (c9u0 != null) {
                C8C9 c8c9A00 = InterfaceC186898qn.A00(c9u0);
                ?? A0t = AnonymousClass001.A0t();
                C80113nm c80113nmA00 = AbstractC79973nY.A00();
                if (c80113nmA00 != null && (callModelA0i = AbstractC165637oT.A0i(c80113nmA00)) != null) {
                    if (c9u0.A02.A00.BY6()) {
                        C8C9 c8c92 = C8C9.A04;
                        C21054A0g.A00(c8c92, A0t, C18O.A1W(c8c9A00, c8c92));
                    }
                    InterfaceC186898qn interfaceC186898qn = c9u0.A02.A00;
                    if (interfaceC186898qn.BWb() && !C8R2.A0C(callModelA0i) && !C8R2.A0H(callModelA0i)) {
                        C8C9 c8c93 = C8C9.A03;
                        C21054A0g.A00(c8c93, A0t, C18O.A1W(c8c9A00, c8c93));
                    }
                    C8C9 c8c94 = C8C9.A05;
                    C21054A0g.A00(c8c94, A0t, C18O.A1W(c8c9A00, c8c94));
                    if (interfaceC186898qn.BVh()) {
                        C8C9 c8c95 = C8C9.A02;
                        C21054A0g.A00(c8c95, A0t, c8c9A00 == c8c95);
                    }
                }
                c8c9AhZ = InterfaceC186898qn.A00(c9u0);
                c17700kr = A0t;
                c17700kr3 = A0t;
                if (c8c9AhZ == null) {
                    c8c9AhZ = C8C9.A03;
                    c17700kr = c17700kr3;
                }
            }
        } else {
            FbUserSession fbUserSession = this.fbUserSession;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC186898qn interfaceC186898qnA0Y = ((C8BY) C1C7.A05(fbUserSession, 66419)).A0Y();
            c03g.element = interfaceC186898qnA0Y;
            C8C9 c8c9AhZ2 = interfaceC186898qnA0Y.AhZ();
            ?? A0t2 = AnonymousClass001.A0t();
            if (interfaceC186898qnA0Y.BY6()) {
                c8c9 = C8C9.A04;
            } else {
                if (interfaceC186898qnA0Y.BWb()) {
                    C80113nm c80113nmA002 = AbstractC79973nY.A00();
                    if (!C8R2.A0M(c80113nmA002 != null ? AbstractC165637oT.A0i(c80113nmA002) : null, true)) {
                        c8c9 = C8C9.A03;
                    }
                }
                C8C9 c8c96 = C8C9.A05;
                C21054A0g.A00(c8c96, A0t2, C18O.A1W(c8c9AhZ2, c8c96));
                if (interfaceC186898qnA0Y.BVh()) {
                    C8C9 c8c97 = C8C9.A02;
                    C21054A0g.A00(c8c97, A0t2, c8c9AhZ2 == c8c97);
                }
                c8c9AhZ = ((InterfaceC186898qn) c03g.element).AhZ();
                c17700kr = A0t2;
            }
            C21054A0g.A00(c8c9, A0t2, C18O.A1W(c8c9AhZ2, c8c9));
            C8C9 c8c962 = C8C9.A05;
            C21054A0g.A00(c8c962, A0t2, C18O.A1W(c8c9AhZ2, c8c962));
            if (interfaceC186898qnA0Y.BVh()) {
            }
            c8c9AhZ = ((InterfaceC186898qn) c03g.element).AhZ();
            c17700kr = A0t2;
        }
        FbUserSession fbUserSession2 = this.fbUserSession;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MigColorScheme migColorSchemeA1U = A1U();
        C27288Cs2 c27288Cs2 = new C27288Cs2(c174148Bf, this, c8c9AhZ, c03g);
        C24750yX.A0G(migColorSchemeA1U, 3);
        C195729Kt c195729Kt = new C195729Kt();
        c195729Kt.A00 = fbUserSession2;
        c195729Kt.A03 = c17700kr;
        c195729Kt.A02 = migColorSchemeA1U;
        c195729Kt.A01 = c27288Cs2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195729Kt;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1237964097);
        super.onCreate(bundle);
        this.overrideColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66204);
        C0DX.A08(-183434501, iA02);
    }
}
