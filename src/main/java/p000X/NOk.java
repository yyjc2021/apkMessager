package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.login.p006ui.OxygenTosAcceptanceFragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.auth.LaunchScreenActivity;
import com.facebook.messaging.sharing.ShareLauncherActivity;
import com.facebook.platform.common.action.PlatformAppCall;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NOk {
    public static final Set A0L;
    public static final Map A0M;
    public static final Map A0N;
    public int A00;
    public long A01;
    public Activity A02;
    public Intent A03;
    public FbUserSession A04;
    public C4EB A05;
    public C1Ae A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public MPJ A0F;
    public PlatformAppCall A0G;
    public String A0H;
    public Map A0I;
    public boolean A0J;
    public boolean A0K;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A0N = mapA0w;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        A0M = mapA0w2;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A0L = hashSetA0x;
        mapA0w.put("com.facebook.platform.action.request.FEED_DIALOG", 20130618);
        mapA0w.put("com.facebook.platform.action.request.CAMERA_EFFECT", 20170417);
        mapA0w.put("com.facebook.platform.action.request.SHARE_STORY", 20170417);
        mapA0w.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", 20130618);
        mapA0w2.put("com.facebook.platform.action.request.LOGIN_DIALOG", new C48611NCf("ServiceDisabled", "Please fall back to the previous version of the SSO Login Dialog").A00);
        hashSetA0x.add("com.facebook.katana");
        hashSetA0x.add("com.facebook.orca");
        hashSetA0x.add("com.facebook.wakizashi");
        hashSetA0x.add("com.facebook.work");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x005d  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.NFv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MPJ A00(Intent intent, NOk nOk) {
        PlatformAppCall platformAppCall;
        String str;
        boolean zA03;
        Bundle bundleA00;
        Object obj;
        String strLocaleSafe;
        if (nOk.A03 == null || (platformAppCall = nOk.A0G) == null) {
            return null;
        }
        ?? A01 = platformAppCall.A07;
        if (A01 != 0) {
            Map map = A0M;
            if (map.containsKey(A01)) {
                bundleA00 = (Bundle) map.get(A01);
            } else {
                Intent intent2 = nOk.A03;
                if (intent2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int intExtra = intent2.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
                Map map2 = A0N;
                if (map2.containsKey(A01)) {
                    Object obj2 = map2.get(A01);
                    if (obj2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (intExtra < AnonymousClass001.A01(obj2)) {
                    }
                } else {
                    AbstractC46967MYm abstractC46967MYm = (AbstractC46967MYm) nOk.A0I.get(A01);
                    if (abstractC46967MYm != 0) {
                        try {
                            A01 = abstractC46967MYm.A01();
                            PlatformAppCall platformAppCall2 = nOk.A0G;
                            if (platformAppCall2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            A01.A01 = platformAppCall2;
                            Bundle extras = intent.getExtras();
                            if (extras == null || !platformAppCall2.A09) {
                                zA03 = A01.A03(intent);
                            } else {
                                Bundle bundle = extras.getBundle("com.facebook.platform.protocol.METHOD_ARGS");
                                if (bundle != null) {
                                    zA03 = A01.A04(bundle);
                                }
                                if (!extras.containsKey("com.facebook.platform.protocol.PROTOCOL_VALIDATE")) {
                                    Object obj3 = extras.get("com.facebook.platform.protocol.PROTOCOL_VALIDATE");
                                    if (!(obj3 instanceof Boolean)) {
                                        AbstractC48668NFv.A01(A01, Boolean.TYPE, obj3, "com.facebook.platform.protocol.PROTOCOL_VALIDATE");
                                    } else if (AnonymousClass001.A1U(obj3)) {
                                        Bundle bundleA0G = C18N.A0G();
                                        bundleA0G.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", 20121101);
                                        bundleA0G.putBoolean("com.facebook.platform.protocol.PROTOCOL_VALIDATED", true);
                                        A01.A00 = bundleA0G;
                                    } else {
                                        Activity activity = nOk.A02;
                                        if (activity != null) {
                                            FbUserSession fbUserSession = nOk.A04;
                                            if (fbUserSession == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            Preconditions.checkArgument(abstractC46967MYm.A00.isInstance(A01));
                                            MPJ mpjA00 = abstractC46967MYm.A00(activity, fbUserSession, A01);
                                            mpjA00.A00 = nOk;
                                            return mpjA00;
                                        }
                                    }
                                    bundleA00 = A01.A00;
                                }
                            }
                            if (zA03) {
                                if (extras != null) {
                                    if (!extras.containsKey("com.facebook.platform.protocol.PROTOCOL_VALIDATE")) {
                                    }
                                }
                            }
                            bundleA00 = A01.A00;
                        } catch (MMA e) {
                            A03(e.errorBundle, nOk);
                            return null;
                        } catch (Exception unused) {
                            str = "com.facebook.platform.protocol.PROTOCOL_ACTION";
                            obj = A01;
                        }
                    } else {
                        str = "com.facebook.platform.protocol.PROTOCOL_ACTION";
                        obj = A01;
                    }
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Unrecognized '%s' extra: '%s'.", str, obj);
                }
            }
            A03(bundleA00, nOk);
            return null;
        }
        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Expected non-null '%s' extra.", "com.facebook.platform.protocol.PROTOCOL_ACTION");
        C24750yX.A0F(strLocaleSafe);
        bundleA00 = N6I.A00(nOk.A0G, "ProtocolError", strLocaleSafe);
        A03(bundleA00, nOk);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Bundle bundle, Bundle bundle2, NOk nOk) {
        boolean z;
        Bundle bundleA00;
        Activity activity;
        Activity activity2;
        if (bundle == null) {
            z = bundle2 != null;
        }
        Preconditions.checkArgument(z);
        boolean z2 = bundle2 == null;
        if (!nOk.A0K || (activity2 = nOk.A02) == null) {
            Intent intent = nOk.A03;
            int intExtra = intent == null ? 0 : intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
            PlatformAppCall platformAppCall = nOk.A0G;
            if (platformAppCall != null) {
                String str = platformAppCall.A07;
                if (platformAppCall.A09) {
                    bundleA00 = C18N.A0G();
                    Intent intent2 = nOk.A03;
                    if (intent2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Bundle bundleExtra = intent2.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                    if (bundleExtra == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Bundle bundle3 = new Bundle(bundleExtra);
                    if (bundle2 != null) {
                        bundleA00.putBundle("error", bundle2);
                    }
                    bundle3.putString("action_id", platformAppCall.A05);
                    bundleA00.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", bundle3);
                    bundleA00.putString("com.facebook.platform.extra.APPLICATION_ID", platformAppCall.A01);
                    if (str != null) {
                        bundleA00.putString("com.facebook.platform.protocol.PROTOCOL_ACTION", str);
                    }
                    if (bundle != null) {
                        bundleA00.putBundle("com.facebook.platform.protocol.RESULT_ARGS", bundle);
                    }
                } else {
                    if (bundle == null) {
                        bundle = bundle2;
                        if (bundle2 == null) {
                            bundle = C18N.A0G();
                        }
                    }
                    bundleA00 = bundle;
                    if (str != null) {
                        bundle.putString("com.facebook.platform.protocol.PROTOCOL_ACTION", str);
                    }
                    if (intExtra >= 20130502) {
                        bundle.putString("com.facebook.platform.protocol.CALL_ID", platformAppCall.A05);
                    }
                }
            } else {
                bundleA00 = bundle2 == null ? N6I.A00(null, "UnknownError", "Unknown error in processing the incoming intent") : bundle2;
                Intent intent3 = nOk.A03;
                if (intent3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Bundle bundleExtra2 = intent3.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                if (bundleExtra2 != null) {
                    Bundle bundle4 = new Bundle(bundleExtra2);
                    bundle4.putBundle("error", new Bundle(bundle2));
                    bundleA00.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", bundle4);
                }
            }
            Intent intentA03 = AbstractC76803hP.A03();
            bundleA00.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", intExtra);
            intentA03.putExtras(bundleA00);
            int i = z2 ? -1 : 0;
            Activity activity3 = nOk.A02;
            if (activity3 == null) {
                return;
            }
            activity3.setResult(i, intentA03);
            activity = nOk.A02;
            if (activity == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            activity2.setResult(z2 ? -1 : 0);
            activity = nOk.A02;
            if (activity == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        activity.finish();
    }

    public static final void A02(Bundle bundle, FbUserSession fbUserSession, NOk nOk) {
        MPJ mpj = nOk.A0F;
        if (mpj != null) {
            AbstractC46385LzD abstractC46385LzD = (AbstractC46385LzD) mpj;
            if (bundle != null) {
                abstractC46385LzD.A07 = bundle.getBoolean("is_ui_showing");
            }
            if (abstractC46385LzD.A07) {
                return;
            }
            abstractC46385LzD.A07 = true;
            Intent intentA00 = abstractC46385LzD.A00(C18N.A0E(abstractC46385LzD.A01.getApplicationContext(), ShareLauncherActivity.class), fbUserSession);
            if (intentA00 != null) {
                C45060LNd c45060LNdA00 = C45060LNd.A00(abstractC46385LzD.A02);
                C2R7 c2r7A0H = ECF.A0H("platform_share_show_dialog");
                c2r7A0H.A0E("pigeon_reserved_keyword_module", "platform_message_dialog");
                String str = abstractC46385LzD.A03.A01;
                String strA01 = abstractC46385LzD.A01();
                String strA02 = abstractC46385LzD.A02();
                if (str != null) {
                    AbstractC44815L6u.A18(c2r7A0H, str, strA02);
                    c2r7A0H.A0E("method", strA01);
                } else {
                    c2r7A0H = null;
                }
                c45060LNdA00.A02(c2r7A0H);
                abstractC46385LzD.A05.A06().A0A(abstractC46385LzD.A01, intentA00, abstractC46385LzD.A00);
            }
        }
    }

    public static final void A03(Bundle bundle, NOk nOk) {
        if (bundle == null) {
            bundle = C18N.A0G();
        }
        A01(null, bundle, nOk);
    }

    public static final void A04(NOk nOk) {
        if (nOk.A02 == null) {
            A03(new C48611NCf("PermissionDenied", "No user is logged in and app is unable to display login screen").A00, nOk);
            return;
        }
        C30781Pp c30781Pp = (C30781Pp) C273418w.A0D(nOk.A09);
        Activity activity = nOk.A02;
        if (activity == null) {
            throw AnonymousClass001.A0O();
        }
        Intent intentA0E = C18N.A0E(activity, LaunchScreenActivity.class);
        intentA0E.putExtra(C18M.A00(226), OxygenTosAcceptanceFragment.class.getName());
        intentA0E.putExtra("orca:loginparam:PlatformSetResult", true);
        C06I c06i = c30781Pp.A00;
        if (c06i != null) {
            c06i.A06().A0A(activity, intentA0E, 2210);
        }
    }
}
