package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.hotlike.plugins.impl.HotLikeAvatarExtensionImplementation;
import com.facebook.messaging.composer.hotlike.plugins.base.impl.HotLikeBaseExtensionImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6bn */
/* loaded from: classes4.dex */
public final class C137196bn {
    public HotLikeAvatarExtensionImplementation A01;
    public HotLikeBaseExtensionImplementation A02;
    public String[] A03;
    public Object A04;
    public Object A05;
    public final Context A07;
    public final FbUserSession A08;
    public final C136716az A0A;
    public final C136706ay A0B;
    public final InterfaceC161457h9 A0C;
    public final EBB A0D;
    public final C4H2 A09 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A06 = C1YE.A01;

    public C137196bn(Context context, FbUserSession fbUserSession, C136716az c136716az, C136706ay c136706ay, InterfaceC161457h9 interfaceC161457h9, EBB ebb) {
        this.A07 = context;
        this.A0C = interfaceC161457h9;
        this.A0B = c136706ay;
        this.A0A = c136716az;
        this.A0D = ebb;
        this.A08 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x008d A[Catch: Exception -> 0x0099, all -> 0x009f, TRY_LEAVE, TryCatch #1 {Exception -> 0x0099, blocks: (B:53:0x0015, B:55:0x001d, B:69:0x0062, B:71:0x0079, B:72:0x008d, B:56:0x0022, B:58:0x0028, B:60:0x002c, B:61:0x0031, B:67:0x005a, B:64:0x0037, B:66:0x0057, B:76:0x0095, B:77:0x0098), top: B:92:0x0015, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C137196bn c137196bn) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137196bn.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137196bn.A06;
            c1ye.A02("messaging.avatar.hotlike.impl.HotLikeAvatarExtensionImplementation");
            try {
                try {
                    Boolean boolBZU = c137196bn.A09.BZU("com.facebook.messaging.avatar.hotlike.plugins.AvatarHotlikeKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC180718ek.A00;
                        if (i2 != i || (bool = AbstractC180718ek.A01) == null) {
                            if (AbstractC180718ek.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.avatar.hotlike.AvatarHotlikeKillSwitch");
                                try {
                                    try {
                                        AbstractC180718ek.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317113878589474L));
                                        AbstractC180718ek.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC180718ek.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        Context context = c137196bn.A07;
                        FbUserSession fbUserSession = c137196bn.A08;
                        C24750yX.A0G(fbUserSession, 1);
                        if (((C113975Wi) C1C7.A02(null, fbUserSession, 67754)).A01()) {
                            c137196bn.A01 = new HotLikeAvatarExtensionImplementation(context, fbUserSession, c137196bn.A0A, c137196bn.A0B, c137196bn.A0C, c137196bn.A0D);
                            c137196bn.A04 = C1Y5.A02;
                        } else {
                            c137196bn.A04 = C1Y5.A03;
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c137196bn.A04 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137196bn.A04 != C1Y5.A03;
    }

    public static boolean A01(C137196bn c137196bn) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137196bn.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137196bn.A06;
            c1ye.A02("messaging.composer.hotlike.base.impl.HotLikeBaseExtensionImplementation");
            try {
                try {
                    Boolean boolBZU = c137196bn.A09.BZU("com.facebook.messaging.composer.hotlike.plugins.base.ComposerHotlikeBaseKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC180758ep.A00;
                        if (i2 != i || (bool = AbstractC180758ep.A01) == null) {
                            if (AbstractC180758ep.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.composer.hotlike.base.ComposerHotlikeBaseKillSwitch");
                                try {
                                    try {
                                        AbstractC180758ep.A01 = true;
                                        AbstractC180758ep.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC180758ep.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c137196bn.A02 = new HotLikeBaseExtensionImplementation(c137196bn.A07, c137196bn.A08, c137196bn.A0B, c137196bn.A0C, c137196bn.A0D);
                        c137196bn.A05 = C1Y5.A02;
                    } else {
                        c137196bn.A05 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c137196bn.A05 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137196bn.A05 != C1Y5.A03;
    }
}
