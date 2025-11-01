package com.facebook.platform.common.activity;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.platform.common.action.PlatformAppCall;
import com.facebook.platform.common.annotations.TaskRunningInPlatformContext;
import com.facebook.proxygen.TraceFieldType;
import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import p000X.AbstractC08260Ek;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44815L6u;
import p000X.AbstractC46385LzD;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C09D;
import p000X.C0Js;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1Dq;
import p000X.C24750yX;
import p000X.C24W;
import p000X.C273418w;
import p000X.C28301Dr;
import p000X.C2R7;
import p000X.C45060LNd;
import p000X.C47827Mou;
import p000X.C47883Mpt;
import p000X.C48611NCf;
import p000X.C4BJ;
import p000X.C4EB;
import p000X.ECF;
import p000X.ECI;
import p000X.InterfaceC33671cR;
import p000X.LAW;
import p000X.MMA;
import p000X.MPJ;
import p000X.MjZ;
import p000X.N6I;
import p000X.ND3;
import p000X.NEH;
import p000X.NOk;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PlatformWrapperActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public long A00;
    public C0Js A01;
    public NOk A02;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        NOk nOk = this.A02;
        if (nOk == null) {
            throw AnonymousClass001.A0O();
        }
        A2g();
        C4EB c4eb = nOk.A05;
        if (c4eb != null) {
            c4eb.DGl();
        }
        if (nOk.A02 != null) {
            C24W c24w = (C24W) C273418w.A0D(nOk.A0D);
            Activity activity = nOk.A02;
            if (activity == null) {
                throw AnonymousClass001.A0O();
            }
            int i = nOk.A00;
            synchronized (c24w) {
                int taskId = activity.getTaskId();
                if (taskId != -1) {
                    i = taskId;
                }
                if (i == -1) {
                    c24w.A01.DBH(C09D.A00("RunningTaskInfoManager", StringFormatUtil.formatStrLocaleSafe("Calling Activity (%s) does not belong to a Task", activity.getLocalClassName())));
                } else {
                    SparseArray sparseArray = c24w.A00;
                    List list = (List) sparseArray.get(i);
                    if (list != null) {
                        list.remove(TaskRunningInPlatformContext.class);
                        if (list.isEmpty()) {
                            sparseArray.remove(i);
                        }
                    }
                }
            }
        }
        super.A2n();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2z(Context context) {
        this.A01 = ECI.A0G();
        this.A02 = (NOk) AbstractC272018e.A07(this, 131857);
        C0Js c0Js = this.A01;
        if (c0Js == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = c0Js.now();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws MMA, PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        String stringExtra;
        String stringExtra2;
        Bundle extras;
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        NOk nOk = this.A02;
        if (nOk == null) {
            throw AnonymousClass001.A0O();
        }
        Intent intent = getIntent();
        long j = this.A00;
        C18O.A1N(intent, 2, fbUserSessionA0B);
        nOk.A02 = this;
        nOk.A03 = intent;
        nOk.A01 = j;
        nOk.A04 = fbUserSessionA0B;
        Class<?> cls = getClass();
        C47883Mpt c47883Mpt = (C47883Mpt) C273418w.A0D(nOk.A0E);
        C47883Mpt.A01++;
        long jA01 = C273418w.A01(c47883Mpt.A00);
        long j2 = C47883Mpt.A02;
        long j3 = jA01 - j2;
        if (C47883Mpt.A01 > 1000 && j3 < 60000) {
            C18960nH.A02(cls, "Api requests exceed the rate limit");
            NOk.A03(null, nOk);
            return;
        }
        if (j3 >= 60000) {
            C47883Mpt.A02 = j2 + j3;
            C47883Mpt.A01 = 0;
        }
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(nOk.A07)), new LAW(nOk, 18), AnonymousClass000.A00(51));
        nOk.A05 = c28301DrA0N;
        c28301DrA0N.Cm1();
        if (bundle != null) {
            nOk.A0H = bundle.getString("calling_package");
            nOk.A0G = (PlatformAppCall) AbstractC08260Ek.A01(PlatformAppCall.CREATOR, bundle.getParcelable("platform_app_call"), PlatformAppCall.class);
        } else {
            Activity activity = nOk.A02;
            if (activity == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ComponentName callingActivity = activity.getCallingActivity();
            String packageName = callingActivity != null ? callingActivity.getPackageName() : null;
            if (NOk.A0L.contains(packageName)) {
                Intent intent2 = nOk.A03;
                if (intent2 != null && (extras = intent2.getExtras()) != null) {
                    nOk.A0H = extras.getString("calling_package_key");
                    if (extras.containsKey("platform_launch_time_ms")) {
                        nOk.A01 = extras.getLong("platform_launch_time_ms");
                    }
                    nOk.A0K = extras.getBoolean("should_set_simple_result");
                }
            } else {
                nOk.A0H = packageName;
            }
            if (nOk.A0H == null) {
                C273418w.A06(nOk.A08).DBI("sso", "getCallingPackage==null; finish() called. see t1118578");
                NOk.A03(N6I.A00(nOk.A0G, "ProtocolError", "The calling package was null"), nOk);
            } else {
                Intent intent3 = nOk.A03;
                if (intent3 != null) {
                    PlatformAppCall platformAppCall = null;
                    ND3 nd3 = (ND3) C273418w.A0D(nOk.A0B);
                    String str = nOk.A0H;
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA00 = ND3.A00(nd3, str);
                    if (strA00 == null) {
                        NOk.A03(N6I.A00(nOk.A0G, "ProtocolError", "Application key hash could not be computed"), nOk);
                    } else {
                        boolean z = false;
                        try {
                            Bundle extras2 = intent3.getExtras();
                            if (extras2 == null) {
                                throw new MMA(NEH.A00("Unable to proceed with no extras in Intent", new Object[0]).A00);
                            }
                            Object obj = extras2.get("com.facebook.platform.protocol.PROTOCOL_VERSION");
                            if (!(obj instanceof Integer)) {
                                throw new MMA(C48611NCf.A01.A01(Integer.TYPE, obj, "com.facebook.platform.protocol.PROTOCOL_VERSION").A00);
                            }
                            int iA01 = AnonymousClass001.A01(obj);
                            List list = MjZ.A00;
                            Integer numValueOf = Integer.valueOf(iA01);
                            if (!list.contains(numValueOf)) {
                                throw new MMA(NEH.A00("Unknown protocol version extra '%s': %d", "com.facebook.platform.protocol.PROTOCOL_VERSION", numValueOf).A00);
                            }
                            Object obj2 = extras2.get("com.facebook.platform.extra.APPLICATION_ID");
                            if (!(obj2 instanceof String)) {
                                throw new MMA(C48611NCf.A01.A01(String.class, obj2, "com.facebook.platform.extra.APPLICATION_ID").A00);
                            }
                            String str2 = (String) obj2;
                            Object obj3 = extras2.get("com.facebook.platform.extra.METADATA");
                            String str3 = obj3 instanceof String ? (String) obj3 : null;
                            String stringExtra3 = intent3.getStringExtra("com.facebook.platform.protocol.PROTOCOL_ACTION");
                            String stringExtra4 = intent3.getStringExtra("composer_session_id");
                            Bundle bundleExtra = intent3.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                            if (bundleExtra == null || iA01 < 20140701) {
                                stringExtra = intent3.getStringExtra("com.facebook.platform.extra.APPLICATION_NAME");
                                stringExtra2 = intent3.getStringExtra("com.facebook.platform.protocol.CALL_ID");
                            } else {
                                z = true;
                                stringExtra = bundleExtra.getString("app_name");
                                stringExtra2 = bundleExtra.getString("action_id");
                            }
                            if (AbstractC29281Ij.A0A(stringExtra2)) {
                                stringExtra2 = C18O.A0e();
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String str4 = nOk.A0H;
                            if (str4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            PlatformAppCall platformAppCall2 = new PlatformAppCall();
                            platformAppCall2.A05 = stringExtra2;
                            platformAppCall2.A00 = iA01;
                            platformAppCall2.A09 = z;
                            platformAppCall2.A06 = str4;
                            platformAppCall2.A01 = str2;
                            platformAppCall2.A04 = stringExtra;
                            platformAppCall2.A02 = strA00;
                            platformAppCall2.A03 = str3;
                            platformAppCall2.A07 = stringExtra3;
                            if (stringExtra4 == null) {
                                stringExtra4 = C18P.A0i();
                            }
                            platformAppCall2.A08 = stringExtra4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            platformAppCall = platformAppCall2;
                        } catch (MMA e) {
                            NOk.A03(e.errorBundle, nOk);
                        }
                    }
                    nOk.A0G = platformAppCall;
                }
                if (nOk.A0G != null) {
                    C47827Mou c47827Mou = (C47827Mou) C273418w.A0D(nOk.A0C);
                    long j4 = nOk.A01;
                    if (j4 > 0) {
                        C273418w.A0C(c47827Mou.A00).markerStart(8060933, 0, j4, TimeUnit.MILLISECONDS);
                    }
                }
            }
        }
        C24W c24w = (C24W) C273418w.A0D(nOk.A0D);
        synchronized (c24w) {
            int taskId = getTaskId();
            if (taskId == -1) {
                c24w.A01.DBH(C09D.A00("RunningTaskInfoManager", StringFormatUtil.formatStrLocaleSafe("Calling Activity (%s) does not belong to a Task", getLocalClassName())));
            } else {
                SparseArray sparseArray = c24w.A00;
                List listA0t = (List) sparseArray.get(taskId);
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                }
                if (!listA0t.contains(TaskRunningInPlatformContext.class)) {
                    listA0t.add(TaskRunningInPlatformContext.class);
                }
                sparseArray.put(taskId, listA0t);
            }
        }
        nOk.A00 = getTaskId();
        MPJ mpjA00 = NOk.A00(intent, nOk);
        nOk.A0F = mpjA00;
        if (mpjA00 != null) {
            if (((C4BJ) C273418w.A0D(nOk.A0A)).BYw()) {
                NOk.A02(bundle, fbUserSessionA0B, nOk);
            } else {
                NOk.A04(nOk);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        Bundle bundleA00;
        Throwable th;
        String stringExtra;
        Intent intent2;
        super.onActivityResult(i, i2, intent);
        NOk nOk = this.A02;
        if (nOk == null) {
            throw AnonymousClass001.A0O();
        }
        FbUserSession fbUserSessionA2g = A2g();
        C24750yX.A0G(fbUserSessionA2g, 0);
        if (nOk.A0J && i2 != -1) {
            nOk.A0J = false;
            if (nOk.A0F != null) {
                nOk.A0F = null;
            }
            NOk.A04(nOk);
            return;
        }
        if (i == 2210) {
            if (i2 != 0) {
                if (nOk.A0F == null && (intent2 = nOk.A03) != null) {
                    nOk.A0F = NOk.A00(intent2, nOk);
                }
                NOk.A02(null, fbUserSessionA2g, nOk);
                return;
            }
            PlatformAppCall platformAppCall = nOk.A0G;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString((platformAppCall == null || !platformAppCall.A09 || platformAppCall.A00 < 20141107) ? "com.facebook.platform.status.ERROR_TYPE" : "error_type", "UserCanceled");
            bundleA0G.putString((platformAppCall == null || !platformAppCall.A09 || platformAppCall.A00 < 20141107) ? "com.facebook.platform.status.ERROR_DESCRIPTION" : TraceFieldType.Error, "User canceled login");
            NOk.A01(null, bundleA0G, nOk);
            return;
        }
        MPJ mpj = nOk.A0F;
        if (mpj != null) {
            AbstractC46385LzD abstractC46385LzD = (AbstractC46385LzD) mpj;
            if (i == abstractC46385LzD.A00) {
                if (i2 == 0) {
                    if (intent != null) {
                        PlatformAppCall platformAppCall2 = abstractC46385LzD.A03;
                        C24750yX.A0G(platformAppCall2, 0);
                        if (intent.hasExtra("com.facebook.platform.extra.COMPOSER_ERROR") && intent.hasExtra("com.facebook.platform.extra.COMPOSER_EXCEPTION")) {
                            Serializable serializableExtra = intent.getSerializableExtra("com.facebook.platform.extra.COMPOSER_EXCEPTION");
                            if (serializableExtra == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            th = (Throwable) serializableExtra;
                            stringExtra = intent.getStringExtra("com.facebook.platform.extra.COMPOSER_ERROR");
                        } else if (!intent.hasExtra("com.facebook.platform.extra.COMPOSER_EXCEPTION")) {
                            bundleA00 = N6I.A00(platformAppCall2, "ApplicationError", intent.getStringExtra("com.facebook.platform.extra.COMPOSER_ERROR"));
                            abstractC46385LzD.A03(bundleA00);
                            return;
                        } else {
                            Serializable serializableExtra2 = intent.getSerializableExtra("com.facebook.platform.extra.COMPOSER_EXCEPTION");
                            if (serializableExtra2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            th = (Throwable) serializableExtra2;
                            stringExtra = "An unknown error occurred.";
                        }
                        bundleA00 = N6I.A01(platformAppCall2, stringExtra, th);
                        abstractC46385LzD.A03(bundleA00);
                        return;
                    }
                    C45060LNd c45060LNdA00 = C45060LNd.A00(abstractC46385LzD.A02);
                    C2R7 c2r7A0H = ECF.A0H("platform_share_cancel_dialog");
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
                }
                Bundle bundleA0G2 = C18N.A0G();
                NOk nOk2 = ((MPJ) abstractC46385LzD).A00;
                if (nOk2 != null) {
                    NOk.A01(bundleA0G2, null, nOk2);
                }
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (this.A02 == null) {
            throw AnonymousClass001.A0O();
        }
        super.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        NOk nOk = this.A02;
        if (nOk == null) {
            throw AnonymousClass001.A0O();
        }
        Activity activity = nOk.A02;
        if (activity != null) {
            activity.isFinishing();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        NOk nOk = this.A02;
        if (nOk == null) {
            throw AnonymousClass001.A0O();
        }
        bundle.putString("calling_package", nOk.A0H);
        bundle.putParcelable("platform_app_call", AbstractC08260Ek.A00(nOk.A0G));
        MPJ mpj = nOk.A0F;
        if (mpj != null) {
            bundle.putBoolean("is_ui_showing", ((AbstractC46385LzD) mpj).A07);
        }
    }
}
