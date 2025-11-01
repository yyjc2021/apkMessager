package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.storage.cask.fbapps.FBCask;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* renamed from: X.Nlm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49307Nlm implements InterfaceC90424Jx {
    public C53457QId A00;
    public C1Ae A01;
    public C273418w A02;
    public HTZ A03;

    public static final void A00(C49307Nlm c49307Nlm, C118825ig c118825ig, C44871L9k c44871L9k) {
        InterfaceC44543KyP interfaceC44543KyPA0A;
        HTZ htz = c49307Nlm.A03;
        if (htz == null || (interfaceC44543KyPA0A = htz.A0A()) == null) {
            return;
        }
        List listA02 = LBN.A02(LBN.A00(c118825ig.A00));
        if (listA02 == null || listA02.isEmpty()) {
            C18960nH.A0E("AvatarCaptureEventSubscriber", "No fragment found for scoping the callback");
        } else {
            AbstractC42681u7.A02(null, null, new C22561Ang(c49307Nlm, interfaceC44543KyPA0A, c118825ig, c44871L9k, (InterfaceC09350Kg) null, 9), LifecycleOwnerKt.getLifecycleScope(((Fragment) C18N.A0p(listA02)).getViewLifecycleOwner()), 3);
        }
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(1);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) throws IOException {
        if (c4gi != null) {
            int iAVp = c4gi.AVp();
            if (Integer.valueOf(iAVp) == null || iAVp != 1) {
                return;
            }
            C49299Nle c49299Nle = (C49299Nle) c4gi;
            C24750yX.A0G(c49299Nle, 0);
            C118825ig c118825ig = c49299Nle.A00;
            Context context = c118825ig.A00;
            C24750yX.A0C(context);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC272018e.A07(context, 65552));
            FBCask fBCask = (FBCask) C272118f.A01(131131);
            M1Y m1y = AbstractC47471Mig.A00;
            C24750yX.A0D(m1y);
            File fileA0F = AnonymousClass001.A0F(fBCask.A04(fbUserSessionA0A, m1y), "embodied_sticker.png");
            C53457QId c53457QId = this.A00;
            if (c53457QId != null) {
                String strA0e = AbstractC44811L6q.A0e(fileA0F);
                C47888Mpy c47888Mpy = new C47888Mpy(this, c118825ig);
                JU6 ju6 = new JU6();
                ju6.A00 = AnonymousClass001.A0G(strA0e);
                R7L r7l = c53457QId.A01;
                if (r7l == null) {
                    C24750yX.A0O("liteCameraController");
                    throw C0RU.createAndThrow();
                }
                r7l.A0C(ju6, new C49177Nic(), new C49178Nid(c47888Mpy));
            }
        }
    }
}
