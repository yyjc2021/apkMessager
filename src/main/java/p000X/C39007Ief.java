package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.zero.activity.ZeroIntentInterstitialActivity;

/* renamed from: X.Ief */
/* loaded from: classes8.dex */
public final class C39007Ief extends AbstractC21295AGb {

    /* renamed from: $t */
    public final int f2261$t;
    public final Object A00;

    public C39007Ief(Object obj, int i) {
        this.f2261$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        switch (this.f2261$t) {
            case 0:
                ((JX4) this.A00).A04.invoke();
                break;
            case 4:
                C41793Jng c41793Jng = (C41793Jng) this.A00;
                if (C24750yX.areEqual(c41793Jng.A0k, "qr_code")) {
                    c41793Jng.A0a.A04(c41793Jng.A0p, c41793Jng.A0l);
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() throws Resources.NotFoundException {
        String str;
        JND jnd;
        C62082rd c62082rdA00;
        switch (this.f2261$t) {
            case 0:
                ((JX4) this.A00).A00();
                return;
            case 1:
                C43961wV c43961wV = ((VoiceClipKeyboardView) this.A00).A0D;
                if (c43961wV != null) {
                    c43961wV.A03();
                    return;
                } else {
                    str = "audioPermissionRequestViewStubHolder";
                    break;
                }
            case 2:
                C38822Iac c38822Iac = (C38822Iac) this.A00;
                c38822Iac.A04 = !c38822Iac.A04;
                c38822Iac.A1d();
                c38822Iac.A1e(c38822Iac.A04);
                JVK jvk = (JVK) C273418w.A0D(c38822Iac.A05);
                Integer num = c38822Iac.A04 ? C0RG.A01 : C0RG.A0C;
                C24750yX.A0G(num, 0);
                C273418w.A0C(jvk.A00).markerPoint(936459934, AbstractC40415JDk.A00(num));
                return;
            case 3:
                C39195Iiq c39195Iiq = (C39195Iiq) this.A00;
                C43961wV c43961wV2 = c39195Iiq.A0g;
                if (c43961wV2 == null) {
                    str = "swipeableMediatrayPermissionRequestViewStubHolder";
                    break;
                } else {
                    c43961wV2.A03();
                    View view = c39195Iiq.A00;
                    if (view != null) {
                        view.setVisibility(0);
                        C39195Iiq.A04(c39195Iiq, true);
                        c39195Iiq.A0U();
                        return;
                    }
                    str = "loadingView";
                    break;
                }
            case 4:
                C41793Jng c41793Jng = (C41793Jng) this.A00;
                c41793Jng.A0j = "consent_dialogue";
                c41793Jng.A02();
                JNE jne = c41793Jng.A0U;
                if (jne != null && (jnd = jne.A00.A01) != null) {
                    IYw iYw = jnd.A00;
                    C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
                    if (c41976Jt4 != null) {
                        C42349K4c c42349K4c = c41976Jt4.A00;
                        c42349K4c.A0V();
                        C42016Jtr c42016Jtr = c42349K4c.A18;
                        c42016Jtr.A0K = true;
                        if (C6HW.A06(c42016Jtr.A0D)) {
                            C42016Jtr.A04(c42016Jtr);
                            c42016Jtr.A0A.A0T();
                        } else {
                            C42016Jtr.A00(c42016Jtr);
                            C42016Jtr.A01(c42016Jtr);
                            C42016Jtr.A02(c42016Jtr);
                            C42016Jtr.A03(c42016Jtr);
                            c42016Jtr.A0A.A0T();
                            C41977Jt8 c41977Jt8 = c42016Jtr.A0C;
                            int iA0I = c41977Jt8.A09.A0I();
                            C41977Jt8.A02(c41977Jt8, iA0I);
                            C37443Hqk c37443Hqk = c41977Jt8.A06;
                            if (c37443Hqk != null && (c62082rdA00 = C37443Hqk.A00(c37443Hqk, iA0I)) != null) {
                                C41977Jt8.A01(c62082rdA00, c41977Jt8);
                            }
                        }
                        if (((AbstractC37789HxV) iYw).A03 != null) {
                            C40912JXp c40912JXp = (C40912JXp) C273418w.A0D(iYw.A09);
                            FbUserSession fbUserSession = iYw.A00;
                            if (fbUserSession == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String str2 = ((AbstractC37789HxV) iYw).A03;
                            if (str2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (!c40912JXp.A01.A00(fbUserSession)) {
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40912JXp.A00), C18M.A00(1837));
                                if (c62112rgA0A.isSampled()) {
                                    AbstractC36437HSs.A1O(c62112rgA0A, str2);
                                }
                            }
                        }
                    }
                }
                if (C24750yX.areEqual(c41793Jng.A0k, "qr_code")) {
                    c41793Jng.A0a.A04(c41793Jng.A0p, c41793Jng.A0l);
                    return;
                }
                return;
            default:
                ZeroIntentInterstitialActivity.A1A((ZeroIntentInterstitialActivity) this.A00);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        JND jnd;
        C41976Jt4 c41976Jt4;
        switch (this.f2261$t) {
            case 0:
                ((JX4) this.A00).A04.invoke();
                break;
            case 2:
                C38822Iac c38822Iac = (C38822Iac) this.A00;
                c38822Iac.A04 = false;
                c38822Iac.A1d();
                c38822Iac.A1e(false);
                break;
            case 4:
                C41793Jng c41793Jng = (C41793Jng) this.A00;
                C133746Pz c133746Pz = (C133746Pz) c41793Jng.A09.get();
                Object[] objArr = {AbstractC65092x8.A01(c41793Jng.A02, (C45661za) C273418w.A0D(c41793Jng.A0A))};
                C152387Av c152387Av = new C152387Av();
                c152387Av.A01 = 2132019670;
                c152387Av.A04 = objArr;
                c133746Pz.A01(c152387Av);
                if (c41793Jng.A0T.A0E.A06()) {
                    JNE jne = c41793Jng.A0U;
                    if (jne != null && (jnd = jne.A00.A01) != null && (c41976Jt4 = ((AbstractC37789HxV) jnd.A00).A02) != null) {
                        C42349K4c c42349K4c = c41976Jt4.A00;
                        CallerContext callerContext = C42349K4c.A1j;
                        c42349K4c.A1D.A0z();
                    }
                    if (C24750yX.areEqual(c41793Jng.A0k, "qr_code")) {
                        GLO glo = c41793Jng.A0a;
                        boolean z = c41793Jng.A0p;
                        String str = c41793Jng.A0l;
                        C24750yX.A0G(str, 1);
                        C62112rg c62112rgA0A = C18O.A0A(GLO.A00(glo), z ? "qr_code_camera_access_settings_dialog_deny" : "qr_code_camera_access_consent_dialog_deny");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("qr_unique_id", str);
                            c62112rgA0A.Beo();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
