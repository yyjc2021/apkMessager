package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B6H extends C45I {
    public final String A00;
    public final /* synthetic */ GeneratedThemeCreationFragment A01;

    public B6H(GeneratedThemeCreationFragment generatedThemeCreationFragment, String str) {
        C24750yX.A0G(str, 2);
        this.A01 = generatedThemeCreationFragment;
        this.A00 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) throws Resources.NotFoundException {
        String strA0e;
        C26819Ck4 c26819Ck4;
        CXI cxi;
        ThreadKey threadKey;
        BTP btp = (BTP) obj;
        C24750yX.A0G(btp, 0);
        GeneratedThemeCreationFragment generatedThemeCreationFragment = this.A01;
        ImmutableList immutableList = (ImmutableList) btp.A01;
        if (immutableList == null || immutableList.isEmpty()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Got empty generated themes list from server. errorType: ");
            sbA0k.append(btp.A00);
            sbA0k.append(" message: ");
            strA0e = AnonymousClass001.A0e(btp.A02, sbA0k);
        } else {
            if (immutableList.get(0) instanceof ThreadThemeInfo) {
                E e = immutableList.get(0);
                C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo");
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) e;
                String str = this.A00;
                boolean zA0Q = C24750yX.A0Q(0, threadThemeInfo, str);
                String strValueOf = String.valueOf(threadThemeInfo.A0S);
                Uri uri = threadThemeInfo.A0U;
                Uri uri2 = threadThemeInfo.A0X;
                C24750yX.A0G(strValueOf, zA0Q ? 1 : 0);
                CXI cxi2 = new CXI();
                cxi2.A03 = strValueOf;
                cxi2.A00 = uri;
                cxi2.A01 = uri2;
                cxi2.A02 = threadThemeInfo;
                cxi2.A04 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                generatedThemeCreationFragment.A0K = cxi2;
                generatedThemeCreationFragment.A0r.add(cxi2);
                GeneratedThemeCreationFragment.A0K(generatedThemeCreationFragment);
                generatedThemeCreationFragment.A00++;
                c26819Ck4 = generatedThemeCreationFragment.A0A;
                if (c26819Ck4 != null) {
                    c26819Ck4.A00.invoke();
                }
                cxi = generatedThemeCreationFragment.A0K;
                if ((cxi == null ? cxi.A02 : null) instanceof ThreadThemeInfo) {
                    objValueOf = cxi != null ? cxi.A02 : null;
                    C24750yX.A0K(objValueOf, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo");
                    objValueOf = Long.valueOf(((ThreadThemeInfo) objValueOf).A0S);
                }
                threadKey = generatedThemeCreationFragment.A0C;
                if (threadKey == null) {
                    C27431Cuy c27431Cuy = (C27431Cuy) C273418w.A0D(generatedThemeCreationFragment.A0k);
                    String str2 = generatedThemeCreationFragment.A0R;
                    String strValueOf2 = String.valueOf(objValueOf);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27431Cuy.A00), C18M.A00(1699));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                        AbstractC22358AkJ.A18(c62112rgA0A, threadKey);
                        c62112rgA0A.A6X("prompt_submission_id", Long.valueOf(AbstractC066106z.A00().getLeastSignificantBits()));
                        if (str2 == null) {
                            str2 = "";
                        }
                        c62112rgA0A.A7f("prompt_session_id", str2);
                        c62112rgA0A.A7f(AbstractC50862Ofx.A00(18), strValueOf2);
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                return;
            }
            strA0e = "generatedThemeItem is null";
        }
        C18960nH.A0E("GeneratedThemeCreationFragment", strA0e);
        GeneratedThemeCreationFragment.A0H(generatedThemeCreationFragment);
        c26819Ck4 = generatedThemeCreationFragment.A0A;
        if (c26819Ck4 != null) {
        }
        cxi = generatedThemeCreationFragment.A0K;
        if ((cxi == null ? cxi.A02 : null) instanceof ThreadThemeInfo) {
        }
        threadKey = generatedThemeCreationFragment.A0C;
        if (threadKey == null) {
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C18960nH.A0H("GeneratedThemeCreationFragment", "generated theme onNonCancellationFailure ", th);
        GeneratedThemeCreationFragment.A0H(this.A01);
    }
}
