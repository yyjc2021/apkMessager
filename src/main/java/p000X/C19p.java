package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.19p */
/* loaded from: classes2.dex */
public final class C19p {
    public static final FbUserSession A07 = new FbUserSessionImpl(ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT);
    public AnonymousClass473 A00;
    public final C1AA A01;
    public final C1A5 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final AnonymousClass473 A05;
    public final Object A06;

    public C19p() {
        FbUserSession fbUserSession = A07;
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A06 = new Object();
        C1A5 c1a5 = new C1A5();
        this.A02 = c1a5;
        this.A01 = new C1AA();
        this.A00 = fbUserSession;
        c1a5.A01.put(((FbUserSessionImpl) fbUserSession).A02, new WeakReference(fbUserSession));
        this.A03 = C273518x.A00(66262);
        this.A04 = C273518x.A00(16461);
    }

    public static final FbUserSession A00(InterfaceC90234Iy interfaceC90234Iy) {
        return C1BN.A06(interfaceC90234Iy);
    }

    private final void A01(AnonymousClass473 anonymousClass473) {
        synchronized (this.A06) {
            String str = ((FbUserSessionImpl) this.A00).A02;
            String str2 = ((FbUserSessionImpl) anonymousClass473).A02;
            if (C24750yX.areEqual(str, str2)) {
                throw AnonymousClass001.A0L("Trying to set a new Foreground Session instance with the same UID of the current one.");
            }
            C1A5 c1a5 = this.A02;
            AnonymousClass473 anonymousClass4732 = (AnonymousClass473) c1a5.A00(str2);
            if (anonymousClass4732 == null) {
                C24750yX.A0G(anonymousClass473, 1);
                c1a5.A01.put(str2, new WeakReference(anonymousClass473));
            } else if (anonymousClass4732 != anonymousClass473) {
                throw AnonymousClass001.A0L("Trying to set a new Foreground Session instance with the same UID one in our session list.");
            }
            this.A00 = anonymousClass473;
            this.A01.postValue(anonymousClass473);
        }
    }

    private final AnonymousClass473 A07() {
        AnonymousClass473 anonymousClass473;
        synchronized (this.A06) {
            anonymousClass473 = this.A00;
        }
        return anonymousClass473;
    }

    public final FbUserSession A02() {
        FbUserSession fbUserSession = (FbUserSession) A07();
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) this.A03.A00.get()).Ax1();
        if (C24750yX.areEqual(viewerContextAx1.mUserId, ((FbUserSessionImpl) fbUserSession).A02)) {
            return fbUserSession;
        }
        C271918d c271918dA00 = C271918d.A00(98646);
        if (viewerContextAx1 == ViewerContext.A01) {
            AbstractC056702i.A00();
            ((C3J4) c271918dA00.get()).A00("datastore_is_loggedout");
            A08(((FbUserSessionImpl) this.A05).A02, new C50366OOc(this, 36));
            return A07;
        }
        AbstractC056702i.A00();
        if (C272118f.A01(131141) != C02P.A0X) {
            ((C3J4) c271918dA00.get()).A00("datastore_is_loggedin");
        }
        FbUserSession fbUserSessionA06 = A06(viewerContextAx1);
        return (FbUserSession) A08(((FbUserSessionImpl) fbUserSessionA06).A02, new C50366OOc(fbUserSessionA06, 37));
    }

    public final FbUserSession A03(Activity activity) {
        C24750yX.A0G(activity, 0);
        Intent intent = activity.getIntent();
        return A04(intent != null ? intent.getExtras() : null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0014, code lost:
    
        if (r0 != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final FbUserSession A04(Bundle bundle) {
        if (bundle != null) {
            try {
                ViewerContext viewerContext = (ViewerContext) bundle.getParcelable("overridden_viewer_context");
                if (viewerContext == null) {
                    viewerContext = (ViewerContext) bundle.getParcelable("com.facebook.orca.auth.OVERRIDDEN_VIEWER_CONTEXT");
                }
                return A06(viewerContext);
            } catch (Exception unused) {
            }
        }
        return A02();
    }

    public final FbUserSession A05(Fragment fragment) {
        Intent intent;
        C24750yX.A0G(fragment, 0);
        FragmentActivity activity = fragment.getActivity();
        return A04((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras());
    }

    public final FbUserSession A06(ViewerContext viewerContext) {
        Object objInvoke;
        C24750yX.A0G(viewerContext, 0);
        String str = viewerContext.mUserId;
        if (str != null && str.length() != 0 && !str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            C03G c03g = new C03G();
            C0M4 c0m4 = this.A03.A00;
            ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c0m4.get()).Ax1();
            c03g.element = viewerContextAx1;
            if (viewerContextAx1 != ViewerContext.A01) {
                C1A5 c1a5 = this.A02;
                FbUserSession fbUserSession = (FbUserSession) ((AnonymousClass473) c1a5.A00(str));
                if (fbUserSession != null && C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, ((ViewerContext) c03g.element).mUserId)) {
                    return fbUserSession;
                }
                C03G c03g2 = new C03G();
                Object objBLm = ((C4BJ) c0m4.get()).BLm();
                if (objBLm == null) {
                    objBLm = c03g.element;
                }
                c03g2.element = objBLm;
                AbstractC056702i.A00();
                ConcurrentHashMap concurrentHashMap = ((C27821Bd) C273418w.A0D(this.A04)).A00;
                if (!viewerContext.equals(concurrentHashMap.get(viewerContext.mUserId))) {
                    concurrentHashMap.put(viewerContext.mUserId, viewerContext);
                }
                ViewerContext viewerContext2 = (ViewerContext) c03g.element;
                C43376KeO c43376KeO = new C43376KeO(c03g, c03g2, str, 1);
                if (str.equals(viewerContext2.mUserId)) {
                    objInvoke = (AnonymousClass473) c1a5.A00(str);
                    if (objInvoke == null) {
                        AnonymousClass473 anonymousClass473 = (AnonymousClass473) c43376KeO.invoke();
                        if (!C24750yX.areEqual(((FbUserSessionImpl) anonymousClass473).A02, str)) {
                            throw AnonymousClass001.A0P("Newly created session's UID and sessionUID parameter do not match in getOrCreateSession().");
                        }
                        synchronized (this.A06) {
                            objInvoke = (AnonymousClass473) c1a5.A00(str);
                            if (objInvoke == null) {
                                objInvoke = anonymousClass473;
                            }
                            if (objInvoke == anonymousClass473) {
                                C24750yX.A0G(objInvoke, 1);
                                c1a5.A01.put(str, new WeakReference(objInvoke));
                            }
                        }
                    }
                } else {
                    objInvoke = c43376KeO.invoke();
                }
                return (FbUserSession) objInvoke;
            }
        }
        return A07;
    }

    public final AnonymousClass473 A08(String str, Function0 function0) {
        AnonymousClass473 anonymousClass473A07;
        AnonymousClass473 anonymousClass473A072;
        Object obj = this.A06;
        synchronized (obj) {
            if (!str.equals(((FbUserSessionImpl) A07()).A02)) {
                C1A5 c1a5 = this.A02;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) c1a5.A00(str);
                if (anonymousClass473 != null) {
                    anonymousClass473A07 = A07();
                    A01(anonymousClass473);
                } else {
                    anonymousClass473 = null;
                    anonymousClass473A07 = null;
                }
                if (anonymousClass473 == null) {
                    AnonymousClass473 anonymousClass4732 = (AnonymousClass473) function0.invoke();
                    synchronized (obj) {
                        if (str.equals(((FbUserSessionImpl) A07()).A02)) {
                            anonymousClass473A072 = A07();
                        } else {
                            anonymousClass473A07 = A07();
                            anonymousClass473 = (AnonymousClass473) c1a5.A00(str);
                            if (anonymousClass473 == null) {
                                anonymousClass473 = anonymousClass4732;
                            }
                            A01(anonymousClass473);
                        }
                    }
                }
                C24750yX.A0F(anonymousClass473A07);
                C24750yX.A0G(anonymousClass473A07, 0);
                C24750yX.A0F(anonymousClass473);
                return anonymousClass473;
            }
            anonymousClass473A072 = A07();
        }
        return anonymousClass473A072;
    }
}
