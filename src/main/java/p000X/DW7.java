package p000X;

import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.messaging.nativepagereply.privatereply.commentview.activity.PrivateReplyCommentViewActivity;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.payments.shipping.form.ShippingAddressActivity;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingStyle;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DW7 implements InterfaceC44536KyI {

    /* renamed from: $t */
    public final int f1371$t;
    public final Object A00;

    @NeverInline
    public DW7(Object obj, int i) {
        this.f1371$t = i;
        this.A00 = obj;
    }

    public static void A00(HU6 hu6, Object obj, int i) {
        hu6.A04(new DW7(obj, i));
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV8() throws Resources.NotFoundException {
        String str;
        switch (this.f1371$t) {
            case 0:
                MetaAiDigestComposerLayout metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) this.A00;
                MetaAiDigestComposerLayout.A01(new C23932BRj(MetaAiDigestComposerLayout.A00(metaAiDigestComposerLayout).A01, 0.0f, true, false, false, false, true), metaAiDigestComposerLayout);
                return;
            case 1:
                B51 b51 = (B51) this.A00;
                B51.A01(new BSk(false, b51.A01.A01), b51);
                return;
            case 2:
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A00;
                generatedThemeCreationFragment.A0V = false;
                AbstractC22353AkE.A1M(generatedThemeCreationFragment.A0q, 0);
                GeneratedThemeCreationFragment.A0L(generatedThemeCreationFragment);
                return;
            case 3:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
                View viewA01 = AbstractC07540Bh.A01(montageViewerFragment.mView, R.id._name_removed__res_0x7f0b154e);
                if (!montageViewerFragment.A0V.A06() || viewA01 == null) {
                    return;
                }
                if (viewA01.getMeasuredHeight() <= AbstractC93744aC.A05(montageViewerFragment).getDimensionPixelSize(C01882._name_removed__res_0x7f190027)) {
                    FbUserSession fbUserSession = montageViewerFragment.A06;
                    Preconditions.checkNotNull(fbUserSession);
                    if (C18N.A1X(C1CO.A05(fbUserSession), 72340842836334536L)) {
                        MontageViewerFragment.A0O(montageViewerFragment);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                C25693C4o c25693C4o = (C25693C4o) this.A00;
                if (!c25693C4o.A0I) {
                    AbstractC22359AkK.A1O(c25693C4o);
                }
                c25693C4o.A0J = false;
                C25693C4o.A02(c25693C4o);
                return;
            case 5:
                return;
            case 6:
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A00;
                LithoView lithoView = msgrQuicksnapViewerFragment.A02;
                if (lithoView != null) {
                    lithoView.clearFocus();
                }
                MsgrQuicksnapViewerFragment.A0C(msgrQuicksnapViewerFragment, false);
                MsgrQuicksnapViewerFragment.A0D(msgrQuicksnapViewerFragment, false);
                return;
            case 7:
                LithoView lithoView2 = ((MsgrQuicksnapAudiencePickerFragment) this.A00).A00;
                if (lithoView2 != null) {
                    lithoView2.clearFocus();
                    return;
                } else {
                    str = "lithoView";
                    break;
                }
            case 8:
                CVi cVi = ((B5W) this.A00).A02;
                if (cVi != null) {
                    MutableLiveData mutableLiveData = cVi.A02;
                    mutableLiveData.getValue();
                    mutableLiveData.setValue(new C23961BSy(true, 7));
                    return;
                }
                str = "presenter";
                break;
            case 9:
                C37247Hlo c37247Hlo = (C37247Hlo) this.A00;
                if (c37247Hlo.A03 != 0) {
                    c37247Hlo.A04 = 0;
                    c37247Hlo.A0P = false;
                    c37247Hlo.A03 = 0;
                    c37247Hlo.requestLayout();
                    return;
                }
                return;
            case 10:
                ShippingAddressActivity shippingAddressActivity = (ShippingAddressActivity) this.A00;
                if (((ShippingCommonParams) shippingAddressActivity.A03).shippingStyle == ShippingStyle.SIMPLE_V2) {
                    shippingAddressActivity.A04.setVisibility(0);
                    return;
                }
                return;
            default:
                AbstractC22352AkD.A1T(this.A00);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV9(int i) {
        switch (this.f1371$t) {
            case 2:
                AbstractC22353AkE.A1M(((GeneratedThemeCreationFragment) this.A00).A0q, i);
                break;
            case 9:
                C37247Hlo c37247Hlo = (C37247Hlo) this.A00;
                if (c37247Hlo.A03 != i) {
                    c37247Hlo.A03 = i;
                    c37247Hlo.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CVA(int i) {
        String str;
        switch (this.f1371$t) {
            case 0:
                MetaAiDigestComposerLayout metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) this.A00;
                C23932BRj c23932BRjA00 = MetaAiDigestComposerLayout.A00(metaAiDigestComposerLayout);
                boolean z = c23932BRjA00.A06;
                boolean z2 = c23932BRjA00.A05;
                boolean z3 = c23932BRjA00.A04;
                boolean z4 = c23932BRjA00.A02;
                float f = c23932BRjA00.A00;
                String str2 = c23932BRjA00.A01;
                C24750yX.A0G(str2, 6);
                MetaAiDigestComposerLayout.A01(new C23932BRj(str2, f, z, true, z2, z3, z4), metaAiDigestComposerLayout);
                return;
            case 1:
                B51 b51 = (B51) this.A00;
                B51.A01(new BSk(true, b51.A01.A01), b51);
                return;
            case 2:
                GeneratedThemeCreationFragment generatedThemeCreationFragment = (GeneratedThemeCreationFragment) this.A00;
                generatedThemeCreationFragment.A0V = true;
                AbstractC22353AkE.A1M(generatedThemeCreationFragment.A0q, i);
                GeneratedThemeCreationFragment.A0L(generatedThemeCreationFragment);
                return;
            case 3:
            case 7:
            default:
                return;
            case 4:
                C25693C4o c25693C4o = (C25693C4o) this.A00;
                c25693C4o.A1e();
                c25693C4o.A0J = true;
                C33151bO c33151bO = c25693C4o.A09;
                if (c33151bO != null) {
                    boolean zA00 = c33151bO.A00();
                    if (!c25693C4o.A0I) {
                        FbRelativeLayout fbRelativeLayout = c25693C4o.A0E;
                        if (fbRelativeLayout != null) {
                            AbstractC165617oR.A11(fbRelativeLayout, zA00 ? -436207616 : -419430401);
                        }
                        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = c25693C4o.A07;
                        if (montageViewerQuickRepliesOverlay != null) {
                            montageViewerQuickRepliesOverlay.A0C(true, zA00);
                        }
                    }
                    FhG fhG = ((EW8) c25693C4o).A03;
                    if (fhG != null) {
                        fhG.A08(c25693C4o, null, ECE.A00(C0RG.A00.intValue() != 0 ? 708 : 711));
                        return;
                    }
                    return;
                }
                str = "darkModeUtils";
                break;
            case 5:
                C120855mo c120855mo = ((PrivateReplyCommentViewActivity) this.A00).A03;
                if (c120855mo != null) {
                    InterfaceC164447mC interfaceC164447mC = c120855mo.A01;
                    if (interfaceC164447mC != null) {
                        interfaceC164447mC.CuC();
                        return;
                    }
                    return;
                }
                str = "lazyListViewController";
                break;
            case 6:
                MsgrQuicksnapViewerFragment.A0D((MsgrQuicksnapViewerFragment) this.A00, true);
                return;
            case 8:
                CVi cVi = ((B5W) this.A00).A02;
                if (cVi != null) {
                    MutableLiveData mutableLiveData = cVi.A02;
                    mutableLiveData.getValue();
                    mutableLiveData.setValue(new C23961BSy(false, 7));
                    return;
                }
                str = "presenter";
                break;
            case 9:
                C37247Hlo c37247Hlo = (C37247Hlo) this.A00;
                if (c37247Hlo.A03 != i) {
                    c37247Hlo.A0P = c37247Hlo.A0V;
                    c37247Hlo.A03 = i;
                    c37247Hlo.requestLayout();
                    return;
                }
                return;
            case 10:
                ShippingAddressActivity shippingAddressActivity = (ShippingAddressActivity) this.A00;
                if (((ShippingCommonParams) shippingAddressActivity.A03).shippingStyle == ShippingStyle.SIMPLE_V2) {
                    shippingAddressActivity.A04.setVisibility(8);
                    return;
                }
                return;
            case 11:
                ((C2JG) this.A00).A02();
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
