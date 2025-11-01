package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.logginginfra.falco.FacebookIdentity;
import com.facebook.logginginfra.falco.Identity;

/* renamed from: X.4US */
/* loaded from: classes3.dex */
public final class C4US {
    public final /* synthetic */ C0M4 A00;

    public C4US(C0M4 c0m4) {
        this.A00 = c0m4;
    }

    public Identity A00() {
        ViewerContext viewerContextBLm;
        C4BJ c4bj = (C4BJ) this.A00.get();
        if (c4bj == null || (viewerContextBLm = c4bj.BLm()) == null) {
            return null;
        }
        String str = viewerContextBLm.mUserId;
        String str2 = c4bj.Ax1().mUserId;
        Object[] objArr = new Object[4];
        if (str != null) {
            Object objA0c = C18O.A0c(str);
            if (objA0c == null) {
                objA0c = HyperThriftBase.A02;
            }
            objArr[0] = objA0c;
        }
        if (str2 != null) {
            Object objA0c2 = C18O.A0c(str2);
            if (objA0c2 == null) {
                objA0c2 = HyperThriftBase.A02;
            }
            objArr[1] = objA0c2;
        }
        Object[] objArr2 = new Object[2];
        Object[] objArrA00 = HyperThriftBase.Builder.A00(objArr);
        objArrA00[2] = PxH.A00(objArrA00[2]);
        FacebookIdentity facebookIdentity = new FacebookIdentity();
        facebookIdentity.A02("com.facebook.logginginfra.falco.FacebookIdentity", objArrA00);
        objArr2[0] = facebookIdentity;
        Object[] objArrA002 = HyperThriftBase.Builder.A00(objArr2);
        Identity identity = new Identity();
        identity.A02("com.facebook.logginginfra.falco.Identity", objArrA002);
        identity.A01();
        return identity;
    }
}
