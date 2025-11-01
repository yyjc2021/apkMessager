package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Cen, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26514Cen {
    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6 A[PHI: r16
      0x00c6: PHI (r16v2 boolean) = (r16v0 boolean), (r16v3 boolean) binds: [B:18:0x005e, B:16:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, CKB ckb, SharedMedia sharedMedia, ImmutableList immutableList, String str, Function1 function1, int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        Integer num;
        MediaViewFragment mediaViewFragmentA01;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22363AkO.A1V(c0x0, threadKey, immutableList, sharedMedia, ckb);
        C9wH c9wH = (C9wH) AbstractC272018e.A05(69169);
        C1738489v c1738489v = (C1738489v) C1C7.A02(null, fbUserSession, 66938);
        c1738489v.A03(threadKey);
        ImmutableList immutableListReverse = immutableList.reverse();
        C24750yX.A0C(immutableListReverse);
        c1738489v.A05(immutableListReverse);
        if (threadKey.A1D() || threadKey.A16() || threadKey.A1J()) {
            z4 = true;
        } else {
            z4 = false;
            if (ckb == CKB.A03) {
            }
        }
        CKB ckb2 = CKB.A06;
        if (ckb != ckb2 || sharedMedia.A02 == null) {
            z5 = true;
            num = ckb != ckb2 ? ckb == CKB.A03 ? C0RG.A0u : C0RG.A0C : C0RG.A01;
        } else {
            z5 = false;
            if (!c9wH.A00(fbUserSession, threadKey, sharedMedia)) {
            }
        }
        if (z2) {
            C7ZS c7zs = MediaViewFragment.A1Z;
            ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
            if (!threadKey.A17()) {
                boolean z6 = z3;
                mediaViewFragmentA01 = c7zs.A00(null, null, null, threadKey, sharedMedia, num, null, arrayListA0v, i, z4, z6, z, false);
            }
        } else {
            mediaViewFragmentA01 = MediaViewFragment.A1Z.A01(null, threadKey, sharedMedia, num, null, i, false, z4, z5, threadKey.A17(), z, false, false, false, false);
        }
        mediaViewFragmentA01.A0Y = threadSummary;
        mediaViewFragmentA01.A0u = true;
        mediaViewFragmentA01.A0v = true;
        mediaViewFragmentA01.A0x(c0x0, str);
        mediaViewFragmentA01.A0O = new DO8(mediaViewFragmentA01, threadKey, ckb, function1);
    }
}
