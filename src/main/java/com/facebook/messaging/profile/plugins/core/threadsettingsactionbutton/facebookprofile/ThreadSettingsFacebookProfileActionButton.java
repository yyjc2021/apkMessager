package com.facebook.messaging.profile.plugins.core.threadsettingsactionbutton.facebookprofile;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.A1M;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C0X0;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CQ;
import p000X.C1YA;
import p000X.C209469xc;
import p000X.C22583Ao2;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2LD;
import p000X.C2N6;
import p000X.C33868FxH;
import p000X.C34421dv;
import p000X.C34781ei;
import p000X.C5TV;
import p000X.C8VP;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.EnumC34141dR;
import p000X.EnumC81693qi;
import p000X.HRZ;
import p000X.ViewOnClickListenerC34492GaQ;

/* loaded from: classes7.dex */
public final class ThreadSettingsFacebookProfileActionButton {
    public static boolean A08;
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C22583Ao2 A05;
    public final C5TV A06;
    public final Context A07;
    public static final C273418w A0A = ECG.A0H();
    public static final C273418w A09 = AbstractC22354AkF.A0G();

    public ThreadSettingsFacebookProfileActionButton(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A00 = fbUserSession;
        this.A07 = context;
        this.A02 = C273318u.A00(68277);
        this.A01 = C273318u.A01(context, 65790);
        this.A03 = C273318u.A00(98480);
        this.A05 = (C22583Ao2) AbstractC272018e.A05(82505);
        this.A06 = (C5TV) C1C7.A05(fbUserSession, 49281);
        this.A04 = ECG.A0H();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, User user, Capabilities capabilities) {
        boolean z;
        boolean z2;
        AbstractC93754aD.A1K(capabilities, fbUserSession);
        if (C8VP.A00.A00() && capabilities.A00(8)) {
            return A1M.A00.A00(fbUserSession, threadSummary, user, capabilities);
        }
        C1YA c1ya = (C1YA) C272118f.A01(67656);
        User userA0Y = C18P.A0Y();
        if (user != null) {
            C1CQ c1cq = user.A0e;
            if (c1cq != C1CQ.CANNOT_REQUEST) {
                boolean z3 = user.A05 ? false : true;
                C2LD c2ld = user.A0g;
                if (c2ld == C2LD.A05 || c2ld == C2LD.A06) {
                    z = true;
                    boolean zA1W = C18O.A1W(c1cq, C1CQ.ARE_FRIENDS);
                    if (user.A0r.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) && ECH.A0R(A0A).A0A(fbUserSession) && z3 && z && !zA1W) {
                        z2 = true;
                        if (user.A0B()) {
                        }
                        A08 = z2;
                    } else {
                        z2 = false;
                        A08 = z2;
                    }
                } else {
                    z = false;
                    if (c2ld == C2LD.A0F) {
                    }
                    boolean zA1W2 = C18O.A1W(c1cq, C1CQ.ARE_FRIENDS);
                    if (user.A0r.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
                        z2 = false;
                        A08 = z2;
                    }
                }
            }
        }
        C34421dv c34421dvA0E = ECI.A0E();
        if (user == null || userA0Y == null || user.A05 || c1ya.A00() || user.A07 || userA0Y.A1z || user.A1z || c34421dvA0E.A01()) {
            return false;
        }
        if (A08) {
            return true;
        }
        if (capabilities.A00(8)) {
            return !capabilities.A00(243) || ((C34781ei) AbstractC165607oQ.A0I(A09).get()).A1S(capabilities);
        }
        return false;
    }

    public final C209469xc A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, HRZ hrz, User user) {
        boolean zA0Q = C24750yX.A0Q(0, context, c0x0);
        AbstractC22361AkM.A0y(2, threadKey, hrz, fbUserSession);
        if (A08) {
            this.A05.A04(EnumC81693qi.A1Q, C2KN.A0X, C2KO.A1E, zA0Q);
        }
        ViewOnClickListenerC34492GaQ viewOnClickListenerC34492GaQ = new ViewOnClickListenerC34492GaQ(0, context, fbUserSession, hrz, user, threadKey, this, c0x0);
        EnumC34141dR enumC34141dR = ((C33868FxH) C273418w.A0D(this.A03)).A00;
        C2N6.A07(enumC34141dR, "migButtonIconName");
        return new C209469xc(null, viewOnClickListenerC34492GaQ, enumC34141dR, 2132034388, 2132034388, zA0Q, false, false);
    }
}
