package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Map;

/* renamed from: X.2Qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51562Qb {
    public Boolean A00;
    public Map A01;
    public final Context A02;
    public final AbstractC10740Re A03;
    public final C0X0 A04;
    public final LifecycleOwner A05;
    public final FbUserSession A06;
    public final CallerContext A07;
    public final InterfaceC875145m A08;
    public final C273418w A09;
    public final C273418w A0A = C273518x.A00(16618);
    public final C273418w A0B = C273518x.A00(16658);
    public final C44751xt A0C;
    public final InterfaceC88804Cb A0D;
    public final String A0E;

    public C51562Qb(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC875145m interfaceC875145m, C44751xt c44751xt, InterfaceC88804Cb interfaceC88804Cb, String str) {
        this.A02 = context;
        this.A04 = c0x0;
        this.A05 = lifecycleOwner;
        this.A08 = interfaceC875145m;
        this.A0C = c44751xt;
        this.A0D = interfaceC88804Cb;
        this.A07 = callerContext;
        this.A0E = str;
        this.A06 = fbUserSession;
        this.A03 = abstractC10740Re;
        this.A09 = C273318u.A01(context, 68826);
    }

    public static final Map A00(C51562Qb c51562Qb) {
        Map map = c51562Qb.A01;
        if (map != null) {
            return map;
        }
        Boolean boolValueOf = c51562Qb.A00;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(AbstractC31971Xk.A00(c51562Qb.A02));
            c51562Qb.A00 = boolValueOf;
            if (boolValueOf == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        }
        Map mapA01 = C03S.A01(new C03R("ch", boolValueOf.booleanValue() ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT));
        c51562Qb.A01 = mapA01;
        return mapA01;
    }
}
