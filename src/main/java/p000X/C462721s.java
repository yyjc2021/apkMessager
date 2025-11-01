package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.21s */
/* loaded from: classes2.dex */
public final class C462721s {
    public static final C28061Ce A00(C28061Ce c28061Ce) {
        String str = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
        return ConstantsKt.CAMERA_ID_FRONT.equals(str) ? c28061Ce : C28061Ce.A01.A03(c28061Ce, str);
    }
}
