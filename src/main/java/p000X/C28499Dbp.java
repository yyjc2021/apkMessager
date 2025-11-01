package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaSourceAttributionData;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dbp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28499Dbp implements E95 {
    public final C273418w A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final InterfaceC22290AjA A03;
    public final InterfaceC90084Ig A04;

    @NeverInline
    public C28499Dbp(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22290AjA interfaceC22290AjA, InterfaceC90084Ig interfaceC90084Ig) {
        AbstractC22363AkO.A1U(fbUserSession, interfaceC90084Ig, threadKey, interfaceC22290AjA);
        this.A01 = fbUserSession;
        this.A04 = interfaceC90084Ig;
        this.A02 = threadKey;
        this.A03 = interfaceC22290AjA;
        this.A00 = C273518x.A00(49287);
    }

    private final SharedMedia A00(C23907BQk c23907BQk) {
        MediaSourceAttributionData mediaSourceAttributionData;
        Uri uri;
        C5VN c5vn = (C5VN) C273418w.A0D(this.A00);
        Uri uri2 = c23907BQk.A00;
        if (uri2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0B = c5vn.A0B(uri2);
        String str = c23907BQk.A08;
        if (str == null || (uri = c23907BQk.A02) == null) {
            mediaSourceAttributionData = null;
        } else {
            String str2 = c23907BQk.A07;
            Uri uri3 = c23907BQk.A01;
            mediaSourceAttributionData = new MediaSourceAttributionData();
            mediaSourceAttributionData.A03 = str;
            mediaSourceAttributionData.A02 = str2;
            mediaSourceAttributionData.A01 = uri;
            mediaSourceAttributionData.A00 = uri3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C5VS c5vsA00 = C5VS.A00();
        ThreadKey threadKey = this.A02;
        c5vsA00.A0K = threadKey;
        c5vsA00.A02();
        c5vsA00.A0x = strA0B;
        c5vsA00.A0G = uri2;
        Uri uri4 = c23907BQk.A03;
        if (uri4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c5vsA00.A0F = uri4;
        c5vsA00.A04 = C18P.A03(c23907BQk.A05);
        Integer num = c23907BQk.A04;
        c5vsA00.A00 = num != null ? num.intValue() : 0;
        c5vsA00.A0T = mediaSourceAttributionData;
        return new SharedMedia(AbstractC93734aB.A0p(c5vsA00), "", AbstractC93734aB.A15(threadKey), "");
    }

    @Override // p000X.E95
    public void Bv3(Context context, C23907BQk c23907BQk, List list, boolean z) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0J(c23907BQk, list);
        C0X0 c0x0BjJ = this.A04.BjJ();
        if (c0x0BjJ != null) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(A00((C23907BQk) it.next()));
            }
            ImmutableList immutableListA0d = C18N.A0d(arrayListA1R);
            SharedMedia sharedMediaA00 = A00(c23907BQk);
            FbUserSession fbUserSession = this.A01;
            MediaViewerTheme mediaViewerThemeA00 = AbstractC209819yc.A00(context, this.A03);
            if (!z) {
                AbstractC26514Cen.A00(c0x0BjJ, fbUserSession, this.A02, null, CKB.A05, sharedMediaA00, immutableListA0d, "photo_view_fragment", null, 0, false, true, true);
                return;
            }
            ThreadKey threadKey = this.A02;
            CKB ckb = CKB.A05;
            MediaGridViewFragment mediaGridViewFragmentA00 = MediaGridViewFragment.A0M.A00(context, fbUserSession, mediaViewerThemeA00, threadKey, null, null, AnonymousClass001.A0t(), immutableListA0d, true, true, false);
            mediaGridViewFragmentA00.A04 = new DO9(threadKey, ckb);
            mediaGridViewFragmentA00.A1G(new C0A7(c0x0BjJ), "SharedMediaViewLauncher.grid_view_fragment", true);
        }
    }
}
