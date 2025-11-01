package com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC18130li;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C03H;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0GM;
import p000X.C0RU;
import p000X.C118965iu;
import p000X.C18N;
import p000X.C18P;
import p000X.C1DO;
import p000X.C1GB;
import p000X.C24292BdR;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2N6;
import p000X.C34361GJw;
import p000X.C36188HIk;
import p000X.C41681s6;
import p000X.CYT;
import p000X.EnumC134146Rn;
import p000X.FFt;
import p000X.G1H;
import p000X.GAJ;
import p000X.GQJ;
import p000X.HIq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GroupThreadLimitWarningBottomSheetFragment extends MigBottomSheetDialogFragment {
    public int A00 = 8;
    public EnumC134146Rn A01;
    public ThreadSummary A02;
    public GAJ A03;
    public GQJ A04;
    public CYT A05;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        MigColorScheme migColorSchemeA1U = A1U();
        CYT cyt = this.A05;
        if (cyt == null) {
            C24750yX.A0O("model");
            throw C0RU.createAndThrow();
        }
        C36188HIk c36188HIk = new C36188HIk(this, 3);
        C24750yX.A0G(migColorSchemeA1U, 1);
        C24292BdR c24292BdR = new C24292BdR();
        c24292BdR.A01 = migColorSchemeA1U;
        c24292BdR.A00 = cyt;
        c24292BdR.A02 = c36188HIk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24292BdR;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Object parcelable;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        ThreadSummary threadSummary;
        CharSequence charSequenceA00;
        int iOrdinal;
        String string;
        int i2;
        int iA02 = C0DX.A02(1824615590);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        this.A00 = bundleRequireArguments.getInt("thread_warning_entry_point");
        if (Build.VERSION.SDK_INT < 33) {
            parcelable = bundleRequireArguments.getParcelable("thread_summary");
            if (parcelable == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -685866281;
                C0DX.A08(i, iA02);
                throw illegalStateExceptionA0P;
            }
            this.A02 = (ThreadSummary) parcelable;
            C118965iu c118965iu = (C118965iu) AbstractC272018e.A05(131613);
            G1H g1h = (G1H) AbstractC272018e.A05(100616);
            threadSummary = this.A02;
            if (threadSummary != null) {
            }
            C24750yX.A0O("threadSummary");
            throw C0RU.createAndThrow();
        }
        parcelable = bundleRequireArguments.getParcelable("thread_summary", ThreadSummary.class);
        if (parcelable == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1985531095;
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        this.A02 = (ThreadSummary) parcelable;
        C118965iu c118965iu2 = (C118965iu) AbstractC272018e.A05(131613);
        G1H g1h2 = (G1H) AbstractC272018e.A05(100616);
        threadSummary = this.A02;
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            boolean zA15 = threadKey.A15();
            FbUserSession fbUserSession = this.fbUserSession;
            EnumC134146Rn enumC134146RnA00 = zA15 ? c118965iu2.A00(fbUserSession, threadKey.A01) : c118965iu2.A01(fbUserSession, threadKey.A0w());
            this.A01 = enumC134146RnA00;
            FbUserSession fbUserSession2 = this.fbUserSession;
            MigColorScheme migColorSchemeA1U = A1U();
            HIq hIq = new HIq(this, 3);
            AbstractC93754aD.A1K(fbUserSession2, migColorSchemeA1U);
            Context context = g1h2.A00;
            String string2 = context.getString(2132023419);
            String strA00 = AbstractC22351AkC.A00(686);
            C2N6.A07(string2, strA00);
            if (enumC134146RnA00 != null) {
                switch (enumC134146RnA00.ordinal()) {
                    case 0:
                        i2 = 2132021206;
                        charSequenceA00 = context.getString(i2);
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    default:
                        charSequenceA00 = "";
                        break;
                    case 8:
                    case 9:
                        i2 = 2132021208;
                        charSequenceA00 = context.getString(i2);
                        break;
                    case 10:
                    case 11:
                        i2 = 2132021209;
                        charSequenceA00 = context.getString(i2);
                        break;
                    case 12:
                    case 13:
                        i2 = 2132021207;
                        charSequenceA00 = context.getString(i2);
                        break;
                    case 14:
                    case 15:
                        i2 = 2132021802;
                        charSequenceA00 = context.getString(i2);
                        break;
                    case 16:
                    case 17:
                        i2 = 2132021803;
                        charSequenceA00 = context.getString(i2);
                        break;
                    case 18:
                    case 19:
                        i2 = 2132021801;
                        charSequenceA00 = context.getString(i2);
                        break;
                }
                C24750yX.A0F(charSequenceA00);
                if (enumC134146RnA00 != null && (((iOrdinal = enumC134146RnA00.ordinal()) == 9 || iOrdinal == 11 || iOrdinal == 13 || iOrdinal == 15 || iOrdinal == 17 || iOrdinal == 19) && (string = context.getString(2132023410)) != null && !AbstractC18130li.A0Q(string))) {
                    String strBGU = ((MobileConfigUnsafeContext) C273418w.A09(g1h2.A01)).BGU(C1DO.A0A, 36878010839073645L);
                    String strA0t = C18N.A0t(context, 2132017862);
                    C0DK c0dkA0D = AbstractC22361AkM.A0D(context, charSequenceA00);
                    c0dkA0D.A03(" ");
                    c0dkA0D.A03(string);
                    if (strBGU == null || AbstractC18130li.A0Q(strBGU)) {
                        c0dkA0D.A07("[[link_placeholder]]", strA0t);
                    } else {
                        c0dkA0D.A06(new FFt(migColorSchemeA1U, strA0t, strBGU, hIq), "[[link_placeholder]]", strA0t, 33);
                    }
                    charSequenceA00 = c0dkA0D.A00();
                }
                C2N6.A07(charSequenceA00, "subTitle");
                String string3 = context.getString(2132023420);
                C2N6.A07(string3, "title");
                String string4 = (enumC134146RnA00 == null || !(enumC134146RnA00 == EnumC134146Rn.A03 || enumC134146RnA00.A00())) ? null : context.getString(2132021210);
                CYT cyt = new CYT();
                C2N6.A07(string2, strA00);
                cyt.A01 = string2;
                C2N6.A07(charSequenceA00, "subTitle");
                cyt.A00 = charSequenceA00;
                C2N6.A07(string3, "title");
                cyt.A02 = string3;
                cyt.A03 = string4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A05 = cyt;
                AbstractC272018e.A05(100612);
                FbUserSession fbUserSession3 = this.fbUserSession;
                ThreadSummary threadSummary2 = this.A02;
                if (threadSummary2 != null) {
                    ThreadKey threadKey2 = threadSummary2.A0i;
                    int i3 = this.A00;
                    C18P.A1I(fbUserSession3, threadKey2);
                    GAJ gaj = new GAJ();
                    gaj.A01 = fbUserSession3;
                    gaj.A02 = threadKey2;
                    gaj.A00 = i3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A03 = gaj;
                    C34361GJw c34361GJw = (C34361GJw) C272118f.A01(100618);
                    ThreadSummary threadSummary3 = this.A02;
                    if (threadSummary3 != null) {
                        this.A04 = c34361GJw.A01(AbstractC22352AkD.A0b(threadSummary3));
                        C0DX.A08(-367673894, iA02);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("threadSummary");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        ReqContext reqContextA04 = C03H.A04("CSAMThreadMetadataWarningBottomSheetFragment", 0);
        try {
            EnumC134146Rn enumC134146Rn = this.A01;
            if (enumC134146Rn != null) {
                GAJ gaj = this.A03;
                if (gaj == null) {
                    C24750yX.A0O("logger");
                    throw C0RU.createAndThrow();
                }
                gaj.A01(this.fbUserSession, enumC134146Rn);
            }
            GQJ gqj = this.A04;
            if (gqj != null) {
                GQJ.A00(this.fbUserSession, gqj);
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}
