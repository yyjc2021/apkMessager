package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GBT {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final CallerContext A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final String A08;

    public GBT(Context context, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext) {
        AbstractC93764aE.A0k(2, context, c0x0, fbUserSession);
        this.A03 = callerContext;
        this.A02 = fbUserSession;
        this.A04 = C273318u.A01(context, 100052);
        this.A07 = ECG.A0O(context);
        this.A05 = AbstractC165607oQ.A0O();
        this.A06 = C273318u.A00(147864);
        this.A00 = context;
        String str = callerContext.A02;
        this.A08 = str == null ? XplatRemoteAsset.UNKNOWN : str;
        this.A01 = c0x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(ThreadSummary threadSummary, InterfaceC36376HQb interfaceC36376HQb, EnumC35341fo enumC35341fo) {
        Context context;
        int i;
        long j;
        String str;
        C24750yX.A0G(threadSummary, 0);
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0s(threadKey)) {
            FbUserSession fbUserSession = this.A02;
            C34213GCu c34213GCu = (C34213GCu) C273418w.A0D(this.A04);
            C24750yX.A0C(threadKey);
            c34213GCu.A01(fbUserSession, new EZ5(this, 11), threadKey);
            return;
        }
        C0X0 c0x0 = this.A01;
        if (!C0A8.A01(c0x0)) {
            return;
        }
        C24750yX.A0C(threadKey);
        C273418w.A0G(this.A06);
        boolean z = ThreadKey.A0k(threadKey) && ((str = threadSummary.A1t) == null || str.length() == 0);
        String strA0t = null;
        Boolean bool = null;
        String strValueOf = null;
        String string = null;
        String strA0t2 = null;
        String strA0t3 = null;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadKey);
        C24750yX.A0F(immutableListM411of);
        C24750yX.A0G(immutableListM411of, 0);
        Boolean boolValueOf = Boolean.valueOf(C18O.A1W(enumC35341fo, EnumC35341fo.A0A));
        Boolean boolValueOf2 = Boolean.valueOf(z);
        CallerContext callerContext = this.A03;
        String strA0G = callerContext.A0G();
        String str2 = callerContext.A04;
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        String strA0y = AbstractC10760Rg.A0y("ThreadDeleteController(", strA0G, " - ", str2, ')');
        C24750yX.A0G(strA0y, 0);
        if (threadKey.A1I()) {
            Context context2 = this.A00;
            strA0t3 = C18N.A0t(context2, 2132033629);
            string = C18N.A0t(context2, 2132033628);
            strA0t = C18N.A0t(context2, 2132023204);
            bool = true;
            ThreadKey threadKey2 = threadSummary.A0g;
            strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : null;
            j = threadSummary.A06;
        } else {
            if (!ThreadKey.A0a(threadKey)) {
                if (C2TH.A04(threadSummary)) {
                    Context context3 = this.A00;
                    C272118f.A01(68618);
                    boolean zA00 = GG7.A00(threadSummary);
                    strA0t3 = C18N.A0t(context3, 2132033233);
                    string = C18N.A0t(context3, zA00 ? 2132033232 : 2132031181);
                    if (zA00) {
                        strA0t2 = C18N.A0t(context3, 2132033234);
                    }
                } else {
                    if (threadKey.A12()) {
                        Context context4 = this.A00;
                        strA0t3 = C18N.A0t(context4, 2132018724);
                        string = C18O.A0f(context4, threadSummary.A1s, 2132018723);
                    } else {
                        if (threadKey.A11()) {
                            context = this.A00;
                            strA0t3 = C18N.A0t(context, 2132018724);
                            i = 2132018722;
                        } else if (threadKey.A1L()) {
                            C272118f.A01(100108);
                            boolean zA002 = C2PF.A00(this.A02, threadSummary);
                            C4A5 c4a5A03 = C1CO.A03();
                            if (zA002 && C18N.A1X(c4a5A03, 72341147779013205L)) {
                                context = this.A00;
                                strA0t3 = C18N.A0t(context, 2132029586);
                                i = 2132029585;
                            } else if (C18N.A1X(c4a5A03, 72341147779078742L)) {
                                context = this.A00;
                                strA0t3 = C18N.A0t(context, 2132029584);
                                i = 2132029583;
                            }
                        }
                        string = context.getString(i);
                    }
                    C24750yX.A0C(string);
                }
                DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListM411of, boolValueOf2, bool, boolValueOf, strA0g, strA0t, strA0y, strValueOf, string, strA0t2, strA0t3));
                Context context5 = this.A00;
                Integer num = C0RG.A00;
                FbUserSession fbUserSession2 = this.A02;
                C24750yX.A0G(num, 3);
                if (GG7.A00(threadSummary)) {
                    deleteThreadDialogFragmentA00.A06 = new C35216Gnb(context5, fbUserSession2, threadSummary, num);
                }
                deleteThreadDialogFragmentA00.A05 = interfaceC36376HQb;
                deleteThreadDialogFragmentA00.A0x(c0x0, "deleteThreadDialog");
                if (GG7.A01(threadSummary)) {
                    return;
                }
                deleteThreadDialogFragmentA00.A06 = new C35215Gna(threadSummary, deleteThreadDialogFragmentA00);
                return;
            }
            Context context6 = this.A00;
            C1289065j c1289065j = C1289065j.A00;
            j = threadSummary.A06;
            boolean zA03 = c1289065j.A03(j);
            if (GG7.A01(threadSummary)) {
                strA0t3 = AbstractC165627oS.A14(context6, threadSummary.A1s, 2132019862);
                string = C18N.A0t(context6, zA03 ? 2132033380 : 2132019860);
                strA0t2 = C18N.A0t(context6, 2132033234);
            } else {
                int i2 = zA03 ? 2132033381 : 2132019861;
                String str3 = threadSummary.A1s;
                strA0t3 = AbstractC165627oS.A14(context6, str3, i2);
                string = AbstractC165627oS.A14(context6, str3, zA03 ? 2132033379 : 2132019859);
            }
            bool = true;
            ThreadKey threadKey3 = threadSummary.A0g;
            if (threadKey3 != null) {
                strA0g = C18O.A0g(threadKey3);
            }
        }
        strValueOf = String.valueOf(j);
        DeleteThreadDialogFragment deleteThreadDialogFragmentA002 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListM411of, boolValueOf2, bool, boolValueOf, strA0g, strA0t, strA0y, strValueOf, string, strA0t2, strA0t3));
        Context context52 = this.A00;
        Integer num2 = C0RG.A00;
        FbUserSession fbUserSession22 = this.A02;
        C24750yX.A0G(num2, 3);
        if (GG7.A00(threadSummary)) {
        }
        deleteThreadDialogFragmentA002.A05 = interfaceC36376HQb;
        deleteThreadDialogFragmentA002.A0x(c0x0, "deleteThreadDialog");
        if (GG7.A01(threadSummary)) {
        }
    }
}
