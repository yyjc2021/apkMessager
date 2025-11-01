package p000X;

import android.content.ClipData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.activities.CallPermissionsActivity;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.92T, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C92T implements InterfaceC44533KyF {

    /* renamed from: $t */
    public final int f633$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C92T(Object obj, Object obj2, int i) {
        this.f633$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static final void A00(boolean z, String[] strArr) {
        EnumC78313kS enumC78313kS;
        C24750yX.A0G(strArr, 0);
        for (String str : strArr) {
            if (C24750yX.areEqual(str, "android.permission.CAMERA")) {
                enumC78313kS = z ? EnumC78313kS.A0R : EnumC78313kS.A0L;
            } else if (C24750yX.areEqual(str, "android.permission.RECORD_AUDIO")) {
                enumC78313kS = z ? EnumC78313kS.A0S : EnumC78313kS.A0M;
            }
            AbstractC78323kT.A00(enumC78313kS, null, null, null, null);
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        switch (this.f633$t) {
            case 2:
                CallPermissionsActivity callPermissionsActivity = (CallPermissionsActivity) this.A01;
                callPermissionsActivity.A04 = true;
                RtcCallStartParams rtcCallStartParams = callPermissionsActivity.A01;
                if (rtcCallStartParams == null) {
                    throw AnonymousClass001.A0O();
                }
                String str = rtcCallStartParams.A0E;
                C24750yX.A0C(str);
                C8BQ.A00("NoDevicePermission", AbstractC79973nY.A02(str).A00);
                callPermissionsActivity.finish();
                return;
            case 3:
                C18960nH.A0E("PermissionsPluginSpec", "Permission check canceled");
                return;
            default:
                return;
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        switch (this.f633$t) {
            case 0:
                ((Runnable) this.A01).run();
                return;
            case 1:
                C135746Ya.A00((ClipData) this.A00, (C135746Ya) this.A01);
                return;
            case 2:
                CallPermissionsActivity callPermissionsActivity = (CallPermissionsActivity) this.A01;
                callPermissionsActivity.A04 = true;
                RtcCallStartParams rtcCallStartParams = callPermissionsActivity.A01;
                if (rtcCallStartParams == null) {
                    throw AnonymousClass001.A0O();
                }
                A00(true, (String[]) ((AbstractCollection) this.A00).toArray(new String[0]));
                FbUserSession fbUserSession = callPermissionsActivity.A00;
                if (fbUserSession != null) {
                    AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A05(fbUserSession, 66124);
                    FbUserSession fbUserSession2 = callPermissionsActivity.A00;
                    if (fbUserSession2 != null) {
                        anonymousClass463.A0J(fbUserSession2, rtcCallStartParams);
                        C78343kV.A03.A05("CallPermissionsActivity", "onPermissionsGranted", new Object[0]);
                        callPermissionsActivity.finish();
                        return;
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            default:
                C137236bs c137236bs = (C137236bs) this.A00;
                Class cls = (Class) this.A01;
                C24750yX.A0G(cls, 0);
                C75p c75p = new C75p();
                c75p.A00 = cls;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, c75p);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ab  */
    @Override // p000X.InterfaceC44533KyF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        switch (this.f633$t) {
            case 2:
                boolean zA0Q = C24750yX.A0Q(0, strArr, strArr2);
                CallPermissionsActivity callPermissionsActivity = (CallPermissionsActivity) this.A01;
                callPermissionsActivity.A04 = zA0Q;
                RtcCallStartParams rtcCallStartParams = callPermissionsActivity.A01;
                if (rtcCallStartParams == null) {
                    throw AnonymousClass001.A0O();
                }
                A00(false, strArr);
                A00(false, strArr2);
                C78353kW c78353kW = C78343kV.A03;
                c78353kW.A05("CallPermissionsActivity", "onPermissionsNotGranted", new Object[0]);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("onPermissionsNotGranted - permissionsNotGranted");
                int length = strArr.length;
                AbstractC165607oQ.A1T(c78353kW, "CallPermissionsActivity", AnonymousClass001.A0b(AbstractC16250gj.A1H(Arrays.copyOf(strArr, length)), sbA0k));
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("onPermissionsNotGranted - permissionsNeverAsk");
                int length2 = strArr2.length;
                AbstractC165607oQ.A1T(c78353kW, "CallPermissionsActivity", AnonymousClass001.A0b(AbstractC16250gj.A1H(Arrays.copyOf(strArr2, length2)), sbA0k2));
                C8BP c8bp = CallPermissionsActivity.A09;
                if ((length == zA0Q && C24750yX.areEqual(strArr[0], "android.permission.CAMERA")) || (length2 == zA0Q && C24750yX.areEqual(strArr2[0], "android.permission.CAMERA"))) {
                    C191148zD c191148zD = new C191148zD(rtcCallStartParams);
                    c191148zD.A0M = false;
                    rtcCallStartParams = new RtcCallStartParams(c191148zD);
                    FbUserSession fbUserSession = callPermissionsActivity.A00;
                    if (fbUserSession != null) {
                        ((C40531pn) C1C7.A05(fbUserSession, 65715)).A0C(zA0Q);
                        if (callPermissionsActivity.A00 != null) {
                        }
                    }
                } else if (callPermissionsActivity.A00 != null) {
                    boolean z = rtcCallStartParams.A0M;
                    if (C8BP.A00(c8bp, strArr2, strArr, z)) {
                        String str = rtcCallStartParams.A0E;
                        C24750yX.A0C(str);
                        C8BQ.A00("NoDevicePermission", AbstractC79973nY.A02(str).A00);
                        C209379xT c209379xT = (C209379xT) C273418w.A0D(callPermissionsActivity.A06);
                        FbUserSession fbUserSession2 = callPermissionsActivity.A00;
                        if (fbUserSession2 != null) {
                            String strValueOf = String.valueOf(rtcCallStartParams.A00);
                            String str2 = rtcCallStartParams.A0H;
                            C24750yX.A0C(str2);
                            c209379xT.A00(fbUserSession2, str, strValueOf, "P2P", str2, "NoDevicePermission", z);
                            callPermissionsActivity.finish();
                            return;
                        }
                    } else {
                        c78353kW.A05("CallPermissionsActivity", "onPermissionsDenied.  Starting call, with optional permissions denied", new Object[0]);
                        FbUserSession fbUserSession3 = callPermissionsActivity.A00;
                        if (fbUserSession3 != null) {
                            AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A05(fbUserSession3, 66124);
                            FbUserSession fbUserSession4 = callPermissionsActivity.A00;
                            if (fbUserSession4 != null) {
                                anonymousClass463.A0J(fbUserSession4, rtcCallStartParams);
                                callPermissionsActivity.finish();
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            case 3:
                C137236bs c137236bs = (C137236bs) this.A00;
                Class cls = (Class) this.A01;
                C24750yX.A0G(cls, 0);
                C75p c75p = new C75p();
                c75p.A00 = cls;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, c75p);
                return;
            default:
                return;
        }
    }
}
